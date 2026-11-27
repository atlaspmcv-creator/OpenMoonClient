package org.lwjgl.util.vector;

import java.io.Serializable;
import java.nio.FloatBuffer;

public class d extends a implements Serializable {
   private static final long serialVersionUID = 1L;
   public float m00;
   public float m01;
   public float m02;
   public float m03;
   public float m10;
   public float m11;
   public float m12;
   public float m13;
   public float m20;
   public float m21;
   public float m22;
   public float m23;
   public float m30;
   public float m31;
   public float m32;
   public float m33;

   public d() {
      this.aUe();
   }

   public d(d var1) {
      this.j(var1);
   }

   @Override
   public String toString() {
      return this.m00
         + " "
         + this.m10
         + " "
         + this.m20
         + " "
         + this.m30
         + "\n"
         + this.m01
         + " "
         + this.m11
         + " "
         + this.m21
         + " "
         + this.m31
         + "\n"
         + this.m02
         + " "
         + this.m12
         + " "
         + this.m22
         + " "
         + this.m32
         + "\n"
         + this.m03
         + " "
         + this.m13
         + " "
         + this.m23
         + " "
         + this.m33
         + "\n";
   }

   @Override
   public a aUe() {
      return h(this);
   }

   public static d h(d var0) {
      var0.m00 = 1.0F;
      var0.m01 = 0.0F;
      var0.m02 = 0.0F;
      var0.m03 = 0.0F;
      var0.m10 = 0.0F;
      var0.m11 = 1.0F;
      var0.m12 = 0.0F;
      var0.m13 = 0.0F;
      var0.m20 = 0.0F;
      var0.m21 = 0.0F;
      var0.m22 = 1.0F;
      var0.m23 = 0.0F;
      var0.m30 = 0.0F;
      var0.m31 = 0.0F;
      var0.m32 = 0.0F;
      var0.m33 = 1.0F;
      return var0;
   }

   @Override
   public a aUi() {
      return i(this);
   }

   public static d i(d var0) {
      var0.m00 = 0.0F;
      var0.m01 = 0.0F;
      var0.m02 = 0.0F;
      var0.m03 = 0.0F;
      var0.m10 = 0.0F;
      var0.m11 = 0.0F;
      var0.m12 = 0.0F;
      var0.m13 = 0.0F;
      var0.m20 = 0.0F;
      var0.m21 = 0.0F;
      var0.m22 = 0.0F;
      var0.m23 = 0.0F;
      var0.m30 = 0.0F;
      var0.m31 = 0.0F;
      var0.m32 = 0.0F;
      var0.m33 = 0.0F;
      return var0;
   }

   public d j(d var1) {
      return a(var1, this);
   }

   public static d a(d var0, d var1) {
      if (var1 == null) {
         var1 = new d();
      }

      var1.m00 = var0.m00;
      var1.m01 = var0.m01;
      var1.m02 = var0.m02;
      var1.m03 = var0.m03;
      var1.m10 = var0.m10;
      var1.m11 = var0.m11;
      var1.m12 = var0.m12;
      var1.m13 = var0.m13;
      var1.m20 = var0.m20;
      var1.m21 = var0.m21;
      var1.m22 = var0.m22;
      var1.m23 = var0.m23;
      var1.m30 = var0.m30;
      var1.m31 = var0.m31;
      var1.m32 = var0.m32;
      var1.m33 = var0.m33;
      return var1;
   }

   @Override
   public a f(FloatBuffer var1) {
      this.m00 = var1.get();
      this.m10 = var1.get();
      this.m20 = var1.get();
      this.m30 = var1.get();
      this.m01 = var1.get();
      this.m11 = var1.get();
      this.m21 = var1.get();
      this.m31 = var1.get();
      this.m02 = var1.get();
      this.m12 = var1.get();
      this.m22 = var1.get();
      this.m32 = var1.get();
      this.m03 = var1.get();
      this.m13 = var1.get();
      this.m23 = var1.get();
      this.m33 = var1.get();
      return this;
   }

