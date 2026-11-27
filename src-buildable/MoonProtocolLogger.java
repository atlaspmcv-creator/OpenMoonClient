import java.text.MessageFormat;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

public class MoonProtocolLogger extends Logger {
   private final org.apache.logging.log4j.Logger abw;

   public MoonProtocolLogger(org.apache.logging.log4j.Logger logger) {
      super("Moon-Protocol", null);
      this.abw = logger;
   }

   @Override
   public void log(LogRecord logRecord) {
      this.log(logRecord.getLevel(), logRecord.getMessage());
   }

   @Override
   public void log(Level level, String text) {
      if (level == Level.FINE) {
         this.abw.debug(text);
      } else if (level == Level.WARNING) {
         this.abw.warn(text);
      } else if (level == Level.SEVERE) {
         this.abw.error(text);
      } else if (level == Level.INFO) {
         this.abw.info(text);
      } else {
         this.abw.trace(text);
      }
   }

   @Override
   public void log(Level level, String text, Object object) {
      if (level == Level.FINE) {
         this.abw.debug(text, object);
      } else if (level == Level.WARNING) {
         this.abw.warn(text, object);
      } else if (level == Level.SEVERE) {
         this.abw.error(text, object);
      } else if (level == Level.INFO) {
         this.abw.info(text, object);
      } else {
         this.abw.trace(text, object);
      }
   }

   @Override
   public void log(Level level, String text, Object[] objectArray) {
      this.log(level, MessageFormat.format(text, objectArray));
   }

   @Override
   public void log(Level level, String text, Throwable throwable) {
      if (level == Level.FINE) {
         this.abw.debug(text, throwable);
      } else if (level == Level.WARNING) {
         this.abw.warn(text, throwable);
      } else if (level == Level.SEVERE) {
         this.abw.error(text, throwable);
      } else if (level == Level.INFO) {
         this.abw.info(text, throwable);
      } else {
         this.abw.trace(text, throwable);
      }
   }
}
