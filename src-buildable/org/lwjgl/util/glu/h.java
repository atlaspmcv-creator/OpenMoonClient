package org.lwjgl.util.glu;

import org.lwjgl.opengl.GL11;

public class h extends org.lwjgl.util.glu.k {
   private static final int bDF = 240;

   public void a(float var1, float var2, int var3, int var4, float var5, float var6) {
      float[] var9 = new float[240];
      float[] var10 = new float[240];
      float var17 = 0.0F;
      float var18 = 0.0F;
      if (var3 >= 240) {
         var3 = 239;
      }

      if (var3 >= 2 && var4 >= 1 && !(var2 <= 0.0F) && !(var1 < 0.0F) && !(var1 > var2)) {
         if (var6 < -360.0F) {
            var6 = 360.0F;
         }

         if (var6 > 360.0F) {
            var6 = 360.0F;
         }

         if (var6 < 0.0F) {
            var5 += var6;
            var6 = -var6;
         }

         int var20;
         if (var6 == 360.0F) {
            var20 = var3;
         } else {
            var20 = var3 + 1;
         }

         float var14 = var2 - var1;
         float var19 = var5 / 180.0F * (float) Math.PI;

         for (int var7 = 0; var7 <= var3; var7++) {
            float var11 = var19 + (float) Math.PI * var6 / 180.0F * var7 / var3;
            var9[var7] = this.eS(var11);
            var10[var7] = this.eT(var11);
         }

         if (var6 == 360.0F) {
            var9[var3] = var9[0];
            var10[var3] = var10[0];
         }

         switch (super.bEa) {
            case 100000:
            case 100001:
               if (super.bDY == 100020) {
                  GL11.glNormal3f(0.0F, 0.0F, 1.0F);
               } else {
                  GL11.glNormal3f(0.0F, 0.0F, -1.0F);
               }
            case 100002:
         }

         switch (super.bDX) {
            case 100010:
               GL11.glBegin(0);

               for (int var30 = 0; var30 < var20; var30++) {
                  float var37 = var9[var30];
                  float var39 = var10[var30];

                  for (int var35 = 0; var35 <= var4; var35++) {
                     float var45 = var2 - var14 * ((float)var35 / var4);
                     if (super.bDZ) {
                        var17 = var45 / var2 / 2.0F;
                        GL11.glTexCoord2f(var17 * var9[var30] + 0.5F, var17 * var10[var30] + 0.5F);
                     }

                     GL11.glVertex3f(var45 * var37, var45 * var39, 0.0F);
                  }
               }

               GL11.glEnd();
               break;
            case 100011:
               if (var1 == var2) {
                  GL11.glBegin(3);

                  for (int var27 = 0; var27 <= var3; var27++) {
                     if (super.bDZ) {
                        GL11.glTexCoord2f(var9[var27] / 2.0F + 0.5F, var10[var27] / 2.0F + 0.5F);
                     }

                     GL11.glVertex3f(var1 * var9[var27], var1 * var10[var27], 0.0F);
                  }

                  GL11.glEnd();
               } else {
                  for (int var33 = 0; var33 <= var4; var33++) {
                     float var43 = var2 - var14 * ((float)var33 / var4);
                     if (super.bDZ) {
                        var17 = var43 / var2 / 2.0F;
                     }

                     GL11.glBegin(3);

                     for (int var28 = 0; var28 <= var3; var28++) {
                        if (super.bDZ) {
                           GL11.glTexCoord2f(var17 * var9[var28] + 0.5F, var17 * var10[var28] + 0.5F);
                        }

                        GL11.glVertex3f(var43 * var9[var28], var43 * var10[var28], 0.0F);
                     }

                     GL11.glEnd();
                  }

                  for (int var29 = 0; var29 < var20; var29++) {
                     float var36 = var9[var29];
                     float var38 = var10[var29];
                     GL11.glBegin(3);

                     for (int var34 = 0; var34 <= var4; var34++) {
                        float var44 = var2 - var14 * ((float)var34 / var4);
                        if (super.bDZ) {
                           var17 = var44 / var2 / 2.0F;
                        }

                        if (super.bDZ) {
                           GL11.glTexCoord2f(var17 * var9[var29] + 0.5F, var17 * var10[var29] + 0.5F);
                        }

                        GL11.glVertex3f(var44 * var36, var44 * var38, 0.0F);
                     }

                     GL11.glEnd();
                  }
               }
               break;
            case 100012:
               int var21;
               if (var1 != 0.0F) {
                  var21 = var4;
               } else {
                  var21 = var4 - 1;
                  GL11.glBegin(6);
                  if (super.bDZ) {
                     GL11.glTexCoord2f(0.5F, 0.5F);
                  }

                  GL11.glVertex3f(0.0F, 0.0F, 0.0F);
                  float var41 = var2 - var14 * ((float)(var4 - 1) / var4);
                  if (super.bDZ) {
                     var17 = var41 / var2 / 2.0F;
                  }

                  if (super.bDY == 100020) {
                     for (int var24 = var3; var24 >= 0; var24--) {
                        if (super.bDZ) {
                           GL11.glTexCoord2f(var17 * var9[var24] + 0.5F, var17 * var10[var24] + 0.5F);
                        }

                        GL11.glVertex3f(var41 * var9[var24], var41 * var10[var24], 0.0F);
                     }
                  } else {
                     for (int var25 = 0; var25 <= var3; var25++) {
                        if (super.bDZ) {
                           GL11.glTexCoord2f(var17 * var9[var25] + 0.5F, var17 * var10[var25] + 0.5F);
                        }

                        GL11.glVertex3f(var41 * var9[var25], var41 * var10[var25], 0.0F);
                     }
                  }

                  GL11.glEnd();
               }

               for (int var32 = 0; var32 < var21; var32++) {
                  float var42 = var2 - var14 * ((float)var32 / var4);
                  float var16 = var2 - var14 * ((float)(var32 + 1) / var4);
                  if (super.bDZ) {
                     var17 = var42 / var2 / 2.0F;
                     var18 = var16 / var2 / 2.0F;
                  }

                  GL11.glBegin(8);

                  for (int var26 = 0; var26 <= var3; var26++) {
                     if (super.bDY == 100020) {
                        if (super.bDZ) {
                           GL11.glTexCoord2f(var17 * var9[var26] + 0.5F, var17 * var10[var26] + 0.5F);
                        }

                        GL11.glVertex3f(var42 * var9[var26], var42 * var10[var26], 0.0F);
                        if (super.bDZ) {
                           GL11.glTexCoord2f(var18 * var9[var26] + 0.5F, var18 * var10[var26] + 0.5F);
                        }

                        GL11.glVertex3f(var16 * var9[var26], var16 * var10[var26], 0.0F);
                     } else {
                        if (super.bDZ) {
                           GL11.glTexCoord2f(var18 * var9[var26] + 0.5F, var18 * var10[var26] + 0.5F);
                        }

                        GL11.glVertex3f(var16 * var9[var26], var16 * var10[var26], 0.0F);
                        if (super.bDZ) {
                           GL11.glTexCoord2f(var17 * var9[var26] + 0.5F, var17 * var10[var26] + 0.5F);
                        }

                        GL11.glVertex3f(var42 * var9[var26], var42 * var10[var26], 0.0F);
                     }
                  }

                  GL11.glEnd();
               }
               break;
            case 100013:
               if (var6 < 360.0F) {
                  for (int var22 = 0; var22 <= var3; var22 += var3) {
                     float var12 = var9[var22];
                     float var13 = var10[var22];
                     GL11.glBegin(3);

                     for (int var8 = 0; var8 <= var4; var8++) {
                        float var15 = var2 - var14 * ((float)var8 / var4);
                        if (super.bDZ) {
                           var17 = var15 / var2 / 2.0F;
                           GL11.glTexCoord2f(var17 * var9[var22] + 0.5F, var17 * var10[var22] + 0.5F);
                        }

                        GL11.glVertex3f(var15 * var12, var15 * var13, 0.0F);
                     }

                     GL11.glEnd();
                  }
               }

               for (int var31 = 0; var31 <= var4; var31 += var4) {
                  float var40 = var2 - var14 * ((float)var31 / var4);
                  if (super.bDZ) {
                     var17 = var40 / var2 / 2.0F;
                  }

                  GL11.glBegin(3);

                  for (int var23 = 0; var23 <= var3; var23++) {
                     if (super.bDZ) {
                        GL11.glTexCoord2f(var17 * var9[var23] + 0.5F, var17 * var10[var23] + 0.5F);
                     }

                     GL11.glVertex3f(var40 * var9[var23], var40 * var10[var23], 0.0F);
                  }

                  GL11.glEnd();
                  if (var1 == var2) {
                     break;
                  }
               }
         }
      } else {
         System.err.println("PartialDisk: GLU_INVALID_VALUE");
      }
   }
}
