import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Log {
   private static final Logger LOGGER = LogManager.getLogger();
   public static final boolean logDetail = System.getProperty("log.detail", "false").equals("true");

   public static void detail(String text) {
      if (logDetail) {
         LOGGER.info("[OptiFine] " + text);
      }
   }

   public static void dbg(String text) {
      LOGGER.info("[OptiFine] " + text);
   }

   public static void warn(String text) {
      LOGGER.warn("[OptiFine] " + text);
   }

   public static void warn(String text, Throwable throwable) {
      LOGGER.warn("[OptiFine] " + text, throwable);
   }

   public static void error(String text) {
      LOGGER.error("[OptiFine] " + text);
   }

   public static void error(String text, Throwable throwable) {
      LOGGER.error("[OptiFine] " + text, throwable);
   }

   public static void log(String text) {
      dbg(text);
   }
}
