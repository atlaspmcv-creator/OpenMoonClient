import com.moon.events.subscription.Subscribe;

public class SpeedLegit extends ModuleReference<Speed> {
   public SpeedLegit() {
      super(Speed.class);
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (minecraft.thePlayer != null && tickEvent.getPhase() == TickEvent.a.PRE) {
         if (minecraft.thePlayer.onGround && minecraft.thePlayer.Lx()) {
            minecraft.thePlayer.tryJumping = true;
         }
      }
   }

   @Subscribe
   public void onJump(JumpEvent jumpEvent) {
   }
}
