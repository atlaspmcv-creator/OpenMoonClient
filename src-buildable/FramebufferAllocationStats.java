public final class FramebufferAllocationStats {
   private static final int bytesPerPixel = 4;
   private static final int depthBytesPerPixel = 4;
   private static final ProfilerCounter allocationCounter = Profiler.aw("Framebuffer allocations");
   private static final ProfilerCounter memoryCounter = Profiler.a("Framebuffer memory allocated", ProfilerCounter.Unit.BYTES);

   private FramebufferAllocationStats() {
   }

   public static void recordAllocation(int value, int value2, boolean flag) {
      allocationCounter.ss();
      int value3 = 4 + (flag ? 4 : 0);
      memoryCounter.h((long)value * value2 * value3);
   }
}
