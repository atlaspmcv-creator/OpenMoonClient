package org.lwjgl.util.vector;

import java.io.Serializable;
import java.nio.FloatBuffer;

public class k extends j implements Serializable, g, n {
   private static final long serialVersionUID = 1L;
   public float x;
   public float y;

   public k() {
   }

   public k(g var1) {
      this.a(var1);
   }

   public k(float var1, float var2) {
      this.E(var1, var2);
   }

   @Override
   public void E(float var1, float var2) {
      this.x = var1;
      this.y = var2;
   }

   public org.lwjgl.util.vector.k a(g var1) {
      this.x = var1.aBz();
      this.y = var1.aBA();
      return this;
   }

   @Override
   public float aUl() {
      return this.x * this.x + this.y * this.y;
   }

   public org.lwjgl.util.vector.k W(float var1, float var2) {
      this.x += var1;
      this.y += var2;
      return this;
   }

   @Override
   public j aUm() {
      this.x = -this.x;
      this.y = -this.y;
      return this;
   }

   public org.lwjgl.util.vector.k b(org.lwjgl.util.vector.k var1) {
      if (var1 == null) {
         var1 = new org.lwjgl.util.vector.k();
      }

      var1.x = -this.x;
      var1.y = -this.y;
      return var1;
   }

   public org.lwjgl.util.vector.k c(org.lwjgl.util.vector.k var1) {
      float var2 = this.aUo();
      if (var1 == null) {
         var1 = new org.lwjgl.util.vector.k(this.x / var2, this.y / var2);
      } else {
         var1.E(this.x / var2, this.y / var2);
      }

      return var1;
   }

   public static float a(org.lwjgl.util.vector.k var0, org.lwjgl.util.vector.k var1) {
      return var0.x * var1.x + var0.y * var1.y;
   }

   public static float b(org.lwjgl.util.vector.k var0, org.lwjgl.util.vector.k var1) {
      float var2 = a(var0, var1) / (var0.aUo() * var1.aUo());
      if (var2 < -1.0F) {
         var2 = -1.0F;
      } else if (var2 > 1.0F) {
         var2 = 1.0F;
      }

      return (float)Math.acos(var2);
   }

   public static org.lwjgl.util.vector.k a(org.lwjgl.util.vector.k var0, org.lwjgl.util.vector.k var1, org.lwjgl.util.vector.k var2) {
      if (var2 == null) {
         return new org.lwjgl.util.vector.k(var0.x + var1.x, var0.y + var1.y);
      }

      var2.E(var0.x + var1.x, var0.y + var1.y);
      return var2;
   }

   public static org.lwjgl.util.vector.k b(org.lwjgl.util.vector.k var0, org.lwjgl.util.vector.k var1, org.lwjgl.util.vector.k var2) {
      if (var2 == null) {
         return new org.lwjgl.util.vector.k(var0.x - var1.x, var0.y - var1.y);
      }

      var2.E(var0.x - var1.x, var0.y - var1.y);
      return var2;
   }

   @Override
   public j l(FloatBuffer var1) {
      var1.put(this.x);
      var1.put(this.y);
      return this;
   }

   @Override
   public j k(FloatBuffer var1) {
      this.x = var1.get();
      this.y = var1.get();
      return this;
   }

   @Override
   public j fE(float var1) {
      this.x *= var1;
      this.y *= var1;
      return this;
   }

   @Override
   public String toString() {
      return "Vector2f[" + this.x + ", " + this.y + "]";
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
}
