package org.lwjgl.util.glu;

import org.lwjgl.opengl.GL11;

public class m extends org.lwjgl.util.glu.k {
   public void c(float var1, int var2, int var3) {
      boolean var19 = super.bEa != 100002;
      float var20;
      if (super.bDY == 100021) {
         var20 = -1.0F;
      } else {
         var20 = 1.0F;
      }

      float var5 = (float) Math.PI / var3;
      float var7 = (float) (Math.PI * 2) / var2;
      if (super.bDX == 100012) {
         if (!super.bDZ) {
            GL11.glBegin(6);
            GL11.glNormal3f(0.0F, 0.0F, 1.0F);
            GL11.glVertex3f(0.0F, 0.0F, var20 * var1);

            for (int var16 = 0; var16 <= var2; var16++) {
               float var6 = var16 == var2 ? 0.0F : var16 * var7;
               float var8 = -this.eS(var6) * this.eS(var5);
               float var9 = this.eT(var6) * this.eS(var5);
               float var10 = var20 * this.eT(var5);
               if (var19) {
                  GL11.glNormal3f(var8 * var20, var9 * var20, var10 * var20);
               }

               GL11.glVertex3f(var8 * var1, var9 * var1, var10 * var1);
            }

            GL11.glEnd();
         }

         float var13 = 1.0F / var2;
         float var14 = 1.0F / var3;
         float var12 = 1.0F;
         byte var17;
         int var18;
         if (super.bDZ) {
            var17 = 0;
            var18 = var3;
         } else {
            var17 = 1;
            var18 = var3 - 1;
         }

         for (int var15 = var17; var15 < var18; var15++) {
            float var4 = var15 * var5;
            GL11.glBegin(8);
            float var11 = 0.0F;

            for (int var52 = 0; var52 <= var2; var52++) {
               float var25 = var52 == var2 ? 0.0F : var52 * var7;
               float var30 = -this.eS(var25) * this.eS(var4);
               float var36 = this.eT(var25) * this.eS(var4);
               float var42 = var20 * this.eT(var4);
               if (var19) {
                  GL11.glNormal3f(var30 * var20, var36 * var20, var42 * var20);
               }

               this.V(var11, var12);
               GL11.glVertex3f(var30 * var1, var36 * var1, var42 * var1);
               var30 = -this.eS(var25) * this.eS(var4 + var5);
               var36 = this.eT(var25) * this.eS(var4 + var5);
               var42 = var20 * this.eT(var4 + var5);
               if (var19) {
                  GL11.glNormal3f(var30 * var20, var36 * var20, var42 * var20);
               }

               this.V(var11, var12 - var14);
               var11 += var13;
               GL11.glVertex3f(var30 * var1, var36 * var1, var42 * var1);
            }

            GL11.glEnd();
            var12 -= var14;
         }

         if (!super.bDZ) {
            GL11.glBegin(6);
            GL11.glNormal3f(0.0F, 0.0F, -1.0F);
            GL11.glVertex3f(0.0F, 0.0F, -var1 * var20);
            float var21 = (float) Math.PI - var5;
            float var48 = 1.0F;

            for (int var53 = var2; var53 >= 0; var53--) {
               float var26 = var53 == var2 ? 0.0F : var53 * var7;
               float var32 = -this.eS(var26) * this.eS(var21);
               float var38 = this.eT(var26) * this.eS(var21);
               float var44 = var20 * this.eT(var21);
               if (var19) {
                  GL11.glNormal3f(var32 * var20, var38 * var20, var44 * var20);
               }

               var48 -= var13;
               GL11.glVertex3f(var32 * var1, var38 * var1, var44 * var1);
            }

            GL11.glEnd();
         }
      } else if (super.bDX != 100011 && super.bDX != 100013) {
         if (super.bDX == 100010) {
            GL11.glBegin(0);
            if (var19) {
               GL11.glNormal3f(0.0F, 0.0F, var20);
            }

            GL11.glVertex3f(0.0F, 0.0F, var1);
            if (var19) {
               GL11.glNormal3f(0.0F, 0.0F, -var20);
            }

            GL11.glVertex3f(0.0F, 0.0F, -var1);

            for (int var51 = 1; var51 < var3 - 1; var51++) {
               float var24 = var51 * var5;

               for (int var56 = 0; var56 < var2; var56++) {
                  float var29 = var56 * var7;
                  float var35 = this.eT(var29) * this.eS(var24);
                  float var41 = this.eS(var29) * this.eS(var24);
                  float var47 = this.eT(var24);
                  if (var19) {
                     GL11.glNormal3f(var35 * var20, var41 * var20, var47 * var20);
                  }

                  GL11.glVertex3f(var35 * var1, var41 * var1, var47 * var1);
               }
            }

            GL11.glEnd();
         }
      } else {
         for (int var49 = 1; var49 < var3; var49++) {
            float var22 = var49 * var5;
            GL11.glBegin(2);

            for (int var54 = 0; var54 < var2; var54++) {
               float var27 = var54 * var7;
               float var33 = this.eT(var27) * this.eS(var22);
               float var39 = this.eS(var27) * this.eS(var22);
               float var45 = this.eT(var22);
               if (var19) {
                  GL11.glNormal3f(var33 * var20, var39 * var20, var45 * var20);
               }

               GL11.glVertex3f(var33 * var1, var39 * var1, var45 * var1);
            }

            GL11.glEnd();
         }

         for (int var55 = 0; var55 < var2; var55++) {
            float var28 = var55 * var7;
            GL11.glBegin(3);

            for (int var50 = 0; var50 <= var3; var50++) {
               float var23 = var50 * var5;
               float var34 = this.eT(var28) * this.eS(var23);
               float var40 = this.eS(var28) * this.eS(var23);
               float var46 = this.eT(var23);
               if (var19) {
                  GL11.glNormal3f(var34 * var20, var40 * var20, var46 * var20);
               }

               GL11.glVertex3f(var34 * var1, var40 * var1, var46 * var1);
            }

            GL11.glEnd();
         }
      }
   }
}
