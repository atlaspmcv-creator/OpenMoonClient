import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class SMCLog {
   private static final Logger bff = LogManager.getLogger();
   private static final String bfg = "[Shaders] ";

   public static void severe(String text) {
      bff.error("[Shaders] " + text);
   }

   public static void warning(String text) {
      bff.warn("[Shaders] " + text);
   }

   public static void is(String text) {
      bff.info("[Shaders] " + text);
   }

   public static void fine(String text) {
      bff.debug("[Shaders] " + text);
   }

   public static void severe(String text, Object... objectArray) {
      String text2 = String.format(text, objectArray);
      bff.error("[Shaders] " + text2);
   }

   public static void warning(String text, Object... objectArray) {
      String text2 = String.format(text, objectArray);
      bff.warn("[Shaders] " + text2);
   }

   public static void info(String text, Object... objectArray) {
      String text2 = String.format(text, objectArray);
      bff.info("[Shaders] " + text2);
   }

   public static void fine(String text, Object... objectArray) {
      String text2 = String.format(text, objectArray);
      bff.debug("[Shaders] " + text2);
   }
}
