package org.lwjgl.util.glu.tessellation;

class q {
   private static final boolean bGc = false;
   private static final double bGd = 4.0E150;

   private q() {
   }

   private static void d(h var0) {
   }

   private static void d(f var0, f var1) {
      var0.bED = var0.bED + var1.bED;
      var0.bEx.bED = var0.bEx.bED + var1.bEx.bED;
   }

   private static a a(a var0) {
      return (a)c.a(c.c(var0.bEe));
   }

   private static a b(a var0) {
      return (a)c.a(c.b(var0.bEe));
   }

   static boolean a(h var0, a var1, a var2) {
      i var3 = var0.bEU;
      f var4 = var1.bEd;
      f var5 = var2.bEd;
      if (var4.bEx.bEA == var3) {
         if (var5.bEx.bEA == var3) {
            return j.b(var4.bEA, var5.bEA) ? j.b(var5.bEx.bEA, var4.bEA, var5.bEA) <= 0.0 : j.b(var4.bEx.bEA, var5.bEA, var4.bEA) >= 0.0;
         } else {
            return j.b(var5.bEx.bEA, var3, var5.bEA) <= 0.0;
         }
      } else {
         if (var5.bEx.bEA == var3) {
            return j.b(var4.bEx.bEA, var3, var4.bEA) >= 0.0;
         }

         double var6 = j.a(var4.bEx.bEA, var3, var4.bEA);
         double var8 = j.a(var5.bEx.bEA, var3, var5.bEA);
         return var6 >= var8;
      }
   }

   static void a(h var0, a var1) {
      assert !var1.bEi || var1.bEd.bED == 0;
      var1.bEd.bEC = null;
      c.a(var0.bES, var1.bEe);
   }

   static boolean a(a var0, f var1) {
      assert var0.bEi;
      if (!org.lwjgl.util.glu.tessellation.k.e(var0.bEd)) {
         return false;
      }

      var0.bEi = false;
      var0.bEd = var1;
      var1.bEC = var0;
      return true;
   }

   static a c(a var0) {
      i var1 = var0.bEd.bEA;

      do {
         var0 = b(var0);
      } while (var0.bEd.bEA == var1);

      if (var0.bEi) {
         f var2 = org.lwjgl.util.glu.tessellation.k.c(a(var0).bEd.bEx, var0.bEd.bEz);
         if (var2 == null) {
            return null;
         }

         if (!a(var0, var2)) {
            return null;
         }

         var0 = b(var0);
      }

      return var0;
   }

   static a d(a var0) {
      i var1 = var0.bEd.bEx.bEA;

      do {
         var0 = b(var0);
      } while (var0.bEd.bEx.bEA == var1);

      return var0;
   }

   static a a(h var0, a var1, f var2) {
      a var3 = new a();
      var3.bEd = var2;
      var3.bEe = c.a(var0.bES, var1.bEe, var3);
      if (var3.bEe == null) {
         throw new RuntimeException();
      }

      var3.bEi = false;
      var3.bEh = false;
      var3.dirty = false;
      var2.bEC = var3;
      return var3;
   }

   static boolean a(h var0, int var1) {
      switch (var0.bEQ) {
         case 100130:
            return (var1 & 1) != 0;
         case 100131:
            return var1 != 0;
         case 100132:
            return var1 > 0;
         case 100133:
            return var1 < 0;
         case 100134:
            return var1 >= 2 || var1 <= -2;
         default:
            throw new InternalError();
      }
   }

   static void b(h var0, a var1) {
      var1.bEf = b(var1).bEf + var1.bEd.bED;
      var1.bEg = a(var0, var1.bEf);
   }

   static void c(h var0, a var1) {
      f var2 = var1.bEd;
      e var3 = var2.bEB;
      var3.bEg = var1.bEg;
      var3.bEt = var2;
      a(var0, var1);
   }

