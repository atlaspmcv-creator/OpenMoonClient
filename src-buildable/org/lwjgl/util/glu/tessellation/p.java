package org.lwjgl.util.glu.tessellation;

class p {
   private static final boolean bFQ = false;
   private static final p.b bFR = new p.b();
   private static final p.c bFS = new p.c();
   private static final p.d bFT = new p.d();
   private static final int bFU = 2;

   private p() {
   }

   public static void a(h var0, g var1) {
      var0.bEX = null;

      for (org.lwjgl.util.glu.tessellation.e var2 = var1.bEG.bEr; var2 != var1.bEG; var2 = var2.bEr) {
         var2.bEv = false;
      }

      for (org.lwjgl.util.glu.tessellation.e var3 = var1.bEG.bEr; var3 != var1.bEG; var3 = var3.bEr) {
         if (var3.bEg && !var3.bEv) {
            a(var0, var3);
            assert var3.bEv;
         }
      }

      if (var0.bEX != null) {
         b(var0, var0.bEX);
         var0.bEX = null;
      }
   }

   static void a(h var0, org.lwjgl.util.glu.tessellation.e var1) {
      f var2 = var1.bEt;
      p.a var3 = new p.a();
      var3.bFW = 1L;
      var3.bFX = var2;
      var3.bFY = bFT;
      if (!var0.bEV) {
         p.a var4 = h(var2);
         if (var4.bFW > var3.bFW) {
            var3 = var4;
         }

         var4 = h(var2.bEz);
         if (var4.bFW > var3.bFW) {
            var3 = var4;
         }

         var4 = h(var2.bEy.bEx);
         if (var4.bFW > var3.bFW) {
            var3 = var4;
         }

         var4 = i(var2);
         if (var4.bFW > var3.bFW) {
            var3 = var4;
         }

         var4 = i(var2.bEz);
         if (var4.bFW > var3.bFW) {
            var3 = var4;
         }

         var4 = i(var2.bEy.bEx);
         if (var4.bFW > var3.bFW) {
            var3 = var4;
         }
      }

      var3.bFY.a(var0, var3.bFX, var3.bFW);
   }

   private static boolean b(org.lwjgl.util.glu.tessellation.e var0) {
      return !var0.bEg || var0.bEv;
   }

   private static org.lwjgl.util.glu.tessellation.e b(org.lwjgl.util.glu.tessellation.e var0, org.lwjgl.util.glu.tessellation.e var1) {
      var0.bEu = var1;
      var0.bEv = true;
      return var0;
   }

   private static void c(org.lwjgl.util.glu.tessellation.e var0) {
      while (var0 != null) {
         var0.bEv = false;
         var0 = var0.bEu;
      }
   }

   static p.a h(f var0) {
      p.a var1 = new p.a(0L, null, bFR);
      org.lwjgl.util.glu.tessellation.e var2 = null;

      for (f var3 = var0; !b(var3.bEB); var3 = var3.bEy) {
         var2 = b(var3.bEB, var2);
         var1.bFW++;
      }

      f var4;
      for (var4 = var0; !b(var4.bEx.bEB); var4 = var4.bEx.bEz) {
         var2 = b(var4.bEx.bEB, var2);
         var1.bFW++;
      }

      var1.bFX = var4;
      c(var2);
      return var1;
   }

   private static boolean al(long var0) {
      return (var0 & 1L) == 0L;
   }

   static p.a i(f var0) {
      p.a var1 = new p.a(0L, null, bFS);
      long var2 = 0L;
      long var4 = 0L;
      org.lwjgl.util.glu.tessellation.e var6 = null;

      f var7;
      for (var7 = var0; !b(var7.bEB); var7 = var7.bEy) {
         var6 = b(var7.bEB, var6);
         var4++;
         var7 = var7.bEz.bEx;
         if (b(var7.bEB)) {
            break;
         }

         var6 = b(var7.bEB, var6);
         var4++;
      }

      f var8 = var7;

      for (var7 = var0; !b(var7.bEx.bEB); var7 = var7.bEx.bEy.bEx) {
         var6 = b(var7.bEx.bEB, var6);
         var2++;
         var7 = var7.bEx.bEz;
         if (b(var7.bEx.bEB)) {
            break;
         }

         var6 = b(var7.bEx.bEB, var6);
         var2++;
      }

      f var9 = var7;
      var1.bFW = var4 + var2;
      if (al(var4)) {
         var1.bFX = var8.bEx;
      } else if (al(var2)) {
         var1.bFX = var9;
      } else {
         var1.bFW--;
         var1.bFX = var9.bEy;
      }

      c(var6);
      return var1;
   }

