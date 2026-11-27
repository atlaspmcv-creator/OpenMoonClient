import com.sun.source.tree.*;
import com.sun.source.util.*;

import javax.lang.model.element.Element;
import javax.lang.model.element.TypeElement;
import javax.tools.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

/**
 * Renames default-package class types in a Java source tree using javac's own
 * attribution, so fields/locals that happen to share an obfuscated class name
 * are left alone. Source offsets are mapped through LineMap so CRLF files do
 * not corrupt edit positions.
 *
 * usage: RenameRootClasses <mapping.txt> <srcDir> <classpath>
 * mapping line format: OldName=NewName
 */
public final class RenameRootClasses {
    static final Map<String, String> MAP = new HashMap<>();
    static final Map<String, String> FILE_RENAMES = new LinkedHashMap<>();
    static final boolean DEBUG = System.getenv("RENAME_DEBUG") != null;
    static String text;
    static CompilationUnitTree cu;
    static SourcePositions positions;
    static Trees trees;

    public static void main(String[] args) throws Exception {
        if (args.length < 3) {
            System.err.println("usage: RenameRootClasses <mapping.txt> <srcDir> <classpath>");
            System.exit(2);
        }
        Path mapPath = Paths.get(args[0]);
        Path srcDir = Paths.get(args[1]);
        String classpath = args[2];

        for (String line : Files.readAllLines(mapPath, StandardCharsets.UTF_8)) {
            line = line.trim();
            if (line.isEmpty() || line.startsWith("#")) continue;
            int eq = line.indexOf('=');
            if (eq < 0) eq = line.indexOf(':');
            if (eq < 0) continue;
            String old = line.substring(0, eq).trim();
            String neu = line.substring(eq + 1).trim();
            if (!old.isEmpty() && !neu.isEmpty()) MAP.put(old, neu);
        }
        System.out.println("mapping entries=" + MAP.size());

        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) throw new IllegalStateException("no system java compiler");
        DiagnosticCollector<JavaFileObject> diags = new DiagnosticCollector<>();
        StandardJavaFileManager fm = compiler.getStandardFileManager(diags, null, StandardCharsets.UTF_8);
        fm.setLocation(StandardLocation.CLASS_PATH, splitPath(classpath));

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
        List<String> options = Arrays.asList("-proc:none", "-encoding", "UTF-8", "-nowarn",
                "-XDshould-stop.ifError=FLOW");
        JavacTask task = (JavacTask) compiler.getTask(null, fm, diags, options, null, units);
        Iterable<? extends CompilationUnitTree> parsed = task.parse();
        try {
            task.analyze();
        } catch (Throwable t) {
            System.err.println("analyze warning: " + t);
        }

        trees = Trees.instance(task);
        positions = trees.getSourcePositions();
        int changedFiles = 0, replacements = 0, errors = 0;