   @Override
   public a g(FloatBuffer var1) {
      this.m00 = var1.get();
      this.m10 = var1.get();
      this.m20 = var1.get();
      this.m30 = var1.get();
      this.m01 = var1.get();
      this.m11 = var1.get();
      this.m21 = var1.get();
      this.m31 = var1.get();
      this.m02 = var1.get();
      this.m12 = var1.get();
      this.m22 = var1.get();
      this.m32 = var1.get();
      this.m03 = var1.get();
      this.m13 = var1.get();
      this.m23 = var1.get();
      this.m33 = var1.get();
      return this;
   }

   @Override
   public a h(FloatBuffer var1) {
      var1.put(this.m00);
      var1.put(this.m01);
      var1.put(this.m02);
      var1.put(this.m03);
      var1.put(this.m10);
      var1.put(this.m11);
      var1.put(this.m12);
      var1.put(this.m13);
      var1.put(this.m20);
      var1.put(this.m21);
      var1.put(this.m22);
      var1.put(this.m23);
      var1.put(this.m30);
      var1.put(this.m31);
      var1.put(this.m32);
      var1.put(this.m33);
      return this;
   }

   @Override
   public a i(FloatBuffer var1) {
      var1.put(this.m00);
      var1.put(this.m10);
      var1.put(this.m20);
      var1.put(this.m30);
      var1.put(this.m01);
      var1.put(this.m11);
      var1.put(this.m21);
      var1.put(this.m31);
      var1.put(this.m02);
      var1.put(this.m12);
      var1.put(this.m22);
      var1.put(this.m32);
      var1.put(this.m03);
      var1.put(this.m13);
      var1.put(this.m23);
      var1.put(this.m33);
      return this;
   }

   public a j(FloatBuffer var1) {
      var1.put(this.m00);
      var1.put(this.m01);
      var1.put(this.m02);
      var1.put(this.m10);
      var1.put(this.m11);
      var1.put(this.m12);
      var1.put(this.m20);
      var1.put(this.m21);
      var1.put(this.m22);
      return this;
   }

   public static d a(d var0, d var1, d var2) {
      if (var2 == null) {
         var2 = new d();
      }

      var2.m00 = var0.m00 + var1.m00;
      var2.m01 = var0.m01 + var1.m01;
      var2.m02 = var0.m02 + var1.m02;
      var2.m03 = var0.m03 + var1.m03;
      var2.m10 = var0.m10 + var1.m10;
      var2.m11 = var0.m11 + var1.m11;
      var2.m12 = var0.m12 + var1.m12;
      var2.m13 = var0.m13 + var1.m13;
      var2.m20 = var0.m20 + var1.m20;
      var2.m21 = var0.m21 + var1.m21;
      var2.m22 = var0.m22 + var1.m22;
      var2.m23 = var0.m23 + var1.m23;
      var2.m30 = var0.m30 + var1.m30;
      var2.m31 = var0.m31 + var1.m31;
      var2.m32 = var0.m32 + var1.m32;
      var2.m33 = var0.m33 + var1.m33;
      return var2;
   }

   public static d b(d var0, d var1, d var2) {
      if (var2 == null) {
         var2 = new d();
      }

      var2.m00 = var0.m00 - var1.m00;
      var2.m01 = var0.m01 - var1.m01;
      var2.m02 = var0.m02 - var1.m02;
      var2.m03 = var0.m03 - var1.m03;
      var2.m10 = var0.m10 - var1.m10;
      var2.m11 = var0.m11 - var1.m11;
      var2.m12 = var0.m12 - var1.m12;
      var2.m13 = var0.m13 - var1.m13;
      var2.m20 = var0.m20 - var1.m20;
      var2.m21 = var0.m21 - var1.m21;
      var2.m22 = var0.m22 - var1.m22;
      var2.m23 = var0.m23 - var1.m23;
      var2.m30 = var0.m30 - var1.m30;
      var2.m31 = var0.m31 - var1.m31;
      var2.m32 = var0.m32 - var1.m32;
      var2.m33 = var0.m33 - var1.m33;
      return var2;
   }

