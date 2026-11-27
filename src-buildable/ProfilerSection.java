public final class ProfilerSection {
   private final String Ct;
   private final boolean Cu;

   ProfilerSection(String text, boolean flag) {
      this.Ct = text;
      this.Cu = flag;
   }

   public String name() {
      return this.Ct;
   }

   public boolean sq() {
      return this.Cu;
   }

   public RenderProfiler$Scope sr() {
      return Profiler.c(this);
   }
}