        for (CompilationUnitTree unit : parsed) {
            cu = unit;
            try {
                text = cu.getSourceFile().getCharContent(true).toString();
            } catch (IOException e) {
                continue;
            }
            final String fileName = Paths.get(cu.getSourceFile().toUri()).getFileName().toString();
            final String top = fileName.endsWith(".java") ? fileName.substring(0, fileName.length() - 5) : fileName;
            final List<int[]> spans = new ArrayList<>();
            final List<String> values = new ArrayList<>();

            new TreePathScanner<Void, Void>() {
                void add(int s, int e, String val) {
                    if (s < 0 || e <= s || e > text.length()) return;
                    if (DEBUG && fileName.equals("ScaffoldWalk.java")) {
                        System.err.println("DBG add [" + s + "," + e + "] '"
                                + text.substring(s, e) + "' -> " + val);
                    }
                    spans.add(new int[]{s, e});
                    values.add(val);
                }

                @Override
                public Void visitClass(ClassTree node, Void unused) {
                    Element el = trees.getElement(getCurrentPath());
                    if (el instanceof TypeElement) {
                        TypeElement te = (TypeElement) el;
                        String q = te.getQualifiedName().toString();
                        String neu = MAP.get(q);
                        if (neu != null) {
                            long s = positions.getStartPosition(cu, node);
                            long e = positions.getEndPosition(cu, node);
                            int is = origOffset(s), ie = e >= 0 ? origOffset(e) : text.length();
                            if (is >= 0) {
                                Matcher m = Pattern.compile(
                                        "\\b(?:class|interface|enum|@interface|record)\\s+(" + Pattern.quote(q) + ")\\b")
                                        .matcher(text);
                                m.region(is, Math.min(text.length(), ie > is ? ie : text.length()));
                                if (m.find(1)) add(m.start(1), m.end(1), neu);
                            }
                        }
                    }
                    return super.visitClass(node, unused);
                }

                @Override
                public Void visitMethod(MethodTree node, Void unused) {
                    Element el = trees.getElement(getCurrentPath());
                    if (el != null && el.getKind() == javax.lang.model.element.ElementKind.CONSTRUCTOR) {
                        Element enc = el.getEnclosingElement();
                        if (enc instanceof TypeElement) {
                            String q = ((TypeElement) enc).getQualifiedName().toString();
                            String neu = MAP.get(q);
                            if (DEBUG && neu != null) {
                                System.err.println("DBG ctor " + fileName + " name=" + node.getName()
                                        + " enc=" + q + " -> " + neu);
                            }
                            if (neu != null) {
                                long s = positions.getStartPosition(cu, node);
                                long e = positions.getEndPosition(cu, node);
                                int is = origOffset(s), ie = origOffset(e);
                                if (is >= 0) {
                                    Matcher m = Pattern.compile("\\b" + Pattern.quote(q) + "\\s*\\(").matcher(text);
                                    m.region(is, Math.min(text.length(), ie > is ? ie : text.length()));
                                    if (m.find()) add(m.start(), m.start() + q.length(), neu);
                                }
                            }
                        }
                    }
                    return super.visitMethod(node, unused);
                }

                @Override
                public Void visitIdentifier(IdentifierTree node, Void unused) {
                    Element el = trees.getElement(getCurrentPath());
                    if (el instanceof TypeElement) {
                        TypeElement te = (TypeElement) el;
                        String q = te.getQualifiedName().toString();
                        String neu = MAP.get(q);
                        if (neu != null && node.getName().contentEquals(q)) {
                            add(origOffset(positions.getStartPosition(cu, node)),
                                origOffset(positions.getEndPosition(cu, node)), neu);
                        }
                    }
                    return super.visitIdentifier(node, unused);
                }
            }.scan(cu, null);

            if (!spans.isEmpty()) {
                // sort numerically descending so earlier offsets stay valid
                Integer[] order = new Integer[spans.size()];
                for (int i = 0; i < order.length; i++) order[i] = i;
                Arrays.sort(order, (a, b) -> Integer.compare(spans.get(b)[0], spans.get(a)[0]));
                StringBuilder sb = new StringBuilder(text);
                Set<String> seen = new HashSet<>();
                int applied = 0;
                for (int i : order) {
                    int s = spans.get(i)[0], en = spans.get(i)[1];
                    if (!seen.add(s + ":" + en)) continue;
                    if (s < 0 || en > sb.length()) continue;
                    sb.replace(s, en, values.get(i));
                    applied++;
                }
                if (!sb.toString().equals(text)) {
                    Files.write(Paths.get(cu.getSourceFile().toUri()), sb.toString().getBytes(StandardCharsets.UTF_8));
                    changedFiles++;
                    replacements += applied;
                }
            }
            if (MAP.containsKey(top)) FILE_RENAMES.put(top, MAP.get(top));
        }

        for (Map.Entry<String, String> e : FILE_RENAMES.entrySet()) {
            Path from = srcDir.resolve(e.getKey() + ".java");
            Path to = srcDir.resolve(e.getValue() + ".java");
            if (Files.exists(from)) {
                if (Files.exists(to)) {
                    System.err.println("target exists, not overwriting: " + to);
                    errors++;
                } else {
                    Files.move(from, to);
                }
            }
        }
        System.out.println("changed files=" + changedFiles + " replacements=" + replacements
                + " file renames=" + FILE_RENAMES.size() + " errors=" + errors);
        int errCount = 0;
        for (Diagnostic<? extends JavaFileObject> d : diags.getDiagnostics()) {
            if (d.getKind() == Diagnostic.Kind.ERROR) {
                if (errCount++ < 8) System.err.println("javac: " + d.getMessage(null));
            }
        }
        if (errCount > 0) System.err.println("javac errors total=" + errCount);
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
            } else {
                out.add(new File(s));
            }
        }
        return out;
    }
}