   static f b(h var0, a var1, a var2) {
      a var4 = var1;
      f var6 = var1.bEd;

      while (var4 != var2) {
         var4.bEi = false;
         a var3 = a(var4);
         f var5 = var3.bEd;
         if (var5.bEA != var6.bEA) {
            if (!var3.bEi) {
               c(var0, var4);
               break;
            }

            var5 = org.lwjgl.util.glu.tessellation.k.c(var6.bEy.bEx, var5.bEx);
            if (var5 == null) {
               throw new RuntimeException();
            }

            if (!a(var3, var5)) {
               throw new RuntimeException();
            }
         }

         if (var6.bEy != var5) {
            if (!org.lwjgl.util.glu.tessellation.k.b(var5.bEx.bEz, var5)) {
               throw new RuntimeException();
            }

            if (!org.lwjgl.util.glu.tessellation.k.b(var6, var5)) {
               throw new RuntimeException();
            }
         }

         c(var0, var4);
         var6 = var3.bEd;
         var4 = var3;
      }

      return var6;
   }

   static void a(h var0, a var1, f var2, f var3, f var4, boolean var5) {
      boolean var10 = true;
      f var8 = var2;

      do {
         assert j.b(var8.bEA, var8.bEx.bEA);
         a(var0, var1, var8.bEx);
         var8 = var8.bEy;
      } while (var8 != var3);

      if (var4 == null) {
         var4 = a(var1).bEd.bEx.bEy;
      }

      a var7 = var1;
      f var9 = var4;

      while (true) {
         a var6 = a(var7);
         var8 = var6.bEd.bEx;
         if (var8.bEA != var9.bEA) {
            var7.dirty = true;
            assert var7.bEf - var8.bED == var6.bEf;
            if (var5) {
               g(var0, var7);
            }

            return;
         }

         if (var8.bEy != var9) {
            if (!org.lwjgl.util.glu.tessellation.k.b(var8.bEx.bEz, var8)) {
               throw new RuntimeException();
            }

            if (!org.lwjgl.util.glu.tessellation.k.b(var9.bEx.bEz, var8)) {
               throw new RuntimeException();
            }
         }

         var6.bEf = var7.bEf - var8.bED;
         var6.bEg = a(var0, var6.bEf);
         var7.dirty = true;
         if (!var10 && d(var0, var7)) {
            d(var8, var9);
            a(var0, var7);
            if (!org.lwjgl.util.glu.tessellation.k.e(var9)) {
               throw new RuntimeException();
            }
         }

         var10 = false;
         var7 = var6;
         var9 = var8;
      }
   }

   static void a(h var0, i var1, Object[] var2, float[] var3, boolean var4) {
      double[] var5 = new double[]{var1.bEj[0], var1.bEj[1], var1.bEj[2]};
      Object[] var6 = new Object[1];
      var0.b(var5, var2, var3, var6);
      var1.bEk = var6[0];
      if (var1.bEk == null) {
         if (!var4) {
            var1.bEk = var2[0];
         } else if (!var0.bER) {
            var0.lL(100156);
            var0.bER = true;
         }
      }
   }

   static void a(h var0, f var1, f var2) {
      Object[] var3 = new Object[4];
      float[] var4 = new float[]{0.5F, 0.5F, 0.0F, 0.0F};
      var3[0] = var1.bEA.bEk;
      var3[1] = var2.bEA.bEk;
      a(var0, var1.bEA, var3, var4, false);
      if (!org.lwjgl.util.glu.tessellation.k.b(var1, var2)) {
         throw new RuntimeException();
      }
   }

   static void a(i var0, i var1, i var2, float[] var3) {
      double var4 = j.d(var1, var0);
      double var6 = j.d(var2, var0);
      var3[0] = (float)(0.5 * var6 / (var4 + var6));
      var3[1] = (float)(0.5 * var4 / (var4 + var6));
      var0.bEj[0] = var0.bEj[0] + (var3[0] * var1.bEj[0] + var3[1] * var2.bEj[0]);
      var0.bEj[1] = var0.bEj[1] + (var3[0] * var1.bEj[1] + var3[1] * var2.bEj[1]);
      var0.bEj[2] = var0.bEj[2] + (var3[0] * var1.bEj[2] + var3[1] * var2.bEj[2]);
   }

