import org.objectweb.asm.*;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

/**
 * Remaps Moon Client class names using a flat JSON-style mapping file.
 * Mapping file format (one "obf=Real" per line, or JSON object):
 *   akz=Minecraft
 *   gt=KillAura
 *   gt$a=KillAura$a        (optional; auto-generated from gt if absent)
 * Inner classes of a mapped outer class are renamed automatically.
 */
public final class RemapMoon {
    public static void main(String[] args) throws Exception {
        if (args.length < 3) {
            System.err.println("usage: RemapMoon <input.jar> <mapping.txt> <output.jar>");
            System.exit(2);
        }
        Map<String, String> map = load(args[1]);
        Map<String, String> fields = new LinkedHashMap<>();
        Map<String, String> methods = new LinkedHashMap<>();
        if (args.length >= 4) loadMembers(args[3], fields, methods);
        // Auto-map inner classes whose outer is mapped.
        Map<String, String> auto = new LinkedHashMap<>();
        for (Map.Entry<String, String> e : map.entrySet()) {
            String k = e.getKey();
            int i = k.lastIndexOf('$');
            if (i > 0 && !map.containsKey(k)) {
                String outer = k.substring(0, i);
                String m = map.get(outer);
                if (m != null) auto.put(k, m + k.substring(i));
            }
        }
        map.putAll(auto);

        final Set<String> usedTargets = new HashSet<>(map.values());
        Remapper remapper = new Remapper() {
            @Override public String map(String internalName) {
                String m = map.get(internalName);
                if (m != null) return m;
                int i = internalName.lastIndexOf('$');
                if (i > 0) {
                    String outer = internalName.substring(0, i);
                    String om = map.get(outer);
                    if (om != null) {
                        String target = om + internalName.substring(i);
                        // Do not steal a name already used by an explicit mapping.
                        if (usedTargets.add(target)) {
                            map.put(internalName, target);
                            return target;
                        }
                    }
                }
                return internalName;
            }
            @Override public Object mapValue(Object value) {
                if (value instanceof String) {
                    String s = (String) value;
                    String m = map.get(s);
                    return m != null ? m : s;
                }
                return super.mapValue(value);
            }
            @Override public String mapFieldName(String owner, String name, String descriptor) {
                String v = fields.get(owner + "#F#" + name);
                if (v == null) {
                    // owner may already have been renamed by the caller
                    String mo = map(owner);
                    v = fields.get(mo + "#F#" + name);
                }
                return v != null ? v : name;
            }
            @Override public String mapMethodName(String owner, String name, String descriptor) {
                String key = owner + "#M#" + name + descriptor;
                String v = methods.get(key);
                if (v == null) {
                    String mo = map(owner);
                    v = methods.get(mo + "#M#" + name + descriptor);
                }
                return v != null ? v : name;
            }
        };

        int classes = 0, renamed = 0;
        try (ZipInputStream in = new ZipInputStream(new BufferedInputStream(Files.newInputStream(Paths.get(args[0]))));
             ZipOutputStream out = new ZipOutputStream(new BufferedOutputStream(Files.newOutputStream(Paths.get(args[2]))))) {
            ZipEntry entry;
            byte[] buf = new byte[65536];
            while ((entry = in.getNextEntry()) != null) {
                String name = entry.getName();
                byte[] data = readAll(in, buf);
                if (name.endsWith(".class")) {
                    String internal = name.substring(0, name.length() - 6);
                    String newInternal = remapper.map(internal);
                    ClassReader reader = new ClassReader(data);
                    ClassWriter writer = new ClassWriter(0);
                    reader.accept(new ClassRemapper(writer, remapper), 0);
                    put(out, newInternal + ".class", writer.toByteArray(), entry.getTime());
                    classes++;
                    if (!newInternal.equals(internal)) renamed++;
                } else {
                    put(out, name, data, entry.getTime());
                }
                in.closeEntry();
            }
        }
        System.out.println("classes=" + classes + " renamed=" + renamed + " mappings=" + map.size());
    }

    private static Map<String, String> load(String path) throws IOException {
        String text = new String(Files.readAllBytes(Paths.get(path)), StandardCharsets.UTF_8).trim();
        Map<String, String> map = new LinkedHashMap<>();
        if (text.startsWith("{")) {
            // Minimal flat JSON object parser: "key": "value" entries.
            int i = 0;
            while (true) {
                int k = text.indexOf('"', i);
                if (k < 0) break;
                int ke = text.indexOf('"', k + 1);
                String key = unescape(text.substring(k + 1, ke));
                int colon = text.indexOf(':', ke + 1);
                int v = text.indexOf('"', colon + 1);
                int ve = text.indexOf('"', v + 1);
                String val = unescape(text.substring(v + 1, ve));
                if (!key.isEmpty() && !val.isEmpty()) map.put(key, val);
                i = ve + 1;
            }
        } else {
            for (String line : text.split("\\R")) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                int eq = line.indexOf('=');
                if (eq <= 0) continue;
                map.put(line.substring(0, eq).trim(), line.substring(eq + 1).trim());
            }
        }
        return map;
    }

    /**
     * Member map lines:
     *   F owner field newName
     *   M owner method descriptor newName
     * Owner is the original (obfuscated) internal class name.
     */
    private static void loadMembers(String path, Map<String, String> fields, Map<String, String> methods) throws IOException {
        for (String line : Files.readAllLines(Paths.get(path), StandardCharsets.UTF_8)) {
            line = line.trim();
            if (line.isEmpty() || line.startsWith("#")) continue;
            String[] p = line.split("\\s+");
            if (p.length == 4 && p[0].equals("F")) {
                fields.put(p[1] + "#F#" + p[2], p[3]);
            } else if (p.length == 5 && p[0].equals("M")) {
                methods.put(p[1] + "#M#" + p[2] + p[3], p[4]);
            }
        }
    }

    private static String unescape(String s) {
        return s.replace("\\\"", "\"").replace("\\\\", "\\");
    }

    private static byte[] readAll(InputStream in, byte[] buf) throws IOException {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        int n;
        while ((n = in.read(buf)) > 0) bos.write(buf, 0, n);
        return bos.toByteArray();
    }

    private static void put(ZipOutputStream out, String name, byte[] data, long time) throws IOException {
        ZipEntry e = new ZipEntry(name);
        if (time > 0) e.setTime(time);
        out.putNextEntry(e);
        out.write(data);
        out.closeEntry();
    }
}
