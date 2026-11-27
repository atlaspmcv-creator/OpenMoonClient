import com.sun.source.tree.*;
import com.sun.source.util.*;

import javax.lang.model.element.*;
import javax.lang.model.type.*;
import javax.lang.model.util.Elements;
import javax.lang.model.util.Types;
import javax.tools.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

/**
 * Renames fields and methods in a Java source tree using javac attribution.
 * Mapping line format (tab separated):
 *   M <ownerBinaryName> <oldMethod> <descriptor> <newMethod>
 *   F <ownerBinaryName> <oldField> <newField>
 *   T <ownerBinaryName> <oldNestedType> <newNestedType>
 *
 * usage: RenameMembers <mapping.txt> <srcDir> <classpath>
 */
public final class RenameMembers {
    static final Map<String, String> METHODS = new HashMap<>();
    static final Map<String, String> FIELDS = new HashMap<>();
    static final Map<String, String> TYPES = new HashMap<>();
    static final boolean DEBUG = System.getenv("RENAME_DEBUG") != null;
    static String text;
    static CompilationUnitTree cu;
    static SourcePositions positions;
    static Trees trees;
    static Types types;
    static Elements elements;

    public static void main(String[] args) throws Exception {
        if (args.length < 3) {
            System.err.println("usage: RenameMembers <mapping.txt> <srcDir> <classpath>");
            System.exit(2);
        }
        for (String line : Files.readAllLines(Paths.get(args[0]), StandardCharsets.UTF_8)) {
            if (line.isEmpty() || line.startsWith("#")) continue;
            String[] p = line.split("\t");
            if (p.length >= 5 && p[0].equals("M")) METHODS.put(p[1] + "#" + p[2] + "#" + p[3], p[4]);
            else if (p.length >= 4 && p[0].equals("F")) FIELDS.put(p[1] + "#" + p[2], p[3]);
            else if (p.length >= 4 && p[0].equals("T")) TYPES.put(p[1] + "#" + p[2], p[3]);
        }
        System.out.println("method names=" + METHODS.size() + " field names=" + FIELDS.size()
                + " nested types=" + TYPES.size());

        Path srcDir = Paths.get(args[1]);
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        DiagnosticCollector<JavaFileObject> diags = new DiagnosticCollector<>();
        StandardJavaFileManager fm = compiler.getStandardFileManager(diags, null, StandardCharsets.UTF_8);
        fm.setLocation(StandardLocation.CLASS_PATH, splitPath(args[2]));

        List<File> files = new ArrayList<>();
        try (DirectoryStream<Path> ds = Files.newDirectoryStream(srcDir, "*.java")) {
            for (Path p : ds) {
                String s = Files.readString(p, StandardCharsets.UTF_8);
                if (s.contains("<unrepresentable>")) continue;
                files.add(p.toFile());
            }
        }
        files.sort(Comparator.comparing(File::getName));
        System.out.println("source files=" + files.size());

        Iterable<? extends JavaFileObject> units = fm.getJavaFileObjectsFromFiles(files);
        JavacTask task = (JavacTask) compiler.getTask(null, fm, diags,
                Arrays.asList("-proc:none", "-encoding", "UTF-8", "-nowarn", "-XDshould-stop.ifError=FLOW"), null, units);
        Iterable<? extends CompilationUnitTree> parsed = task.parse();
        try {
            task.analyze();
        } catch (Throwable t) {
            System.err.println("analyze warning: " + t);
        }
        trees = Trees.instance(task);
        positions = trees.getSourcePositions();
        types = task.getTypes();
        elements = task.getElements();

        int changed = 0, replacements = 0;
        for (CompilationUnitTree unit : parsed) {
            cu = unit;
            try {
                text = cu.getSourceFile().getCharContent(true).toString();
            } catch (IOException e) {
                continue;
            }
            List<int[]> spans = new ArrayList<>();
            List<String> values = new ArrayList<>();
            final String fileName = Paths.get(cu.getSourceFile().toUri()).getFileName().toString();

            new TreePathScanner<Void, Void>() {
                void add(int s, int e, String val) {
                    if (s < 0 || e <= s || e > text.length()) return;
                    spans.add(new int[]{s, e});
                    values.add(val);
                }

                void addNameAtEnd(Tree node, String name, String val) {
                    int end = origOffset(positions.getEndPosition(cu, node));
                    if (end >= name.length() && text.startsWith(name, end - name.length())) {
                        add(end - name.length(), end, val);
                    }
                }

                String ownerOf(Element e) {
                    Element enc = e.getEnclosingElement();
                    while (enc != null && !(enc instanceof TypeElement)) enc = enc.getEnclosingElement();
                    if (enc instanceof TypeElement) {
                        try {
                            return elements.getBinaryName((TypeElement) enc).toString();
                        } catch (Throwable t) {
                            return ((TypeElement) enc).getQualifiedName().toString().replace('.', '$');
                        }
                    }
                    return "";
                }

                String descriptor(ExecutableElement m) {
                    StringBuilder sb = new StringBuilder("(");
                    for (VariableElement p : m.getParameters()) sb.append(desc(p.asType()));
                    sb.append(")").append(desc(m.getReturnType()));
                    return sb.toString();
                }

                String desc(TypeMirror t) {
                    try {
                        t = types.erasure(t);
                    } catch (Throwable ignored) {
                    }
                    switch (t.getKind()) {
                        case BOOLEAN: return "Z";
                        case BYTE: return "B";
                        case CHAR: return "C";
                        case SHORT: return "S";
                        case INT: return "I";
                        case LONG: return "J";
                        case FLOAT: return "F";
                        case DOUBLE: return "D";
                        case VOID: return "V";
                        case ARRAY: return "[" + desc(((ArrayType) t).getComponentType());
                        case DECLARED: {
                            Element e = ((DeclaredType) t).asElement();
                            String n = e instanceof TypeElement
                                    ? elements.getBinaryName((TypeElement) e).toString()
                                    : t.toString();
                            return "L" + n.replace('.', '/') + ";";
                        }
                        default:
                            return "Ljava/lang/Object;";
                    }
                }

                @Override
                public Void visitMethod(MethodTree node, Void unused) {
                    Element el = trees.getElement(getCurrentPath());
                    if (el instanceof ExecutableElement && el.getKind() == ElementKind.METHOD) {
                        ExecutableElement m = (ExecutableElement) el;
                        String owner = ownerOf(m);
                        String key = owner + "#" + m.getSimpleName() + "#" + descriptor(m);
                        String neu = METHODS.get(key);
                        if (neu != null) {
                            long s = positions.getStartPosition(cu, node);
                            long e = positions.getEndPosition(cu, node);
                            int is = origOffset(s), ie = origOffset(e);
                            if (is >= 0) {
                                Matcher mm = Pattern.compile("\\b" + Pattern.quote(m.getSimpleName().toString()) + "\\s*\\(").matcher(text);
                                mm.region(is, Math.min(text.length(), ie > is ? ie : text.length()));
                                if (mm.find()) add(mm.start(), mm.start() + m.getSimpleName().length(), neu);
                            }
                        }
                    } else if (el != null && el.getKind() == ElementKind.CONSTRUCTOR) {
                        Element enc = el.getEnclosingElement();
                        if (enc instanceof TypeElement) {
                            TypeElement te = (TypeElement) enc;
                            Element parent = te.getEnclosingElement();
                            if (parent instanceof TypeElement) {
                                String owner = elements.getBinaryName((TypeElement) parent).toString();
                                String oldn = te.getSimpleName().toString();
                                String neu = TYPES.get(owner + "#" + oldn);
                                if (neu != null) {
                                    long s = positions.getStartPosition(cu, node);
                                    long e = positions.getEndPosition(cu, node);
                                    int is = origOffset(s), ie = origOffset(e);
                                    if (is >= 0) {
                                        Matcher mm = Pattern.compile("\\b" + Pattern.quote(oldn) + "\\s*\\(").matcher(text);
                                        mm.region(is, Math.min(text.length(), ie > is ? ie : text.length()));
                                        if (mm.find()) add(mm.start(), mm.start() + oldn.length(), neu);
                                    }
                                }
                            }
                        }
                    }
                    return super.visitMethod(node, unused);
                }

                @Override
                public Void visitVariable(VariableTree node, Void unused) {
                    Element el = trees.getElement(getCurrentPath());
                    if (el instanceof VariableElement && el.getKind() == ElementKind.FIELD) {
                        String owner = ownerOf(el);
                        String neu = FIELDS.get(owner + "#" + el.getSimpleName());
                        if (neu != null) {
                            long s = positions.getStartPosition(cu, node);
                            long e = positions.getEndPosition(cu, node);
                            int is = origOffset(s), ie = origOffset(e);
                            if (is >= 0) {
                                Matcher mm = Pattern.compile("\\b" + Pattern.quote(el.getSimpleName().toString())
                                        + "\\s*(?:=|;|,|\\[)").matcher(text);
                                mm.region(is, Math.min(text.length(), ie > is ? ie : text.length()));
                                if (mm.find()) add(mm.start(), mm.start() + el.getSimpleName().length(), neu);
                            }
                        }
                    }
                    return super.visitVariable(node, unused);
                }

                @Override
                public Void visitIdentifier(IdentifierTree node, Void unused) {
                    Element el = trees.getElement(getCurrentPath());
                    if (el instanceof ExecutableElement && el.getKind() == ElementKind.METHOD) {
                        ExecutableElement m = (ExecutableElement) el;
                        String owner = ownerOf(m);
                        String neu = METHODS.get(owner + "#" + m.getSimpleName() + "#" + descriptor(m));
                        if (neu != null && node.getName().contentEquals(m.getSimpleName())) {
                            add(origOffset(positions.getStartPosition(cu, node)),
                                origOffset(positions.getEndPosition(cu, node)), neu);
                        }
                    } else if (el instanceof VariableElement && el.getKind() == ElementKind.FIELD) {
                        String owner = ownerOf(el);
                        String neu = FIELDS.get(owner + "#" + el.getSimpleName());
                        if (neu != null && node.getName().contentEquals(el.getSimpleName())) {
                            add(origOffset(positions.getStartPosition(cu, node)),
                                origOffset(positions.getEndPosition(cu, node)), neu);
                        }
                    } else if (el instanceof TypeElement) {
                        TypeElement te = (TypeElement) el;
                        Element enc = te.getEnclosingElement();
                        if (enc instanceof TypeElement) {
                            String owner = elements.getBinaryName((TypeElement) enc).toString();
                            String neu = TYPES.get(owner + "#" + te.getSimpleName());
                            if (neu != null && node.getName().contentEquals(te.getSimpleName())) {
                                add(origOffset(positions.getStartPosition(cu, node)),
                                    origOffset(positions.getEndPosition(cu, node)), neu);
                            }
                        }
                    }
                    return super.visitIdentifier(node, unused);
                }

                @Override
                public Void visitMemberSelect(MemberSelectTree node, Void unused) {
                    Element el = trees.getElement(getCurrentPath());
                    String name = node.getIdentifier().toString();
                    String neu = null;
                    if (el instanceof ExecutableElement && el.getKind() == ElementKind.METHOD) {
                        ExecutableElement m = (ExecutableElement) el;
                        neu = METHODS.get(ownerOf(m) + "#" + m.getSimpleName() + "#" + descriptor(m));
                    } else if (el instanceof VariableElement && el.getKind() == ElementKind.FIELD) {
                        neu = FIELDS.get(ownerOf(el) + "#" + el.getSimpleName());
                    } else if (el instanceof TypeElement) {
                        TypeElement te = (TypeElement) el;
                        Element enc = te.getEnclosingElement();
                        if (enc instanceof TypeElement) {
                            String owner = elements.getBinaryName((TypeElement) enc).toString();
                            neu = TYPES.get(owner + "#" + te.getSimpleName());
                        }
                    }
                    if (neu != null) addNameAtEnd(node, name, neu);
                    return super.visitMemberSelect(node, unused);
                }

                @Override
                public Void visitMemberReference(MemberReferenceTree node, Void unused) {
                    Element el = trees.getElement(getCurrentPath());
                    String name = node.getName().toString();
                    if (el instanceof ExecutableElement && el.getKind() == ElementKind.METHOD) {
                        ExecutableElement m = (ExecutableElement) el;
                        String neu = METHODS.get(ownerOf(m) + "#" + m.getSimpleName() + "#" + descriptor(m));
                        if (neu != null) addNameAtEnd(node, name, neu);
                    }
                    return super.visitMemberReference(node, unused);
                }

                @Override
                public Void visitClass(ClassTree node, Void unused) {
                    Element el = trees.getElement(getCurrentPath());
                    if (el instanceof TypeElement) {
                        TypeElement te = (TypeElement) el;
                        Element enc = te.getEnclosingElement();
                        if (enc instanceof TypeElement) {
                            String owner = elements.getBinaryName((TypeElement) enc).toString();
                            String neu = TYPES.get(owner + "#" + te.getSimpleName());
                            if (neu != null) {
                                long s = positions.getStartPosition(cu, node);
                                long e = positions.getEndPosition(cu, node);
                                int is = origOffset(s), ie = origOffset(e);
                                if (is >= 0) {
                                    Matcher mm = Pattern.compile("\\b(?:class|interface|enum|record)\\s+("
                                            + Pattern.quote(te.getSimpleName().toString()) + ")\\b").matcher(text);
                                    mm.region(is, Math.min(text.length(), ie > is ? ie : text.length()));
                                    if (mm.find(1)) add(mm.start(1), mm.end(1), neu);
                                }
                            }
                        }
                    }
                    return super.visitClass(node, unused);
                }
            }.scan(cu, null);

            if (spans.isEmpty()) continue;
            Integer[] order = new Integer[spans.size()];
            for (int i = 0; i < order.length; i++) order[i] = i;
            Arrays.sort(order, (a, b) -> Integer.compare(spans.get(b)[0], spans.get(a)[0]));
            StringBuilder sb = new StringBuilder(text);
            Set<String> seen = new HashSet<>();
            int applied = 0;
            for (int i : order) {
                int s = spans.get(i)[0], e = spans.get(i)[1];
                if (!seen.add(s + ":" + e)) continue;
                if (s < 0 || e > sb.length()) continue;
                sb.replace(s, e, values.get(i));
                applied++;
            }
            if (!sb.toString().equals(text)) {
                Files.write(Paths.get(cu.getSourceFile().toUri()), sb.toString().getBytes(StandardCharsets.UTF_8));
                changed++;
                replacements += applied;
            }
        }
        System.out.println("changed files=" + changed + " replacements=" + replacements);
        int errs = 0;
        for (Diagnostic<? extends JavaFileObject> d : diags.getDiagnostics()) {
            if (d.getKind() == Diagnostic.Kind.ERROR) {
                if (errs++ < 10) System.err.println("javac: " + d.getMessage(null));
            }
        }
        if (errs > 0) System.err.println("javac errors total=" + errs);
    }

    static int origOffset(long pos) {
        if (pos < 0) return -1;
        try {
            long line = cu.getLineMap().getLineNumber(pos);
            long col = cu.getLineMap().getColumnNumber(pos);
            int idx = 0;
            for (long l = 1; l < line; l++) {
                int nl = text.indexOf('\n', idx);
                if (nl < 0) return -1;
                idx = nl + 1;
            }
            return idx + (int) col - 1;
        } catch (Throwable t) {
            return (int) pos;
        }
    }

    static List<File> splitPath(String cp) {
        List<File> out = new ArrayList<>();
        for (String s : cp.split(File.pathSeparator)) {
            if (s.isEmpty()) continue;
            if (s.endsWith("*")) {
                File dir = new File(s.substring(0, s.length() - 1));
                File[] jars = dir.listFiles((d, n) -> n.toLowerCase().endsWith(".jar"));
                if (jars != null) out.addAll(Arrays.asList(jars));
            } else out.add(new File(s));
        }
        return out;
    }
}
