package org.lwjgl.util.glu.tessellation;

class k {
   private k() {
   }

   static f c(f var0) {
      f var1 = new f(true);
      f var2 = new f(false);
      if (!var0.bEE) {
         var0 = var0.bEx;
      }

      f var3 = var0.bEx.bEw;
      var2.bEw = var3;
      var3.bEx.bEw = var1;
      var1.bEw = var0;
      var0.bEx.bEw = var2;
      var1.bEx = var2;
      var1.bEy = var1;
      var1.bEz = var2;
      var1.bEA = null;
      var1.bEB = null;
      var1.bED = 0;
      var1.bEC = null;
      var2.bEx = var1;
      var2.bEy = var2;
      var2.bEz = var1;
      var2.bEA = null;
      var2.bEB = null;
      var2.bED = 0;
      var2.bEC = null;
      return var1;
   }

   static void a(f var0, f var1) {
      f var2 = var0.bEy;
      f var3 = var1.bEy;
      var2.bEx.bEz = var1;
      var3.bEx.bEz = var0;
      var0.bEy = var3;
      var1.bEy = var2;
   }

   static void a(i var0, f var1, i var2) {
      assert var0 != null;
      i var4 = var2.bFs;
      var0.bFs = var4;
      var4.bFr = var0;
      var0.bFr = var2;
      var2.bFs = var0;
      var0.bEt = var1;
      var0.bEk = null;
      f var3 = var1;

      do {
         var3.bEA = var0;
         var3 = var3.bEy;
      } while (var3 != var1);
   }

   static void a(e var0, f var1, e var2) {
      assert var0 != null;
      e var4 = var2.bEs;
      var0.bEs = var4;
      var4.bEr = var0;
      var0.bEr = var2;
      var2.bEs = var0;
      var0.bEt = var1;
      var0.bEk = null;
      var0.bEu = null;
      var0.bEv = false;
      var0.bEg = var2.bEg;
      f var3 = var1;

      do {
         var3.bEB = var0;
         var3 = var3.bEz;
      } while (var3 != var1);
   }

   static void d(f var0) {
      if (!var0.bEE) {
         var0 = var0.bEx;
      }

      f var2 = var0.bEw;
      f var1 = var0.bEx.bEw;
      var2.bEx.bEw = var1;
      var1.bEx.bEw = var2;
   }

   static void e(i var0, i var1) {
      f var3 = var0.bEt;
      f var2 = var3;

      do {
         var2.bEA = var1;
         var2 = var2.bEy;
      } while (var2 != var3);

      i var4 = var0.bFs;
      i var5 = var0.bFr;
      var5.bFs = var4;
      var4.bFr = var5;
   }

   static void a(e var0, e var1) {
      f var3 = var0.bEt;
      f var2 = var3;

      do {
         var2.bEB = var1;
         var2 = var2.bEz;
      } while (var2 != var3);

      e var4 = var0.bEs;
      e var5 = var0.bEr;
      var5.bEs = var4;
      var4.bEr = var5;
   }

   public static f a(g var0) {
      i var1 = new i();
      i var2 = new i();
      e var3 = new e();
      f var4 = c(var0.bEH);
      if (var4 == null) {
         return null;
      }

      a(var1, var4, var0.bEF);
      a(var2, var4.bEx, var0.bEF);
      a(var3, var4, var0.bEG);
      return var4;
   }

   public static boolean b(f var0, f var1) {
      boolean var2 = false;
      boolean var3 = false;
      if (var0 == var1) {
         return true;
      }

      if (var1.bEA != var0.bEA) {
         var3 = true;
         e(var1.bEA, var0.bEA);
      }

      if (var1.bEB != var0.bEB) {
         var2 = true;
         a(var1.bEB, var0.bEB);
      }

      a(var1, var0);
      if (!var3) {
         i var4 = new i();
         a(var4, var1, var0.bEA);
         var0.bEA.bEt = var0;
      }

      if (!var2) {
         e var5 = new e();
         a(var5, var1, var0.bEB);
         var0.bEB.bEt = var0;
      }

      return true;
   }