   static void a(h var0, i var1, i var2, i var3, i var4, i var5) {
      Object[] var6 = new Object[4];
      float[] var7 = new float[4];
      float[] var8 = new float[2];
      float[] var9 = new float[2];
      var6[0] = var2.bEk;
      var6[1] = var3.bEk;
      var6[2] = var4.bEk;
      var6[3] = var5.bEk;
      var1.bEj[0] = var1.bEj[1] = var1.bEj[2] = 0.0;
      a(var1, var2, var3, var8);
      a(var1, var4, var5, var9);
      System.arraycopy(var8, 0, var7, 0, 2);
      System.arraycopy(var9, 0, var7, 2, 2);
      a(var0, var1, var6, var7, true);
   }

   static boolean d(h var0, a var1) {
      a var2 = a(var1);
      f var3 = var1.bEd;
      f var4 = var2.bEd;
      if (j.b(var3.bEA, var4.bEA)) {
         if (j.b(var4.bEx.bEA, var3.bEA, var4.bEA) > 0.0) {
            return false;
         }

         if (!j.a(var3.bEA, var4.bEA)) {
            if (org.lwjgl.util.glu.tessellation.k.g(var4.bEx) == null) {
               throw new RuntimeException();
            }

            if (!org.lwjgl.util.glu.tessellation.k.b(var3, var4.bEx.bEz)) {
               throw new RuntimeException();
            }

            var1.dirty = var2.dirty = true;
         } else if (var3.bEA != var4.bEA) {
            var0.bET.lM(var3.bEA.bFv);
            a(var0, var4.bEx.bEz, var3);
         }
      } else {
         if (j.b(var3.bEx.bEA, var4.bEA, var3.bEA) < 0.0) {
            return false;
         }

         b(var1).dirty = var1.dirty = true;
         if (org.lwjgl.util.glu.tessellation.k.g(var3.bEx) == null) {
            throw new RuntimeException();
         }

         if (!org.lwjgl.util.glu.tessellation.k.b(var4.bEx.bEz, var3)) {
            throw new RuntimeException();
         }
      }

      return true;
   }

   static boolean e(h var0, a var1) {
      a var2 = a(var1);
      f var3 = var1.bEd;
      f var4 = var2.bEd;
      assert !j.a(var3.bEx.bEA, var4.bEx.bEA);
      if (j.b(var3.bEx.bEA, var4.bEx.bEA)) {
         if (j.b(var3.bEx.bEA, var4.bEx.bEA, var3.bEA) < 0.0) {
            return false;
         }

         b(var1).dirty = var1.dirty = true;
         f var5 = org.lwjgl.util.glu.tessellation.k.g(var3);
         if (var5 == null) {
            throw new RuntimeException();
         }

         if (!org.lwjgl.util.glu.tessellation.k.b(var4.bEx, var5)) {
            throw new RuntimeException();
         }

         var5.bEB.bEg = var1.bEg;
      } else {
         if (j.b(var4.bEx.bEA, var3.bEx.bEA, var4.bEA) > 0.0) {
            return false;
         }

         var1.dirty = var2.dirty = true;
         f var6 = org.lwjgl.util.glu.tessellation.k.g(var4);
         if (var6 == null) {
            throw new RuntimeException();
         }

         if (!org.lwjgl.util.glu.tessellation.k.b(var3.bEz, var4.bEx)) {
            throw new RuntimeException();
         }

         var6.bEx.bEB.bEg = var1.bEg;
      }

      return true;
   }

