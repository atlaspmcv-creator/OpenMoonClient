package org.lwjgl.openal;

public class e extends RuntimeException {
   private static final long serialVersionUID = 1L;

   public e() {
   }

   public e(int var1) {
      super("OpenAL error: " + AL10.alGetString(var1) + " (" + var1 + ")");
   }

   public e(String var1) {
      super(var1);
   }

   public e(String var1, Throwable var2) {
      super(var1, var2);
   }

   public e(Throwable var1) {
      super(var1);
   }
}
