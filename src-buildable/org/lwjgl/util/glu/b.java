package org.lwjgl.util.glu;

import org.lwjgl.opengl.GL11;

public class b extends org.lwjgl.util.glu.k {
   public void b(float var1, float var2, int var3, int var4) {
      if (super.bEa != 100002) {
         if (super.bDY == 100020) {
            GL11.glNormal3f(0.0F, 0.0F, 1.0F);
         } else {
            GL11.glNormal3f(0.0F, 0.0F, -1.0F);
         }
      }

      float var5 = (float) (Math.PI * 2) / var3;
      float var6 = (var2 - var1) / var4;
      switch (super.bDX) {
         case 100010:
            GL11.glBegin(0);

            for (int var19 = 0; var19 < var3; var19++) {
               float var25 = var19 * var5;
               float var31 = this.eS(var25);
               float var34 = this.eT(var25);

               for (int var36 = 0; var36 <= var4; var36++) {
                  float var38 = var1 * var36 * var6;
                  GL11.glVertex2f(var38 * var31, var38 * var34);
               }
            }

            GL11.glEnd();
            break;
         case 100011:
            for (int var17 = 0; var17 <= var4; var17++) {
               float var29 = var1 + var17 * var6;
               GL11.glBegin(2);

               for (int var23 = 0; var23 < var3; var23++) {
                  float var32 = var23 * var5;
                  GL11.glVertex2f(var29 * this.eS(var32), var29 * this.eT(var32));
               }

               GL11.glEnd();
            }

            for (int var24 = 0; var24 < var3; var24++) {
               float var30 = var24 * var5;
               float var33 = this.eS(var30);
               float var35 = this.eT(var30);
               GL11.glBegin(3);

               for (int var18 = 0; var18 <= var4; var18++) {
                  float var37 = var1 + var18 * var6;
                  GL11.glVertex2f(var37 * var33, var37 * var35);
               }

               GL11.glEnd();
            }
            break;
         case 100012:
            float var16 = 2.0F * var2;
            float var10 = var1;

            for (int var11 = 0; var11 < var4; var11++) {
               float var12 = var10 + var6;
               if (super.bDY == 100020) {
                  GL11.glBegin(8);

                  for (int var39 = 0; var39 <= var3; var39++) {
                     float var40;
                     if (var39 == var3) {
                        var40 = 0.0F;
                     } else {
                        var40 = var39 * var5;
                     }

                     float var22 = this.eS(var40);
                     float var28 = this.eT(var40);
                     this.V(0.5F + var22 * var12 / var16, 0.5F + var28 * var12 / var16);
                     GL11.glVertex2f(var12 * var22, var12 * var28);
                     this.V(0.5F + var22 * var10 / var16, 0.5F + var28 * var10 / var16);
                     GL11.glVertex2f(var10 * var22, var10 * var28);
                  }

                  GL11.glEnd();
               } else {
                  GL11.glBegin(8);

                  for (int var13 = var3; var13 >= 0; var13--) {
                     float var14;
                     if (var13 == var3) {
                        var14 = 0.0F;
                     } else {
                        var14 = var13 * var5;
                     }

                     float var21 = this.eS(var14);
                     float var27 = this.eT(var14);
                     this.V(0.5F - var21 * var12 / var16, 0.5F + var27 * var12 / var16);
                     GL11.glVertex2f(var12 * var21, var12 * var27);
                     this.V(0.5F - var21 * var10 / var16, 0.5F + var27 * var10 / var16);
                     GL11.glVertex2f(var10 * var21, var10 * var27);
                  }

                  GL11.glEnd();
               }

               var10 = var12;
            }
            break;
         case 100013:
            if (var1 != 0.0) {
               GL11.glBegin(2);

               for (float var7 = 0.0F; var7 < (float) (Math.PI * 2); var7 += var5) {
                  float var8 = var1 * this.eS(var7);
                  float var9 = var1 * this.eT(var7);
                  GL11.glVertex2f(var8, var9);
               }

               GL11.glEnd();
            }

            GL11.glBegin(2);

            for (float var15 = 0.0F; var15 < (float) (Math.PI * 2); var15 += var5) {
               float var20 = var2 * this.eS(var15);
               float var26 = var2 * this.eT(var15);
               GL11.glVertex2f(var20, var26);
            }

            GL11.glEnd();
      }
   }
}
