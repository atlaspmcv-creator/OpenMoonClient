import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class Profiler {
   public static final int CE = 240;
   private static final double CF = 1000000.0;
   private static final ProfilerNode CG = new ProfilerNode(new ProfilerSection("Frame", true), null);
   private static final Map<String, ProfilerCounter> CH = new LinkedHashMap<>();
   private static final Map<String, DispatcherStats> CI = new LinkedHashMap<>();
   private static final GpuTimerQueryPool CJ = new GpuTimerQueryPool();
   private static final long[] CK = new long[240];
   private static final RenderProfiler$Scope CL = Profiler::endScope;
   private static final RenderProfiler$Scope CM = () -> {};
   private static boolean enabled;
   private static boolean gpuTiming = true;
   private static boolean CN;
   private static boolean CO;
   private static ProfilerNode CP = CG;
   private static long BY;
   private static long CQ;

   public static ProfilerSection section(String text) {
      return new ProfilerSection(text, false);
   }

   public static ProfilerSection gpuSection(String text) {
      return new ProfilerSection(text, true);
   }

   public static ProfilerCounter counter(String text) {
      return counter(text, ProfilerCounter.Unit.COUNT);
   }

   public static ProfilerCounter counter(String text, ProfilerCounter.Unit unit) {
      return CH.computeIfAbsent(text, text2 -> new ProfilerCounter(text2, unit));
   }

   public static DispatcherStats dispatcherStats(String text) {
      return CI.computeIfAbsent(text, DispatcherStats::new);
   }

   public static boolean isEnabled() {
      return enabled;
   }

   public static void K(boolean flag) {
      gpuTiming = flag;
      if (!enabled) {
         enabled = true;
         CN = true;
      }
   }

   public static void disable() {
      enabled = false;
      CN = true;
   }

   public static void L(boolean flag) {
      gpuTiming = flag;
   }

   public static void requestReset() {
      CN = true;
   }

   public static boolean isRecording() {
      return CO;
   }

   public static long nanoTime() {
      return CO ? System.nanoTime() : 0L;
   }

   public static void recordDispatcher(DispatcherStats dispatcherStats, long longValue, long longValue2) {
      if (CO) {
         dispatcherStats.add(longValue, System.nanoTime() - longValue2);
         CP.addDrawCall(longValue);
      }
   }

   public static void beginFrame() {
      if (CN) {
         reset();
      }

      if (enabled) {
         long longValue = System.nanoTime();
         if (CQ != 0L) {
            CK[frameIndex(BY)] = longValue - CQ;
         }

         CQ = longValue;
         CJ.pollResults();
         CO = true;
         CP = CG;
         CG.begin(longValue, gpuTiming ? CJ.beginQuery() : -1);
      }
   }

   public static void endFrame() {
      if (CO) {
         while (CP != CG) {
            endScope();
         }

         int value = CG.getGpuQueryId() >= 0 ? CJ.beginQuery() : -1;
         if (value >= 0) {
            CJ.addQuery(CG, CG.getGpuQueryId(), value);
         }

         CG.end(System.nanoTime());
         int value2 = frameIndex(BY);
         CG.commitFrame(value2);

         for (ProfilerCounter profilerCounter : CH.values()) {
            profilerCounter.F(value2);
         }

         for (DispatcherStats dispatcherStats : CI.values()) {
            dispatcherStats.flush(value2);
         }

         CJ.endQuery(BY);
         BY++;
         CO = false;
      }
   }

   public static ProfilerReport H(int value) {
      int value2 = (int)Math.max(1L, Math.min(Math.min(value, 240), BY));
      long longValue = BY - 1L;
      long longValue2 = Math.min(CJ.getLastTimestamp(), longValue);
      long longValue3 = Math.min(longValue2 + 1L, longValue2 - (longValue - 240L));
      boolean flag = gpuTiming && CJ.isSupported();
      int value3 = flag ? (int)Math.max(0L, Math.min(value2, longValue3)) : 0;
      ArrayList list = new ArrayList();
      appendSection(CG, longValue, value2, longValue2, value3, list);
      ArrayList list2 = new ArrayList();

      for (ProfilerCounter profilerCounter : CH.values()) {
         list2.add(new ProfilerReport.CounterEntry(profilerCounter.name(), profilerCounter.unit(), average(profilerCounter.samples(), longValue, value2), max(profilerCounter.samples(), longValue, value2)));
      }

      ArrayList<ProfilerReport.DispatcherEntry> list3 = new ArrayList<>();

      for (DispatcherStats dispatcherStats : CI.values()) {
         double doubleValue = average(dispatcherStats.getCountHistory(), longValue, value2);
         if (!(doubleValue <= 0.0)) {
            list3.add(new ProfilerReport.DispatcherEntry(dispatcherStats.name(), doubleValue, average(dispatcherStats.getVertexHistory(), longValue, value2), average(dispatcherStats.getTimeHistory(), longValue, value2) / 1000000.0));
         }
      }

      list3.sort((dispatcherEntry, dispatcherEntry2) -> Double.compare(dispatcherEntry2.cpuMillis(), dispatcherEntry.cpuMillis()));
      double doubleValue2 = average(CK, longValue, value2) / 1000000.0;
      double doubleValue3 = max(CK, longValue, value2) / 1000000.0;
      return new ProfilerReport(value2, value3, flag, doubleValue2, doubleValue3, list, list2, list3);
   }

   static int frameIndex(long longValue) {
      return (int)Math.floorMod(longValue, 240L);
   }

   static RenderProfiler$Scope beginScope(ProfilerSection profilerSection) {
      if (!CO) {
         return CM;
      }

      ProfilerNode profilerNode = CP.getOrCreateChild(profilerSection);
      profilerNode.begin(System.nanoTime(), profilerSection.isGpuEnabled() && gpuTiming ? CJ.beginQuery() : -1);
      CP = profilerNode;
      return CL;
   }

   private static void endScope() {
      if (CO && CP != CG) {
         ProfilerNode profilerNode = CP;
         int value = profilerNode.getGpuQueryId();
         if (value >= 0) {
            int value2 = CJ.beginQuery();
            if (value2 >= 0) {
               CJ.addQuery(profilerNode, value, value2);
            }
         }

         profilerNode.end(System.nanoTime());
         CP = profilerNode.getParent();
      }
   }

   private static void reset() {
      CN = false;
      CO = false;
      CP = CG;
      CG.clear();
      CH.values().forEach(ProfilerCounter::clear);
      CI.values().forEach(DispatcherStats::clear);
      Arrays.fill(CK, 0L);
      CJ.clear();
      BY = 0L;
      CQ = 0L;
   }

   private static void appendSection(ProfilerNode profilerNode, long longValue, int value, long longValue2, int value2, List<ProfilerReport.SectionEntry> list) {
      double doubleValue = average(profilerNode.getCallCounts(), longValue, value);
      if (profilerNode == CG || !(doubleValue <= 0.0)) {
         double doubleValue2 = average(profilerNode.getCpuTimes(), longValue, value);
         double doubleValue3 = 0.0;

         for (ProfilerNode profilerNode2 : profilerNode.getChildren()) {
            doubleValue3 += average(profilerNode2.getCpuTimes(), longValue, value);
         }

         boolean flag = profilerNode.getSection().isGpuEnabled() && value2 > 0;
         list.add(
            new ProfilerReport.SectionEntry(
               profilerNode.getSection().name(),
               profilerNode.depth(),
               doubleValue2 / 1000000.0,
               Math.max(0.0, doubleValue2 - doubleValue3) / 1000000.0,
               max(profilerNode.getCpuMaxTimes(), longValue, value) / 1000000.0,
               flag ? average(profilerNode.getGpuTimes(), longValue2, value2) / 1000000.0 : -1.0,
               flag ? max(profilerNode.getGpuTimes(), longValue2, value2) / 1000000.0 : -1.0,
               doubleValue,
               average(profilerNode.getDrawCounts(), longValue, value),
               average(profilerNode.getVertexCounts(), longValue, value)
            )
         );

         for (ProfilerNode profilerNode3 : profilerNode.getChildren()) {
            appendSection(profilerNode3, longValue, value, longValue2, value2, list);
         }
      }
   }

   private static double average(long[] longValueArray, long longValue, int value) {
      if (value > 0 && longValue >= 0L) {
         long longValue2 = 0L;

         for (int value2 = 0; value2 < value; value2++) {
            longValue2 += longValueArray[frameIndex(longValue - value2)];
         }

         return (double)longValue2 / value;
      } else {
         return 0.0;
      }
   }

   private static long max(long[] longValueArray, long longValue, int value) {
      if (value > 0 && longValue >= 0L) {
         long longValue2 = 0L;

         for (int value2 = 0; value2 < value; value2++) {
            longValue2 = Math.max(longValue2, longValueArray[frameIndex(longValue - value2)]);
         }

         return longValue2;
      } else {
         return 0L;
      }
   }
}
