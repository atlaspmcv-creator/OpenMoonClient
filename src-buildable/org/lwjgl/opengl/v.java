package org.lwjgl.opengl;

import java.nio.ByteBuffer;

abstract class v {
   private final ByteBuffer bzg;
   private Thread bzh;
   private int bzi;

   protected v(ByteBuffer var1) {
      this.bzg = var1;
   }

   private void aTh() throws org.lwjgl.b {
      this.aTj();
   }

   public final synchronized void aTi() throws org.lwjgl.b {
      if (this.bzi <= 0) {
         throw new IllegalStateException("PeerInfo not locked!");
      }

      if (Thread.currentThread() != this.bzh) {
         throw new IllegalStateException("PeerInfo already locked by " + this.bzh);
      }

      this.bzi--;
      if (this.bzi == 0) {
         this.aTk();
         this.bzh = null;
         this.notify();
      }
   }

   protected abstract void aTj() throws org.lwjgl.b;

   protected abstract void aTk() throws org.lwjgl.b;

   public final synchronized ByteBuffer aTl() throws org.lwjgl.b {
      Thread var1 = Thread.currentThread();

      while (this.bzh != null && this.bzh != var1) {
         try {
            this.wait();
         } catch (InterruptedException var3) {
            org.lwjgl.c.a("Interrupted while waiting for PeerInfo lock: " + var3);
         }
      }

      if (this.bzi == 0) {
         this.bzh = var1;
         this.aTj();
      }

      this.bzi++;
      return this.aTm();
   }

   protected final ByteBuffer aTm() {
      return this.bzg;
   }

   public void destroy() {
   }
}
