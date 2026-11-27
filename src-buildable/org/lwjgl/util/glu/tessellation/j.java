package org.lwjgl.util.glu.tessellation;

class j {
   private j() {
   }

   static double a(i var0, i var1, i var2) {
      assert b(var0, var1) && b(var1, var2);
      double var3 = var1.bFt - var0.bFt;
      double var5 = var2.bFt - var1.bFt;
      if (!(var3 + var5 > 0.0)) {
         return 0.0;
      } else {
         return var3 < var5
            ? var1.bFu - var0.bFu + (var0.bFu - var2.bFu) * (var3 / (var3 + var5))
            : var1.bFu - var2.bFu + (var2.bFu - var0.bFu) * (var5 / (var3 + var5));
      }
   }

   static double b(i var0, i var1, i var2) {
      assert b(var0, var1) && b(var1, var2);
      double var3 = var1.bFt - var0.bFt;
      double var5 = var2.bFt - var1.bFt;
      return var3 + var5 > 0.0 ? (var1.bFu - var2.bFu) * var3 + (var1.bFu - var0.bFu) * var5 : 0.0;
   }

   static double c(i var0, i var1, i var2) {
      assert c(var0, var1) && c(var1, var2);
      double var3 = var1.bFu - var0.bFu;
      double var5 = var2.bFu - var1.bFu;
      if (!(var3 + var5 > 0.0)) {
         return 0.0;
      } else {
         return var3 < var5
            ? var1.bFt - var0.bFt + (var0.bFt - var2.bFt) * (var3 / (var3 + var5))
            : var1.bFt - var2.bFt + (var2.bFt - var0.bFt) * (var5 / (var3 + var5));
      }
   }

   static double d(i var0, i var1, i var2) {
      assert c(var0, var1) && c(var1, var2);
      double var3 = var1.bFu - var0.bFu;
      double var5 = var2.bFu - var1.bFu;
      return var3 + var5 > 0.0 ? (var1.bFt - var2.bFt) * var3 + (var1.bFt - var0.bFt) * var5 : 0.0;
   }

   static boolean e(i var0, i var1, i var2) {
      return var0.bFt * (var1.bFu - var2.bFu) + var1.bFt * (var2.bFu - var0.bFu) + var2.bFt * (var0.bFu - var1.bFu) >= 0.0;
   }

   static double i(double var0, double var2, double var4, double var6) {
      var0 = var0 < 0.0 ? 0.0 : var0;
      var4 = var4 < 0.0 ? 0.0 : var4;
      if (var0 <= var4) {
         return var4 == 0.0 ? (var2 + var6) / 2.0 : var2 + (var6 - var2) * (var0 / (var0 + var4));
      } else {
         return var6 + (var2 - var6) * (var4 / (var0 + var4));
      }
   }

   static void a(i var0, i var1, i var2, i var3, i var4) {
      if (!b(var0, var1)) {
         i var9 = var0;
         var0 = var1;
         var1 = var9;
      }

      if (!b(var2, var3)) {
         i var16 = var2;
         var2 = var3;
         var3 = var16;
      }

      if (!b(var0, var2)) {
         i var17 = var0;
         var0 = var2;
         var2 = var17;
         var17 = var1;
         var1 = var3;
         var3 = var17;
      }

      if (!b(var2, var1)) {
         var4.bFt = (var2.bFt + var1.bFt) / 2.0;
      } else if (b(var1, var3)) {
         double var5 = a(var0, var2, var1);
         double var7 = a(var2, var1, var3);
         if (var5 + var7 < 0.0) {
            var5 = -var5;
            var7 = -var7;
         }

         var4.bFt = i(var5, var2.bFt, var7, var1.bFt);
      } else {
         double var10 = b(var0, var2, var1);
         double var13 = -b(var0, var3, var1);
         if (var10 + var13 < 0.0) {
            var10 = -var10;
            var13 = -var13;
         }

         var4.bFt = i(var10, var2.bFt, var13, var3.bFt);
      }

      if (!c(var0, var1)) {
         i var19 = var0;
         var0 = var1;
         var1 = var19;
      }

      if (!c(var2, var3)) {
         i var20 = var2;
         var2 = var3;
         var3 = var20;
      }

      if (!c(var0, var2)) {
         i var21 = var2;
         var2 = var0;
         var0 = var21;
         var21 = var3;
         var3 = var1;
         var1 = var21;
      }

      if (!c(var2, var1)) {
         var4.bFu = (var2.bFu + var1.bFu) / 2.0;
      } else if (c(var1, var3)) {
         double var11 = c(var0, var2, var1);
         double var14 = c(var2, var1, var3);
         if (var11 + var14 < 0.0) {
            var11 = -var11;
            var14 = -var14;
         }

         var4.bFu = i(var11, var2.bFu, var14, var1.bFu);
      } else {
         double var12 = d(var0, var2, var1);
         double var15 = -d(var0, var3, var1);
         if (var12 + var15 < 0.0) {
            var12 = -var12;
            var15 = -var15;
         }

         var4.bFu = i(var12, var2.bFu, var15, var3.bFu);
      }
   }

   static boolean a(i var0, i var1) {
      return var0.bFt == var1.bFt && var0.bFu == var1.bFu;
   }

   static boolean b(i var0, i var1) {
      return var0.bFt < var1.bFt || var0.bFt == var1.bFt && var0.bFu <= var1.bFu;
   }

   static boolean c(i var0, i var1) {
      return var0.bFu < var1.bFu || var0.bFu == var1.bFu && var0.bFt <= var1.bFt;
   }

   static boolean a(f var0) {
      return b(var0.bEx.bEA, var0.bEA);
   }

   static boolean b(f var0) {
      return b(var0.bEA, var0.bEx.bEA);
   }

   static double d(i var0, i var1) {
      return Math.abs(var0.bFt - var1.bFt) + Math.abs(var0.bFu - var1.bFu);
   }
}
