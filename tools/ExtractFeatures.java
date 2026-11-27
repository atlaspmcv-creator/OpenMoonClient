import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

/** Dumps per-class structural/string features as JSON lines for mapping validation. */
public final class ExtractFeatures {
    public static void main(String[] args) throws Exception {
        if (args.length < 2) {
            System.err.println("usage: ExtractFeatures <jar> <out.jsonl>");
            System.exit(2);
        }
        try (ZipFile zip = new ZipFile(args[0]);
             BufferedWriter out = Files.newBufferedWriter(Paths.get(args[1]), StandardCharsets.UTF_8)) {
            Enumeration<? extends ZipEntry> en = zip.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                if (!e.getName().endsWith(".class")) continue;
                ClassNode c = new ClassNode();
                try {
                    new ClassReader(zip.getInputStream(e).readAllBytes()).accept(c, ClassReader.SKIP_FRAMES);
                } catch (Throwable t) {
                    continue;
                }
                Set<String> strings = new TreeSet<>();
                List<String> fields = new ArrayList<>();
                List<String> methods = new ArrayList<>();
                for (FieldNode f : c.fields) fields.add(f.name + ":" + f.desc);
                for (MethodNode m : c.methods) {
                    methods.add(m.name + m.desc);
                    for (AbstractInsnNode n : m.instructions) {
                        if (n instanceof LdcInsnNode l && l.cst instanceof String s) strings.add(s);
                    }
                }
                out.write("{\"class\":" + q(c.name) + ",\"super\":" + q(c.superName) +
                        ",\"interfaces\":" + arr(c.interfaces) + ",\"strings\":" + arr(new ArrayList<>(strings)) +
                        ",\"fields\":" + arr(fields) + ",\"methods\":" + arr(methods) + "}");
                out.newLine();
            }
        }
    }

    private static String q(String s) {
        if (s == null) return "null";
        StringBuilder b = new StringBuilder("\"");
        for (char ch : s.toCharArray()) {
            switch (ch) {
                case '\\': b.append("\\\\"); break;
                case '"': b.append("\\\""); break;
                case '\n': b.append("\\n"); break;
                case '\r': b.append("\\r"); break;
                case '\t': b.append("\\t"); break;
                default:
                    if (ch < 32 || ch > 126) b.append(String.format("\\u%04x", (int) ch));
                    else b.append(ch);
            }
        }
        return b.append('"').toString();
    }

    private static String arr(List<String> xs) {
        StringBuilder b = new StringBuilder("[");
        for (int i = 0; i < xs.size(); i++) {
            if (i > 0) b.append(',');
            b.append(q(xs.get(i)));
        }
        return b.append(']').toString();
    }
}
