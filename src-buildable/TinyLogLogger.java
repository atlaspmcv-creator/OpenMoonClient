import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.message.Message;
import org.apache.logging.log4j.spi.AbstractLogger;
import org.tinylog.format.LegacyMessageFormatter;
import org.tinylog.format.MessageFormatter;
import org.tinylog.provider.LoggingProvider;
import org.tinylog.provider.ProviderRegistry;

public class TinyLogLogger extends AbstractLogger {
   private static final int stacktraceDepth = 9;
   private static final MessageFormatter formatter = new LegacyMessageFormatter();
   private static final LoggingProvider loggingProvider = ProviderRegistry.getLoggingProvider();
   private final String name;

   public TinyLogLogger(String text) {
      this.name = text;
   }

   private static boolean isEnabledGlobal(Level level) {
      return loggingProvider.getMinimumLevel().ordinal() <= level.intLevel();
   }

   private static boolean isEnabledDefault(Level level) {
      return loggingProvider.getMinimumLevel(null).ordinal() <= level.intLevel();
   }

   private static String markerName(Marker marker) {
      return marker == null ? null : marker.getName();
   }

   private static org.tinylog.Level toTinyLogLevel(Level level) {
      return switch (level.getStandardLevel()) {
         case OFF -> org.tinylog.Level.OFF;
         case FATAL, ERROR -> org.tinylog.Level.ERROR;
         case WARN -> org.tinylog.Level.WARN;
         case INFO -> org.tinylog.Level.INFO;
         case DEBUG -> org.tinylog.Level.DEBUG;
         case TRACE, ALL -> org.tinylog.Level.TRACE;
         default -> throw new MatchException(null, null);
      };
   }

   private static Level toLog4jLevel(org.tinylog.Level level) {
      return switch (level) {
         case TRACE -> Level.TRACE;
         case DEBUG -> Level.DEBUG;
         case INFO -> Level.INFO;
         case WARN -> Level.WARN;
         case ERROR -> Level.ERROR;
         case OFF -> Level.OFF;
         default -> throw new MatchException(null, null);
      };
   }

   private static boolean isEnabledInternal(Level level, Marker marker) {
      String text = markerName(marker);
      org.tinylog.Level level2 = toTinyLogLevel(level);
      org.tinylog.Level level3 = loggingProvider.getMinimumLevel(text);
      return level2.ordinal() >= level3.ordinal();
   }

   public String getName() {
      return this.name;
   }

   public void logMessage(String text, Level level, Marker marker, Message message, Throwable throwable) {
      Object[] objectArray = message.getParameters();
      String text2 = marker == null ? null : marker.getName();
      org.tinylog.Level level2 = toTinyLogLevel(level);
      loggingProvider.log(9, text2, level2, throwable, formatter, message.getFormat(), objectArray);
   }

   public Level getLevel() {
      return toLog4jLevel(loggingProvider.getMinimumLevel());
   }

   public boolean isEnabled(Level level, Marker marker, Message message, Throwable throwable) {
      return isEnabledInternal(level, marker);
   }

   public boolean isEnabled(Level level, Marker marker, CharSequence charSequence, Throwable throwable) {
      return isEnabledInternal(level, marker);
   }

   public boolean isEnabled(Level level, Marker marker, Object object, Throwable throwable) {
      return isEnabledInternal(level, marker);
   }

   public boolean isEnabled(Level level, Marker marker, String text, Throwable throwable) {
      return isEnabledInternal(level, marker);
   }

   public boolean isEnabled(Level level, Marker marker, String text) {
      return isEnabledInternal(level, marker);
   }

   public boolean isEnabled(Level level, Marker marker, String text, Object... objectArray) {
      return isEnabledInternal(level, marker);
   }

   public boolean isEnabled(Level level, Marker marker, String text, Object object) {
      return isEnabledInternal(level, marker);
   }

   public boolean isEnabled(Level level, Marker marker, String text, Object object, Object object2) {
      return isEnabledInternal(level, marker);
   }

   public boolean isEnabled(Level level, Marker marker, String text, Object object, Object object2, Object object3) {
      return isEnabledInternal(level, marker);
   }

   public boolean isEnabled(Level level, Marker marker, String text, Object object, Object object2, Object object3, Object object4) {
      return isEnabledInternal(level, marker);
   }

   public boolean isEnabled(Level level, Marker marker, String text, Object object, Object object2, Object object3, Object object4, Object object5) {
      return isEnabledInternal(level, marker);
   }

   public boolean isEnabled(Level level, Marker marker, String text, Object object, Object object2, Object object3, Object object4, Object object5, Object object6) {
      return isEnabledInternal(level, marker);
   }

   public boolean isEnabled(Level level, Marker marker, String text, Object object, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7) {
      return isEnabledInternal(level, marker);
   }

   public boolean isEnabled(
      Level level, Marker marker, String text, Object object, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8
   ) {
      return isEnabledInternal(level, marker);
   }

   public boolean isEnabled(
      Level level,
      Marker marker,
      String text,
      Object object,
      Object object2,
      Object object3,
      Object object4,
      Object object5,
      Object object6,
      Object object7,
      Object object8,
      Object object9
   ) {
      return isEnabledInternal(level, marker);
   }

   public boolean isEnabled(
      Level level,
      Marker marker,
      String text,
      Object object,
      Object object2,
      Object object3,
      Object object4,
      Object object5,
      Object object6,
      Object object7,
      Object object8,
      Object object9,
      Object object10
   ) {
      return isEnabledInternal(level, marker);
   }
}
