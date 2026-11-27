import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

/**
 * Builds a dependency jar with root classes renamed, for compiling the renamed
 * deobfuscated source tree. The runtime jar is not produced from this.
 *
 * usage: RenameJar <in.jar> <out.jar> <map.txt>
 */
public final class RenameJar {
    public static void main(String[] args) throws Exception {
        if (args.length < 3) {
            System.err.println("usage: RenameJar <in.jar> <out.jar> <map.txt>");
            System.exit(2);
        }
        Map<String, String> map = new HashMap<>();
        for (String line : Files.readAllLines(Paths.get(args[2]), StandardCharsets.UTF_8)) {
            line = line.trim();
            if (line.isEmpty() || line.startsWith("#")) continue;
            int eq = line.indexOf('=');
            if (eq < 0) continue;
            map.put(line.substring(0, eq).trim(), line.substring(eq + 1).trim());
        }
        List<String> skip = new ArrayList<>();
        if (args.length > 3 && Files.isRegularFile(Paths.get(args[3]))) {
            for (String line : Files.readAllLines(Paths.get(args[3]), StandardCharsets.UTF_8)) {
                line = line.trim();
                if (!line.isEmpty() && !line.startsWith("#")) skip.add(line);
            }
        }
        Set<String> skipped = new HashSet<>();

        Remapper remapper = new Remapper() {
            @Override
            public String map(String internalName) {
                String v = map.get(internalName);
                return v != null ? v : internalName;
            }
        };

        int classes = 0, renamed = 0, resources = 0;
        try (ZipFile in = new ZipFile(args[0]);
             ZipOutputStream out = new ZipOutputStream(new BufferedOutputStream(Files.newOutputStream(Paths.get(args[1]))))) {
            Enumeration<? extends ZipEntry> en = in.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                String name = e.getName();
                byte[] data = in.getInputStream(e).readAllBytes();
                String outName = name;
                if (name.endsWith(".class") && !name.startsWith("META-INF/")) {
                    String internal = name.substring(0, name.length() - 6);
                    boolean skipIt = false;
                    for (String s : skip) {
                        if (internal.equals(s) || internal.startsWith(s + "$")) {
                            skipIt = true;
                            break;
                        }
                    }
                    if (skipIt) {
                        skipped.add(internal);
                        continue;
                    }
                    String mapped = map.get(internal);
                    if (mapped != null) {
                        renamed++;
                        outName = mapped + ".class";
                    }
                    ClassReader cr = new ClassReader(data);
                    ClassWriter cw = new ClassWriter(0);
                    cr.accept(new ClassRemapper(cw, remapper), 0);
                    data = cw.toByteArray();
                    classes++;
                } else {
                    resources++;
                }
                ZipEntry ne = new ZipEntry(outName);
                ne.setTime(e.getTime());
                out.putNextEntry(ne);
                out.write(data);
                out.closeEntry();
            }
        }
        System.out.println("classes=" + classes + " renamed=" + renamed + " skipped=" + skipped.size()
                + " resources=" + resources + " -> " + args[1]);
    }
}
