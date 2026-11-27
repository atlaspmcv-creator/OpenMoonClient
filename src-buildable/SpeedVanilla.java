import com.moon.events.subscription.Subscribe;

public class SpeedVanilla extends ModuleReference<Speed> {
   public SpeedVanilla() {
      super(Speed.class);
   }

   @Subscribe
   public void onMove(MoveEvent moveEvent) {
      if (ek.thePlayer.Lx()) {
         moveEvent.setDirection(this.module().vanillaSpeed.getValue().floatValue());
      } else {
         moveEvent.setDirection(0.0);
      }
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (ek.thePlayer.onGround && ek.thePlayer.Lx() && this.module().hq().getValue()) {
         ek.thePlayer.jump();
      }
   }
}
