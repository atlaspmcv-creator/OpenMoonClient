package org.lwjgl.util.glu;

import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class j extends n {
   private static final float[] bDO = new float[]{1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F};
   private static final FloatBuffer bDP = BufferUtils.createFloatBuffer(16);
   private static final FloatBuffer bDQ = BufferUtils.createFloatBuffer(16);
   private static final FloatBuffer bDR = BufferUtils.createFloatBuffer(16);
   private static final float[] bDS = new float[4];
   private static final float[] bDT = new float[4];
   private static final float[] bDU = new float[3];
   private static final float[] bDV = new float[3];
   private static final float[] bDW = new float[3];

   private static void e(FloatBuffer var0) {
      int var1 = var0.position();
      var0.put(bDO);
      var0.position(var1);
   }

   private static void a(FloatBuffer var0, float[] var1, float[] var2) {
      for (int var3 = 0; var3 < 4; var3++) {
         var2[var3] = var1[0] * var0.get(var0.position() + var3)
            + var1[1] * var0.get(var0.position() + 4 + var3)
            + var1[2] * var0.get(var0.position() + 8 + var3)
            + var1[3] * var0.get(var0.position() + 12 + var3);
      }
   }

   private static boolean a(FloatBuffer var0, FloatBuffer var1) {
      FloatBuffer var7 = bDR;

      for (int var2 = 0; var2 < 16; var2++) {
         var7.put(var2, var0.get(var2 + var0.position()));
      }

      e(var1);

      for (int var8 = 0; var8 < 4; var8++) {
         int var5 = var8;

         for (int var3 = var8 + 1; var3 < 4; var3++) {
            if (Math.abs(var7.get(var3 * 4 + var8)) > Math.abs(var7.get(var8 * 4 + var8))) {
               var5 = var3;
            }
         }

         if (var5 != var8) {
            for (int var4 = 0; var4 < 4; var4++) {
               float var6 = var7.get(var8 * 4 + var4);
               var7.put(var8 * 4 + var4, var7.get(var5 * 4 + var4));
               var7.put(var5 * 4 + var4, var6);
               var6 = var1.get(var8 * 4 + var4);
               var1.put(var8 * 4 + var4, var1.get(var5 * 4 + var4));
               var1.put(var5 * 4 + var4, var6);
            }
         }

         if (var7.get(var8 * 4 + var8) == 0.0F) {
            return false;
         }

         float var13 = var7.get(var8 * 4 + var8);

         for (int var10 = 0; var10 < 4; var10++) {
            var7.put(var8 * 4 + var10, var7.get(var8 * 4 + var10) / var13);
            var1.put(var8 * 4 + var10, var1.get(var8 * 4 + var10) / var13);
         }

         for (int var9 = 0; var9 < 4; var9++) {
            if (var9 != var8) {
               var13 = var7.get(var9 * 4 + var8);

               for (int var11 = 0; var11 < 4; var11++) {
                  var7.put(var9 * 4 + var11, var7.get(var9 * 4 + var11) - var7.get(var8 * 4 + var11) * var13);
                  var1.put(var9 * 4 + var11, var1.get(var9 * 4 + var11) - var1.get(var8 * 4 + var11) * var13);
               }
            }
         }
      }

      return true;
   }

   private static void a(FloatBuffer var0, FloatBuffer var1, FloatBuffer var2) {
      for (int var3 = 0; var3 < 4; var3++) {
         for (int var4 = 0; var4 < 4; var4++) {
            var2.put(
               var2.position() + var3 * 4 + var4,
               var0.get(var0.position() + var3 * 4) * var1.get(var1.position() + var4)
                  + var0.get(var0.position() + var3 * 4 + 1) * var1.get(var1.position() + 4 + var4)
                  + var0.get(var0.position() + var3 * 4 + 2) * var1.get(var1.position() + 8 + var4)
                  + var0.get(var0.position() + var3 * 4 + 3) * var1.get(var1.position() + 12 + var4)
            );
         }
      }
   }

   public static void y(float var0, float var1, float var2, float var3) {
      float var7 = var0 / 2.0F * (float) Math.PI / 180.0F;
      float var6 = var3 - var2;
      float var4 = (float)Math.sin(var7);
      if (var6 != 0.0F && var4 != 0.0F && var1 != 0.0F) {
         float var5 = (float)Math.cos(var7) / var4;
         e(bDP);
         bDP.put(0, var5 / var1);
         bDP.put(5, var5);
         bDP.put(10, -(var3 + var2) / var6);
         bDP.put(11, -1.0F);
         bDP.put(14, -2.0F * var2 * var3 / var6);
         bDP.put(15, 0.0F);
         GL11.glMultMatrixf(bDP);
      }
   }

   public static void b(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float[] var9 = bDU;
      float[] var10 = bDV;
      float[] var11 = bDW;
      var9[0] = var3 - var0;
      var9[1] = var4 - var1;
      var9[2] = var5 - var2;
      var11[0] = var6;
      var11[1] = var7;
      var11[2] = var8;
      l(var9);
      d(var9, var11, var10);
      l(var10);
      d(var10, var9, var11);
      e(bDP);
      bDP.put(0, var10[0]);
      bDP.put(4, var10[1]);
      bDP.put(8, var10[2]);
      bDP.put(1, var11[0]);
      bDP.put(5, var11[1]);
      bDP.put(9, var11[2]);
      bDP.put(2, -var9[0]);
      bDP.put(6, -var9[1]);
      bDP.put(10, -var9[2]);
      GL11.glMultMatrixf(bDP);
      GL11.glTranslatef(-var0, -var1, -var2);
   }

   public static boolean a(float var0, float var1, float var2, FloatBuffer var3, FloatBuffer var4, IntBuffer var5, FloatBuffer var6) {
      float[] var7 = bDS;
      float[] var8 = bDT;
      var7[0] = var0;
      var7[1] = var1;
      var7[2] = var2;
      var7[3] = 1.0F;
      a(var3, var7, var8);
      a(var4, var8, var7);
      if (var7[3] == 0.0) {
         return false;
      }

      var7[3] = 1.0F / var7[3] * 0.5F;
      var7[0] = var7[0] * var7[3] + 0.5F;
      var7[1] = var7[1] * var7[3] + 0.5F;
      var7[2] = var7[2] * var7[3] + 0.5F;
      var6.put(0, var7[0] * var5.get(var5.position() + 2) + var5.get(var5.position()));
      var6.put(1, var7[1] * var5.get(var5.position() + 3) + var5.get(var5.position() + 1));
      var6.put(2, var7[2]);
      return true;
   }

   public static boolean b(float var0, float var1, float var2, FloatBuffer var3, FloatBuffer var4, IntBuffer var5, FloatBuffer var6) {
      float[] var7 = bDS;
      float[] var8 = bDT;
      a(var3, var4, bDQ);
      if (!a(bDQ, bDQ)) {
         return false;
      }

      var7[0] = var0;
      var7[1] = var1;
      var7[2] = var2;
      var7[3] = 1.0F;
      var7[0] = (var7[0] - var5.get(var5.position())) / var5.get(var5.position() + 2);
      var7[1] = (var7[1] - var5.get(var5.position() + 1)) / var5.get(var5.position() + 3);
      var7[0] = var7[0] * 2.0F - 1.0F;
      var7[1] = var7[1] * 2.0F - 1.0F;
      var7[2] = var7[2] * 2.0F - 1.0F;
      a(bDQ, var7, var8);
      if (var8[3] == 0.0) {
         return false;
      }

      var8[3] = 1.0F / var8[3];
      var6.put(var6.position(), var8[0] * var8[3]);
      var6.put(var6.position() + 1, var8[1] * var8[3]);
      var6.put(var6.position() + 2, var8[2] * var8[3]);
      return true;
   }

   public static void a(float var0, float var1, float var2, float var3, IntBuffer var4) {
      if (!(var2 <= 0.0F) && !(var3 <= 0.0F)) {
         GL11.glTranslatef(
            (var4.get(var4.position() + 2) - 2.0F * (var0 - var4.get(var4.position()))) / var2,
            (var4.get(var4.position() + 3) - 2.0F * (var1 - var4.get(var4.position() + 1))) / var3,
            0.0F
         );
         GL11.glScalef(var4.get(var4.position() + 2) / var2, var4.get(var4.position() + 3) / var3, 1.0F);
      }
   }
}
