import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

/**
 * Un-remaps source-built classes from recovered names back to the original Moon
 * obfuscated namespace so they can be overlaid onto the untouched original jar.
 *
 * The source tree was compiled against readable names, so member descriptors in
 * the compiled bytecode use readable class names. The member mapping file stores
 * descriptors in the original obfuscated namespace, therefore lookups try both
 * the raw and the mapped descriptor. Calls to inherited members are resolved by
 * walking the compiled class hierarchy.
 */
public final class RemapBack {
    private static final Map<String, String> classes = new HashMap<>();
    private static final Map<String, String> fields = new HashMap<>();
    private static final Map<String, String> methods = new HashMap<>();
    private static final Map<String, List<String>> parents = new HashMap<>();
    private static final Set<String> renamed = new HashSet<>();
    private static final Map<String, Integer> unresolved = new TreeMap<>();

    public static void main(String[] args) throws Exception {
        if (args.length < 4) {
            System.err.println("usage: RemapBack <classesDir> <inverse-class-map.json> <inverse-members.txt> <outDir> [hierarchyJar]");
            System.exit(2);
        }
        classes.putAll(loadJson(args[1]));
        for (String line : Files.readAllLines(Paths.get(args[2]), StandardCharsets.UTF_8)) {
            line = line.trim();
            if (line.isEmpty() || line.startsWith("#")) continue;
            String[] p = line.split("\\s+");
            if (p[0].equals("F") && p.length >= 4) {
                fields.put(p[1] + "#F#" + p[2], p[3]);
            } else if (p[0].equals("M") && p.length >= 5) {
                String desc = p[3];
                String old = p[4];
                methods.put(p[1] + "#M#" + p[2] + desc, old);
            }
        }
        if (args.length > 5) {
            for (String line : Files.readAllLines(Paths.get(args[5]), StandardCharsets.UTF_8)) {
                line = line.trim();
                if (!line.isEmpty() && !line.startsWith("#")) renamed.add(line);
            }
        }

        Path in = Paths.get(args[0]);
        Path out = Paths.get(args[3]);
        scanHierarchy(in);
        if (args.length > 4) {
            scanHierarchyJar(Paths.get(args[4]));
        }

        Remapper remapper = new Remapper() {
            @Override public String map(String internalName) {
                String v = classes.get(internalName);
                return v != null ? v : internalName;
            }
            @Override public String mapFieldName(String owner, String name, String descriptor) {
                return resolveField(owner, name);
            }
            @Override public String mapMethodName(String owner, String name, String descriptor) {
                return resolveMethod(owner, name, descriptor);
            }
        };

        int n = 0;
        try (java.util.stream.Stream<Path> walk = Files.walk(in)) {
            for (Path p : (Iterable<Path>) walk.filter(x -> x.toString().endsWith(".class"))::iterator) {
                String rel = in.relativize(p).toString().replace('\\', '/');
                String internal = rel.substring(0, rel.length() - 6);
                byte[] data = Files.readAllBytes(p);
                ClassReader reader = new ClassReader(data);
                ClassWriter writer = new ClassWriter(0);
                reader.accept(new ClassRemapper(writer, remapper), 0);
                String mapped = remapper.map(internal);
                Path target = out.resolve(mapped + ".class");
                Files.createDirectories(target.getParent());
                Files.write(target, writer.toByteArray());
                n++;
            }
        }
        System.out.println("unmapped classes=" + n);
        if (!unresolved.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, Integer> e : unresolved.entrySet()) {
                sb.append(e.getValue()).append('\t').append(e.getKey()).append('\n');
            }
            Path report = out.resolveSibling("remap-unresolved.txt");
            Files.write(report, sb.toString().getBytes(StandardCharsets.UTF_8));
            System.out.println("unresolved refs=" + unresolved.size() + " -> " + report);
        } else {
            System.out.println("unresolved refs=0");
        }
    }

    private static String resolveMethod(String owner, String name, String desc) {
        if (name.startsWith("<")) return name;
        String mappedDesc = mapDesc(desc);
        String v = lookupMethod(owner, name, desc);
        if (v == null) v = lookupMethod(owner, name, mappedDesc);
        if (v == null && !renamed.isEmpty()) v = lookupMethod(owner, name, mapDescNew(desc));
        if (v == null) {
            for (String parent : ancestors(owner)) {
                v = lookupMethod(parent, name, desc);
                if (v == null) v = lookupMethod(parent, name, mappedDesc);
                if (v != null) break;
            }
        }
        if (v == null) {
            noteUnresolved("M " + owner + " " + name + desc);
            return name;
        }
        return v;
    }

    private static String resolveField(String owner, String name) {
        String v = fields.get(owner + "#F#" + name);
        if (v == null) {
            for (String parent : ancestors(owner)) {
                v = fields.get(parent + "#F#" + name);
                if (v != null) break;
            }
        }
        if (v == null) {
            noteUnresolved("F " + owner + " " + name);
            return name;
        }
        return v;
    }

    private static String lookupMethod(String owner, String name, String desc) {
        return methods.get(owner + "#M#" + name + desc);
    }

    private static void noteUnresolved(String key) {
        unresolved.merge(key, 1, Integer::sum);
    }

    private static String mapDesc(String desc) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < desc.length(); ) {
            char c = desc.charAt(i);
            if (c == 'L') {
                int end = desc.indexOf(';', i);
                if (end < 0) { sb.append(desc.substring(i)); break; }
                String name = desc.substring(i + 1, end);
                String mapped = classes.get(name);
                sb.append('L').append(mapped != null ? mapped : name).append(';');
                i = end + 1;
            } else {
                sb.append(c);
                i++;
            }
        }
        return sb.toString();
    }

    /** Maps only the classes renamed by the source rename pass, leaving existing readable names alone. */
    private static String mapDescNew(String desc) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < desc.length(); ) {
            char c = desc.charAt(i);
            if (c == 'L') {
                int end = desc.indexOf(';', i);
                if (end < 0) { sb.append(desc.substring(i)); break; }
                String name = desc.substring(i + 1, end);
                String mapped = renamed.contains(name) ? classes.get(name) : null;
                sb.append('L').append(mapped != null ? mapped : name).append(';');
                i = end + 1;
            } else {
                sb.append(c);
                i++;
            }
        }
        return sb.toString();
    }

    private static List<String> ancestors(String owner) {
        List<String> result = new ArrayList<>();
        Deque<String> queue = new ArrayDeque<>();
        Set<String> seen = new HashSet<>();
        queue.add(owner);
        seen.add(owner);
        while (!queue.isEmpty()) {
            String cur = queue.poll();
            List<String> ps = parents.get(cur);
            if (ps == null) continue;
            for (String p : ps) {
                if (p == null || p.isEmpty() || !seen.add(p)) continue;
                result.add(p);
                queue.add(p);
            }
        }
        return result;
    }

    private static void scanHierarchy(Path dir) throws IOException {
        try (java.util.stream.Stream<Path> walk = Files.walk(dir)) {
            for (Path p : (Iterable<Path>) walk.filter(x -> x.toString().endsWith(".class"))::iterator) {
                byte[] data = Files.readAllBytes(p);
                ClassReader reader = new ClassReader(data);
                List<String> ps = new ArrayList<>();
                if (reader.getSuperName() != null) ps.add(reader.getSuperName());
                ps.addAll(Arrays.asList(reader.getInterfaces()));
                parents.put(reader.getClassName(), ps);
            }
        }
    }

    private static void scanHierarchyJar(Path jar) throws IOException {
        try (java.util.zip.ZipFile zf = new java.util.zip.ZipFile(jar.toFile())) {
            java.util.Enumeration<? extends java.util.zip.ZipEntry> en = zf.entries();
            while (en.hasMoreElements()) {
                java.util.zip.ZipEntry ze = en.nextElement();
                if (!ze.getName().endsWith(".class")) continue;
                try (InputStream in = zf.getInputStream(ze)) {
                    ClassReader reader = new ClassReader(in);
                    List<String> ps = new ArrayList<>();
                    if (reader.getSuperName() != null) ps.add(reader.getSuperName());
                    ps.addAll(Arrays.asList(reader.getInterfaces()));
                    parents.putIfAbsent(reader.getClassName(), ps);
                }
            }
        }
    }

    private static Map<String, String> loadJson(String path) throws IOException {
        String text = new String(Files.readAllBytes(Paths.get(path)), StandardCharsets.UTF_8).trim();
        Map<String, String> map = new LinkedHashMap<>();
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
        return map;
    }

    private static String unescape(String s) {
        return s.replace("\\\"", "\"").replace("\\\\", "\\");
    }
}