   public static d c(d var0, d var1, d var2) {
      if (var2 == null) {
         var2 = new d();
      }

      float var3 = var0.m00 * var1.m00 + var0.m10 * var1.m01 + var0.m20 * var1.m02 + var0.m30 * var1.m03;
      float var4 = var0.m01 * var1.m00 + var0.m11 * var1.m01 + var0.m21 * var1.m02 + var0.m31 * var1.m03;
      float var5 = var0.m02 * var1.m00 + var0.m12 * var1.m01 + var0.m22 * var1.m02 + var0.m32 * var1.m03;
      float var6 = var0.m03 * var1.m00 + var0.m13 * var1.m01 + var0.m23 * var1.m02 + var0.m33 * var1.m03;
      float var7 = var0.m00 * var1.m10 + var0.m10 * var1.m11 + var0.m20 * var1.m12 + var0.m30 * var1.m13;
      float var8 = var0.m01 * var1.m10 + var0.m11 * var1.m11 + var0.m21 * var1.m12 + var0.m31 * var1.m13;
      float var9 = var0.m02 * var1.m10 + var0.m12 * var1.m11 + var0.m22 * var1.m12 + var0.m32 * var1.m13;
      float var10 = var0.m03 * var1.m10 + var0.m13 * var1.m11 + var0.m23 * var1.m12 + var0.m33 * var1.m13;
      float var11 = var0.m00 * var1.m20 + var0.m10 * var1.m21 + var0.m20 * var1.m22 + var0.m30 * var1.m23;
      float var12 = var0.m01 * var1.m20 + var0.m11 * var1.m21 + var0.m21 * var1.m22 + var0.m31 * var1.m23;
      float var13 = var0.m02 * var1.m20 + var0.m12 * var1.m21 + var0.m22 * var1.m22 + var0.m32 * var1.m23;
      float var14 = var0.m03 * var1.m20 + var0.m13 * var1.m21 + var0.m23 * var1.m22 + var0.m33 * var1.m23;
      float var15 = var0.m00 * var1.m30 + var0.m10 * var1.m31 + var0.m20 * var1.m32 + var0.m30 * var1.m33;
      float var16 = var0.m01 * var1.m30 + var0.m11 * var1.m31 + var0.m21 * var1.m32 + var0.m31 * var1.m33;
      float var17 = var0.m02 * var1.m30 + var0.m12 * var1.m31 + var0.m22 * var1.m32 + var0.m32 * var1.m33;
      float var18 = var0.m03 * var1.m30 + var0.m13 * var1.m31 + var0.m23 * var1.m32 + var0.m33 * var1.m33;
      var2.m00 = var3;
      var2.m01 = var4;
      var2.m02 = var5;
      var2.m03 = var6;
      var2.m10 = var7;
      var2.m11 = var8;
      var2.m12 = var9;
      var2.m13 = var10;
      var2.m20 = var11;
      var2.m21 = var12;
      var2.m22 = var13;
      var2.m23 = var14;
      var2.m30 = var15;
      var2.m31 = var16;
      var2.m32 = var17;
      var2.m33 = var18;
      return var2;
   }

   public static m a(d var0, m var1, m var2) {
      if (var2 == null) {
         var2 = new m();
      }

      float var3 = var0.m00 * var1.x + var0.m10 * var1.y + var0.m20 * var1.z + var0.m30 * var1.yG;
      float var4 = var0.m01 * var1.x + var0.m11 * var1.y + var0.m21 * var1.z + var0.m31 * var1.yG;
      float var5 = var0.m02 * var1.x + var0.m12 * var1.y + var0.m22 * var1.z + var0.m32 * var1.yG;
      float var6 = var0.m03 * var1.x + var0.m13 * var1.y + var0.m23 * var1.z + var0.m33 * var1.yG;
      var2.x = var3;
      var2.y = var4;
      var2.z = var5;
      var2.yG = var6;
      return var2;
   }

   @Override
   public a aUh() {
      return this.k(this);
   }

   public d a(org.lwjgl.util.vector.k var1) {
      return this.a(var1, this);
   }

   public d f(l var1) {
      return this.a(var1, this);
   }

   public d g(l var1) {
      return this.b(var1, this);
   }

   public d h(l var1) {
      return a(var1, this, this);
   }

