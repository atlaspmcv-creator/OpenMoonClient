import java.util.Arrays;

public final class DispatcherStats {
   private final String label;
   private final long[] countHistory = new long[240];
   private final long[] vertexHistory = new long[240];
   private final long[] timeHistory = new long[240];
   private long pendingCount;
   private long pendingVertices;
   private long pendingNanos;

   DispatcherStats(String text) {
      this.label = text;
   }

   String name() {
      return this.label;
   }

   long[] getCountHistory() {
      return this.countHistory;
   }

   long[] getVertexHistory() {
      return this.vertexHistory;
   }

   long[] getTimeHistory() {
      return this.timeHistory;
   }

   void add(long longValue, long longValue2) {
      this.pendingCount++;
      this.pendingVertices += longValue;
      this.pendingNanos += longValue2;
   }

   void flush(int value) {
      this.countHistory[value] = this.pendingCount;
      this.vertexHistory[value] = this.pendingVertices;
      this.timeHistory[value] = this.pendingNanos;
      this.pendingCount = 0L;
      this.pendingVertices = 0L;
      this.pendingNanos = 0L;
   }

   void clear() {
      Arrays.fill(this.countHistory, 0L);
      Arrays.fill(this.vertexHistory, 0L);
      Arrays.fill(this.timeHistory, 0L);
      this.pendingCount = 0L;
      this.pendingVertices = 0L;
      this.pendingNanos = 0L;
   }
}
