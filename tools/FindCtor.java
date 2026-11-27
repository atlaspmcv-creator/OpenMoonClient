import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;

import java.io.InputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public final class FindCtor {
    public static void main(String[] args) throws Exception {
        String want = args[1];
        try (ZipFile zf = new ZipFile(args[0])) {
            Enumeration<? extends ZipEntry> en = zf.entries();
            while (en.hasMoreElements()) {
                ZipEntry ze = en.nextElement();
                if (!ze.getName().endsWith(".class")) continue;
                try (InputStream in = zf.getInputStream(ze)) {
                    ClassReader cr = new ClassReader(in);
                    cr.accept(new ClassVisitor(Opcodes.ASM9) {
                        @Override public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] ex) {
                            if (name.equals("<init>") && desc.equals(want)) {
                                System.out.println("MATCH " + cr.getClassName() + " <init>" + desc);
                            }
                            return null;
                        }
                    }, ClassReader.SKIP_CODE);
                }
            }
        }
    }
}
