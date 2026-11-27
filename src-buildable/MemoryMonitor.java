public class MemoryMonitor {
   private static long startTimeMs = System.currentTimeMillis();
   private static long startMemory = getMemoryUsed();
   private static long lastTimeMs = startTimeMs;
   private static long lastMemory = startMemory;
   private static boolean gcEvent = false;
   private static int memBytesSec = 0;
   private static final long bytesPerMb = 1048576L;

   public static void update() {
      long longValue = System.currentTimeMillis();
      long longValue2 = getMemoryUsed();
      gcEvent = longValue2 < lastMemory;
      if (gcEvent) {
         long longValue3 = lastTimeMs - startTimeMs;
         long longValue4 = lastMemory - startMemory;
         double doubleValue = longValue3 / 1000.0;
         int value = (int)(longValue4 / doubleValue);
         if (value > 0) {
            memBytesSec = value;
         }

         startTimeMs = longValue;
         startMemory = longValue2;
      }

      lastTimeMs = longValue;
      lastMemory = longValue2;
   }

   private static long getMemoryUsed() {
      Runtime runtime = Runtime.getRuntime();
      return runtime.totalMemory() - runtime.freeMemory();
   }

   public static long getStartTimeMs() {
      return startTimeMs;
   }

   public static long getStartMemoryMb() {
      return startMemory / 1048576L;
   }

   public static boolean isGcEvent() {
      return gcEvent;
   }

   public static long getAllocationRateMb() {
      return memBytesSec / 1048576L;
   }
}
