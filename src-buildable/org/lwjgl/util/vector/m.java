package org.lwjgl.util.vector;

import java.io.Serializable;
import java.nio.FloatBuffer;

public class m extends j implements Serializable, i, p {
   private static final long serialVersionUID = 1L;
   public float x;
   public float y;
   public float z;
   public float yG;

   public m() {
   }

   public m(i var1) {
      this.b(var1);
   }

   public m(float var1, float var2, float var3, float var4) {
      this.r(var1, var2, var3, var4);
   }

   @Override
   public void E(float var1, float var2) {
      this.x = var1;
      this.y = var2;
   }

   @Override
   public void x(float var1, float var2, float var3) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
   }

   @Override
   public void r(float var1, float var2, float var3, float var4) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
      this.yG = var4;
   }

   public m b(i var1) {
      this.x = var1.aBz();
      this.y = var1.aBA();
      this.z = var1.aBB();
      this.yG = var1.aUn();
      return this;
   }

   @Override
   public float aUl() {
      return this.x * this.x + this.y * this.y + this.z * this.z + this.yG * this.yG;
   }

   public m z(float var1, float var2, float var3, float var4) {
      this.x += var1;
      this.y += var2;
      this.z += var3;
      this.yG += var4;
      return this;
   }

   public static m a(m var0, m var1, m var2) {
      if (var2 == null) {
         return new m(var0.x + var1.x, var0.y + var1.y, var0.z + var1.z, var0.yG + var1.yG);
      }

      var2.r(var0.x + var1.x, var0.y + var1.y, var0.z + var1.z, var0.yG + var1.yG);
      return var2;
   }

   public static m b(m var0, m var1, m var2) {
      if (var2 == null) {
         return new m(var0.x - var1.x, var0.y - var1.y, var0.z - var1.z, var0.yG - var1.yG);
      }

      var2.r(var0.x - var1.x, var0.y - var1.y, var0.z - var1.z, var0.yG - var1.yG);
      return var2;
   }

   @Override
   public j aUm() {
      this.x = -this.x;
      this.y = -this.y;
      this.z = -this.z;
      this.yG = -this.yG;
      return this;
   }

   public m d(m var1) {
      if (var1 == null) {
         var1 = new m();
      }

      var1.x = -this.x;
      var1.y = -this.y;
      var1.z = -this.z;
      var1.yG = -this.yG;
      return var1;
   }

   public m e(m var1) {
      float var2 = this.aUo();
      if (var1 == null) {
         var1 = new m(this.x / var2, this.y / var2, this.z / var2, this.yG / var2);
      } else {
         var1.r(this.x / var2, this.y / var2, this.z / var2, this.yG / var2);
      }

      return var1;
   }

   public static float a(m var0, m var1) {
      return var0.x * var1.x + var0.y * var1.y + var0.z * var1.z + var0.yG * var1.yG;
   }

   public static float b(m var0, m var1) {
      float var2 = a(var0, var1) / (var0.aUo() * var1.aUo());
      if (var2 < -1.0F) {
         var2 = -1.0F;
      } else if (var2 > 1.0F) {
         var2 = 1.0F;
      }

      return (float)Math.acos(var2);
   }

   @Override
   public j k(FloatBuffer var1) {
      this.x = var1.get();
      this.y = var1.get();
      this.z = var1.get();
      this.yG = var1.get();
      return this;
   }

   @Override
   public j fE(float var1) {
      this.x *= var1;
      this.y *= var1;
      this.z *= var1;
      this.yG *= var1;
      return this;
   }

   @Override
   public j l(FloatBuffer var1) {
      var1.put(this.x);
      var1.put(this.y);
      var1.put(this.z);
      var1.put(this.yG);
      return this;
   }

   @Override
   public String toString() {
      return "Vector4f: " + this.x + " " + this.y + " " + this.z + " " + this.yG;
   }

   @Override
   public final float aBz() {
      return this.x;
   }

   @Override
   public final float aBA() {
      return this.y;
   }

   @Override
   public final void fF(float var1) {
      this.x = var1;
   }

   @Override
   public final void fG(float var1) {
      this.y = var1;
   }

   @Override
   public void fH(float var1) {
      this.z = var1;
   }

   @Override
   public float aBB() {
      return this.z;
   }

   @Override
   public void fI(float var1) {
      this.yG = var1;
   }

   @Override
   public float aUn() {
      return this.yG;
   }
}
