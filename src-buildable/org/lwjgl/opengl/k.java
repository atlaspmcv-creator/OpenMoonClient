package org.lwjgl.opengl;

import org.lwjgl.PointerBuffer;

abstract class k implements l {
   protected w byE;
   protected v bxF;
   protected f byF;

   protected k() {
   }

   @Override
   public void a(x var1) throws org.lwjgl.b {
      throw new UnsupportedOperationException();
   }

   @Override
   public void a(x var1, d var2) throws org.lwjgl.b {
      this.byE = (w)var1;
      this.bxF = g.aSL().b(this.byE, var2);
   }

   @Override
   public x aRR() {
      return this.byE;
   }

   public f aRS() {
      synchronized (r.byM) {
         return this.byF;
      }
   }

   public f aRT() throws org.lwjgl.b {
      synchronized (r.byM) {
         this.aTb();
         return new f(this.bxF, this.byF.aSl(), this.byF);
      }
   }

   @Override
   public void aQp() {
      ab.aQp();
   }

   @Override
   public void lc(int var1) {
      f.lc(var1);
   }

   @Override
   public void aRU() throws org.lwjgl.b {
      f.aRU();
   }

   @Override
   public void M(float var1, float var2, float var3) {
      GL11.glClearColor(var1, var2, var3, 0.0F);
      GL11.glClear(16384);
   }

   @Override
   public boolean aRV() throws org.lwjgl.b {
      synchronized (r.byM) {
         this.aTb();
         return this.byF.aRV();
      }
   }

   @Override
   public void aRW() throws org.lwjgl.b {
      synchronized (r.byM) {
         this.aTb();
         this.byF.aRW();
      }
   }

   @Override
   public void aRX() throws org.lwjgl.b {
      synchronized (r.byM) {
         this.aTb();
         if (this.byF.aRV()) {
            this.byF.aSa();
         }
      }
   }

   @Override
   public void destroy() {
      synchronized (r.byM) {
         if (this.byF != null) {
            try {
               this.aRX();
               this.byF.aSr();
               this.byF = null;
               if (this.bxF != null) {
                  this.bxF.destroy();
                  this.bxF = null;
               }
            } catch (org.lwjgl.b var4) {
               org.lwjgl.c.a("Exception occurred while destroying Drawable: " + var4);
            }
         }
      }
   }

   @Override
   public void c(PointerBuffer var1) throws org.lwjgl.b {
      synchronized (r.byM) {
         this.aTb();
         this.byF.c(var1);
      }
   }

   protected final void aTb() {
      if (this.byF == null) {
         throw new IllegalStateException("The Drawable has no context available.");
      }
   }
}
