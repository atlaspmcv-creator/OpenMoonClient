import java.io.File;
import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public final class MacOSRelauncher {
   public static final boolean BB = System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("mac");
   private static final String BC = "-XstartOnFirstThread";
   private static final String BD = "MOON_RELAUNCHED_ON_FIRST_THREAD";

   public static void relaunchIfNeeded(Class<?> clazz, String[] textArray) {
      if (BB) {
         System.setProperty("java.awt.headless", "true");
         if (!hasFirstThreadArg()) {
            List<String> list = ManagementFactory.getRuntimeMXBean().getInputArguments();
            if (System.getenv("MOON_RELAUNCHED_ON_FIRST_THREAD") == null && !list.stream().anyMatch(text -> text.startsWith("-agentlib:jdwp"))) {
               System.exit(relaunch(clazz, textArray, list));
            } else {
               throw new IllegalStateException("GLFW needs the first thread on macOS, add -XstartOnFirstThread to the JVM arguments");
            }
         }
      }
   }

   private static boolean hasFirstThreadArg() {
      return "1".equals(System.getenv("JAVA_STARTED_ON_FIRST_THREAD_" + ProcessHandle.current().pid()))
         || ManagementFactory.getRuntimeMXBean().getInputArguments().contains("-XstartOnFirstThread");
   }

   private static int relaunch(Class<?> clazz, String[] textArray, List<String> list) {
      ArrayList list2 = new ArrayList();
      list2.add(System.getProperty("java.home") + File.separator + "bin" + File.separator + "java");
      list2.add("-XstartOnFirstThread");
      list2.addAll(list);
      list2.add("-cp");
      list2.add(System.getProperty("java.class.path"));
      list2.add(clazz.getName());
      list2.addAll(Arrays.asList(textArray));
      System.out.println("[Moon] Relaunching on the first thread (-XstartOnFirstThread)");

      try {
         ProcessBuilder processBuilder = new ProcessBuilder(list2).inheritIO();
         processBuilder.environment().put("MOON_RELAUNCHED_ON_FIRST_THREAD", "1");
         Process process = processBuilder.start();
         Runtime.getRuntime().addShutdownHook(new Thread(process::destroy, "Moon Relaunch Shutdown"));
         return process.waitFor();
      } catch (Exception exception) {
         throw new IllegalStateException("Failed to relaunch the client with -XstartOnFirstThread", exception);
      }
   }
}
