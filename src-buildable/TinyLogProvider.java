import org.apache.logging.log4j.spi.Provider;

public class TinyLogProvider extends Provider {
   public TinyLogProvider() {
      super(15, "2.6.0", TinyLogLoggerContextFactory.class, TinyLogThreadContextMap.class);
   }
}
