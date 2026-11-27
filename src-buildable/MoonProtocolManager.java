import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.viaversion.viaversion.ViaManagerImpl;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.data.MappingDataLoader;
import io.netty.channel.EventLoop;
import io.netty.channel.local.LocalEventLoopGroup;
import java.io.File;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.logging.Logger;
import lombok.Generated;
import org.apache.logging.log4j.LogManager;

public class MoonProtocolManager {
   private static MoonProtocolManager abp = new MoonProtocolManager();
   private final int abq = 47;
   private final Logger abr = new MoonProtocolLogger(LogManager.getLogger("MoonProtocol"));
   private final CompletableFuture<Void> abs = new CompletableFuture<>();
   private ExecutorService executor;
   private EventLoop abt;
   private File abu;
   private int abv;

   public void init(File file) {
      ThreadFactory threadFactory = new ThreadFactoryBuilder().setDaemon(true).setNameFormat("Moon-Protocol-(%d)").build();
      this.executor = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors(), threadFactory);
      this.abt = new LocalEventLoopGroup(1, threadFactory).next();
      this.abt.submit(this.abs::join);
      this.setProtocolVersion(47);
      this.abu = new File(file, "Moon 4.0/protocol");
      if (!this.abu.exists()) {
         this.abu.mkdirs();
      }

      Via.init(ViaManagerImpl.builder().injector(new ViaInjectorImpl()).loader(new MoonViaPlatformLoader()).platform(new MoonViaPlatform(this.abu)).build());
      MappingDataLoader.enableMappingsCache();
      ((ViaManagerImpl)Via.getManager()).init();
      new ViaBackwardsPlatformImpl(this.abu);
      new MoonViaRewindPlatform(this.abu);
      this.abs.complete(null);
   }

   @Generated
   public int getDefaultProtocolVersion() {
      return 47;
   }

   @Generated
   public Logger getLogger() {
      return this.abr;
   }

   @Generated
   public CompletableFuture<Void> getInitializedFuture() {
      return this.abs;
   }

   @Generated
   public ExecutorService getExecutor() {
      return this.executor;
   }

   @Generated
   public EventLoop getEventLoop() {
      return this.abt;
   }

   @Generated
   public File getDirectory() {
      return this.abu;
   }

   @Generated
   public int getProtocolVersion() {
      return this.abv;
   }

   @Generated
   public void setExecutor(ExecutorService executorService) {
      this.executor = executorService;
   }

   @Generated
   public void setEventLoop(EventLoop eventLoop) {
      this.abt = eventLoop;
   }

   @Generated
   public void setDirectory(File file) {
      this.abu = file;
   }

   @Generated
   public void setProtocolVersion(int value) {
      this.abv = value;
   }

   @Generated
   public static MoonProtocolManager getInstance() {
      return abp;
   }
}