   static boolean e(f var0) {
      f var1 = var0.bEx;
      boolean var2 = false;
      if (var0.bEB != var0.bEx.bEB) {
         var2 = true;
         a(var0.bEB, var0.bEx.bEB);
      }

      if (var0.bEy == var0) {
         e(var0.bEA, null);
      } else {
         var0.bEx.bEB.bEt = var0.bEx.bEz;
         var0.bEA.bEt = var0.bEy;
         a(var0, var0.bEx.bEz);
         if (!var2) {
            e var3 = new e();
            a(var3, var0, var0.bEB);
         }
      }

      if (var1.bEy == var1) {
         e(var1.bEA, null);
         a(var1.bEB, null);
      } else {
         var0.bEB.bEt = var1.bEx.bEz;
         var1.bEA.bEt = var1.bEy;
         a(var1, var1.bEx.bEz);
      }

      d(var0);
      return true;
   }

   static f f(f var0) {
      f var2 = c(var0);
      f var1 = var2.bEx;
      a(var2, var0.bEz);
      var2.bEA = var0.bEx.bEA;
      i var3 = new i();
      a(var3, var1, var2.bEA);
      var2.bEB = var1.bEB = var0.bEB;
      return var2;
   }

   public static f g(f var0) {
      f var2 = f(var0);
      f var1 = var2.bEx;
      a(var0.bEx, var0.bEx.bEx.bEz);
      a(var0.bEx, var1);
      var0.bEx.bEA = var1.bEA;
      var1.bEx.bEA.bEt = var1.bEx;
      var1.bEx.bEB = var0.bEx.bEB;
      var1.bED = var0.bED;
      var1.bEx.bED = var0.bEx.bED;
      return var1;
   }

   static f c(f var0, f var1) {
      boolean var3 = false;
      f var4 = c(var0);
      f var2 = var4.bEx;
      if (var1.bEB != var0.bEB) {
         var3 = true;
         a(var1.bEB, var0.bEB);
      }

      a(var4, var0.bEz);
      a(var2, var1);
      var4.bEA = var0.bEx.bEA;
      var2.bEA = var1.bEA;
      var4.bEB = var2.bEB = var0.bEB;
      var0.bEB.bEt = var2;
      if (!var3) {
         e var5 = new e();
         a(var5, var4, var0.bEB);
      }

      return var4;
   }

   static void a(e var0) {
      f var1 = var0.bEt;
      f var3 = var1.bEz;

      f var2;
      do {
         var2 = var3;
         var3 = var2.bEz;
         var2.bEB = null;
         if (var2.bEx.bEB == null) {
            if (var2.bEy == var2) {
               e(var2.bEA, null);
            } else {
               var2.bEA.bEt = var2.bEy;
               a(var2, var2.bEx.bEz);
            }

            f var4 = var2.bEx;
            if (var4.bEy == var4) {
               e(var4.bEA, null);
            } else {
               var4.bEA.bEt = var4.bEy;
               a(var4, var4.bEx.bEz);
            }

            d(var2);
         }
      } while (var2 != var1);

      e var5 = var0.bEs;
      e var6 = var0.bEr;
      var6.bEs = var5;
      var5.bEr = var6;
   }

   public static g aTY() {
      g var4 = new g();
      i var0 = var4.bEF;
      e var1 = var4.bEG;
      f var2 = var4.bEH;
      f var3 = var4.bEI;
      var0.bFr = var0.bFs = var0;
      var0.bEt = null;
      var0.bEk = null;
      var1.bEr = var1.bEs = var1;
      var1.bEt = null;
      var1.bEk = null;
      var1.bEu = null;
      var1.bEv = false;
      var1.bEg = false;
      var2.bEw = var2;
      var2.bEx = var3;
      var2.bEy = null;
      var2.bEz = null;
      var2.bEA = null;
      var2.bEB = null;
      var2.bED = 0;
      var2.bEC = null;
      var3.bEw = var3;
      var3.bEx = var2;
      var3.bEy = null;
      var3.bEz = null;
      var3.bEA = null;
      var3.bEB = null;
      var3.bED = 0;
      var3.bEC = null;
      return var4;
   }