   static void b(h var0, org.lwjgl.util.glu.tessellation.e var1) {
      int var4 = -1;
      var0.lK(4);

      while (var1 != null) {
         f var2 = var1.bEt;

         do {
            if (var0.bEV) {
               int var3 = !var2.bEx.bEB.bEg ? 1 : 0;
               if (var4 != var3) {
                  var4 = var3;
                  var0.eP(var4 != 0);
               }
            }

            var0.T(var2.bEA.bEk);
            var2 = var2.bEz;
         } while (var2 != var1.bEt);

         var1 = var1.bEu;
      }

      var0.aTX();
   }

   public static void b(h var0, g var1) {
      for (org.lwjgl.util.glu.tessellation.e var2 = var1.bEG.bEr; var2 != var1.bEG; var2 = var2.bEr) {
         if (var2.bEg) {
            var0.lK(2);
            f var3 = var2.bEt;

            do {
               var0.T(var3.bEA.bEk);
               var3 = var3.bEz;
            } while (var3 != var2.bEt);

            var0.aTX();
         }
      }
   }

   static int a(h var0, double[] var1, boolean var2) {
      org.lwjgl.util.glu.tessellation.b[] var3 = var0.bFa;
      int var4 = var0.bEZ;
      double[] var20 = new double[3];
      byte var21 = 0;
      if (!var2) {
         var1[0] = var1[1] = var1[2] = 0.0;
      }

      int var5 = 1;
      double var8 = var3[var5].bEj[0] - var3[0].bEj[0];
      double var10 = var3[var5].bEj[1] - var3[0].bEj[1];
      double var12 = var3[var5].bEj[2] - var3[0].bEj[2];

      while (++var5 < var4) {
         double var14 = var8;
         double var16 = var10;
         double var18 = var12;
         var8 = var3[var5].bEj[0] - var3[0].bEj[0];
         var10 = var3[var5].bEj[1] - var3[0].bEj[1];
         var12 = var3[var5].bEj[2] - var3[0].bEj[2];
         var20[0] = var16 * var12 - var18 * var10;
         var20[1] = var18 * var8 - var14 * var12;
         var20[2] = var14 * var10 - var16 * var8;
         double var6 = var20[0] * var1[0] + var20[1] * var1[1] + var20[2] * var1[2];
         if (!var2) {
            if (var6 >= 0.0) {
               var1[0] += var20[0];
               var1[1] += var20[1];
               var1[2] += var20[2];
            } else {
               var1[0] -= var20[0];
               var1[1] -= var20[1];
               var1[2] -= var20[2];
            }
         } else if (var6 != 0.0) {
            if (var6 > 0.0) {
               if (var21 < 0) {
                  return 2;
               }

               var21 = 1;
            } else {
               if (var21 > 0) {
                  return 2;
               }

               var21 = -1;
            }
         }
      }

      return var21;
   }

   public static boolean c(h var0) {
      org.lwjgl.util.glu.tessellation.b[] var1 = var0.bFa;
      int var2 = var0.bEZ;
      double[] var4 = new double[3];
      if (var0.bEZ < 3) {
         return true;
      }

      var4[0] = var0.bEM[0];
      var4[1] = var0.bEM[1];
      var4[2] = var0.bEM[2];
      if (var4[0] == 0.0 && var4[1] == 0.0 && var4[2] == 0.0) {
         a(var0, var4, false);
      }

      int var5 = a(var0, var4, true);
      return var5 == 2 ? false : var5 == 0;
   }

   private static class a {
      long bFW;
      f bFX;
      p.e bFY;

      private a() {
      }

      private a(long var1, f var3, p.e var4) {
         this.bFW = var1;
         this.bFX = var3;
         this.bFY = var4;
      }
   }

   private static class b implements p.e {
      @Override
      public void a(h var1, f var2, long var3) {
         var1.lK(6);
         var1.T(var2.bEA.bEk);
         var1.T(var2.bEx.bEA.bEk);

         while (!p.b(var2.bEB)) {
            var2.bEB.bEv = true;
            var3--;
            var2 = var2.bEy;
            var1.T(var2.bEx.bEA.bEk);
         }

         assert var3 == 0L;
         var1.aTX();
      }
   }

   private static class c implements p.e {
      @Override
      public void a(h var1, f var2, long var3) {
         var1.lK(5);
         var1.T(var2.bEA.bEk);
         var1.T(var2.bEx.bEA.bEk);

         while (!p.b(var2.bEB)) {
            var2.bEB.bEv = true;
            var3--;
            var2 = var2.bEz.bEx;
            var1.T(var2.bEA.bEk);
            if (p.b(var2.bEB)) {
               break;
            }

            var2.bEB.bEv = true;
            var3--;
            var2 = var2.bEy;
            var1.T(var2.bEx.bEA.bEk);
         }

         assert var3 == 0L;
         var1.aTX();
      }
   }

   private static class d implements p.e {
      @Override
      public void a(h var1, f var2, long var3) {
         assert var3 == 1L;
         var1.bEX = p.b(var2.bEB, var1.bEX);
      }
   }

   private interface e {
      void a(h var1, f var2, long var3);
   }
}
