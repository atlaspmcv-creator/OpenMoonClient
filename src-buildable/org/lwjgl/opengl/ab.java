package org.lwjgl.opengl;

public final class ab {
   private ab() {
   }

   public static void aQp() throws t {
      int var0 = GL30.glGetError();
      if (var0 != 0) {
         throw new t(var0);
      }
   }

   public static String lq(int var0) {
      switch (var0) {
         case 0:
            return "No error";
         case 1280:
            return "Invalid enum";
         case 1281:
            return "Invalid value";
         case 1282:
            return "Invalid operation";
         case 1283:
            return "Stack overflow";
         case 1284:
            return "Stack underflow";
         case 1285:
            return "Out of memory";
         case 1286:
            return "Invalid framebuffer operation";
         case 32817:
            return "Table too large";
         default:
            return null;
      }
   }
}
