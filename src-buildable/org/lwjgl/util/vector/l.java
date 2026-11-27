package org.lwjgl.util.vector;

import java.io.Serializable;
import java.nio.FloatBuffer;

public class l extends j implements Serializable, h, o {
   private static final long serialVersionUID = 1L;
   public float x;
   public float y;
   public float z;

   public l() {
   }

   public l(h var1) {
      this.a(var1);
   }

   public l(float var1, float var2, float var3) {
      this.x(var1, var2, var3);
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

   public l a(h var1) {
      this.x = var1.aBz();
      this.y = var1.aBA();
      this.z = var1.aBB();
      return this;
   }

   @Override
   public float aUl() {
      return this.x * this.x + this.y * this.y + this.z * this.z;
   }

   public l P(float var1, float var2, float var3) {
      this.x += var1;
      this.y += var2;
      this.z += var3;
      return this;
   }

   public static l a(l var0, l var1, l var2) {
      if (var2 == null) {
         return new l(var0.x + var1.x, var0.y + var1.y, var0.z + var1.z);
      }

      var2.x(var0.x + var1.x, var0.y + var1.y, var0.z + var1.z);
      return var2;
   }

   public static l b(l var0, l var1, l var2) {
      if (var2 == null) {
         return new l(var0.x - var1.x, var0.y - var1.y, var0.z - var1.z);
      }

      var2.x(var0.x - var1.x, var0.y - var1.y, var0.z - var1.z);
      return var2;
   }

   public static l c(l var0, l var1, l var2) {
      if (var2 == null) {
         var2 = new l();
      }

      var2.x(var0.y * var1.z - var0.z * var1.y, var1.x * var0.z - var1.z * var0.x, var0.x * var1.y - var0.y * var1.x);
      return var2;
   }

   @Override
   public j aUm() {
      this.x = -this.x;
      this.y = -this.y;
      this.z = -this.z;
      return this;
   }

   public l i(l var1) {
      if (var1 == null) {
         var1 = new l();
      }

      var1.x = -this.x;
      var1.y = -this.y;
      var1.z = -this.z;
      return var1;
   }

   public l j(l var1) {
      float var2 = this.aUo();
      if (var1 == null) {
         var1 = new l(this.x / var2, this.y / var2, this.z / var2);
      } else {
         var1.x(this.x / var2, this.y / var2, this.z / var2);
      }

      return var1;
   }

   public static float a(l var0, l var1) {
      return var0.x * var1.x + var0.y * var1.y + var0.z * var1.z;
   }

   public static float d(l var0, l var1) {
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
      return this;
   }

   @Override
   public j fE(float var1) {
      this.x *= var1;
      this.y *= var1;
      this.z *= var1;
      return this;
   }

   @Override
   public j l(FloatBuffer var1) {
      var1.put(this.x);
      var1.put(this.y);
      var1.put(this.z);
      return this;
   }

   @Override
   public String toString() {
      return "Vector3f[" + this.x + ", " + this.y + ", " + this.z + "]";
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
}