   public static d a(l var0, d var1, d var2) {
      if (var2 == null) {
         var2 = new d();
      }

      var2.m00 = var1.m00 * var0.x;
      var2.m01 = var1.m01 * var0.x;
      var2.m02 = var1.m02 * var0.x;
      var2.m03 = var1.m03 * var0.x;
      var2.m10 = var1.m10 * var0.y;
      var2.m11 = var1.m11 * var0.y;
      var2.m12 = var1.m12 * var0.y;
      var2.m13 = var1.m13 * var0.y;
      var2.m20 = var1.m20 * var0.z;
      var2.m21 = var1.m21 * var0.z;
      var2.m22 = var1.m22 * var0.z;
      var2.m23 = var1.m23 * var0.z;
      return var2;
   }

   public d a(float var1, l var2) {
      return this.a(var1, var2, this);
   }

   public d a(float var1, l var2, d var3) {
      return a(var1, var2, this, var3);
   }

   public static d a(float var0, l var1, d var2, d var3) {
      if (var3 == null) {
         var3 = new d();
      }

      float var4 = (float)Math.cos(var0);
      float var5 = (float)Math.sin(var0);
      float var6 = 1.0F - var4;
      float var7 = var1.x * var1.y;
      float var8 = var1.y * var1.z;
      float var9 = var1.x * var1.z;
      float var10 = var1.x * var5;
      float var11 = var1.y * var5;
      float var12 = var1.z * var5;
      float var13 = var1.x * var1.x * var6 + var4;
      float var14 = var7 * var6 + var12;
      float var15 = var9 * var6 - var11;
      float var16 = var7 * var6 - var12;
      float var17 = var1.y * var1.y * var6 + var4;
      float var18 = var8 * var6 + var10;
      float var19 = var9 * var6 + var11;
      float var20 = var8 * var6 - var10;
      float var21 = var1.z * var1.z * var6 + var4;
      float var22 = var2.m00 * var13 + var2.m10 * var14 + var2.m20 * var15;
      float var23 = var2.m01 * var13 + var2.m11 * var14 + var2.m21 * var15;
      float var24 = var2.m02 * var13 + var2.m12 * var14 + var2.m22 * var15;
      float var25 = var2.m03 * var13 + var2.m13 * var14 + var2.m23 * var15;
      float var26 = var2.m00 * var16 + var2.m10 * var17 + var2.m20 * var18;
      float var27 = var2.m01 * var16 + var2.m11 * var17 + var2.m21 * var18;
      float var28 = var2.m02 * var16 + var2.m12 * var17 + var2.m22 * var18;
      float var29 = var2.m03 * var16 + var2.m13 * var17 + var2.m23 * var18;
      var3.m20 = var2.m00 * var19 + var2.m10 * var20 + var2.m20 * var21;
      var3.m21 = var2.m01 * var19 + var2.m11 * var20 + var2.m21 * var21;
      var3.m22 = var2.m02 * var19 + var2.m12 * var20 + var2.m22 * var21;
      var3.m23 = var2.m03 * var19 + var2.m13 * var20 + var2.m23 * var21;
      var3.m00 = var22;
      var3.m01 = var23;
      var3.m02 = var24;
      var3.m03 = var25;
      var3.m10 = var26;
      var3.m11 = var27;
      var3.m12 = var28;
      var3.m13 = var29;
      return var3;
   }

   public d a(l var1, d var2) {
      return b(var1, this, var2);
   }

   public d b(l var1, d var2) {
      return c(var1, this, var2);
   }

   public static d b(l var0, d var1, d var2) {
      if (var2 == null) {
         var2 = new d();
      }

      var2.m03 = var2.m03 + var0.x;
      var2.m13 = var2.m13 + var0.y;
      var2.m23 = var2.m23 + var0.z;
      return var2;
   }

