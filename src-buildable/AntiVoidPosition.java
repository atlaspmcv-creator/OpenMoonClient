import com.moon.events.subscription.Subscribe;

public class AntiVoidPosition extends AntiVoidModeBase {
   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE && ek.thePlayer.fallDistance > this.module().gL().getValue() && !this.hasGroundBelow()) {
         updateEvent.setY(ek.thePlayer.posY + ek.thePlayer.fallDistance);
      }
   }
}
