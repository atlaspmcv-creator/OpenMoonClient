import org.lwjgl.f;

public class FrameLimiter {
   private static final long vV = 1000000000L;
   private long vW = 0L;
   private boolean vX = false;
   private final FrameLimiter.Average vY = new FrameLimiter.Average(10);
   private final FrameLimiter.Average vZ = new FrameLimiter.Average(10);

   public void C(int value) {
      if (value > 0) {
         if (!this.vX) {
            this.pA();
         }

         try {
            long longValue = this.pB();

            while (this.vW - longValue > this.vY.pD()) {
               Thread.sleep(1L);
               long longValue2;
               this.vY.h((longValue2 = this.pB()) - longValue);
               longValue = longValue2;
            }

            this.vY.pE();
            longValue = this.pB();

            while (this.vW - longValue > this.vZ.pD()) {
               Thread.yield();
               long longValue3;
               this.vZ.h((longValue3 = this.pB()) - longValue);
               longValue = longValue3;
            }
         } catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
         }

         this.vW = Math.max(this.vW + 1000000000L / value, this.pB());
      }
   }

   private void pA() {
      this.vX = true;
      this.vY.g(1000000L);
      this.vZ.g((int)(-(this.pB() - this.pB()) * 1.333));
      this.vW = this.pB();
      String text = System.getProperty("os.name");
      if (text.startsWith("Win")) {
         Thread thread = new Thread(() -> {
            try {
               Thread.sleep(Long.MAX_VALUE);
            } catch (Exception exception) {
            }
         });
         thread.setName("LWJGL Timer");
         thread.setDaemon(true);
         thread.start();
      }
   }

   private long pB() {
      return System.currentTimeMillis() * 1000000000L / f.aQZ();
   }

   private static class Average {
      private final long[] wa;
      private int vu;
      private static final long wb = 10000000L;
      private static final float wc = 0.9F;

      public Average(int value) {
         this.wa = new long[value];
         this.vu = 0;
      }

      public void g(long longValue) {
         while (this.vu < this.wa.length) {
            this.wa[this.vu++] = longValue;
         }
      }

      public void h(long longValue) {
         this.wa[this.vu++ % this.wa.length] = longValue;
         this.vu = this.vu % this.wa.length;
      }

      public long pD() {
         long longValue = 0L;

         for (long longValue2 : this.wa) {
            longValue += longValue2;
         }

         return longValue / this.wa.length;
      }

      public void pE() {
         if (this.pD() > 10000000L) {
            for (int value = 0; value < this.wa.length; value++) {
               this.wa[value] = (long)((float)this.wa[value] * 0.9F);
            }
         }
      }
   }
}