   static boolean f(h var0, a var1) {
      a var2 = a(var1);
      f var3 = var1.bEd;
      f var4 = var2.bEd;
      i var5 = var3.bEA;
      i var6 = var4.bEA;
      i var7 = var3.bEx.bEA;
      i var8 = var4.bEx.bEA;
      i var13 = new i();
      assert !j.a(var8, var7);
      assert j.b(var7, var0.bEU, var5) <= 0.0;
      assert j.b(var8, var0.bEU, var6) >= 0.0;
      assert var5 != var0.bEU && var6 != var0.bEU;
      assert !var1.bEi && !var2.bEi;
      if (var5 == var6) {
         return false;
      }

      double var9 = Math.min(var5.bFu, var7.bFu);
      double var11 = Math.max(var6.bFu, var8.bFu);
      if (var9 > var11) {
         return false;
      }

      if (j.b(var5, var6)) {
         if (j.b(var8, var5, var6) > 0.0) {
            return false;
         }
      } else if (j.b(var7, var6, var5) < 0.0) {
         return false;
      }

      d(var0);
      j.a(var7, var5, var8, var6, var13);
      assert Math.min(var5.bFu, var7.bFu) <= var13.bFu;
      assert var13.bFu <= Math.max(var6.bFu, var8.bFu);
      assert Math.min(var8.bFt, var7.bFt) <= var13.bFt;
      assert var13.bFt <= Math.max(var6.bFt, var5.bFt);
      if (j.b(var13, var0.bEU)) {
         var13.bFt = var0.bEU.bFt;
         var13.bFu = var0.bEU.bFu;
      }

      i var14 = j.b(var5, var6) ? var5 : var6;
      if (j.b(var14, var13)) {
         var13.bFt = var14.bFt;
         var13.bFu = var14.bFu;
      }

      if (j.a(var13, var5) || j.a(var13, var6)) {
         d(var0, var1);
         return false;
      }

      if ((j.a(var7, var0.bEU) || !(j.b(var7, var0.bEU, var13) >= 0.0)) && (j.a(var8, var0.bEU) || !(j.b(var8, var0.bEU, var13) <= 0.0))) {
         if (org.lwjgl.util.glu.tessellation.k.g(var3.bEx) == null) {
            throw new RuntimeException();
         } else if (org.lwjgl.util.glu.tessellation.k.g(var4.bEx) == null) {
            throw new RuntimeException();
         } else if (!org.lwjgl.util.glu.tessellation.k.b(var4.bEx.bEz, var3)) {
            throw new RuntimeException();
         } else {
            var3.bEA.bFt = var13.bFt;
            var3.bEA.bFu = var13.bFu;
            var3.bEA.bFv = var0.bET.U(var3.bEA);
            if (var3.bEA.bFv == Long.MAX_VALUE) {
               var0.bET.aTZ();
               var0.bET = null;
               throw new RuntimeException();
            } else {
               a(var0, var3.bEA, var5, var7, var6, var8);
               b(var1).dirty = var1.dirty = var2.dirty = true;
               return false;
            }
         }
      } else if (var8 == var0.bEU) {
         if (org.lwjgl.util.glu.tessellation.k.g(var3.bEx) == null) {
            throw new RuntimeException();
         }

         if (!org.lwjgl.util.glu.tessellation.k.b(var4.bEx, var3)) {
            throw new RuntimeException();
         }

         var1 = c(var1);
         if (var1 == null) {
            throw new RuntimeException();
         }

         var3 = a(var1).bEd;
         b(var0, a(var1), var2);
         a(var0, var1, var3.bEx.bEz, var3, var3, true);
         return true;
      } else if (var7 == var0.bEU) {
         if (org.lwjgl.util.glu.tessellation.k.g(var4.bEx) == null) {
            throw new RuntimeException();
         }

         if (!org.lwjgl.util.glu.tessellation.k.b(var3.bEz, var4.bEx.bEz)) {
            throw new RuntimeException();
         }

         var2 = var1;
         var1 = d(var1);
         f var15 = a(var1).bEd.bEx.bEy;
         var2.bEd = var4.bEx.bEz;
         var4 = b(var0, var2, (a)null);
         a(var0, var1, var4.bEy, var3.bEx.bEy, var15, true);
         return true;
      } else {
         if (j.b(var7, var0.bEU, var13) >= 0.0) {
            b(var1).dirty = var1.dirty = true;
            if (org.lwjgl.util.glu.tessellation.k.g(var3.bEx) == null) {
               throw new RuntimeException();
            }

            var3.bEA.bFt = var0.bEU.bFt;
            var3.bEA.bFu = var0.bEU.bFu;
         }

         if (j.b(var8, var0.bEU, var13) <= 0.0) {
            var1.dirty = var2.dirty = true;
            if (org.lwjgl.util.glu.tessellation.k.g(var4.bEx) == null) {
               throw new RuntimeException();
            }

            var4.bEA.bFt = var0.bEU.bFt;
            var4.bEA.bFu = var0.bEU.bFu;
         }

         return false;
      }
   }

