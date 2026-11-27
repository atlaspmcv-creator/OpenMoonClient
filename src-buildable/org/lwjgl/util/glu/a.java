package org.lwjgl.util.glu;

import org.lwjgl.opengl.GL11;

public class a extends org.lwjgl.util.glu.k {
   public void a(float var1, float var2, float var3, int var4, int var5) {
      float var14;
      if (super.bDY == 100021) {
         var14 = -1.0F;
      } else {
         var14 = 1.0F;
      }

      float var6 = (float) (Math.PI * 2) / var4;
      float var8 = (var2 - var1) / var5;
      float var9 = var3 / var5;
      float var13 = (var1 - var2) / var3;
      if (super.bDX == 100010) {
         GL11.glBegin(0);

         for (int var15 = 0; var15 < var4; var15++) {
            float var10 = this.eT(var15 * var6);
            float var11 = this.eS(var15 * var6);
            this.O(var10 * var14, var11 * var14, var13 * var14);
            float var12 = 0.0F;
            float var7 = var1;

            for (int var16 = 0; var16 <= var5; var16++) {
               GL11.glVertex3f(var10 * var7, var11 * var7, var12);
               var12 += var9;
               var7 += var8;
            }
         }

         GL11.glEnd();
      } else if (super.bDX != 100011 && super.bDX != 100013) {
         if (super.bDX == 100012) {
            float var17 = 1.0F / var4;
            float var18 = 1.0F / var5;
            float var19 = 0.0F;
            float var34 = 0.0F;
            float var22 = var1;

            for (int var41 = 0; var41 < var5; var41++) {
               float var20 = 0.0F;
               GL11.glBegin(8);

               for (int var39 = 0; var39 <= var4; var39++) {
                  float var27;
                  float var32;
                  if (var39 == var4) {
                     var27 = this.eS(0.0F);
                     var32 = this.eT(0.0F);
                  } else {
                     var27 = this.eS(var39 * var6);
                     var32 = this.eT(var39 * var6);
                  }

                  this.O(var27 * var14, var32 * var14, var13 * var14);
                  this.V(var20, var19);
                  GL11.glVertex3f(var27 * var22, var32 * var22, var34);
                  this.O(var27 * var14, var32 * var14, var13 * var14);
                  this.V(var20, var19 + var18);
                  GL11.glVertex3f(var27 * (var22 + var8), var32 * (var22 + var8), var34 + var9);
                  var20 += var17;
               }

               GL11.glEnd();
               var22 += var8;
               var19 += var18;
               var34 += var9;
            }
         }
      } else {
         if (super.bDX == 100011) {
            float var33 = 0.0F;
            float var21 = var1;

            for (int var40 = 0; var40 <= var5; var40++) {
               GL11.glBegin(2);

               for (int var37 = 0; var37 < var4; var37++) {
                  float var25 = this.eT(var37 * var6);
                  float var30 = this.eS(var37 * var6);
                  this.O(var25 * var14, var30 * var14, var13 * var14);
                  GL11.glVertex3f(var25 * var21, var30 * var21, var33);
               }

               GL11.glEnd();
               var33 += var9;
               var21 += var8;
            }
         } else if (var1 != 0.0) {
            GL11.glBegin(2);

            for (int var35 = 0; var35 < var4; var35++) {
               float var23 = this.eT(var35 * var6);
               float var28 = this.eS(var35 * var6);
               this.O(var23 * var14, var28 * var14, var13 * var14);
               GL11.glVertex3f(var23 * var1, var28 * var1, 0.0F);
            }

            GL11.glEnd();
            GL11.glBegin(2);

            for (int var36 = 0; var36 < var4; var36++) {
               float var24 = this.eT(var36 * var6);
               float var29 = this.eS(var36 * var6);
               this.O(var24 * var14, var29 * var14, var13 * var14);
               GL11.glVertex3f(var24 * var2, var29 * var2, var3);
            }

            GL11.glEnd();
         }

         GL11.glBegin(1);

         for (int var38 = 0; var38 < var4; var38++) {
            float var26 = this.eT(var38 * var6);
            float var31 = this.eS(var38 * var6);
            this.O(var26 * var14, var31 * var14, var13 * var14);
            GL11.glVertex3f(var26 * var1, var31 * var1, 0.0F);
            GL11.glVertex3f(var26 * var2, var31 * var2, var3);
         }

         GL11.glEnd();
      }
   }
}
