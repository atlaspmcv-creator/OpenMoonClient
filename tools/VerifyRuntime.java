import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.FieldVisitor;
import org.objectweb.asm.Handle;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

/**
 * Verifies that an overlay of recompiled classes is safe against the untouched
 * original jar:
 *   1. every member referenced by an overlay class resolves in original+overlay
 *   2. every member of an overlay class referenced by an untouched class resolves
 *   3. every overlay superclass/interface exists
 */
public final class VerifyRuntime {
    private static final Map<String, Meta> runtime = new HashMap<>();
    private static final Map<String, Meta> overlay = new HashMap<>();
    private static final Map<String, String> overlaySource = new HashMap<>();
    private static final List<String> problems = new ArrayList<>();
    private static final Set<String> overlayNames = new HashSet<>();

    public static void main(String[] args) throws Exception {
        if (args.length < 3) {
            System.err.println("usage: VerifyRuntime <original.jar> <libsDir> <overlayDir>");
            System.exit(2);
        }
        Path jar = Paths.get(args[0]);
        Path libs = Paths.get(args[1]);
        Path over = Paths.get(args[2]);

        readJar(jar, runtime, true);
        if (Files.isDirectory(libs)) {
            try (java.util.stream.Stream<Path> s = Files.walk(libs)) {
                for (Path p : (Iterable<Path>) s.filter(x -> x.toString().endsWith(".jar"))::iterator) {
                    readJar(p, runtime, false);
                }
            }
        }
        readDir(over, overlay);
        overlayNames.addAll(overlay.keySet());

        // overlay classes take precedence in the runtime view
        runtime.putAll(overlay);

        // 1 & 3: overlay -> runtime
        for (Map.Entry<String, Meta> e : overlay.entrySet()) {
            String name = e.getKey();
            Meta m = e.getValue();
            checkTypeExists(name, m.superName);
            for (String i : m.ifaces) checkTypeExists(name, i);
            scanClass(over.resolve(name + ".class"), name, true);
        }

        // 2: untouched -> overlay
        readJarRefs(jar);

        System.out.println("overlay classes=" + overlay.size());
        if (problems.isEmpty()) {
            System.out.println("PROBLEMS=0");
        } else {
            Map<String, Integer> grouped = new TreeMap<>();
            for (String p : problems) grouped.merge(p, 1, Integer::sum);
            Path out = over.resolveSibling("verify-problems.txt");
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, Integer> e : grouped.entrySet()) {
                sb.append(e.getValue()).append('\t').append(e.getKey()).append('\n');
            }
            Files.write(out, sb.toString().getBytes(StandardCharsets.UTF_8));
            System.out.println("PROBLEMS=" + grouped.size() + " -> " + out);
        }
    }

    private static void checkTypeExists(String from, String type) {
        if (type == null || type.isEmpty()) return;
        if (!runtime.containsKey(type) && !loadSystem(type)) {
            problems.add("MISSING-TYPE " + from + " -> " + type);
        }
    }

    private static boolean loadSystem(String name) {
        if (!(name.startsWith("java/") || name.startsWith("javax/") || name.startsWith("jdk/") || name.startsWith("sun/"))) {
            return false;
        }
        try (InputStream in = ClassLoader.getSystemResourceAsStream(name + ".class")) {
            if (in == null) return false;
            ClassReader cr = new ClassReader(in);
            runtime.put(cr.getClassName(), metaOf(cr));
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    private static void readJarRefs(Path jar) throws IOException {
        try (ZipFile zf = new ZipFile(jar.toFile())) {
            Enumeration<? extends ZipEntry> en = zf.entries();
            while (en.hasMoreElements()) {
                ZipEntry ze = en.nextElement();
                if (!ze.getName().endsWith(".class")) continue;
                String name = ze.getName().substring(0, ze.getName().length() - 6);
                if (overlayNames.contains(name)) continue;
                try (InputStream in = zf.getInputStream(ze)) {
                    scanStream(in, name, false);
                }
            }
        }
    }

    private static void readJar(Path jar, Map<String, Meta> target, boolean refs) throws IOException {
        try (ZipFile zf = new ZipFile(jar.toFile())) {
            Enumeration<? extends ZipEntry> en = zf.entries();
            while (en.hasMoreElements()) {
                ZipEntry ze = en.nextElement();
                if (!ze.getName().endsWith(".class")) continue;
                try (InputStream in = zf.getInputStream(ze)) {
                    ClassReader cr = new ClassReader(in);
                    target.put(cr.getClassName(), metaOf(cr));
                }
            }
        }
    }

    private static void readDir(Path dir, Map<String, Meta> target) throws IOException {
        try (java.util.stream.Stream<Path> s = Files.walk(dir)) {
            for (Path p : (Iterable<Path>) s.filter(x -> x.toString().endsWith(".class"))::iterator) {
                ClassReader cr = new ClassReader(Files.readAllBytes(p));
                target.put(cr.getClassName(), metaOf(cr));
            }
        }
    }

    private static Meta metaOf(ClassReader cr) {
        Meta m = new Meta();
        m.superName = cr.getSuperName();
        m.ifaces = Arrays.asList(cr.getInterfaces());
        cr.accept(new ClassVisitor(Opcodes.ASM9) {
            @Override public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
                m.methods.add(name + descriptor);
                return null;
            }
            @Override public FieldVisitor visitField(int access, String name, String descriptor, String signature, Object value) {
                m.fields.add(name + descriptor);
                return null;
            }
        }, ClassReader.SKIP_CODE);
        return m;
    }

    private static void scanClass(Path p, String from, boolean overlayRefs) throws IOException {
        scanStream(Files.newInputStream(p), from, overlayRefs);
    }

    private static void scanStream(InputStream raw, String from, boolean overlayRefs) throws IOException {
        ClassReader cr = new ClassReader(raw);
        cr.accept(new ClassVisitor(Opcodes.ASM9) {
            @Override public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
                return new MethodVisitor(Opcodes.ASM9) {
                    @Override public void visitMethodInsn(int opcode, String owner, String mname, String mdesc, boolean itf) {
                        checkRef(from, owner, "M", mname + mdesc, overlayRefs);
                    }
                    @Override public void visitFieldInsn(int opcode, String owner, String fname, String fdesc) {
                        checkRef(from, owner, "F", fname + fdesc, overlayRefs);
                    }
                    @Override public void visitInvokeDynamicInsn(String name, String desc, Handle bsm, Object... args) {
                        for (Object a : args) {
                            if (a instanceof Handle) {
                                Handle h = (Handle) a;
                                checkRef(from, h.getOwner(), h.getTag() == Opcodes.H_GETFIELD || h.getTag() == Opcodes.H_GETSTATIC || h.getTag() == Opcodes.H_PUTFIELD || h.getTag() == Opcodes.H_PUTSTATIC ? "F" : "M", h.getName() + h.getDesc(), overlayRefs);
                            }
                        }
                    }
                };
            }
        }, 0);
    }

    private static void checkRef(String from, String owner, String kind, String member, boolean overlayRefs) {
        if (owner == null || owner.startsWith("[")) return;
        if (!runtime.containsKey(owner)) loadSystem(owner);
        if (!runtime.containsKey(owner)) {
            if (overlayRefs) problems.add("MISSING-OWNER " + from + " -> " + owner);
            return;
        }
        if (!overlayRefs && !overlayNames.contains(owner)) return;
        if (!hasMember(owner, kind, member)) {
            problems.add((overlayRefs ? "A-" : "B-") + "MISSING-" + kind + " " + from + " -> " + owner + "." + member);
        }
    }

    private static boolean hasMember(String type, String kind, String member) {
        Deque<String> q = new ArrayDeque<>();
        Set<String> seen = new HashSet<>();
        q.add(type);
        while (!q.isEmpty()) {
            String cur = q.poll();
            if (!seen.add(cur)) continue;
            Meta m = runtime.get(cur);
            if (m == null) {
                loadSystem(cur);
                m = runtime.get(cur);
            }
            if (m == null) continue;
            Set<String> set = kind.equals("M") ? m.methods : m.fields;
            if (set.contains(member)) return true;
            if (m.superName != null) q.add(m.superName);
            q.addAll(m.ifaces);
        }
        return false;
    }

    private static final class Meta {
        String superName;
        List<String> ifaces = Collections.emptyList();
        Set<String> methods = new HashSet<>();
        Set<String> fields = new HashSet<>();
    }
}
