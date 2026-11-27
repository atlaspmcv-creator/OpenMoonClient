import com.moon.events.subscription.Subscribe;

public class ScaffoldTowerNCP extends ScaffoldTowerHandler {
   private final Stopwatch stopwatch = new Stopwatch();
   private boolean towering;

   @Override
   public void onUpdate(UpdateEvent updateEvent) {
      if (this.canTower() && updateEvent.getPhase() == UpdateEvent.Phase.BEFORE) {
         if (minecraft.thePlayer.Lx()) {
            if (minecraft.thePlayer.onGround) {
               minecraft.thePlayer.motionY = 0.42F;
            } else if (minecraft.thePlayer.motionY < 0.24) {
               minecraft.thePlayer.motionY = -0.2F;
            }

            return;
         }

         if (minecraft.thePlayer.onGround) {
            minecraft.thePlayer.motionY = 0.41988;
         }

         if (this.stopwatch.hasElapsed(2000L)) {
            minecraft.thePlayer.motionY = -0.1F;
            this.stopwatch.reset();
         }
      } else {
         this.stopwatch.reset();
      }
   }

   @Override
   public void onMove(MoveEvent moveEvent) {
      if (this.canTower() && minecraft.thePlayer.Lx()) {
         moveEvent.setDirection(MoveUtils.getBaseSpeed());
      }
   }

   @Subscribe
   public void onJump(JumpEvent jumpEvent) {
      jumpEvent.setCancelled(true);
   }

   @Override
   public void tower() {
      if (this.canTower() && !minecraft.thePlayer.Lx()) {
         minecraft.thePlayer.motionY = 0.41988;
      }
   }
}
