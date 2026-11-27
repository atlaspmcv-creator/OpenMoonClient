package org.lwjgl.util.glu;

public class n {
   protected static int cN(int var0, int var1) {
      return var0 % var1 == 0 ? var0 / var1 : var0 / var1 + 1;
   }

   protected static float[] l(float[] var0) {
      float var1 = (float)Math.sqrt(var0[0] * var0[0] + var0[1] * var0[1] + var0[2] * var0[2]);
      if (var1 == 0.0) {
         return var0;
      }

      var1 = 1.0F / var1;
      var0[0] *= var1;
      var0[1] *= var1;
      var0[2] *= var1;
      return var0;
   }

   protected static void d(float[] var0, float[] var1, float[] var2) {
      var2[0] = var0[1] * var1[2] - var0[2] * var1[1];
      var2[1] = var0[2] * var1[0] - var0[0] * var1[2];
      var2[2] = var0[0] * var1[1] - var0[1] * var1[0];
   }

   protected static int lG(int var0) {
      switch (var0) {
         case 6400:
         case 6401:
         case 6402:
         case 6403:
         case 6404:
         case 6405:
         case 6406:
         case 6409:
            return 1;
         case 6407:
         case 32992:
            return 3;
         case 6408:
         case 32993:
            return 4;
         case 6410:
            return 2;
         default:
            return -1;
      }
   }

   protected static int lH(int var0) {
      byte var1 = 1;
      if (var0 == 0) {
         return -1;
      }

      while (var0 != 1) {
         if (var0 == 3) {
            return var1 << 2;
         }

         var0 >>= 1;
         var1 <<= 1;
      }

      return var1;
   }

   protected static int cO(int var0, int var1) {
      byte var2 = switch (var0) {
         case 6400, 6401, 6402, 6403, 6404, 6405, 6406, 6409 -> 1;
         case 6407, 32992 -> 3;
         case 6408, 32993 -> 4;
         case 6410 -> 2;
         default -> 0;
      };

      return var2 * switch (var1) {
         case 5120, 5121, 6656 -> 1;
         case 5122, 5123 -> 2;
         case 5124, 5125, 5126 -> 4;
         default -> 0;
      };
   }
}
