import org.objectweb.asm.*;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

/**
 * Matches the client's obfuscated root classes to readable reference classes by
 * rename-invariant member layout (ordered field/method descriptors) plus string
 * literal overlap.
 *
 * usage: ShapeMatch <outJson> <client.jar> <reference.jar>...
 */
public final class ShapeMatch {

    static final class Meta {
        String name;
        String shape;
        int methods;
        int fields;
        Set<String> lits = new HashSet<>();
    }

    public static void main(String[] args) throws Exception {
        if (args.length < 3) {
            System.err.println("usage: ShapeMatch <outJson> <client.jar> <reference.jar>...");
            System.exit(2);
        }
        Path out = Paths.get(args[0]);
        Path clientJar = Paths.get(args[1]);

        Map<String, List<Meta>> byShape = new HashMap<>();
        int refs = 0;
        for (int i = 2; i < args.length; i++) {
            Path jar = Paths.get(args[i]);
            if (!Files.isRegularFile(jar)) continue;
            try (ZipFile zf = new ZipFile(jar.toFile())) {
                Enumeration<? extends ZipEntry> en = zf.entries();
                while (en.hasMoreElements()) {
                    ZipEntry ze = en.nextElement();
                    String n = ze.getName();
                    if (!n.endsWith(".class") || n.startsWith("META-INF/")) continue;
                    String internal = n.substring(0, n.length() - 6);
                    if (!internal.contains("/") && !internal.equals("Config")) continue;
                    try (InputStream in = zf.getInputStream(ze)) {
                        Meta m = read(in, internal);
                        if (m == null || m.shape == null) continue;
                        byShape.computeIfAbsent(m.shape, k -> new ArrayList<>()).add(m);
                        refs++;
                    } catch (Throwable t) {
                        // ignore
                    }
                }
            }
        }

        StringBuilder json = new StringBuilder("{\n");
        int total = 0, any = 0, unique = 0;
        try (ZipFile zf = new ZipFile(clientJar.toFile())) {
            Enumeration<? extends ZipEntry> en = zf.entries();
            while (en.hasMoreElements()) {
                ZipEntry ze = en.nextElement();
                String n = ze.getName();
                if (!n.endsWith(".class") || n.startsWith("META-INF/") || n.contains("/")) continue;
                String internal = n.substring(0, n.length() - 6);
                Meta cm;
                try (InputStream in = zf.getInputStream(ze)) {
                    cm = read(in, internal);
                }
                if (cm == null || cm.shape == null) continue;
                total++;
                List<Meta> cands = byShape.get(cm.shape);
                if (cands == null || cands.isEmpty()) continue;
                // rank by literal overlap then descriptor counts
                List<Object[]> ranked = new ArrayList<>();
                for (Meta rm : cands) {
                    int shared = 0;
                    for (String s : cm.lits) if (rm.lits.contains(s)) shared++;
                    int union = cm.lits.size() + rm.lits.size() - shared;
                    double jac = union == 0 ? 0 : (double) shared / union;
                    int shapePenalty = Math.abs(cm.methods - rm.methods) + Math.abs(cm.fields - rm.fields);
                    ranked.add(new Object[]{rm.name, shared, jac, shapePenalty});
                }
                ranked.sort((a, b) -> {
                    int c = Integer.compare((Integer) b[1], (Integer) a[1]);
                    if (c != 0) return c;
                    c = Double.compare((Double) b[2], (Double) a[2]);
                    if (c != 0) return c;
                    return Integer.compare((Integer) a[3], (Integer) b[3]);
                });
                int take = Math.min(4, ranked.size());
                if (json.length() > 3) json.append(",\n");
                json.append("  ").append(q(internal)).append(": {\"shape\":").append(q(cm.shape))
                    .append(",\"lits\":").append(cm.lits.size()).append(",\"candidates\":[");
                for (int k = 0; k < take; k++) {
                    Object[] r = ranked.get(k);
                    if (k > 0) json.append(',');
                    json.append("[").append(q((String) r[0])).append(",").append(r[1]).append(",")
                        .append(String.format(Locale.ROOT, "%.3f", (Double) r[2])).append("]");
                }
                json.append("]}");
                any++;
                if (ranked.size() == 1) unique++;
            }
        }
        json.append("\n}\n");
        Files.write(out, json.toString().getBytes(StandardCharsets.UTF_8));
        System.out.println("refs=" + refs + " shapes=" + byShape.size() + " client=" + total
                + " matched=" + any + " uniqueShape=" + unique + " -> " + out);
    }

    static String q(String s) {
        StringBuilder b = new StringBuilder("\"");
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '"' || c == '\\') b.append('\\');
            b.append(c);
        }
        return b.append('"').toString();
    }

    static Meta read(InputStream in, String name) throws Exception {
        ClassReader cr = new ClassReader(in);
        Meta m = new Meta();
        m.name = name;
        StringBuilder sh = new StringBuilder();
        int[] counts = new int[2];
        cr.accept(new ClassVisitor(Opcodes.ASM9) {
            @Override
            public void visit(int version, int access, String cname, String signature,
                              String superName, String[] interfaces) {
                sh.append("C").append(access & (Opcodes.ACC_INTERFACE | Opcodes.ACC_ENUM | Opcodes.ACC_ANNOTATION))
                  .append("|S|").append(interfaces == null ? 0 : interfaces.length).append("|");
            }

            @Override
            public FieldVisitor visitField(int access, String fname, String desc, String sig, Object value) {
                counts[1]++;
                sh.append("F").append(norm(desc)).append(";");
                if (value instanceof String) m.lits.add((String) value);
                return null;
            }

            @Override
            public MethodVisitor visitMethod(int access, String mname, String desc, String sig, String[] ex) {
                counts[0]++;
                sh.append("M").append(norm(desc)).append(";");
                return new MethodVisitor(Opcodes.ASM9) {
                    @Override public void visitLdcInsn(Object value) {
                        if (value instanceof String) m.lits.add((String) value);
                    }
                    @Override public void visitFieldInsn(int op, String o, String n2, String d) { }
                };
            }
        }, ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
        m.shape = sh.toString();
        m.methods = counts[0];
        m.fields = counts[1];
        return m;
    }

    static String norm(String d) {
        if (d == null) return "";
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < d.length(); i++) {
            char c = d.charAt(i);
            if (c == 'L') {
                int e = d.indexOf(';', i);
                if (e < 0) { b.append(d.substring(i)); break; }
                b.append("L;");
                i = e;
            } else b.append(c);
        }
        return b.toString();
    }
}
