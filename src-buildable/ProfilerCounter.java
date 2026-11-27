import java.util.Arrays;

public final class ProfilerCounter {
   private final String CA;
   private final ProfilerCounter.Unit CB;
   private final long[] CC = new long[240];
   private long CD;

   ProfilerCounter(String text, ProfilerCounter.Unit unit2) {
      this.CA = text;
      this.CB = unit2;
   }

   public void increment() {
      this.add(1L);
   }

   public void add(long longValue) {
      if (Profiler.isRecording()) {
         this.CD += longValue;
      }
   }

   String name() {
      return this.CA;
   }

   ProfilerCounter.Unit unit() {
      return this.CB;
   }

   long[] samples() {
      return this.CC;
   }

   void F(int value) {
      this.CC[value] = this.CD;
      this.CD = 0L;
   }

   void clear() {
      Arrays.fill(this.CC, 0L);
      this.CD = 0L;
   }

   public enum Unit {
      COUNT,
      PIXELS,
      BYTES;
   }
}
