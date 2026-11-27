import java.util.ArrayDeque;
import java.util.Arrays;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL33;
import org.lwjgl.opengl.GLCapabilities;
import org.lwjgl.opengl.o;

final class GpuTimerQueryPool {
   private static final int maxPendingQueries = 6;
   private static final int maxQueries = 1024;
   private final ArrayDeque<GpuTimerQueryPool.TimerQueryEntry> pendingQueries = new ArrayDeque<>();
   private final ArrayDeque<GpuTimerQueryPool.TimerQueryEntry> freeQueries = new ArrayDeque<>();
   private int[] freeQueryIds = new int[64];
   private int freeQueryCount;
   private GpuTimerQueryPool.TimerQueryEntry currentQuery = new GpuTimerQueryPool.TimerQueryEntry();
   private Boolean supported;
   private long lastTimestamp = -1L;

   boolean isSupported() {
      if (this.supported == null) {
         GLCapabilities gLCapabilities = GL.getCapabilities();
         this.supported = gLCapabilities.OpenGL33 || gLCapabilities.GL_ARB_timer_query;
      }

      return this.supported;
   }

   long getLastTimestamp() {
      return this.lastTimestamp;
   }

   int beginQuery() {
      if (this.isSupported() && this.pendingQueries.size() < 6 && this.currentQuery.queryCount < 1024) {
         int value = this.acquireQueryId();
         GL33.glQueryCounter(value, 36392);
         this.currentQuery.addQueryId(value);
         return value;
      } else {
         return -1;
      }
   }

   void addQuery(ProfilerNode profilerNode, int value, int value2) {
      this.currentQuery.addQuery(profilerNode, value, value2);
   }

   void endQuery(long longValue) {
      this.currentQuery.timestamp = longValue;
      this.pendingQueries.addLast(this.currentQuery);
      this.currentQuery = this.freeQueries.isEmpty() ? new GpuTimerQueryPool.TimerQueryEntry() : this.freeQueries.pollFirst();
   }

   void pollResults() {
      while (!this.pendingQueries.isEmpty()) {
         GpuTimerQueryPool.TimerQueryEntry timerQueryEntry = this.pendingQueries.peekFirst();
         if (timerQueryEntry.queryCount > 0) {
            int value = timerQueryEntry.queryIds[timerQueryEntry.queryCount - 1];
            if (o.glGetQueryObjecti(value, 34919) == 0) {
               return;
            }
         }

         int value2 = Profiler.frameIndex(timerQueryEntry.timestamp);

         for (int value3 = 0; value3 < timerQueryEntry.queryRangeCount; value3++) {
            long longValue = GL33.glGetQueryObjecti64(timerQueryEntry.startQueryIds[value3], 34918);
            long longValue2 = GL33.glGetQueryObjecti64(timerQueryEntry.endQueryIds[value3], 34918);
            timerQueryEntry.profilerNodes[value3].addGpuTime(value2, Math.max(0L, longValue2 - longValue));
         }

         this.lastTimestamp = timerQueryEntry.timestamp;
         this.releaseQuery(this.pendingQueries.pollFirst());
      }
   }

   void clear() {
      for (GpuTimerQueryPool.TimerQueryEntry timerQueryEntry : this.pendingQueries) {
         this.releaseQuery(timerQueryEntry);
      }

      this.pendingQueries.clear();
      this.releaseQuery(this.currentQuery);
      this.currentQuery = this.freeQueries.isEmpty() ? new GpuTimerQueryPool.TimerQueryEntry() : this.freeQueries.pollFirst();
      if (this.freeQueryCount > 0) {
         o.glDeleteQueries(Arrays.copyOf(this.freeQueryIds, this.freeQueryCount));
         this.freeQueryCount = 0;
      }

      this.lastTimestamp = -1L;
   }

   private int acquireQueryId() {
      return this.freeQueryCount > 0 ? this.freeQueryIds[--this.freeQueryCount] : o.glGenQueries();
   }

   private void releaseQuery(GpuTimerQueryPool.TimerQueryEntry timerQueryEntry) {
      for (int value = 0; value < timerQueryEntry.queryCount; value++) {
         if (this.freeQueryCount == this.freeQueryIds.length) {
            this.freeQueryIds = Arrays.copyOf(this.freeQueryIds, this.freeQueryIds.length * 2);
         }

         this.freeQueryIds[this.freeQueryCount++] = timerQueryEntry.queryIds[value];
      }

      timerQueryEntry.reset();
      this.freeQueries.addLast(timerQueryEntry);
   }

   private static final class TimerQueryEntry {
      private long timestamp;
      private int[] queryIds = new int[64];
      private int queryCount;
      private int[] startQueryIds = new int[32];
      private int[] endQueryIds = new int[32];
      private ProfilerNode[] profilerNodes = new ProfilerNode[32];
      private int queryRangeCount;

      private void addQueryId(int value) {
         if (this.queryCount == this.queryIds.length) {
            this.queryIds = Arrays.copyOf(this.queryIds, this.queryIds.length * 2);
         }

         this.queryIds[this.queryCount++] = value;
      }

      private void addQuery(ProfilerNode profilerNode, int value, int value2) {
         if (this.queryRangeCount == this.startQueryIds.length) {
            this.startQueryIds = Arrays.copyOf(this.startQueryIds, this.startQueryIds.length * 2);
            this.endQueryIds = Arrays.copyOf(this.endQueryIds, this.endQueryIds.length * 2);
            this.profilerNodes = Arrays.copyOf(this.profilerNodes, this.profilerNodes.length * 2);
         }

         this.startQueryIds[this.queryRangeCount] = value;
         this.endQueryIds[this.queryRangeCount] = value2;
         this.profilerNodes[this.queryRangeCount] = profilerNode;
         this.queryRangeCount++;
      }

      private void reset() {
         this.queryCount = 0;
         Arrays.fill(this.profilerNodes, 0, this.queryRangeCount, null);
         this.queryRangeCount = 0;
      }
   }
}
