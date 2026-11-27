package org.lwjgl.util.glu.tessellation;

class r {
   static boolean d(e var0) {
      f var1 = var0.bEt;
      assert var1.bEz != var1 && var1.bEz.bEz != var1;

      while (j.b(var1.bEx.bEA, var1.bEA)) {
         var1 = var1.bEy.bEx;
      }

      while (j.b(var1.bEA, var1.bEx.bEA)) {
         var1 = var1.bEz;
      }

      f var2 = var1.bEy.bEx;

      while (var1.bEz != var2) {
         if (j.b(var1.bEx.bEA, var2.bEA)) {
            while (var2.bEz != var1 && (j.a(var2.bEz) || j.b(var2.bEA, var2.bEx.bEA, var2.bEz.bEx.bEA) <= 0.0)) {
               f var4 = org.lwjgl.util.glu.tessellation.k.c(var2.bEz, var2);
               if (var4 == null) {
                  return false;
               }

               var2 = var4.bEx;
            }

            var2 = var2.bEy.bEx;
         } else {
            while (var2.bEz != var1 && (j.b(var1.bEy.bEx) || j.b(var1.bEx.bEA, var1.bEA, var1.bEy.bEx.bEA) >= 0.0)) {
               f var3 = org.lwjgl.util.glu.tessellation.k.c(var1, var1.bEy.bEx);
               if (var3 == null) {
                  return false;
               }

               var1 = var3.bEx;
            }

            var1 = var1.bEz;
         }
      }

      assert var2.bEz != var1;

      while (var2.bEz.bEz != var1) {
         f var5 = org.lwjgl.util.glu.tessellation.k.c(var2.bEz, var2);
         if (var5 == null) {
            return false;
         }

         var2 = var5.bEx;
      }

      return true;
   }

   public static boolean f(g var0) {
      e var1 = var0.bEG.bEr;

      while (var1 != var0.bEG) {
         e var2 = var1.bEr;
         if (var1.bEg && !d(var1)) {
            return false;
         }

         var1 = var2;
      }

      return true;
   }

   public static void g(g var0) {
      e var1 = var0.bEG.bEr;

      while (var1 != var0.bEG) {
         e var2 = var1.bEr;
         if (!var1.bEg) {
            org.lwjgl.util.glu.tessellation.k.a(var1);
         }

         var1 = var2;
      }
   }

   public static boolean a(g var0, int var1, boolean var2) {
      f var3 = var0.bEH.bEw;

      while (var3 != var0.bEH) {
         f var4 = var3.bEw;
         if (var3.bEx.bEB.bEg != var3.bEB.bEg) {
            var3.bED = var3.bEB.bEg ? var1 : -var1;
         } else if (!var2) {
            var3.bED = 0;
         } else if (!org.lwjgl.util.glu.tessellation.k.e(var3)) {
            return false;
         }

         var3 = var4;
      }

      return true;
   }
}
