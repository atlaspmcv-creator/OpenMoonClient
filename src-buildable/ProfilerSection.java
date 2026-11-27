public final class ProfilerSection {
   private final String sectionName;
   private final boolean gpuEnabled;

   ProfilerSection(String text, boolean flag) {
      this.sectionName = text;
      this.gpuEnabled = flag;
   }

   public String name() {
      return this.sectionName;
   }

   public boolean isGpuEnabled() {
      return this.gpuEnabled;
   }

   public RenderProfiler$Scope scope() {
      return Profiler.beginScope(this);
   }
}