   static void g(h var0, a var1) {
      a var2 = a(var1);

      while (true) {
         while (var2.dirty) {
            var1 = var2;
            var2 = a(var2);
         }

         if (!var1.dirty) {
            var2 = var1;
            var1 = b(var1);
            if (var1 == null || !var1.dirty) {
               return;
            }
         }

         var1.dirty = false;
         f var3 = var1.bEd;
         f var4 = var2.bEd;
         if (var3.bEx.bEA != var4.bEx.bEA && e(var0, var1)) {
            if (var2.bEi) {
               a(var0, var2);
               if (!org.lwjgl.util.glu.tessellation.k.e(var4)) {
                  throw new RuntimeException();
               }

               var2 = a(var1);
               var4 = var2.bEd;
            } else if (var1.bEi) {
               a(var0, var1);
               if (!org.lwjgl.util.glu.tessellation.k.e(var3)) {
                  throw new RuntimeException();
               }

               var1 = b(var2);
               var3 = var1.bEd;
            }
         }

         if (var3.bEA != var4.bEA) {
            if (var3.bEx.bEA != var4.bEx.bEA && !var1.bEi && !var2.bEi && (var3.bEx.bEA == var0.bEU || var4.bEx.bEA == var0.bEU)) {
               if (f(var0, var1)) {
                  return;
               }
            } else {
               d(var0, var1);
            }
         }

         if (var3.bEA == var4.bEA && var3.bEx.bEA == var4.bEx.bEA) {
            d(var4, var3);
            a(var0, var1);
            if (!org.lwjgl.util.glu.tessellation.k.e(var3)) {
               throw new RuntimeException();
            }

            var1 = b(var2);
         }
      }
   }

   static void b(h var0, a var1, f var2) {
      f var4 = var2.bEy;
      a var5 = a(var1);
      f var6 = var1.bEd;
      f var7 = var5.bEd;
      boolean var8 = false;
      if (var6.bEx.bEA != var7.bEx.bEA) {
         f(var0, var1);
      }

      if (j.a(var6.bEA, var0.bEU)) {
         if (!org.lwjgl.util.glu.tessellation.k.b(var4.bEx.bEz, var6)) {
            throw new RuntimeException();
         }

         var1 = c(var1);
         if (var1 == null) {
            throw new RuntimeException();
         }

         var4 = a(var1).bEd;
         b(var0, a(var1), var5);
         var8 = true;
      }

      if (j.a(var7.bEA, var0.bEU)) {
         if (!org.lwjgl.util.glu.tessellation.k.b(var2, var7.bEx.bEz)) {
            throw new RuntimeException();
         }

         var2 = b(var0, var5, (a)null);
         var8 = true;
      }

      if (var8) {
         a(var0, var1, var2.bEy, var4, var4, true);
      } else {
         f var3;
         if (j.b(var7.bEA, var6.bEA)) {
            var3 = var7.bEx.bEz;
         } else {
            var3 = var6;
         }

         var3 = org.lwjgl.util.glu.tessellation.k.c(var2.bEy.bEx, var3);
         if (var3 == null) {
            throw new RuntimeException();
         }

         a(var0, var1, var3, var3.bEy, var3.bEy, false);
         var3.bEx.bEC.bEi = true;
         g(var0, var1);
      }
   }

