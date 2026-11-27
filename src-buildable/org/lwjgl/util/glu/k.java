package org.lwjgl.util.glu;

import org.lwjgl.opengl.GL11;

public class k {
   protected int bDX = 100012;
   protected int bDY = 100020;
   protected boolean bDZ = false;
   protected int bEa = 100000;

   protected void O(float var1, float var2, float var3) {
      float var4 = (float)Math.sqrt(var1 * var1 + var2 * var2 + var3 * var3);
      if (var4 > 1.0E-5F) {
         var1 /= var4;
         var2 /= var4;
         var3 /= var4;
      }

      GL11.glNormal3f(var1, var2, var3);
   }

   public void lD(int var1) {
      this.bDX = var1;
   }

   public void lE(int var1) {
      this.bEa = var1;
   }

   public void lF(int var1) {
      this.bDY = var1;
   }

   public void eO(boolean var1) {
      this.bDZ = var1;
   }

   public int aTR() {
      return this.bDX;
   }

   public int aTS() {
      return this.bEa;
   }

   public int aTT() {
      return this.bDY;
   }

   public boolean aTU() {
      return this.bDZ;
   }

   protected void V(float var1, float var2) {
      if (this.bDZ) {
         GL11.glTexCoord2f(var1, var2);
      }
   }

   protected float eS(float var1) {
      return (float)Math.sin(var1);
   }

   protected float eT(float var1) {
      return (float)Math.cos(var1);
   }
}
