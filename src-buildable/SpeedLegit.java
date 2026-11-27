import com.moon.events.subscription.Subscribe;

public class SpeedLegit extends ModuleReference<Speed> {
   public SpeedLegit() {
      super(Speed.class);
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (ek.thePlayer != null && tickEvent.getPhase() == TickEvent.a.PRE) {
         if (ek.thePlayer.onGround && ek.thePlayer.Lx()) {
            ek.thePlayer.tryJumping = true;
         }
      }
   }

   @Subscribe
   public void onJump(JumpEvent jumpEvent) {
   }
}
