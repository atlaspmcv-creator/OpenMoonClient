import java.net.URI;
import org.apache.logging.log4j.spi.LoggerContext;
import org.apache.logging.log4j.spi.LoggerContextFactory;
import org.apache.logging.log4j.status.StatusLogger;

public class TinyLogLoggerContextFactory implements LoggerContextFactory {
   private static final StatusLogger statusLogger = StatusLogger.getLogger();
   private static final LoggerContext loggerContext = new TinyLogLoggerContext();

   public void shutdown(String text, ClassLoader classLoader, boolean flag, boolean flag2) {
   }

   public boolean hasContext(String text, ClassLoader classLoader, boolean flag) {
      return true;
   }

   public LoggerContext getContext(String text, ClassLoader classLoader, Object object, boolean flag) {
      return loggerContext;
   }

   public LoggerContext getContext(String text, ClassLoader classLoader, Object object, boolean flag, URI uRI, String text2) {
      return loggerContext;
   }

   public void removeContext(LoggerContext loggerContext2) {
   }
}
