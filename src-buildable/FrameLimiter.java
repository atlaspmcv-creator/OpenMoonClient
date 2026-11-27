import org.lwjgl.f;

public class FrameLimiter {
   private static final long nanosPerSecond = 1000000000L;
   private long nextFrameTime = 0L;
   private boolean initialized = false;
   private final FrameLimiter.Average sleepAverage = new FrameLimiter.Average(10);
   private final FrameLimiter.Average yieldAverage = new FrameLimiter.Average(10);

   public void C(int value) {
      if (value > 0) {
         if (!this.initialized) {
            this.init();
         }

         try {
            long longValue = this.currentTimeNanos();

            while (this.nextFrameTime - longValue > this.sleepAverage.average()) {
               Thread.sleep(1L);
               long longValue2;
               this.sleepAverage.add((longValue2 = this.currentTimeNanos()) - longValue);
               longValue = longValue2;
            }

            this.sleepAverage.decay();
            longValue = this.currentTimeNanos();

            while (this.nextFrameTime - longValue > this.yieldAverage.average()) {
               Thread.yield();
               long longValue3;
               this.yieldAverage.add((longValue3 = this.currentTimeNanos()) - longValue);
               longValue = longValue3;
            }
         } catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
         }

         this.nextFrameTime = Math.max(this.nextFrameTime + 1000000000L / value, this.currentTimeNanos());
      }
   }

   private void init() {
      this.initialized = true;
      this.sleepAverage.fill(1000000L);
      this.yieldAverage.fill((int)(-(this.currentTimeNanos() - this.currentTimeNanos()) * 1.333));
      this.nextFrameTime = this.currentTimeNanos();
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

   private long currentTimeNanos() {
      return System.currentTimeMillis() * 1000000000L / f.aQZ();
   }

   private static class Average {
      private final long[] samples;
      private int index;
      private static final long maxAverageNanos = 10000000L;
      private static final float decayFactor = 0.9F;

      public Average(int value) {
         this.samples = new long[value];
         this.index = 0;
      }

      public void fill(long longValue) {
         while (this.index < this.samples.length) {
            this.samples[this.index++] = longValue;
         }
      }

      public void add(long longValue) {
         this.samples[this.index++ % this.samples.length] = longValue;
         this.index = this.index % this.samples.length;
      }

      public long average() {
         long longValue = 0L;

         for (long longValue2 : this.samples) {
            longValue += longValue2;
         }

         return longValue / this.samples.length;
      }

      public void decay() {
         if (this.average() > 10000000L) {
            for (int value = 0; value < this.samples.length; value++) {
               this.samples[value] = (long)((float)this.samples[value] * 0.9F);
            }
         }
      }
   }
}
