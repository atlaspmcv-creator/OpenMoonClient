package org.lwjgl.util;

class b {
   static int d(int[] var0, int var1, int var2) {
      int var3 = 0;
      int var4 = var1 - 1;

      while (var3 <= var4) {
         int var5 = var3 + var4 >>> 1;
         int var6 = var0[var5];
         if (var6 < var2) {
            var3 = var5 + 1;
         } else {
            if (var6 <= var2) {
               return var5;
            }

            var4 = var5 - 1;
         }
      }

      return ~var3;
   }

   static int a(long[] var0, int var1, long var2) {
      int var4 = 0;
      int var5 = var1 - 1;

      while (var4 <= var5) {
         int var6 = var4 + var5 >>> 1;
         long var7 = var0[var6];
         if (var7 < var2) {
            var4 = var6 + 1;
         } else {
            if (var7 <= var2) {
               return var6;
            }

            var5 = var6 - 1;
         }
      }

      return ~var4;
   }
}
