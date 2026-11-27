import org.objectweb.asm.*;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import java.util.zip.*;

/**
 * Computes a rename-invariant fingerprint of every class in a set of jars and
 * matches the client's obfuscated root classes against readable library classes.
 *
 * usage: FingerprintClasses <outJson> <client.jar> <reference.jar>...
 */
public final class FingerprintClasses {

    static final class FP {
        String name;
        String pkg;
        String fp;
        String loose;
        int methods;
        int fields;
    }

    public static void main(String[] args) throws Exception {
        if (args.length < 3) {
            System.err.println("usage: FingerprintClasses <outJson> <client.jar> <reference.jar>...");
            System.exit(2);
        }
        Path out = Paths.get(args[0]);
        Path clientJar = Paths.get(args[1]);

        Map<String, List<FP>> byFp = new HashMap<>();
        Map<String, List<FP>> byLoose = new HashMap<>();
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
                    // only readable reference classes: skip default-package obfuscated classes
                    if (!internal.contains("/")) {
                        if (!internal.equals("Config")) continue;
                    }
                    try (InputStream in = zf.getInputStream(ze)) {
                        FP fp = fingerprint(in, internal);
                        if (fp == null || fp.fp == null) continue;
                        byFp.computeIfAbsent(fp.fp, k -> new ArrayList<>()).add(fp);
                        byLoose.computeIfAbsent(fp.loose, k -> new ArrayList<>()).add(fp);
                        refs++;
                    } catch (Throwable t) {
                        // ignore broken classes
                    }
                }
            }
        }

        StringBuilder json = new StringBuilder();
        json.append("{\n");
        int matchedExact = 0, matchedLoose = 0, total = 0;
        try (ZipFile zf = new ZipFile(clientJar.toFile())) {
            Enumeration<? extends ZipEntry> en = zf.entries();
            while (en.hasMoreElements()) {
                ZipEntry ze = en.nextElement();
                String n = ze.getName();
                if (!n.endsWith(".class") || n.startsWith("META-INF/") || n.contains("/")) continue;
                String internal = n.substring(0, n.length() - 6);
                FP cfp;
                try (InputStream in = zf.getInputStream(ze)) {
                    cfp = fingerprint(in, internal);
                }
                if (cfp == null || cfp.fp == null) continue;
                total++;
                List<FP> exact = byFp.get(cfp.fp);
                List<FP> loose = byLoose.get(cfp.loose);
                List<FP> pick = null;
                String kind = null;
                if (exact != null && !exact.isEmpty()) {
                    pick = exact;
                    kind = "exact";
                    matchedExact++;
                } else if (loose != null && !loose.isEmpty()) {
                    pick = loose;
                    kind = "loose";
                    matchedLoose++;
                }
                if (pick != null) {
                    // dedupe names
                    LinkedHashSet<String> names = new LinkedHashSet<>();
                    for (FP p : pick) names.add(p.name);
                    if (json.length() > 3) json.append(",\n");
                    json.append("  ").append(q(internal)).append(": {");
                    json.append("\"kind\":").append(q(kind)).append(",\"candidates\":[");
                    int k = 0;
                    for (String s : names) {
                        if (k++ > 0) json.append(',');
                        json.append(q(s));
                    }
                    json.append("]}");
                }
            }
        }
        json.append("\n}\n");
        Files.write(out, json.toString().getBytes(StandardCharsets.UTF_8));
        System.out.println("reference classes=" + refs + " client root classes=" + total
                + " exact=" + matchedExact + " loose=" + matchedLoose + " -> " + out);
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

    static FP fingerprint(InputStream in, String name) throws Exception {
        ClassReader cr = new ClassReader(in);
        FP fp = new FP();
        fp.name = name;
        fp.pkg = name.contains("/") ? name.substring(0, name.lastIndexOf('/')) : "";
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        MessageDigest mdLoose = MessageDigest.getInstance("SHA-256");
        int[] counts = new int[2];

        cr.accept(new ClassVisitor(Opcodes.ASM9) {
            @Override
            public void visit(int version, int access, String cname, String signature,
                              String superName, String[] interfaces) {
                feed(md, "C" + version + "|" + access + "|S|" +
                        (interfaces == null ? 0 : interfaces.length));
                if (interfaces != null) for (String itf : interfaces) feed(md, "I");
                feed(mdLoose, "C" + version + "|" + access + "|S|" +
                        (interfaces == null ? 0 : interfaces.length));
            }

            @Override
            public FieldVisitor visitField(int access, String fname, String desc, String sig, Object value) {
                counts[1]++;
                feed(md, "F" + access + "|" + normDesc(desc) + "|" + (value == null ? "" : value.getClass().getName()));
                feed(mdLoose, "F" + access + "|" + normDesc(desc));
                if (value instanceof String) {
                    feed(mdLoose, "V" + value);
                }
                return null;
            }

            @Override
            public MethodVisitor visitMethod(int access, String mname, String desc, String sig, String[] ex) {
                counts[0]++;
                feed(md, "M" + access + "|" + normDesc(desc));
                feed(mdLoose, "M" + access + "|" + normDesc(desc));
                return new MethodVisitor(Opcodes.ASM9) {
                    @Override
                    public void visitInsn(int opcode) {
                        feed(md, "o" + opcode);
                        feed(mdLoose, "o" + opcode);
                    }
                    @Override
                    public void visitIntInsn(int opcode, int operand) {
                        feed(md, "i" + opcode + ":" + operand);
                    }
                    @Override
                    public void visitVarInsn(int opcode, int var) {
                        feed(md, "v" + opcode);
                    }
                    @Override
                    public void visitTypeInsn(int opcode, String type) {
                        feed(md, "t" + opcode);
                        feed(mdLoose, "t" + opcode);
                    }
                    @Override
                    public void visitFieldInsn(int opcode, String owner, String fname, String desc) {
                        feed(md, "f" + opcode + "|" + normDesc(desc));
                        feed(mdLoose, "f" + opcode + "|" + normDesc(desc));
                    }
                    @Override
                    public void visitMethodInsn(int opcode, String owner, String mname, String desc, boolean itf) {
                        feed(md, "m" + opcode + "|" + normDesc(desc) + "|" + (itf ? 1 : 0));
                        feed(mdLoose, "m" + opcode + "|" + normDesc(desc));
                    }
                    @Override
                    public void visitInvokeDynamicInsn(String iname, String desc, Handle bsm, Object... bsmArgs) {
                        feed(md, "d" + normDesc(desc) + "|" + normHandle(bsm));
                        feed(mdLoose, "d" + normDesc(desc));
                    }
                    @Override
                    public void visitJumpInsn(int opcode, Label label) {
                        feed(md, "j" + opcode);
                        feed(mdLoose, "j" + opcode);
                    }
                    @Override
                    public void visitLdcInsn(Object value) {
                        String v;
                        if (value instanceof String) v = "s:" + value;
                        else if (value instanceof Type) v = "y:" + normDesc(((Type) value).getDescriptor());
                        else if (value instanceof Handle) v = "h:" + normHandle((Handle) value);
                        else v = "c:" + value.getClass().getSimpleName() + ":" + value;
                        feed(md, "l" + v);
                        feed(mdLoose, "l" + v);
                    }
                    @Override
                    public void visitIincInsn(int var, int inc) {
                        feed(md, "x" + inc);
                    }
                    @Override
                    public void visitTableSwitchInsn(int min, int max, Label dflt, Label... labels) {
                        feed(md, "ts" + min + ":" + max);
                    }
                    @Override
                    public void visitLookupSwitchInsn(Label dflt, int[] keys, Label[] labels) {
                        feed(md, "ls" + keys.length);
                    }
                    @Override
                    public void visitMultiANewArrayInsn(String desc, int dims) {
                        feed(md, "a" + dims + "|" + normDesc(desc));
                    }
                };
            }
        }, ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);

        fp.methods = counts[0];
        fp.fields = counts[1];
        fp.fp = hex(md.digest());
        fp.loose = hex(mdLoose.digest());
        return fp;
    }

    static void feed(MessageDigest md, String s) {
        md.update(s.getBytes(StandardCharsets.UTF_8));
        md.update((byte) 0);
    }

    static String hex(byte[] b) {
        StringBuilder s = new StringBuilder();
        for (byte x : b) s.append(String.format("%02x", x));
        return s.toString();
    }

    static String normDesc(String d) {
        if (d == null) return "";
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < d.length(); i++) {
            char c = d.charAt(i);
            if (c == 'L') {
                int e = d.indexOf(';', i);
                if (e < 0) { b.append(d.substring(i)); break; }
                b.append("L;");
                i = e;
            } else {
                b.append(c);
            }
        }
        return b.toString();
    }

    static String normHandle(Handle h) {
        return h.getTag() + "|" + normDesc(h.getDesc()) + "|" + (h.isInterface() ? 1 : 0);
    }
}
