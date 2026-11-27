package org.lwjgl.opengl;

public class t extends RuntimeException {
   private static final long serialVersionUID = 1L;

   public t(int var1) {
      this(le(var1));
   }

   private static String le(int var0) {
      String var1 = ab.lq(var0);
      return var1 + " (" + var0 + ")";
   }

   public t() {
   }

   public t(String var1) {
      super(var1);
   }

   public t(String var1, Throwable var2) {
      super(var1, var2);
   }

   public t(Throwable var1) {
      super(var1);
   }
}