   static g a(g var0, g var1) {
      e var2 = var0.bEG;
      i var3 = var0.bEF;
      f var4 = var0.bEH;
      e var5 = var1.bEG;
      i var6 = var1.bEF;
      f var7 = var1.bEH;
      if (var5.bEr != var5) {
         var2.bEs.bEr = var5.bEr;
         var5.bEr.bEs = var2.bEs;
         var5.bEs.bEr = var2;
         var2.bEs = var5.bEs;
      }

      if (var6.bFr != var6) {
         var3.bFs.bFr = var6.bFr;
         var6.bFr.bFs = var3.bFs;
         var6.bFs.bFr = var3;
         var3.bFs = var6.bFs;
      }

      if (var7.bEw != var7) {
         var4.bEx.bEw.bEx.bEw = var7.bEw;
         var7.bEw.bEx.bEw = var4.bEx.bEw;
         var7.bEx.bEw.bEx.bEw = var4;
         var4.bEx.bEw = var7.bEx.bEw;
      }

      return var0;
   }

   static void b(g var0) {
      e var1 = var0.bEG;

      while (var1.bEr != var1) {
         a(var1.bEr);
      }

      assert var0.bEF.bFr == var0.bEF;
   }

   public static void c(g var0) {
      e var1 = var0.bEG.bEr;

      while (var1 != var0.bEG) {
         e var2 = var1.bEr;
         var1 = var2;
      }

      i var3 = var0.bEF.bFr;

      while (var3 != var0.bEF) {
         i var4 = var3.bFr;
         var3 = var4;
      }

      f var5 = var0.bEH.bEw;

      while (var5 != var0.bEH) {
         f var6 = var5.bEw;
         var5 = var6;
      }
   }

   // $VF: Could not resugar all assert statements!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void d(g var0) {
      e var1 = var0.bEG;
      i var2 = var0.bEF;
      f var3 = var0.bEH;
      e var5 = var1;

      while (true) {
         e var4 = var5.bEr;
         if (var5.bEr == var1) {
            if (bFx || var4.bEs == var5 && var4.bEt == null && var4.bEk == null) {
               i var7 = var2;

               while (true) {
                  i var6 = var7.bFr;
                  if (var7.bFr == var2) {
                     if (bFx || var6.bFs == var7 && var6.bEt == null && var6.bEk == null) {
                        f var9 = var3;

                        while (true) {
                           f var11 = var9.bEw;
                           if (var9.bEw == var3) {
                              if (bFx
                                 || var11.bEx.bEw == var9.bEx
                                    && var11.bEx == var0.bEI
                                    && var11.bEx.bEx == var11
                                    && var11.bEA == null
                                    && var11.bEx.bEA == null
                                    && var11.bEB == null
                                    && var11.bEx.bEB == null) {
                                 return;
                              }

                              throw new AssertionError();
                           }

                           assert var11.bEx.bEw == var9.bEx;
                           assert var11.bEx != var11;
                           assert var11.bEx.bEx == var11;
                           assert var11.bEA != null;
                           assert var11.bEx.bEA != null;
                           assert var11.bEz.bEy.bEx == var11;
                           assert var11.bEy.bEx.bEz == var11;
                           var9 = var11;
                        }
                     }

                     throw new AssertionError();
                  }

                  assert var6.bFs == var7;
                  f var10 = var6.bEt;

                  do {
                     assert var10.bEx != var10;
                     assert var10.bEx.bEx == var10;
                     assert var10.bEz.bEy.bEx == var10;
                     assert var10.bEy.bEx.bEz == var10;
                     assert var10.bEA == var6;
                     var10 = var10.bEy;
                  } while (var10 != var6.bEt);

                  var7 = var6;
               }
            }

            throw new AssertionError();
         }

         assert var4.bEs == var5;
         f var8 = var4.bEt;

         do {
            assert var8.bEx != var8;
            assert var8.bEx.bEx == var8;
            assert var8.bEz.bEy.bEx == var8;
            assert var8.bEy.bEx.bEz == var8;
            assert var8.bEB == var4;
            var8 = var8.bEz;
         } while (var8 != var4.bEt);

         var5 = var4;
      }
   }
}
