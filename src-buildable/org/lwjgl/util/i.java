package org.lwjgl.util;

public class i {
   private static long bBe = org.lwjgl.f.aQZ();
   private static final int bBf = 50;
   private static int bBg;
   private static long currentTime;
   private long startTime;
   private long bBh;
   private boolean bBi;

   public i() {
      this.si();
      this.aTI();
   }

   public float aTG() {
      if (!this.bBi) {
         this.bBh = currentTime - this.startTime;
      }

      return (float)((double)this.bBh / bBe);
   }

   public boolean aTH() {
      return this.bBi;
   }

   public void pause() {
      this.bBi = true;
   }

   public void si() {
      this.dP(0.0F);
   }

   public void aTI() {
      this.bBi = false;
      this.startTime = currentTime - this.bBh;
   }

   public void dP(float var1) {
      long var2 = (long)((double)var1 * bBe);
      this.startTime = currentTime - var2;
      this.bBh = var2;
   }

   public static void PI() {
      currentTime = org.lwjgl.f.pB();
      bBg++;
      if (bBg > 50) {
         bBg = 0;
         bBe = org.lwjgl.f.aQZ();
      }
   }

   @Override
   public String toString() {
      return "Timer[Time=" + this.aTG() + ", Paused=" + this.bBi + "]";
   }

   static {
      PI();
   }
}