   static void a(h var0, a var1, i var2) {
      f var3 = var1.bEd;
      if (j.a(var3.bEA, var2)) {
         assert false;
         a(var0, var3, var2.bEt);
      } else if (!j.a(var3.bEx.bEA, var2)) {
         if (org.lwjgl.util.glu.tessellation.k.g(var3.bEx) == null) {
            throw new RuntimeException();
         }

         if (var1.bEi) {
            if (!org.lwjgl.util.glu.tessellation.k.e(var3.bEy)) {
               throw new RuntimeException();
            }

            var1.bEi = false;
         }

         if (!org.lwjgl.util.glu.tessellation.k.b(var2.bEt, var3)) {
            throw new RuntimeException();
         }

         b(var0, var2);
      } else {
         assert false;
         var1 = d(var1);
         a var7 = a(var1);
         f var5 = var7.bEd.bEx;
         f var6 = var5.bEy;
         f var4 = var5.bEy;
         if (var7.bEi) {
            assert var4 != var5;
            a(var0, var7);
            if (!org.lwjgl.util.glu.tessellation.k.e(var5)) {
               throw new RuntimeException();
            }

            var5 = var4.bEx.bEz;
         }

         if (!org.lwjgl.util.glu.tessellation.k.b(var2.bEt, var5)) {
            throw new RuntimeException();
         }

         if (!j.a(var4)) {
            var4 = null;
         }

         a(var0, var1, var5.bEy, var6, var4, true);
      }
   }

   static void a(h var0, i var1) {
      a var8 = new a();
      var8.bEd = var1.bEt.bEx;
      a var2 = (a)c.a(c.b(var0.bES, var8));
      a var3 = a(var2);
      f var5 = var2.bEd;
      f var6 = var3.bEd;
      if (j.b(var5.bEx.bEA, var1, var5.bEA) == 0.0) {
         a(var0, var2, var1);
      } else {
         a var4 = j.b(var6.bEx.bEA, var5.bEx.bEA) ? var2 : var3;
         if (!var2.bEg && !var4.bEi) {
            a(var0, var2, var1.bEt, var1.bEt, null, true);
         } else {
            f var7;
            if (var4 == var2) {
               var7 = org.lwjgl.util.glu.tessellation.k.c(var1.bEt.bEx, var5.bEz);
               if (var7 == null) {
                  throw new RuntimeException();
               }
            } else {
               f var9 = org.lwjgl.util.glu.tessellation.k.c(var6.bEx.bEy.bEx, var1.bEt);
               if (var9 == null) {
                  throw new RuntimeException();
               }

               var7 = var9.bEx;
            }

            if (var4.bEi) {
               if (!a(var4, var7)) {
                  throw new RuntimeException();
               }
            } else {
               b(var0, a(var0, var2, var7));
            }

            b(var0, var1);
         }
      }
   }

   static void b(h var0, i var1) {
      var0.bEU = var1;
      d(var0);
      f var4 = var1.bEt;

      while (var4.bEC == null) {
         var4 = var4.bEy;
         if (var4 == var1.bEt) {
            a(var0, var1);
            return;
         }
      }

      a var2 = c(var4.bEC);
      if (var2 == null) {
         throw new RuntimeException();
      }

      a var3 = a(var2);
      f var5 = var3.bEd;
      f var6 = b(var0, var3, (a)null);
      if (var6.bEy == var5) {
         b(var0, var2, var6);
      } else {
         a(var0, var2, var6.bEy, var5, var5, true);
      }
   }

   static void a(h var0, double var1) {
      a var4 = new a();
      f var3 = org.lwjgl.util.glu.tessellation.k.a(var0.bEL);
      if (var3 == null) {
         throw new RuntimeException();
      }

      var3.bEA.bFt = 4.0E150;
      var3.bEA.bFu = var1;
      var3.bEx.bEA.bFt = -4.0E150;
      var3.bEx.bEA.bFu = var1;
      var0.bEU = var3.bEx.bEA;
      var4.bEd = var3;
      var4.bEf = 0;
      var4.bEg = false;
      var4.bEi = false;
      var4.bEh = true;
      var4.dirty = false;
      var4.bEe = c.a(var0.bES, var4);
      if (var4.bEe == null) {
         throw new RuntimeException();
      }
   }

