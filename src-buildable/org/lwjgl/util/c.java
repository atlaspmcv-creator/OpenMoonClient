package org.lwjgl.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public final class c {
   private static final boolean bAz = false;

   public static org.lwjgl.opengl.i[] a(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) throws org.lwjgl.b {
      org.lwjgl.opengl.i[] var8 = org.lwjgl.opengl.g.aSC();
      if (org.lwjgl.c.buN) {
         System.out.println("Available screen modes:");

         for (org.lwjgl.opengl.i var12 : var8) {
            System.out.println(var12);
         }
      }

      ArrayList var13 = new ArrayList(var8.length);

      for (int var14 = 0; var14 < var8.length; var14++) {
         assert var8[var14] != null : var14 + " " + var8.length;
         if ((var0 == -1 || var8[var14].Ef() >= var0)
            && (var2 == -1 || var8[var14].Ef() <= var2)
            && (var1 == -1 || var8[var14].Ee() >= var1)
            && (var3 == -1 || var8[var14].Ee() <= var3)
            && (var4 == -1 || var8[var14].aSZ() >= var4)
            && (var5 == -1 || var8[var14].aSZ() <= var5)
            && (var8[var14].aTa() == 0 || (var6 == -1 || var8[var14].aTa() >= var6) && (var7 == -1 || var8[var14].aTa() <= var7))) {
            var13.add(var8[var14]);
         }
      }

      org.lwjgl.opengl.i[] var15 = new org.lwjgl.opengl.i[var13.size()];
      var13.toArray(var15);
      if (org.lwjgl.c.buN) {
      }

      return var15;
   }

   public static org.lwjgl.opengl.i a(org.lwjgl.opengl.i[] var0, final String[] var1) throws Exception {
      class b implements Comparator<org.lwjgl.opengl.i> {
         final a[] bAF = new a[var1.length];

         b() {
            for (int var2 = 0; var2 < this.bAF.length; var2++) {
               int var3 = var1[var2].indexOf(61);
               if (var3 > 0) {
                  this.bAF[var2] = new a(var1[var2].substring(0, var3), 0, Integer.parseInt(var1[var2].substring(var3 + 1)), true);
               } else if (var1[var2].charAt(0) == '-') {
                  this.bAF[var2] = new a(var1[var2].substring(1), -1, 0, false);
               } else {
                  this.bAF[var2] = new a(var1[var2], 1, 0, false);
               }
            }
         }

         public int a(org.lwjgl.opengl.i var1x, org.lwjgl.opengl.i var2) {
            for (a var6 : this.bAF) {
               int var7 = var6.d(var1x);
               int var8 = var6.d(var2);
               if (var6.bAE && var7 != var8) {
                  if (var7 == var6.bAD) {
                     return -1;
                  }

                  if (var8 == var6.bAD) {
                     return 1;
                  }

                  int var9 = Math.abs(var7 - var6.bAD);
                  int var10 = Math.abs(var8 - var6.bAD);
                  if (var9 < var10) {
                     return -1;
                  }

                  if (var9 > var10) {
                     return 1;
                  }
               } else {
                  if (var7 < var8) {
                     return var6.bAC;
                  }

                  if (var7 != var8) {
                     return -var6.bAC;
                  }
               }
            }

            return 0;
         }
      }

      Arrays.sort(var0, new b());
      if (org.lwjgl.c.buN) {
         System.out.println("Sorted display modes:");

         for (org.lwjgl.opengl.i var5 : var0) {
            System.out.println(var5);
         }
      }

      for (org.lwjgl.opengl.i var11 : var0) {
         try {
            if (org.lwjgl.c.buN) {
               System.out.println("Attempting to set displaymode: " + var11);
            }

            org.lwjgl.opengl.g.a(var11);
            return var11;
         } catch (Exception var7) {
            if (org.lwjgl.c.buN) {
               System.out.println("Failed to set display mode to " + var11);
               var7.printStackTrace();
            }
         }
      }

      throw new Exception("Failed to set display mode.");

      class a {
         final String bAB;
         final int bAC;
         final int bAD;
         final boolean bAE;

         a(String var1, int var2, int var3, boolean var4) {
            this.bAB = var1;
            this.bAC = var2;
            this.bAD = var3;
            this.bAE = var4;
         }

         int d(org.lwjgl.opengl.i var1) {
            if ("width".equals(this.bAB)) {
               return var1.Ef();
            } else if ("height".equals(this.bAB)) {
               return var1.Ee();
            } else if ("freq".equals(this.bAB)) {
               return var1.aTa();
            } else if ("net/minecraft/item/ItemBlock".equals(this.bAB)) {
               return var1.aSZ();
            } else {
               throw new IllegalArgumentException("Unknown field " + this.bAB);
            }
         }
      }

   }
}
