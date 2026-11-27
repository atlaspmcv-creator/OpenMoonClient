package org.lwjgl.util.glu.tessellation;

class o extends m {
   n bFL;
   Object[] bsh;
   int[] bFM;
   int size;
   int ck;
   boolean initialized;
   m.a bFJ;

   o(m.a var1) {
      this.bFL = new n(var1);
      this.bsh = new Object[32];
      this.size = 0;
      this.ck = 32;
      this.initialized = false;
      this.bFJ = var1;
   }

   @Override
   void aTZ() {
      if (this.bFL != null) {
         this.bFL.aTZ();
      }

      this.bFM = null;
      this.bsh = null;
   }

   private static boolean b(m.a var0, Object var1, Object var2) {
      return !n.a(var0, var2, var1);
   }

   private static boolean c(m.a var0, Object var1, Object var2) {
      return !n.a(var0, var1, var2);
   }

   private static void e(int[] var0, int var1, int var2) {
      int var3 = var0[var1];
      var0[var1] = var0[var2];
      var0[var2] = var3;
   }

   @Override
   boolean aUa() {
      o.a[] var6 = new o.a[50];

      for (int var7 = 0; var7 < var6.length; var7++) {
         var6[var7] = new o.a();
      }

      int var17 = 0;
      int var8 = 2016473283;
      this.bFM = new int[this.size + 1];
      int var1 = 0;
      int var2 = this.size - 1;
      int var5 = 0;

      for (int var3 = var1; var3 <= var2; var3++) {
         this.bFM[var3] = var5++;
      }

      var6[var17].bFO = var1;
      var6[var17].bFP = var2;
      var17++;

      while (--var17 >= 0) {
         var1 = var6[var17].bFO;
         var2 = var6[var17].bFP;

         label46:
         while (var2 > var1 + 10) {
            var8 = Math.abs(var8 * 1539415821 + 1);
            int var11 = var1 + var8 % (var2 - var1 + 1);
            var5 = this.bFM[var11];
            this.bFM[var11] = this.bFM[var1];
            this.bFM[var1] = var5;
            var11 = var1 - 1;
            int var4 = var2 + 1;

            while (!c(this.bFJ, this.bsh[this.bFM[++var11]], this.bsh[var5])) {
               while (b(this.bFJ, this.bsh[this.bFM[--var4]], this.bsh[var5])) {
               }

               e(this.bFM, var11, var4);
               if (var11 >= var4) {
                  e(this.bFM, var11, var4);
                  if (var11 - var1 < var2 - var4) {
                     var6[var17].bFO = var4 + 1;
                     var6[var17].bFP = var2;
                     var17++;
                     var2 = var11 - 1;
                  } else {
                     var6[var17].bFO = var1;
                     var6[var17].bFP = var11 - 1;
                     var17++;
                     var1 = var4 + 1;
                  }
                  continue label46;
               }
            }
            break;
         }

         for (int var13 = var1 + 1; var13 <= var2; var13++) {
            var5 = this.bFM[var13];

            int var14;
            for (var14 = var13; var14 > var1 && b(this.bFJ, this.bsh[this.bFM[var14 - 1]], this.bsh[var5]); var14--) {
               this.bFM[var14] = this.bFM[var14 - 1];
            }

            this.bFM[var14] = var5;
         }
      }

      this.ck = this.size;
      this.initialized = true;
      this.bFL.aUa();
      return true;
   }

   @Override
   int U(Object var1) {
      if (this.initialized) {
         return this.bFL.U(var1);
      }

      int var2 = this.size;
      if (++this.size >= this.ck) {
         Object[] var3 = this.bsh;
         this.ck <<= 1;
         Object[] var4 = new Object[this.ck];
         System.arraycopy(this.bsh, 0, var4, 0, this.bsh.length);
         this.bsh = var4;
         if (this.bsh == null) {
            this.bsh = var3;
            return Integer.MAX_VALUE;
         }
      }

      assert var2 != Integer.MAX_VALUE;
      this.bsh[var2] = var1;
      return -(var2 + 1);
   }

   @Override
   Object aUb() {
      if (this.size == 0) {
         return this.bFL.aUb();
      }

      Object var1 = this.bsh[this.bFM[this.size - 1]];
      if (!this.bFL.aUd()) {
         Object var2 = this.bFL.aUc();
         if (a(this.bFJ, var2, var1)) {
            return this.bFL.aUb();
         }
      }

      do {
         this.size--;
      } while (this.size > 0 && this.bsh[this.bFM[this.size - 1]] == null);

      return var1;
   }

   @Override
   Object aUc() {
      if (this.size == 0) {
         return this.bFL.aUc();
      }

      Object var1 = this.bsh[this.bFM[this.size - 1]];
      if (!this.bFL.aUd()) {
         Object var2 = this.bFL.aUc();
         if (n.a(this.bFJ, var2, var1)) {
            return var2;
         }
      }

      return var1;
   }

   @Override
   boolean aUd() {
      return this.size == 0 && this.bFL.aUd();
   }

   @Override
   void lM(int var1) {
      if (var1 >= 0) {
         this.bFL.lM(var1);
      } else {
         var1 = -(var1 + 1);
         assert var1 < this.ck && this.bsh[var1] != null;
         this.bsh[var1] = null;

         while (this.size > 0 && this.bsh[this.bFM[this.size - 1]] == null) {
            this.size--;
         }
      }
   }

   private static class a {
      int bFO;
      int bFP;
   }
}