   static void e(h var0) {
      var0.bES = c.a(var0, (var1, var2, var3) -> a(var0, (a)var2, (a)var3));
      if (var0.bES == null) {
         throw new RuntimeException();
      }

      a(var0, -4.0E150);
      a(var0, 4.0E150);
   }

   // $VF: Could not resugar all assert statements!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void f(h var0) {
      int var2 = 0;

      a var1;
      while ((var1 = (a)c.a(c.b(var0.bES))) != null) {
         if (!var1.bEh) {
            assert var1.bEi;
            if (!bGe) {
               if (++var2 != 1) {
                  throw new AssertionError();
               }
            }
         }

         assert var1.bEf == 0;
         a(var0, var1);
      }

      c.a(var0.bES);
   }

   static void g(h var0) {
      f var4 = var0.bEL.bEH;
      f var1 = var4.bEw;

      while (var1 != var4) {
         f var2 = var1.bEw;
         f var3 = var1.bEz;
         if (j.a(var1.bEA, var1.bEx.bEA) && var1.bEz.bEz != var1) {
            a(var0, var3, var1);
            if (!org.lwjgl.util.glu.tessellation.k.e(var1)) {
               throw new RuntimeException();
            }

            var1 = var3;
            var3 = var1.bEz;
         }

         if (var3.bEz == var1) {
            if (var3 != var1) {
               if (var3 == var2 || var3 == var2.bEx) {
                  var2 = var2.bEw;
               }

               if (!org.lwjgl.util.glu.tessellation.k.e(var3)) {
                  throw new RuntimeException();
               }
            }

            if (var1 == var2 || var1 == var2.bEx) {
               var2 = var2.bEw;
            }

            if (!org.lwjgl.util.glu.tessellation.k.e(var1)) {
               throw new RuntimeException();
            }
         }

         var1 = var2;
      }
   }

   static boolean h(h var0) {
      m var1 = var0.bET = m.a((var0x, var1x) -> j.b((i)var0x, (i)var1x));
      if (var1 == null) {
         return false;
      }

      i var3 = var0.bEL.bEF;

      i var2;
      for (var2 = var3.bFr; var2 != var3; var2 = var2.bFr) {
         var2.bFv = var1.U(var2);
         if (var2.bFv == Long.MAX_VALUE) {
            break;
         }
      }

      if (var2 == var3 && var1.aUa()) {
         return true;
      }

      var0.bET.aTZ();
      var0.bET = null;
      return false;
   }

   static void i(h var0) {
      var0.bET.aTZ();
   }

   static boolean e(g var0) {
      e var1 = var0.bEG.bEr;

      while (var1 != var0.bEG) {
         e var2 = var1.bEr;
         f var3 = var1.bEt;
         assert var3.bEz != var3;
         if (var3.bEz.bEz == var3) {
            d(var3.bEy, var3);
            if (!org.lwjgl.util.glu.tessellation.k.e(var3)) {
               return false;
            }
         }

         var1 = var2;
      }

      return true;
   }

   public static boolean j(h var0) {
      var0.bER = false;
      g(var0);
      if (!h(var0)) {
         return false;
      }

      e(var0);

      i var1;
      while ((var1 = (i)var0.bET.aUb()) != null) {
         while (true) {
            i var2 = (i)var0.bET.aUc();
            if (var2 == null || !j.a(var2, var1)) {
               b(var0, var1);
               break;
            }

            var2 = (i)var0.bET.aUb();
            a(var0, var1.bEt, var2.bEt);
         }
      }

      var0.bEU = ((a)c.a(c.b(var0.bES))).bEd.bEA;
      d(var0);
      f(var0);
      i(var0);
      if (!e(var0.bEL)) {
         return false;
      }

      org.lwjgl.util.glu.tessellation.k.d(var0.bEL);
      return true;
   }
}