   public static d c(l var0, d var1, d var2) {
      if (var2 == null) {
         var2 = new d();
      }

      var2.m30 = var2.m30 + (var1.m00 * var0.x + var1.m10 * var0.y + var1.m20 * var0.z);
      var2.m31 = var2.m31 + (var1.m01 * var0.x + var1.m11 * var0.y + var1.m21 * var0.z);
      var2.m32 = var2.m32 + (var1.m02 * var0.x + var1.m12 * var0.y + var1.m22 * var0.z);
      var2.m33 = var2.m33 + (var1.m03 * var0.x + var1.m13 * var0.y + var1.m23 * var0.z);
      return var2;
   }

   public d a(org.lwjgl.util.vector.k var1, d var2) {
      return a(var1, this, var2);
   }

   public static d a(org.lwjgl.util.vector.k var0, d var1, d var2) {
      if (var2 == null) {
         var2 = new d();
      }

      var2.m30 = var2.m30 + (var1.m00 * var0.x + var1.m10 * var0.y);
      var2.m31 = var2.m31 + (var1.m01 * var0.x + var1.m11 * var0.y);
      var2.m32 = var2.m32 + (var1.m02 * var0.x + var1.m12 * var0.y);
      var2.m33 = var2.m33 + (var1.m03 * var0.x + var1.m13 * var0.y);
      return var2;
   }

   public d k(d var1) {
      return b(this, var1);
   }

   public static d b(d var0, d var1) {
      if (var1 == null) {
         var1 = new d();
      }

      float var2 = var0.m00;
      float var3 = var0.m10;
      float var4 = var0.m20;
      float var5 = var0.m30;
      float var6 = var0.m01;
      float var7 = var0.m11;
      float var8 = var0.m21;
      float var9 = var0.m31;
      float var10 = var0.m02;
      float var11 = var0.m12;
      float var12 = var0.m22;
      float var13 = var0.m32;
      float var14 = var0.m03;
      float var15 = var0.m13;
      float var16 = var0.m23;
      float var17 = var0.m33;
      var1.m00 = var2;
      var1.m01 = var3;
      var1.m02 = var4;
      var1.m03 = var5;
      var1.m10 = var6;
      var1.m11 = var7;
      var1.m12 = var8;
      var1.m13 = var9;
      var1.m20 = var10;
      var1.m21 = var11;
      var1.m22 = var12;
      var1.m23 = var13;
      var1.m30 = var14;
      var1.m31 = var15;
      var1.m32 = var16;
      var1.m33 = var17;
      return var1;
   }

   @Override
   public float aUj() {
      float var1 = this.m00
         * (
            this.m11 * this.m22 * this.m33
               + this.m12 * this.m23 * this.m31
               + this.m13 * this.m21 * this.m32
               - this.m13 * this.m22 * this.m31
               - this.m11 * this.m23 * this.m32
               - this.m12 * this.m21 * this.m33
         );
      var1 -= this.m01
         * (
            this.m10 * this.m22 * this.m33
               + this.m12 * this.m23 * this.m30
               + this.m13 * this.m20 * this.m32
               - this.m13 * this.m22 * this.m30
               - this.m10 * this.m23 * this.m32
               - this.m12 * this.m20 * this.m33
         );
      var1 += this.m02
         * (
            this.m10 * this.m21 * this.m33
               + this.m11 * this.m23 * this.m30
               + this.m13 * this.m20 * this.m31
               - this.m13 * this.m21 * this.m30
               - this.m10 * this.m23 * this.m31
               - this.m11 * this.m20 * this.m33
         );
      return var1
         - this.m03
            * (
               this.m10 * this.m21 * this.m32
                  + this.m11 * this.m22 * this.m30
                  + this.m12 * this.m20 * this.m31
                  - this.m12 * this.m21 * this.m30
                  - this.m10 * this.m22 * this.m31
                  - this.m11 * this.m20 * this.m32
            );
   }

   private static float c(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      return var0 * (var4 * var8 - var5 * var7) + var1 * (var5 * var6 - var3 * var8) + var2 * (var3 * var7 - var4 * var6);
   }

   @Override
   public a aUf() {
      return c(this, this);
   }

