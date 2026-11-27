package org.lwjgl.opengl;

import java.nio.ByteBuffer;
import org.lwjgl.PointerBuffer;
import org.lwjgl.glfw.GLFW;

final class f implements c {
   private static final ThreadLocal<f> bxD = new ThreadLocal<>();
   private final ByteBuffer bxE;
   private final v bxF;
   private final d bxG;
   private final boolean bxH;
   private boolean buV;
   private boolean bxI;
   private Thread bxJ;
   private boolean bxK;

   v aSk() {
      return this.bxF;
   }

   d aSl() {
      return this.bxG;
   }

   static f aSm() {
      return bxD.get();
   }

   f(v var1, d var2, f var3) throws org.lwjgl.b {
      synchronized (var3 != null ? var3 : this) {
         if (var3 != null && var3.buV) {
            throw new IllegalArgumentException("Shared context is destroyed");
         }

         this.bxF = var1;
         this.bxG = var2;
         this.bxH = false;
         this.bxE = null;
      }
   }

   @Override
   public void aSa() throws org.lwjgl.b {
      f var1 = aSm();
      if (var1 != null) {
         GLFW.glfwMakeContextCurrent(0L);
         this.bxK = false;
         bxD.set(null);
         synchronized (var1) {
            var1.bxJ = null;
            var1.aSq();
         }
      }
   }

   @Override
   public synchronized void aSb() throws org.lwjgl.b {
      if (this.buV) {
         throw new IllegalStateException("Context is destroyed");
      }
   }

   public synchronized void jy() {
      if (this.buV) {
         throw new IllegalStateException("Context is destroyed");
      }
   }

   public static void aRU() throws org.lwjgl.b {
      g.aRU();
   }

   private boolean aSn() {
      return this.bxJ == null || Thread.currentThread() == this.bxJ;
   }

   private void aSo() {
      if (!this.aSn()) {
         throw new IllegalStateException("From thread " + Thread.currentThread() + ": " + this.bxJ + " already has the context current");
      }
   }

   @Override
   public synchronized void aRW() throws org.lwjgl.b {
      this.aSo();
      if (this.buV) {
         throw new IllegalStateException("Context is destroyed");
      }

      this.bxJ = Thread.currentThread();
      bxD.set(this);
      GLFW.glfwMakeContextCurrent(g.a.bym);
      this.bxK = true;
   }

   ByteBuffer aSp() {
      return this.bxE;
   }

   @Override
   public synchronized boolean aRV() throws org.lwjgl.b {
      if (this.buV) {
         throw new IllegalStateException("Context is destroyed");
      } else {
         return this.bxK;
      }
   }

   private void aSq() {
      if (!this.buV && this.bxI) {
         try {
            this.aSb();
            this.buV = true;
            this.bxJ = null;
            g.destroy();
         } catch (org.lwjgl.b var2) {
            org.lwjgl.c.a("Exception occurred while destroying context: " + var2);
         }
      }
   }

   public static void lc(int var0) {
      GLFW.glfwSwapInterval(var0);
   }

   public synchronized void aSr() throws org.lwjgl.b {
      this.aSo();
      this.destroy();
   }

   public synchronized void destroy() throws org.lwjgl.b {
      if (!this.buV) {
         this.bxI = true;
         boolean var1 = this.aRV();
         int var2 = 0;
         if (var1) {
            if (p.aTf() != null && p.aTf().OpenGL11) {
               var2 = GL11.glGetError();
            }

            this.aSa();
         }

         this.aSq();
         if (var1 && var2 != 0) {
            throw new t(var2);
         }
      }
   }

   public synchronized void c(PointerBuffer var1) throws org.lwjgl.b {
      ByteBuffer var2 = this.bxF.aTl();
   }

   static {
      org.lwjgl.f.aJi();
   }
}
