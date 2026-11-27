package org.lwjgl.opengl;

public final class w implements x {
   private int byB;
   private int bzj;
   private int Ch;
   private int JR;
   private int bzk;
   private int bzl;
   private int bzm;
   private int bzn;
   private int bzo;
   private boolean bzp;
   private boolean bzq;
   private boolean bzr;
   private boolean bzs;

   public w() {
      this(0, 8, 0);
   }

   public w(int var1, int var2, int var3) {
      this(var1, var2, var3, 0);
   }

   public w(int var1, int var2, int var3, int var4) {
      this(0, var1, var2, var3, var4);
   }

   public w(int var1, int var2, int var3, int var4, int var5) {
      this(var1, var2, var3, var4, var5, 0, 0, 0, false);
   }

   public w(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, false);
   }

   public w(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, boolean var10) {
      this.byB = var1;
      this.bzj = var2;
      this.Ch = var3;
      this.JR = var4;
      this.bzk = var5;
      this.bzm = var6;
      this.bzn = var7;
      this.bzo = var8;
      this.bzp = var9;
      this.bzq = var10;
      this.bzr = false;
      this.bzs = false;
   }

   private w(w var1) {
      this.byB = var1.byB;
      this.bzj = var1.bzj;
      this.Ch = var1.Ch;
      this.JR = var1.JR;
      this.bzk = var1.bzk;
      this.bzl = var1.bzl;
      this.bzm = var1.bzm;
      this.bzn = var1.bzn;
      this.bzo = var1.bzo;
      this.bzp = var1.bzp;
      this.bzq = var1.bzq;
      this.bzr = var1.bzr;
      this.bzs = var1.bzs;
   }

   public int aSZ() {
      return this.byB;
   }

   public w lh(int var1) {
      if (var1 < 0) {
         throw new IllegalArgumentException("Invalid number of bits per pixel specified: " + var1);
      }

      w var2 = new w(this);
      var2.byB = var1;
      return var2;
   }

   public int aTn() {
      return this.bzj;
   }

   public w li(int var1) {
      if (var1 < 0) {
         throw new IllegalArgumentException("Invalid number of alpha bits specified: " + var1);
      }

      w var2 = new w(this);
      var2.bzj = var1;
      return var2;
   }

   public int aTo() {
      return this.Ch;
   }

   public w lj(int var1) {
      if (var1 < 0) {
         throw new IllegalArgumentException("Invalid number of depth bits specified: " + var1);
      }

      w var2 = new w(this);
      var2.Ch = var1;
      return var2;
   }

   public int aTp() {
      return this.JR;
   }

   public w lk(int var1) {
      if (var1 < 0) {
         throw new IllegalArgumentException("Invalid number of stencil bits specified: " + var1);
      }

      w var2 = new w(this);
      var2.JR = var1;
      return var2;
   }

   public int aTq() {
      return this.bzk;
   }

   public w ll(int var1) {
      if (var1 < 0) {
         throw new IllegalArgumentException("Invalid number of samples specified: " + var1);
      }

      w var2 = new w(this);
      var2.bzk = var1;
      return var2;
   }

   public w lm(int var1) {
      return this.cL(var1, this.bzk);
   }

   public w cL(int var1, int var2) {
      if (var1 >= 0 && var2 >= var1) {
         w var3 = new w(this);
         var3.bzk = var2;
         var3.bzl = var1;
         return var3;
      } else {
         throw new IllegalArgumentException("Invalid number of coverage samples specified: " + var2 + " - " + var1);
      }
   }

   public int aTr() {
      return this.bzm;
   }

   public w ln(int var1) {
      if (var1 < 0) {
         throw new IllegalArgumentException("Invalid number of auxiliary buffers specified: " + var1);
      }

      w var2 = new w(this);
      var2.bzm = var1;
      return var2;
   }

   public int aTs() {
      return this.bzn;
   }

   public w lo(int var1) {
      if (var1 < 0) {
         throw new IllegalArgumentException("Invalid number of bits per pixel in the accumulation buffer specified: " + var1);
      }

      w var2 = new w(this);
      var2.bzn = var1;
      return var2;
   }

   public int aTt() {
      return this.bzo;
   }

   public w lp(int var1) {
      if (var1 < 0) {
         throw new IllegalArgumentException("Invalid number of alpha bits in the accumulation buffer specified: " + var1);
      }

      w var2 = new w(this);
      var2.bzo = var1;
      return var2;
   }

   public boolean aTu() {
      return this.bzp;
   }

   public w eJ(boolean var1) {
      w var2 = new w(this);
      var2.bzp = var1;
      return var2;
   }

   public boolean aTv() {
      return this.bzq;
   }

   public w eK(boolean var1) {
      w var2 = new w(this);
      var2.bzq = var1;
      if (var1) {
         var2.bzr = false;
      }

      return var2;
   }

   public w eL(boolean var1) {
      w var2 = new w(this);
      var2.bzr = var1;
      if (var1) {
         var2.bzq = false;
      }

      return var2;
   }

   public boolean aTw() {
      return this.bzs;
   }

   public w eM(boolean var1) {
      w var2 = new w(this);
      var2.bzs = var1;
      return var2;
   }
}
