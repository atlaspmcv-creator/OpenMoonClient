import org.lwjgl.PointerBuffer;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWVidMode;
import org.lwjgl.opengl.g;

public final class RefreshRate {
   private static final long nanosPerSecond = 1000000000L;
   private static final int defaultRefreshRate = 60;
   private static volatile int xd = 60;
   private static long lastUpdateNanos;
   private static boolean initialized;

   private RefreshRate() {
   }

   public static int getRefreshRate() {
      long longValue = System.nanoTime();
      if (!initialized || longValue - lastUpdateNanos >= 1000000000L) {
         initialized = true;
         lastUpdateNanos = longValue;
         xd = detectRefreshRate();
      }

      return xd;
   }

   public static int getCachedRefreshRate() {
      return xd;
   }

   public static long getFrameTimeNanos() {
      return 1000000000L / Math.max(1, getRefreshRate());
   }

   private static int detectRefreshRate() {
      long longValue = g.aSy();
      if (longValue == 0L) {
         return xd;
      }

      long longValue2 = GLFW.glfwGetWindowMonitor(longValue);
      if (longValue2 == 0L) {
         longValue2 = findMonitorForWindow(longValue);
      }

      if (longValue2 == 0L) {
         longValue2 = GLFW.glfwGetPrimaryMonitor();
      }

      if (longValue2 == 0L) {
         return xd;
      }

      GLFWVidMode gLFWVidMode = GLFW.glfwGetVideoMode(longValue2);
      return gLFWVidMode != null && gLFWVidMode.refreshRate() > 0 ? gLFWVidMode.refreshRate() : xd;
   }

   private static long findMonitorForWindow(long longValue) {
      PointerBuffer pointerBuffer = GLFW.glfwGetMonitors();
      if (pointerBuffer == null) {
         return 0L;
      }

      int[] valueArray = new int[1];
      int[] valueArray2 = new int[1];
      int[] valueArray3 = new int[1];
      int[] valueArray4 = new int[1];
      GLFW.glfwGetWindowPos(longValue, valueArray, valueArray2);
      GLFW.glfwGetWindowSize(longValue, valueArray3, valueArray4);
      int value = valueArray[0] + valueArray3[0] / 2;
      int value2 = valueArray2[0] + valueArray4[0] / 2;
      int[] valueArray5 = new int[1];
      int[] valueArray6 = new int[1];

      for (int value3 = 0; value3 < pointerBuffer.limit(); value3++) {
         long longValue2 = pointerBuffer.get(value3);
         GLFWVidMode gLFWVidMode = GLFW.glfwGetVideoMode(longValue2);
         if (gLFWVidMode != null) {
            GLFW.glfwGetMonitorPos(longValue2, valueArray5, valueArray6);
            if (value >= valueArray5[0] && value < valueArray5[0] + gLFWVidMode.width() && value2 >= valueArray6[0] && value2 < valueArray6[0] + gLFWVidMode.height()) {
               return longValue2;
            }
         }
      }

      return 0L;
   }
}
