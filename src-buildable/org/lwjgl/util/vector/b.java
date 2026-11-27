package org.lwjgl.util.vector;

import java.io.Serializable;
import java.nio.FloatBuffer;

public class b extends a implements Serializable {
   private static final long serialVersionUID = 1L;
   public float m00;
   public float m01;
   public float m10;
   public float m11;

   public b() {
      this.aUe();
   }

   public b(b var1) {
      this.a(var1);
   }

   public b a(b var1) {
      return a(var1, this);
   }

   public static b a(b var0, b var1) {
      if (var1 == null) {
         var1 = new b();
      }

      var1.m00 = var0.m00;
      var1.m01 = var0.m01;
      var1.m10 = var0.m10;
      var1.m11 = var0.m11;
      return var1;
   }

   @Override
   public a f(FloatBuffer var1) {
      this.m00 = var1.get();
      this.m01 = var1.get();
      this.m10 = var1.get();
      this.m11 = var1.get();
      return this;
   }

   @Override
   public a g(FloatBuffer var1) {
      this.m00 = var1.get();
      this.m10 = var1.get();
      this.m01 = var1.get();
      this.m11 = var1.get();
      return this;
   }

   @Override
   public a h(FloatBuffer var1) {
      var1.put(this.m00);
      var1.put(this.m01);
      var1.put(this.m10);
      var1.put(this.m11);
      return this;
   }

   @Override
   public a i(FloatBuffer var1) {
      var1.put(this.m00);
      var1.put(this.m10);
      var1.put(this.m01);
      var1.put(this.m11);
      return this;
   }

   public static b a(b var0, b var1, b var2) {
      if (var2 == null) {
         var2 = new b();
      }

      var2.m00 = var0.m00 + var1.m00;
      var2.m01 = var0.m01 + var1.m01;
      var2.m10 = var0.m10 + var1.m10;
      var2.m11 = var0.m11 + var1.m11;
      return var2;
   }

   public static b b(b var0, b var1, b var2) {
      if (var2 == null) {
         var2 = new b();
      }

      var2.m00 = var0.m00 - var1.m00;
      var2.m01 = var0.m01 - var1.m01;
      var2.m10 = var0.m10 - var1.m10;
      var2.m11 = var0.m11 - var1.m11;
      return var2;
   }

   public static b c(b var0, b var1, b var2) {
      if (var2 == null) {
         var2 = new b();
      }

      float var3 = var0.m00 * var1.m00 + var0.m10 * var1.m01;
      float var4 = var0.m01 * var1.m00 + var0.m11 * var1.m01;
      float var5 = var0.m00 * var1.m10 + var0.m10 * var1.m11;
      float var6 = var0.m01 * var1.m10 + var0.m11 * var1.m11;
      var2.m00 = var3;
      var2.m01 = var4;
      var2.m10 = var5;
      var2.m11 = var6;
      return var2;
   }

   public static org.lwjgl.util.vector.k a(b var0, org.lwjgl.util.vector.k var1, org.lwjgl.util.vector.k var2) {
      if (var2 == null) {
         var2 = new org.lwjgl.util.vector.k();
      }

      float var3 = var0.m00 * var1.x + var0.m10 * var1.y;
      float var4 = var0.m01 * var1.x + var0.m11 * var1.y;
      var2.x = var3;
      var2.y = var4;
      return var2;
   }

   @Override
   public a aUh() {
      return this.b(this);
   }

   public b b(b var1) {
      return b(this, var1);
   }

   public static b b(b var0, b var1) {
      if (var1 == null) {
         var1 = new b();
      }

      float var2 = var0.m10;
      float var3 = var0.m01;
      var1.m01 = var2;
      var1.m10 = var3;
      return var1;
   }

   @Override
   public a aUf() {
      return c(this, this);
   }

   public static b c(b var0, b var1) {
      float var2 = var0.aUj();
      if (var2 != 0.0F) {
         if (var1 == null) {
            var1 = new b();
         }

         float var3 = 1.0F / var2;
         float var4 = var0.m11 * var3;
         float var5 = -var0.m01 * var3;
         float var6 = var0.m00 * var3;
         float var7 = -var0.m10 * var3;
         var1.m00 = var4;
         var1.m01 = var5;
         var1.m10 = var7;
         var1.m11 = var6;
         return var1;
      } else {
         return null;
      }
   }

   @Override
   public String toString() {
      return this.m00 + " " + this.m10 + " \n" + this.m01 + " " + this.m11 + " \n";
   }

   @Override
   public a aUg() {
      return this.c(this);
   }

   public b c(b var1) {
      return d(this, var1);
   }

   public static b d(b var0, b var1) {
      if (var1 == null) {
         var1 = new b();
      }

      var1.m00 = -var0.m00;
      var1.m01 = -var0.m01;
      var1.m10 = -var0.m10;
      var1.m11 = -var0.m11;
      return var1;
   }

   @Override
   public a aUe() {
      return d(this);
   }

   public static b d(b var0) {
      var0.m00 = 1.0F;
      var0.m01 = 0.0F;
      var0.m10 = 0.0F;
      var0.m11 = 1.0F;
      return var0;
   }

   @Override
   public a aUi() {
      return e(this);
   }

   public static b e(b var0) {
      var0.m00 = 0.0F;
      var0.m01 = 0.0F;
      var0.m10 = 0.0F;
      var0.m11 = 0.0F;
      return var0;
   }

   @Override
   public float aUj() {
      return this.m00 * this.m11 - this.m01 * this.m10;
   }
}
