package org.lwjgl.util.glu.tessellation;

class l {
   static boolean bFy;
   static double bFz;
   static double bFA;
   private static final boolean bFB = false;

   private l() {
   }

   private static double a(double[] var0, double[] var1) {
      return var0[0] * var1[0] + var0[1] * var1[1] + var0[2] * var1[2];
   }

   static void d(double[] var0) {
      double var1 = var0[0] * var0[0] + var0[1] * var0[1] + var0[2] * var0[2];
      assert var1 > 0.0;
      var1 = Math.sqrt(var1);
      var0[0] /= var1;
      var0[1] /= var1;
      var0[2] /= var1;
   }

   static int e(double[] var0) {
      byte var1 = 0;
      if (Math.abs(var0[1]) > Math.abs(var0[0])) {
         var1 = 1;
      }

      if (Math.abs(var0[2]) > Math.abs(var0[var1])) {
         var1 = 2;
      }

      return var1;
   }

   static void a(h var0, double[] var1) {
      i var18 = var0.bEL.bEF;
      double[] var11 = new double[3];
      double[] var12 = new double[3];
      i[] var17 = new i[3];
      i[] var16 = new i[3];
      double[] var13 = new double[3];
      double[] var14 = new double[3];
      double[] var15 = new double[3];
      var11[0] = var11[1] = var11[2] = -2.0E150;
      var12[0] = var12[1] = var12[2] = 2.0E150;

      for (i var2 = var18.bFr; var2 != var18; var2 = var2.bFr) {
         for (int var19 = 0; var19 < 3; var19++) {
            double var5 = var2.bEj[var19];
            if (var5 < var12[var19]) {
               var12[var19] = var5;
               var17[var19] = var2;
            }

            if (var5 > var11[var19]) {
               var11[var19] = var5;
               var16[var19] = var2;
            }
         }
      }

      byte var21 = 0;
      if (var11[1] - var12[1] > var11[0] - var12[0]) {
         var21 = 1;
      }

      if (var11[2] - var12[2] > var11[var21] - var12[var21]) {
         var21 = 2;
      }

      if (var12[var21] >= var11[var21]) {
         var1[0] = 0.0;
         var1[1] = 0.0;
         var1[2] = 1.0;
      } else {
         double var9 = 0.0;
         i var3 = var17[var21];
         i var4 = var16[var21];
         var13[0] = var3.bEj[0] - var4.bEj[0];
         var13[1] = var3.bEj[1] - var4.bEj[1];
         var13[2] = var3.bEj[2] - var4.bEj[2];

         for (i var20 = var18.bFr; var20 != var18; var20 = var20.bFr) {
            var14[0] = var20.bEj[0] - var4.bEj[0];
            var14[1] = var20.bEj[1] - var4.bEj[1];
            var14[2] = var20.bEj[2] - var4.bEj[2];
            var15[0] = var13[1] * var14[2] - var13[2] * var14[1];
            var15[1] = var13[2] * var14[0] - var13[0] * var14[2];
            var15[2] = var13[0] * var14[1] - var13[1] * var14[0];
            double var7 = var15[0] * var15[0] + var15[1] * var15[1] + var15[2] * var15[2];
            if (var7 > var9) {
               var9 = var7;
               var1[0] = var15[0];
               var1[1] = var15[1];
               var1[2] = var15[2];
            }
         }

         if (var9 <= 0.0) {
            var1[0] = var1[1] = var1[2] = 0.0;
            var1[e(var13)] = 1.0;
         }
      }
   }

   static void a(h var0) {
      e var4 = var0.bEL.bEG;
      i var6 = var0.bEL.bEF;
      double var1 = 0.0;

      for (e var3 = var4.bEr; var3 != var4; var3 = var3.bEr) {
         f var7 = var3.bEt;
         if (var7.bED > 0) {
            while (true) {
               var1 += (var7.bEA.bFt - var7.bEx.bEA.bFt) * (var7.bEA.bFu + var7.bEx.bEA.bFu);
               var7 = var7.bEz;
               if (var7 == var3.bEt) {
                  break;
               }
            }
         }
      }

      if (var1 < 0.0) {
         for (i var5 = var6.bFr; var5 != var6; var5 = var5.bFr) {
            var5.bFu = -var5.bFu;
         }

         var0.bEO[0] = -var0.bEO[0];
         var0.bEO[1] = -var0.bEO[1];
         var0.bEO[2] = -var0.bEO[2];
      }
   }

   public static void b(h var0) {
      i var2 = var0.bEL.bEF;
      double[] var5 = new double[3];
      boolean var9 = false;
      var5[0] = var0.bEM[0];
      var5[1] = var0.bEM[1];
      var5[2] = var0.bEM[2];
      if (var5[0] == 0.0 && var5[1] == 0.0 && var5[2] == 0.0) {
         a(var0, var5);
         var9 = true;
      }

      double[] var6 = var0.bEN;
      double[] var7 = var0.bEO;
      int var8 = e(var5);
      var6[var8] = 0.0;
      var6[(var8 + 1) % 3] = bFz;
      var6[(var8 + 2) % 3] = bFA;
      var7[var8] = 0.0;
      var7[(var8 + 1) % 3] = var5[var8] > 0.0 ? -bFA : bFA;
      var7[(var8 + 2) % 3] = var5[var8] > 0.0 ? bFz : -bFz;

      for (i var1 = var2.bFr; var1 != var2; var1 = var1.bFr) {
         var1.bFt = a(var1.bEj, var6);
         var1.bFu = a(var1.bEj, var7);
      }

      if (var9) {
         a(var0);
      }
   }

   static {
      if (bFy) {
         bFz = 0.5094153956495538;
         bFA = 0.8605207462201063;
      } else {
         bFz = 1.0;
         bFA = 0.0;
      }
   }
}
