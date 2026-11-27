package org.lwjgl.openal;

public final class f {
   private f() {
   }

   public static void a(b var0) {
      int var1 = ALC10.alcGetError(var0.bvL);
      if (var1 != 0) {
         throw new e(ALC10.alcGetString(AL.getDevice().bvL, var1));
      }
   }

   public static void aRQ() {
      int var0 = AL10.alGetError();
      if (var0 != 0) {
         throw new e(var0);
      }
   }

   public static void b(b var0) {
      if (!var0.aJH()) {
         throw new e("Invalid device: " + var0);
      }
   }

   public static void c(a var0) {
      if (!var0.aJH()) {
         throw new e("Invalid context: " + var0);
      }
   }
}
