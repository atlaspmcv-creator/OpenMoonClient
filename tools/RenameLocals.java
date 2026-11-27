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
 * Renames decompiler local variables and parameters (varN / varNx) using their
 * declared type and method scope. Identity-based, so shadowed locals and
 * references are rewritten correctly.
 *
 * usage: RenameLocals <srcDir> <classpath>
 */
public final class RenameLocals {
    static String text;
    static CompilationUnitTree cu;
    static SourcePositions positions;
    static Trees trees;
    static Types types;
    static Elements elements;
    static final boolean DEBUG = System.getenv("LOCAL_DEBUG") != null;

    static final class VarDecl {
        final VariableTree tree;
        final Element element;
        VarDecl(VariableTree t, Element e) { tree = t; element = e; }
    }

    public static void main(String[] args) throws Exception {
        if (args.length < 2) {
            System.err.println("usage: RenameLocals <srcDir> <classpath>");
            System.exit(2);
        }
        Path srcDir = Paths.get(args[0]);
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        DiagnosticCollector<JavaFileObject> diags = new DiagnosticCollector<>();
        StandardJavaFileManager fm = compiler.getStandardFileManager(diags, null, StandardCharsets.UTF_8);
        fm.setLocation(StandardLocation.CLASS_PATH, splitPath(args[1]));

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

        int changed = 0, renamed = 0;
        for (CompilationUnitTree unit : parsed) {
            cu = unit;
            try {
                text = cu.getSourceFile().getCharContent(true).toString();
            } catch (IOException e) {
                continue;
            }
            final String fileName = Paths.get(cu.getSourceFile().toUri()).getFileName().toString();

            // pass 1: group local/parameter elements by enclosing executable/initializer
            Map<Object, List<VarDecl>> byScope = new LinkedHashMap<>();
            Map<Element, String> newNames = new IdentityHashMap<>();
            new TreePathScanner<Void, Void>() {
                @Override
                public Void visitVariable(VariableTree node, Void unused) {
                    Element e = trees.getElement(getCurrentPath());
                    if (e instanceof VariableElement && isLocal(e)) {
                        MethodTree method = null;
                        TreePath p = getCurrentPath();
                        while (p != null) {
                            if (p.getLeaf() instanceof MethodTree) {
                                method = (MethodTree) p.getLeaf();
                                break;
                            }
                            p = p.getParentPath();
                        }
                        if (DEBUG && fileName.equals("Panel.java")) {
                            long vs = positions.getStartPosition(cu, node);
                            long ms = method == null ? -1 : positions.getStartPosition(cu, method);
                            System.err.println("VAR " + node.getName() + " start=" + vs
                                    + " method=" + (method == null ? "?" : method.getName())
                                    + " mstart=" + ms);
                        }
                        long vs = positions.getStartPosition(cu, node);
                        long ms = method == null ? -1 : positions.getStartPosition(cu, method);
                        if (vs <= ms) {
                            // synthetic/anonymous constructor parameter with no real declaration token
                            return super.visitVariable(node, unused);
                        }
                        Object scope = method != null ? method : e.getEnclosingElement();
                        byScope.computeIfAbsent(scope, k -> new ArrayList<>()).add(new VarDecl(node, e));
                    }
                    return super.visitVariable(node, unused);
                }
            }.scan(cu, null);

            for (Map.Entry<Object, List<VarDecl>> en : byScope.entrySet()) {
                List<VarDecl> vars = en.getValue();
                vars.sort(Comparator.comparingLong(v -> positions.getStartPosition(cu, v.tree)));
                Set<String> used = new HashSet<>();
                if (en.getKey() instanceof MethodTree) {
                    used.add(((MethodTree) en.getKey()).getName().toString());
                }
                // Seed class field/method names so a local never shadows them.
                Element cls = vars.get(0).element.getEnclosingElement();
                while (cls != null && !(cls instanceof TypeElement)) cls = cls.getEnclosingElement();
                if (cls instanceof TypeElement) {
                    for (Element m : elements.getAllMembers((TypeElement) cls)) {
                        used.add(m.getSimpleName().toString());
                    }
                }
                for (VarDecl v : vars) {
                    String n = v.tree.getName().toString();
                    if (!n.matches("var\\d+x?")) {
                        used.add(n);
                    }
                }
                for (VarDecl v : vars) {
                    Element e = v.element;
                    if (!(e instanceof VariableElement)) continue;
                    String old = e.getSimpleName().toString();
                    if (!old.matches("var\\d+x?")) continue;
                    String base;
                    if (e.getKind() == ElementKind.PARAMETER
                            && e.getEnclosingElement() instanceof ExecutableElement
                            && ((ExecutableElement) e.getEnclosingElement()).getSimpleName().toString().startsWith("lambda$")) {
                        base = "value";
                    } else {
                        base = baseName(((VariableElement) e).asType());
                    }
                    if (isKeyword(base)) base = base + "Value";
                    String name = base;
                    int i = 2;
                    while (!used.add(name)) {
                        name = base + i++;
                    }
                    if (DEBUG && cls instanceof TypeElement
                            && ((TypeElement) cls).getSimpleName().contentEquals("Panel")) {
                        String mn = en.getKey() instanceof MethodTree
                                ? ((MethodTree) en.getKey()).getName().toString() : "?";
                        System.err.println("DBG " + mn + " " + old + " type="
                                + ((VariableElement) e).asType() + " base=" + base + " -> " + name);
                    }
                    newNames.put(e, name);
                }
            }

            if (newNames.isEmpty()) continue;
            List<int[]> spans = new ArrayList<>();
            List<String> values = new ArrayList<>();

            new TreePathScanner<Void, Void>() {
                void add(int s, int e, String val) {
                    if (s < 0 || e <= s || e > text.length()) return;
                    spans.add(new int[]{s, e});
                    values.add(val);
                }

                String ownerOf(Element e) {
                    Element enc = e.getEnclosingElement();
                    while (enc != null && !(enc instanceof TypeElement)) enc = enc.getEnclosingElement();
                    return enc instanceof TypeElement ? ((TypeElement) enc).getQualifiedName().toString() : "";
                }

                @Override
                public Void visitVariable(VariableTree node, Void unused) {
                    Element e = trees.getElement(getCurrentPath());
                    String neu = newNames.get(e);
                    if (neu != null) {
                        String old = e.getSimpleName().toString();
                        long s = positions.getStartPosition(cu, node);
                        long en = positions.getEndPosition(cu, node);
                        int is = origOffset(s), ie = origOffset(en);
                        if (is >= 0) {
                            Matcher mm = Pattern.compile("\\b" + Pattern.quote(old) + "\\b").matcher(text);
                            mm.region(is, Math.min(text.length(), ie > is ? ie : text.length()));
                            if (mm.find()) {
                                if (DEBUG && fileName.equals("Panel.java")) {
                                    System.err.println("REPL-V " + old + " -> " + neu + " at " + mm.start()
                                            + " ctx=" + text.substring(Math.max(0, mm.start() - 20), Math.min(text.length(), mm.end() + 20)).replace('\n', ' '));
                                }
                                add(mm.start(), mm.end(), neu);
                            }
                        }
                    }
                    return super.visitVariable(node, unused);
                }

                @Override
                public Void visitIdentifier(IdentifierTree node, Void unused) {
                    Element e = trees.getElement(getCurrentPath());
                    String neu = newNames.get(e);
                    if (neu != null && node.getName().contentEquals(e.getSimpleName())) {
                        add(origOffset(positions.getStartPosition(cu, node)),
                            origOffset(positions.getEndPosition(cu, node)), neu);
                    }
                    return super.visitIdentifier(node, unused);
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
                renamed += applied;
            }
        }
        System.out.println("changed files=" + changed + " local/param renames=" + renamed);
        int errs = 0;
        for (Diagnostic<? extends JavaFileObject> d : diags.getDiagnostics()) {
            if (d.getKind() == Diagnostic.Kind.ERROR) {
                if (errs++ < 10) System.err.println("javac: " + d.getMessage(null));
            }
        }
        if (errs > 0) System.err.println("javac errors total=" + errs);
    }

    static boolean isLocal(Element e) {
        ElementKind k = e.getKind();
        return k == ElementKind.LOCAL_VARIABLE || k == ElementKind.PARAMETER
                || k == ElementKind.EXCEPTION_PARAMETER || k == ElementKind.RESOURCE_VARIABLE
                || k == ElementKind.BINDING_VARIABLE;
    }

    static String baseName(TypeMirror t) {
        try {
            t = types.erasure(t);
        } catch (Throwable ignored) {
        }
        switch (t.getKind()) {
            case BOOLEAN: return "flag";
            case BYTE: return "byteValue";
            case CHAR: return "character";
            case SHORT: return "shortValue";
            case INT: return "value";
            case LONG: return "longValue";
            case FLOAT: return "floatValue";
            case DOUBLE: return "doubleValue";
            case ARRAY: {
                String b = baseName(((ArrayType) t).getComponentType());
                return b.endsWith("Array") ? b : b + "Array";
            }
            case DECLARED: {
                Element e = ((DeclaredType) t).asElement();
                String n = e.getSimpleName().toString();
                String mapped = mapType(n);
                if (mapped != null) return mapped;
                return lower(n);
            }
            case VOID:
                return "value";
            case TYPEVAR:
                return "value";
            default:
                return "value";
        }
    }

    static String mapType(String n) {
        switch (n) {
            case "String": return "text";
            case "Boolean": return "booleanValue";
            case "Byte": return "byteValue";
            case "Character": return "character";
            case "Short": return "shortValue";
            case "Integer": return "integerValue";
            case "Long": return "longValue";
            case "Float": return "floatValue";
            case "Double": return "doubleValue";
            case "Number": return "number";
            case "Object": return "object";
            case "BlockPos": return "pos";
            case "Vec3": return "vec";
            case "AxisAlignedBB": return "box";
            case "Entity": return "entity";
            case "EntityPlayer": return "player";
            case "EntityLivingBase": return "entity";
            case "ItemStack": return "stack";
            case "World": return "world";
            case "Minecraft": return "mc";
            case "Block": return "block";
            case "IBlockState": return "state";
            case "EnumFacing": return "facing";
            case "ResourceLocation": return "location";
            case "List": return "list";
            case "ArrayList": return "list";
            case "Map": return "map";
            case "HashMap": return "map";
            case "Set": return "set";
            case "HashSet": return "set";
            case "Iterator": return "iterator";
            case "File": return "file";
            case "Class": return "clazz";
            case "Throwable": return "throwable";
            case "Exception": return "exception";
            case "Rotation": return "rotation";
            case "Module": return "module";
            case "Setting": return "setting";
            case "RenderTask": return "task";
            case "Item": return "item";
            case "Slot": return "slot";
            case "Container": return "container";
            default: return null;
        }
    }

    static String lower(String s) {
        if (s.isEmpty()) return "value";
        if (s.length() == 1) return s.toLowerCase(Locale.ROOT);
        return Character.toLowerCase(s.charAt(0)) + s.substring(1);
    }

    static boolean isKeyword(String s) {
        switch (s) {
            case "abstract": case "assert": case "boolean": case "break": case "byte":
            case "case": case "catch": case "char": case "class": case "const":
            case "continue": case "default": case "do": case "double": case "else":
            case "enum": case "extends": case "final": case "finally": case "float":
            case "for": case "goto": case "if": case "implements": case "import":
            case "instanceof": case "int": case "interface": case "long": case "native":
            case "new": case "package": case "private": case "protected": case "public":
            case "return": case "short": case "static": case "strictfp": case "super":
            case "switch": case "synchronized": case "this": case "throw": case "throws":
            case "transient": case "try": case "void": case "volatile": case "while":
            case "true": case "false": case "null": case "record": case "var": case "yield":
                return true;
            default:
                return false;
        }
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
