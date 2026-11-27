import com.viaversion.viaversion.api.platform.PlatformTask;
import java.util.concurrent.Future;

public class ViaPlatformTask implements PlatformTask<Future<?>> {
   private final Future<?> abx;

   public ViaPlatformTask(Future<?> future) {
      this.abx = future;
   }

   public Future<?> getObject() {
      return this.abx;
   }

   public void cancel() {
      this.abx.cancel(false);
   }
}
