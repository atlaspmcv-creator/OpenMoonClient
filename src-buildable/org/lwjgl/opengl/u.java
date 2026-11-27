package org.lwjgl.opengl;

import java.nio.IntBuffer;
import org.lwjgl.BufferUtils;

public final class u extends org.lwjgl.opengl.k {
   public static final int byN = 0;
   public static final int byO = 2;
   public static final int byP = 4;
   public static final int byQ = 8;
   public static final int byR = 8315;
   public static final int byS = 8316;
   public static final int byT = 8317;
   public static final int byU = 8318;
   public static final int byV = 8319;
   public static final int byW = 8320;
   public static final int byX = 8321;
   public static final int byY = 8322;
   public static final int byZ = 8323;
   public static final int bza = 8324;
   public static final int bzb = 8325;
   public static final int bzc = 8326;
   public static final int bzd = 8359;
   private final int bze;
   private final int bzf;

   public u(int var1, int var2, w var3, j var4) throws org.lwjgl.b {
      this(var1, var2, var3, null, var4);
   }

   public u(int var1, int var2, w var3, y var4, j var5) throws org.lwjgl.b {
      this(var1, var2, var3, var4, var5, null);
   }

   public u(int var1, int var2, w var3, y var4, j var5, d var6) throws org.lwjgl.b {
      if (var3 == null) {
         throw new NullPointerException("Pixel format must be non-null");
      }

      this.bze = var1;
      this.bzf = var2;
      this.bxF = a(var1, var2, var3, var6, var4);
      Object var7 = null;
      if (var5 == null) {
         var5 = g.aSK();
      }

      if (var5 != null) {
         var7 = ((l)var5).aTd();
      }
   }

   private static v a(int var0, int var1, w var2, d var3, y var4) throws org.lwjgl.b {
      if (var4 == null) {
         IntBuffer var5 = BufferUtils.createIntBuffer(1);
         return g.aSL().a(var0, var1, var2, var3, null, var5);
      } else {
         return g.aSL().a(var0, var1, var2, var3, var4.bAc, var4.bAd);
      }
   }

   public synchronized boolean aTg() {
      this.aTb();
      return g.aSL().a(this.bxF);
   }

   public static int aRe() {
      return g.aSL().aSU();
   }

   public synchronized void cK(int var1, int var2) {
      this.aTb();
      g.aSL().a(this.bxF, var1, var2);
   }

   public synchronized void lf(int var1) {
      this.aTb();
      g.aSL().b(this.bxF, var1);
   }

   public synchronized void lg(int var1) {
      this.aTb();
      g.aSL().a(this.bxF, var1);
   }

   public synchronized int Ee() {
      this.aTb();
      return this.bzf;
   }

   public synchronized int Ef() {
      this.aTb();
      return this.bze;
   }

   static {
      org.lwjgl.f.aJi();
   }
}
