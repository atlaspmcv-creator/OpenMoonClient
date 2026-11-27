import com.moon.events.subscription.Subscribe;
import java.util.ArrayList;
import java.util.List;

public class RenderBounds {
   private final List<RenderBoundsProvider> providers = new ArrayList<>();

   @Subscribe
   public void onWorldRender(WorldRenderEvent worldRenderEvent) {
      if (worldRenderEvent.getPhase() == WorldRenderEvent.a.PRE) {
         for (RenderBoundsProvider renderBoundsProvider : this.providers) {
            renderBoundsProvider.renderBounds();
         }
      }
   }

   public void init() {
      this.providers.add(new EspRenderBounds());
   }
}
