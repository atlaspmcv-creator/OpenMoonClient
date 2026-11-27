import java.util.List;

public record ProfilerReport(
   int windowFrames,
   int gpuWindowFrames,
   boolean gpuTiming,
   double frameMillis,
   double frameMaxMillis,
   List<ProfilerReport.SectionEntry> sections,
   List<ProfilerReport.CounterEntry> counters,
   List<ProfilerReport.DispatcherEntry> dispatchers
) {
   public double framesPerSecond() {
      return this.frameMillis > 0.0 ? 1000.0 / this.frameMillis : 0.0;
   }

   public record CounterEntry(String name, ProfilerCounter.Unit unit, double average, long max) {
   }

   public record DispatcherEntry(String name, double draws, double vertices, double cpuMillis) {
   }

   public record SectionEntry(
      String name,
      int depth,
      double cpuMillis,
      double selfCpuMillis,
      double cpuMaxMillis,
      double gpuMillis,
      double gpuMaxMillis,
      double calls,
      double draws,
      double vertices
   ) {
      public boolean hasGpu() {
         return this.gpuMillis >= 0.0;
      }
   }
}
