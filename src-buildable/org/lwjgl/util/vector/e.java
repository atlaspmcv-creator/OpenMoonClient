package org.lwjgl.util.vector;

import java.nio.FloatBuffer;

public class e extends j implements i {
   private static final long serialVersionUID = 1L;
   public float x;
   public float y;
   public float z;
   public float yG;

   public e() {
      this.aUk();
   }

   public e(i var1) {
      this.a(var1);
   }

   public e(float var1, float var2, float var3, float var4) {
      this.r(var1, var2, var3, var4);
   }

   public void E(float var1, float var2) {
      this.x = var1;
      this.y = var2;
   }

   public void x(float var1, float var2, float var3) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
   }

   public void r(float var1, float var2, float var3, float var4) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
      this.yG = var4;
   }

   public e a(i var1) {
      this.x = var1.aBz();
      this.y = var1.aBA();
      this.z = var1.aBB();
      this.yG = var1.aUn();
      return this;
   }

   public e aUk() {
      return a(this);
   }

   public static e a(e var0) {
      var0.x = 0.0F;
      var0.y = 0.0F;
      var0.z = 0.0F;
      var0.yG = 1.0F;
      return var0;
   }

   @Override
   public float aUl() {
      return this.x * this.x + this.y * this.y + this.z * this.z + this.yG * this.yG;
   }

   public static e a(e var0, e var1) {
      float var2 = 1.0F / var0.aUo();
      if (var1 == null) {
         var1 = new e();
      }

      var1.r(var0.x * var2, var0.y * var2, var0.z * var2, var0.yG * var2);
      return var1;
   }

   public e b(e var1) {
      return a(this, var1);
   }

   public static float b(e var0, e var1) {
      return var0.x * var1.x + var0.y * var1.y + var0.z * var1.z + var0.yG * var1.yG;
   }

   public e c(e var1) {
      return c(this, var1);
   }

   public static e c(e var0, e var1) {
      if (var1 == null) {
         var1 = new e();
      }

      var1.x = -var0.x;
      var1.y = -var0.y;
      var1.z = -var0.z;
      var1.yG = var0.yG;
      return var1;
   }

   @Override
   public j aUm() {
      return c(this, this);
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
      return a(var1, this, this);
   }

   public static e a(float var0, e var1, e var2) {
      if (var2 == null) {
         var2 = new e();
      }

      var2.x = var1.x * var0;
      var2.y = var1.y * var0;
      var2.z = var1.z * var0;
      var2.yG = var1.yG * var0;
      return var2;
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
   public final float aBz() {
      return this.x;
   }

   @Override
   public final float aBA() {
      return this.y;
   }

   public final void fF(float var1) {
      this.x = var1;
   }

   public final void fG(float var1) {
      this.y = var1;
   }

   public void fH(float var1) {
      this.z = var1;
   }

   @Override
   public float aBB() {
      return this.z;
   }

   public void fI(float var1) {
      this.yG = var1;
   }

   @Override
   public float aUn() {
      return this.yG;
   }

   @Override
   public String toString() {
      return "Quaternion: " + this.x + " " + this.y + " " + this.z + " " + this.yG;
   }

   public static e a(e var0, e var1, e var2) {
      if (var2 == null) {
         var2 = new e();
      }

      var2.r(
         var0.x * var1.yG + var0.yG * var1.x + var0.y * var1.z - var0.z * var1.y,
         var0.y * var1.yG + var0.yG * var1.y + var0.z * var1.x - var0.x * var1.z,
         var0.z * var1.yG + var0.yG * var1.z + var0.x * var1.y - var0.y * var1.x,
         var0.yG * var1.yG - var0.x * var1.x - var0.y * var1.y - var0.z * var1.z
      );
      return var2;
   }

   public static e b(e var0, e var1, e var2) {
      float var3 = var1.aUl();
      var3 = var3 == 0.0 ? var3 : 1.0F / var3;
      if (var2 == null) {
         var2 = new e();
      }

      var2.r(
         (var0.x * var1.yG - var0.yG * var1.x - var0.y * var1.z + var0.z * var1.y) * var3,
         (var0.y * var1.yG - var0.yG * var1.y - var0.z * var1.x + var0.x * var1.z) * var3,
         (var0.z * var1.yG - var0.yG * var1.z - var0.x * var1.y + var0.y * var1.x) * var3,
         (var0.yG * var1.yG + var0.x * var1.x + var0.y * var1.y + var0.z * var1.z) * var3
      );
      return var2;
   }

   public final void c(m var1) {
      this.x = var1.x;
      this.y = var1.y;
      this.z = var1.z;
      float var2 = (float)Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
      float var3 = (float)(Math.sin(0.5 * var1.yG) / var2);
      this.x *= var3;
      this.y *= var3;
      this.z *= var3;
      this.yG = (float)Math.cos(0.5 * var1.yG);
   }

   public final e m(d var1) {
      return a(var1, this);
   }

   public static e a(d var0, e var1) {
      return var1.d(var0.m00, var0.m01, var0.m02, var0.m10, var0.m11, var0.m12, var0.m20, var0.m21, var0.m22);
   }

   public final e f(c var1) {
      return a(var1, this);
   }

   public static e a(c var0, e var1) {
      return var1.d(var0.m00, var0.m01, var0.m02, var0.m10, var0.m11, var0.m12, var0.m20, var0.m21, var0.m22);
   }

   private e d(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      float var11 = var1 + var5 + var9;
      if (var11 >= 0.0) {
         float var10 = (float)Math.sqrt(var11 + 1.0);
         this.yG = var10 * 0.5F;
         var10 = 0.5F / var10;
         this.x = (var8 - var6) * var10;
         this.y = (var3 - var7) * var10;
         this.z = (var4 - var2) * var10;
      } else {
         float var12 = Math.max(Math.max(var1, var5), var9);
         if (var12 == var1) {
            float var14 = (float)Math.sqrt(var1 - (var5 + var9) + 1.0);
            this.x = var14 * 0.5F;
            var14 = 0.5F / var14;
            this.y = (var2 + var4) * var14;
            this.z = (var7 + var3) * var14;
            this.yG = (var8 - var6) * var14;
         } else if (var12 == var5) {
            float var16 = (float)Math.sqrt(var5 - (var9 + var1) + 1.0);
            this.y = var16 * 0.5F;
            var16 = 0.5F / var16;
            this.z = (var6 + var8) * var16;
            this.x = (var2 + var4) * var16;
            this.yG = (var3 - var7) * var16;
         } else {
            float var18 = (float)Math.sqrt(var9 - (var1 + var5) + 1.0);
            this.z = var18 * 0.5F;
            var18 = 0.5F / var18;
            this.x = (var7 + var3) * var18;
            this.y = (var6 + var8) * var18;
            this.yG = (var4 - var2) * var18;
         }
      }

      return this;
   }
}
