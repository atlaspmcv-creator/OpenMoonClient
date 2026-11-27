package org.lwjgl.util.glu.tessellation;

class n extends m {
   m.c[] bFG;
   m.b[] bFH;
   int size = 0;
   int ck = 32;
   int bFI;
   boolean initialized;
   m.a bFJ;

   n(m.a var1) {
      this.bFG = new m.c[33];

      for (int var2 = 0; var2 < this.bFG.length; var2++) {
         this.bFG[var2] = new m.c();
      }

      this.bFH = new m.b[33];

      for (int var3 = 0; var3 < this.bFH.length; var3++) {
         this.bFH[var3] = new m.b();
      }

      this.initialized = false;
      this.bFI = 0;
      this.bFJ = var1;
      this.bFG[1].bFF = 1;
      this.bFH[1].bEo = null;
   }

   @Override
   void aTZ() {
      this.bFH = null;
      this.bFG = null;
   }

   void lN(int var1) {
      m.c[] var2 = this.bFG;
      m.b[] var3 = this.bFH;
      int var4 = var2[var1].bFF;

      while (true) {
         int var6 = var1 << 1;
         if (var6 < this.size && a(this.bFJ, var3[var2[var6 + 1].bFF].bEo, var3[var2[var6].bFF].bEo)) {
            var6++;
         }

         assert var6 <= this.ck;
         int var5 = var2[var6].bFF;
         if (var6 > this.size || a(this.bFJ, var3[var4].bEo, var3[var5].bEo)) {
            var2[var1].bFF = var4;
            var3[var4].bFE = var1;
            return;
         }

         var2[var1].bFF = var5;
         var3[var5].bFE = var1;
         var1 = var6;
      }
   }

   void lO(int var1) {
      m.c[] var2 = this.bFG;
      m.b[] var3 = this.bFH;
      int var4 = var2[var1].bFF;

      while (true) {
         int var6 = var1 >> 1;
         int var5 = var2[var6].bFF;
         if (var6 == 0 || a(this.bFJ, var3[var5].bEo, var3[var4].bEo)) {
            var2[var1].bFF = var4;
            var3[var4].bFE = var1;
            return;
         }

         var2[var1].bFF = var5;
         var3[var5].bFE = var1;
         var1 = var6;
      }
   }

   @Override
   boolean aUa() {
      for (int var1 = this.size; var1 >= 1; var1--) {
         this.lN(var1);
      }

      this.initialized = true;
      return true;
   }

   @Override
   int U(Object var1) {
      int var2 = ++this.size;
      if (var2 * 2 > this.ck) {
         m.c[] var4 = this.bFG;
         m.b[] var5 = this.bFH;
         this.ck <<= 1;
         m.c[] var6 = new m.c[this.ck + 1];
         System.arraycopy(this.bFG, 0, var6, 0, this.bFG.length);

         for (int var7 = this.bFG.length; var7 < var6.length; var7++) {
            var6[var7] = new m.c();
         }

         this.bFG = var6;
         if (this.bFG == null) {
            this.bFG = var4;
            return Integer.MAX_VALUE;
         }

         m.b[] var9 = new m.b[this.ck + 1];
         System.arraycopy(this.bFH, 0, var9, 0, this.bFH.length);

         for (int var8 = this.bFH.length; var8 < var9.length; var8++) {
            var9[var8] = new m.b();
         }

         this.bFH = var9;
         if (this.bFH == null) {
            this.bFH = var5;
            return Integer.MAX_VALUE;
         }
      }

      int var3;
      if (this.bFI == 0) {
         var3 = var2;
      } else {
         var3 = this.bFI;
         this.bFI = this.bFH[var3].bFE;
      }

      this.bFG[var2].bFF = var3;
      this.bFH[var3].bFE = var2;
      this.bFH[var3].bEo = var1;
      if (this.initialized) {
         this.lO(var2);
      }

      assert var3 != Integer.MAX_VALUE;
      return var3;
   }

   @Override
   Object aUb() {
      m.c[] var1 = this.bFG;
      m.b[] var2 = this.bFH;
      int var3 = var1[1].bFF;
      Object var4 = var2[var3].bEo;
      if (this.size > 0) {
         var1[1].bFF = var1[this.size].bFF;
         var2[var1[1].bFF].bFE = 1;
         var2[var3].bEo = null;
         var2[var3].bFE = this.bFI;
         this.bFI = var3;
         if (--this.size > 0) {
            this.lN(1);
         }
      }

      return var4;
   }

   @Override
   void lM(int var1) {
      m.c[] var2 = this.bFG;
      m.b[] var3 = this.bFH;
      assert var1 >= 1 && var1 <= this.ck && var3[var1].bEo != null;
      int var4 = var3[var1].bFE;
      var2[var4].bFF = var2[this.size].bFF;
      var3[var2[var4].bFF].bFE = var4;
      if (var4 <= --this.size) {
         if (var4 > 1 && !a(this.bFJ, var3[var2[var4 >> 1].bFF].bEo, var3[var2[var4].bFF].bEo)) {
            this.lO(var4);
         } else {
            this.lN(var4);
         }
      }

      var3[var1].bEo = null;
      var3[var1].bFE = this.bFI;
      this.bFI = var1;
   }

   @Override
   Object aUc() {
      return this.bFH[this.bFG[1].bFF].bEo;
   }

   @Override
   boolean aUd() {
      return this.size == 0;
   }
}
