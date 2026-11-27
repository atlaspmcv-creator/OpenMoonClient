public final class Stopwatch {
   private long time = System.nanoTime() / 1000000L;

   public boolean hasElapsed(long longValue) {
      return this.time() >= longValue;
   }

   public void reset() {
      this.time = System.nanoTime() / 1000000L;
   }

   public boolean checkAndReset(long longValue) {
      if (this.time() >= longValue) {
         this.reset();
         return true;
      } else {
         return false;
      }
   }

   public long time() {
      return System.nanoTime() / 1000000L - this.time;
   }
}
