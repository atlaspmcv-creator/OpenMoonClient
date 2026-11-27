import org.apache.logging.log4j.message.MessageFactory;
import org.apache.logging.log4j.spi.ExtendedLogger;
import org.apache.logging.log4j.spi.LoggerContext;
import org.apache.logging.log4j.spi.LoggerRegistry;

public class TinyLogLoggerContext implements LoggerContext {
   private final LoggerRegistry<ExtendedLogger> loggerRegistry = new LoggerRegistry();

   public Object getExternalContext() {
      return null;
   }

   public ExtendedLogger getLogger(String text) {
      if (!this.loggerRegistry.hasLogger(text)) {
         this.loggerRegistry.putIfAbsent(text, null, new TinyLogLogger(text));
      }

      return this.loggerRegistry.getLogger(text);
   }

   public ExtendedLogger getLogger(String text, MessageFactory messageFactory) {
      if (!this.loggerRegistry.hasLogger(text)) {
         this.loggerRegistry.putIfAbsent(text, null, new TinyLogLogger(text));
      }

      return this.loggerRegistry.getLogger(text);
   }

   public boolean hasLogger(String text) {
      return this.loggerRegistry.hasLogger(text);
   }

   public boolean hasLogger(String text, MessageFactory messageFactory) {
      return this.loggerRegistry.hasLogger(text, messageFactory);
   }

   public boolean hasLogger(String text, Class<? extends MessageFactory> clazz) {
      return this.loggerRegistry.hasLogger(text, clazz);
   }
}
