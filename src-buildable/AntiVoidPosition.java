import com.moon.events.subscription.Subscribe;

public class AntiVoidPosition extends AntiVoidModeBase {
   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE && minecraft.thePlayer.fallDistance > this.module().getFallDistance().getValue() && !this.hasGroundBelow()) {
         updateEvent.setY(minecraft.thePlayer.posY + minecraft.thePlayer.fallDistance);
      }
   }
}
