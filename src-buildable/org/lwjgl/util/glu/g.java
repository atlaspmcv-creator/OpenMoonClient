package org.lwjgl.util.glu;

import java.nio.ByteBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class g extends n {
   public static int a(int var0, int var1, int var2, int var3, int var4, int var5, ByteBuffer var6) {
      if (var2 >= 1 && var3 >= 1) {
         int var7 = cO(var4, var5);
         if (var7 == 0) {
            return 100900;
         }

         int var8 = GL11.glGetInteger(3379);
         int var9 = lH(var2);
         if (var9 > var8) {
            var9 = var8;
         }

         int var10 = lH(var3);
         if (var10 > var8) {
            var10 = var8;
         }

         i var11 = new i();
         GL11.glPixelStorei(3330, 0);
         GL11.glPixelStorei(3333, 1);
         GL11.glPixelStorei(3331, 0);
         GL11.glPixelStorei(3332, 0);
         int var13 = 0;
         boolean var14 = false;
         ByteBuffer var12;
         if (var9 == var2 && var10 == var3) {
            var12 = var6;
         } else {
            var12 = BufferUtils.createByteBuffer((var9 + 4) * var10 * var7);
            int var15 = a(var4, var2, var3, var5, var6, var9, var10, var5, var12);
            if (var15 != 0) {
               var13 = var15;
               var14 = true;
            }

            GL11.glPixelStorei(3314, 0);
            GL11.glPixelStorei(3317, 1);
            GL11.glPixelStorei(3315, 0);
            GL11.glPixelStorei(3316, 0);
         }

         ByteBuffer var22 = null;
         ByteBuffer var16 = null;

         for (int var17 = 0; !var14; var17++) {
            if (var12 != var6) {
               GL11.glPixelStorei(3314, 0);
               GL11.glPixelStorei(3317, 1);
               GL11.glPixelStorei(3315, 0);
               GL11.glPixelStorei(3316, 0);
            }

            GL11.glTexImage2D(var0, var17, var1, var9, var10, 0, var4, var5, var12);
            if (var9 == 1 && var10 == 1) {
               break;
            }

            int var18 = var9 < 2 ? 1 : var9 >> 1;
            int var19 = var10 < 2 ? 1 : var10 >> 1;
            ByteBuffer var20;
            if (var22 == null) {
               var20 = var22 = BufferUtils.createByteBuffer((var18 + 4) * var19 * var7);
            } else if (var16 == null) {
               var20 = var16 = BufferUtils.createByteBuffer((var18 + 4) * var19 * var7);
            } else {
               var20 = var16;
            }

            int var21 = a(var4, var9, var10, var5, var12, var18, var19, var5, var20);
            if (var21 != 0) {
               var13 = var21;
               var14 = true;
            }

            var12 = var20;
            if (var16 != null) {
               var16 = var22;
            }

            var9 = var18;
            var10 = var19;
         }

         var11.zk();
         return var13;
      } else {
         return 100901;
      }
   }

   public static int a(int var0, int var1, int var2, int var3, ByteBuffer var4, int var5, int var6, int var7, ByteBuffer var8) {
      int var9 = lG(var0);
      if (var9 == -1) {
         return 100900;
      }

      float[] var13 = new float[var1 * var2 * var9];
      float[] var14 = new float[var5 * var6 * var9];
      byte var17;
      switch (var3) {
         case 5121:
            var17 = 1;
            break;
         case 5126:
            var17 = 4;
            break;
         default:
            return 1280;
      }

      byte var18;
      switch (var7) {
         case 5121:
            var18 = 1;
            break;
         case 5126:
            var18 = 4;
            break;
         default:
            return 1280;
      }

      i var21 = new i();
      int var20;
      if (var21.bDG > 0) {
         var20 = var21.bDG;
      } else {
         var20 = var1;
      }

      int var19;
      if (var17 >= var21.bDH) {
         var19 = var9 * var20;
      } else {
         var19 = var21.bDH / var17 * cN(var9 * var20 * var17, var21.bDH);
      }

      switch (var3) {
         case 5121:
            int var41 = 0;
            var4.rewind();

            for (int var35 = 0; var35 < var2; var35++) {
               int var47 = var35 * var19 + var21.bDI * var19 + var21.bDJ * var9;

               for (int var38 = 0; var38 < var1 * var9; var38++) {
                  var13[var41++] = var4.get(var47++) & 0xFF;
               }
            }
            break;
         case 5126:
            int var12 = 0;
            var4.rewind();

            for (int var10 = 0; var10 < var2; var10++) {
               int var22 = 4 * (var10 * var19 + var21.bDI * var19 + var21.bDJ * var9);

               for (int var11 = 0; var11 < var1 * var9; var11++) {
                  var13[var12++] = var4.getFloat(var22);
                  var22 += 4;
               }
            }
            break;
         default:
            return 100900;
      }

      float var15 = (float)var1 / var5;
      float var16 = (float)var2 / var6;
      float[] var48 = new float[var9];

      for (int var25 = 0; var25 < var6; var25++) {
         for (int var26 = 0; var26 < var5; var26++) {
            int var27 = (int)(var26 * var15);
            int var28 = (int)((var26 + 1) * var15);
            int var29 = (int)(var25 * var16);
            int var30 = (int)((var25 + 1) * var16);
            int var31 = 0;

            for (int var32 = 0; var32 < var9; var32++) {
               var48[var32] = 0.0F;
            }

            for (int var52 = var27; var52 < var28; var52++) {
               for (int var33 = var29; var33 < var30; var33++) {
                  int var23 = (var33 * var1 + var52) * var9;

                  for (int var34 = 0; var34 < var9; var34++) {
                     var48[var34] += var13[var23 + var34];
                  }

                  var31++;
               }
            }

            int var24 = (var25 * var5 + var26) * var9;
            if (var31 == 0) {
               int var49 = (var29 * var1 + var27) * var9;

               for (int var53 = 0; var53 < var9; var53++) {
                  var14[var24++] = var13[var49 + var53];
               }
            } else {
               for (int var42 = 0; var42 < var9; var42++) {
                  var14[var24++] = var48[var42] / var31;
               }
            }
         }
      }

      if (var21.bDK > 0) {
         var20 = var21.bDK;
      } else {
         var20 = var5;
      }

      if (var18 >= var21.bDL) {
         var19 = var9 * var20;
      } else {
         var19 = var21.bDL / var18 * cN(var9 * var20 * var18, var21.bDL);
      }

      switch (var7) {
         case 5121:
            int var44 = 0;

            for (int var37 = 0; var37 < var6; var37++) {
               int var51 = var37 * var19 + var21.bDM * var19 + var21.bDN * var9;

               for (int var40 = 0; var40 < var5 * var9; var40++) {
                  var8.put(var51++, (byte)var14[var44++]);
               }
            }
            break;
         case 5126:
            int var43 = 0;

            for (int var36 = 0; var36 < var6; var36++) {
               int var50 = 4 * (var36 * var19 + var21.bDI * var19 + var21.bDJ * var9);

               for (int var39 = 0; var39 < var5 * var9; var39++) {
                  var8.putFloat(var50, var14[var43++]);
                  var50 += 4;
               }
            }
            break;
         default:
            return 100900;
      }

      return 0;
   }
}
