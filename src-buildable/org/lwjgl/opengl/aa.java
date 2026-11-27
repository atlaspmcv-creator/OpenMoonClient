package org.lwjgl.opengl;

class aa {
   private static final long bAe = 1000000000L;
   private static long vW = 0L;
   private static boolean vX = false;
   private static final aa.a bAf = new aa.a(10);
   private static final aa.a bAg = new aa.a(10);

   public static void C(int var0) {
      if (var0 > 0) {
         if (!vX) {
            pA();
         }

         try {
            long var1 = pB();

            while (vW - var1 > bAf.pD()) {
               Thread.sleep(1L);
               long var3;
               bAf.h((var3 = pB()) - var1);
               var1 = var3;
            }

            bAf.pE();
            var1 = pB();

            while (vW - var1 > bAg.pD()) {
               Thread.yield();
               long var7;
               bAg.h((var7 = pB()) - var1);
               var1 = var7;
            }
         } catch (InterruptedException var5) {
         }

         vW = Math.max(vW + 1000000000L / var0, pB());
      }
   }

   private static void pA() {
      vX = true;
      bAf.g(1000000L);
      bAg.g((int)(-(pB() - pB()) * 1.333));
      vW = pB();
      String var0 = System.getProperty("os.name");
      if (var0.startsWith("Win")) {
         Thread var1 = new Thread(() -> {
            try {
               Thread.sleep(Long.MAX_VALUE);
            } catch (Exception var1x) {
            }
         });
         var1.setName("LWJGL Timer");
         var1.setDaemon(true);
         var1.start();
      }
   }

   private static long pB() {
      return System.currentTimeMillis() * 1000000000L / org.lwjgl.f.aQZ();
   }

   private static class a {
      private final long[] bAh;
      private int vu;
      private static final long bAi = 10000000L;
      private static final float bAj = 0.9F;

      public a(int var1) {
         this.bAh = new long[var1];
         this.vu = 0;
      }

      public void g(long var1) {
         while (this.vu < this.bAh.length) {
            this.bAh[this.vu++] = var1;
         }
      }

      public void h(long var1) {
         this.bAh[this.vu++ % this.bAh.length] = var1;
         this.vu = this.vu % this.bAh.length;
      }

      public long pD() {
         long var1 = 0L;

         for (long var6 : this.bAh) {
            var1 += var6;
         }

         return var1 / this.bAh.length;
      }

      public void pE() {
         if (this.pD() > 10000000L) {
            for (int var1 = 0; var1 < this.bAh.length; var1++) {
               this.bAh[var1] = (long)((float)this.bAh[var1] * 0.9F);
            }
         }
      }
   }
}