   public static d c(d var0, d var1) {
      float var2 = var0.aUj();
      if (var2 != 0.0F) {
         if (var1 == null) {
            var1 = new d();
         }

         float var3 = 1.0F / var2;
         float var4 = c(var0.m11, var0.m12, var0.m13, var0.m21, var0.m22, var0.m23, var0.m31, var0.m32, var0.m33);
         float var5 = -c(var0.m10, var0.m12, var0.m13, var0.m20, var0.m22, var0.m23, var0.m30, var0.m32, var0.m33);
         float var6 = c(var0.m10, var0.m11, var0.m13, var0.m20, var0.m21, var0.m23, var0.m30, var0.m31, var0.m33);
         float var7 = -c(var0.m10, var0.m11, var0.m12, var0.m20, var0.m21, var0.m22, var0.m30, var0.m31, var0.m32);
         float var8 = -c(var0.m01, var0.m02, var0.m03, var0.m21, var0.m22, var0.m23, var0.m31, var0.m32, var0.m33);
         float var9 = c(var0.m00, var0.m02, var0.m03, var0.m20, var0.m22, var0.m23, var0.m30, var0.m32, var0.m33);
         float var10 = -c(var0.m00, var0.m01, var0.m03, var0.m20, var0.m21, var0.m23, var0.m30, var0.m31, var0.m33);
         float var11 = c(var0.m00, var0.m01, var0.m02, var0.m20, var0.m21, var0.m22, var0.m30, var0.m31, var0.m32);
         float var12 = c(var0.m01, var0.m02, var0.m03, var0.m11, var0.m12, var0.m13, var0.m31, var0.m32, var0.m33);
         float var13 = -c(var0.m00, var0.m02, var0.m03, var0.m10, var0.m12, var0.m13, var0.m30, var0.m32, var0.m33);
         float var14 = c(var0.m00, var0.m01, var0.m03, var0.m10, var0.m11, var0.m13, var0.m30, var0.m31, var0.m33);
         float var15 = -c(var0.m00, var0.m01, var0.m02, var0.m10, var0.m11, var0.m12, var0.m30, var0.m31, var0.m32);
         float var16 = -c(var0.m01, var0.m02, var0.m03, var0.m11, var0.m12, var0.m13, var0.m21, var0.m22, var0.m23);
         float var17 = c(var0.m00, var0.m02, var0.m03, var0.m10, var0.m12, var0.m13, var0.m20, var0.m22, var0.m23);
         float var18 = -c(var0.m00, var0.m01, var0.m03, var0.m10, var0.m11, var0.m13, var0.m20, var0.m21, var0.m23);
         float var19 = c(var0.m00, var0.m01, var0.m02, var0.m10, var0.m11, var0.m12, var0.m20, var0.m21, var0.m22);
         var1.m00 = var4 * var3;
         var1.m11 = var9 * var3;
         var1.m22 = var14 * var3;
         var1.m33 = var19 * var3;
         var1.m01 = var8 * var3;
         var1.m10 = var5 * var3;
         var1.m20 = var6 * var3;
         var1.m02 = var12 * var3;
         var1.m12 = var13 * var3;
         var1.m21 = var10 * var3;
         var1.m03 = var16 * var3;
         var1.m30 = var7 * var3;
         var1.m13 = var17 * var3;
         var1.m31 = var11 * var3;
         var1.m32 = var15 * var3;
         var1.m23 = var18 * var3;
         return var1;
      } else {
         return null;
      }
   }

   @Override
   public a aUg() {
      return this.l(this);
   }

   public d l(d var1) {
      return d(this, var1);
   }

   public static d d(d var0, d var1) {
      if (var1 == null) {
         var1 = new d();
      }

      var1.m00 = -var0.m00;
      var1.m01 = -var0.m01;
      var1.m02 = -var0.m02;
      var1.m03 = -var0.m03;
      var1.m10 = -var0.m10;
      var1.m11 = -var0.m11;
      var1.m12 = -var0.m12;
      var1.m13 = -var0.m13;
      var1.m20 = -var0.m20;
      var1.m21 = -var0.m21;
      var1.m22 = -var0.m22;
      var1.m23 = -var0.m23;
      var1.m30 = -var0.m30;
      var1.m31 = -var0.m31;
      var1.m32 = -var0.m32;
      var1.m33 = -var0.m33;
      return var1;
   }
}
