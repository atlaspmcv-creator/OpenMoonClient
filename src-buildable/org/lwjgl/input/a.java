package org.lwjgl.input;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWImage;

public class a {
   public static final int buR = 1;
   public static final int buS = 2;
   public static final int buT = 4;
   private final org.lwjgl.input.a.a[] buU;
   private int index;
   private boolean buV;

   public a(int var1, int var2, int var3, int var4, int var5, IntBuffer var6, IntBuffer var7) throws org.lwjgl.b {
      this.buU = new org.lwjgl.input.a.a[var5];
      IntBuffer var8 = BufferUtils.createIntBuffer(var6.limit());
      a(var1, var2, var5, var6, var8);
      ByteBuffer var9 = b(var1, var2, var8);

      for (int var10 = 0; var10 < var5; var10++) {
         int var11 = var1 * var2;
         ByteBuffer var12 = BufferUtils.createByteBuffer(var11);

         for (int var13 = 0; var13 < var11; var13++) {
            var12.put(var9.get());
         }

         GLFWImage var18 = GLFWImage.malloc();
         var18.width(var1);
         var18.height(var2);
         var18.pixels(var12);
         long var14 = var7 != null ? var7.get(var10) : 0L;
         long var16 = GLFW.glfwGetTimerValue();
         this.buU[var10] = new org.lwjgl.input.a.a(var3, var4, var14, var16, var18);
      }
   }

   private static ByteBuffer b(int var0, int var1, IntBuffer var2) {
      ByteBuffer var3 = BufferUtils.createByteBuffer(var0 * var1 * 4);

      for (int var4 = 0; var4 < var2.limit(); var4++) {
         int var5 = var2.get(var4);
         byte var6 = (byte)(var5 >>> 24);
         byte var7 = (byte)(var5 >>> 16);
         byte var8 = (byte)(var5 >>> 8);
         byte var9 = (byte)var5;
         var3.put(var9);
         var3.put(var8);
         var3.put(var7);
         var3.put(var6);
      }

      var3.flip();
      return var3;
   }

   public static int aRc() {
      return 1;
   }

   public static int aRd() {
      return 512;
   }

   public static int aRe() {
      return 6;
   }

   private static void a(int var0, int var1, int var2, IntBuffer var3, IntBuffer var4) {
      for (int var5 = 0; var5 < var2; var5++) {
         int var6 = var5 * var0 * var1;
         b(var0, var1, var6, var3, var4);
      }
   }

   private static void b(int var0, int var1, int var2, IntBuffer var3, IntBuffer var4) {
      for (int var5 = 0; var5 < var1 >> 1; var5++) {
         int var6 = var5 * var0 + var2;
         int var7 = (var1 - var5 - 1) * var0 + var2;

         for (int var8 = 0; var8 < var0; var8++) {
            int var9 = var6 + var8;
            int var10 = var7 + var8;
            int var11 = var3.get(var9 + var3.position());
            var4.put(var9, var3.get(var10 + var3.position()));
            var4.put(var10, var11);
         }
      }
   }

   long aRf() {
      this.aQY();
      return this.buU[this.index].buW;
   }

   private void aQY() {
      if (this.buV) {
         throw new IllegalStateException("The cursor is already destroyed");
      }
   }

   public void destroy() {
      for (org.lwjgl.input.a.a var4 : this.buU) {
         GLFW.glfwDestroyCursor(var4.buW);
      }

      this.buV = true;
   }

   protected void aRg() {
      this.aQY();
      this.buU[this.index].buX = GLFW.glfwGetTimerValue() + this.buU[this.index].Vi;
   }

   protected boolean aRh() {
      this.aQY();
      return this.buU.length > 1 && this.buU[this.index].buX < GLFW.glfwGetTimerValue();
   }

   protected void aRi() {
      this.aQY();
      this.index = ++this.index % this.buU.length;
   }

   private static class a {
      final long buW;
      long Vi;
      long buX;

      a(int var1, int var2, long var3, long var5, GLFWImage var7) {
         this.Vi = var3;
         this.buX = var5;
         this.buW = GLFW.glfwCreateCursor(var7, var1, var2);
         if (this.buW == 0L) {
            throw new RuntimeException("Error creating GLFW cursor");
         }
      }
   }
}
