import com.moon.events.subscription.Subscribe;
import net.minecraft.potion.Potion;

public class SpeedVulcan extends ModuleReference<Speed> {
   private int ticks;
   private double moveSpeed = 0.0;

   public SpeedVulcan() {
      super(Speed.class);
   }

   @Override
   public void onDisable() {
      if (minecraft.thePlayer.onGround) {
         minecraft.thePlayer.motionY = 0.05F;
      }

      MoveUtils.setSpeed(0.0);
   }

   @Subscribe
   public void onJump(JumpEvent jumpEvent) {
      jumpEvent.setCancelled(true);
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         this.ticks++;
         if (minecraft.thePlayer.onGround && minecraft.thePlayer.Lx()) {
            updateEvent.setY(updateEvent.getY() + 0.0125F);
            minecraft.thePlayer.motionY = 0.0125F;
            this.moveSpeed = MoveUtils.getMoveSpeedWithMultiplier(0.6) + 0.31;
            this.ticks = 0;
         }
      }
   }

   @Subscribe
   public void onMove(MoveEvent moveEvent) {
      if (minecraft.thePlayer.Lx()) {
         moveEvent.setDirection(this.moveSpeed);
         int value = minecraft.thePlayer.isPotionActive(Potion.moveSpeed) ? minecraft.thePlayer.getActivePotionEffect(Potion.moveSpeed).getAmplifier() + 1 : 0;
         this.moveSpeed = MoveUtils.getBaseSpeed() - (value >= 2 ? 0.061F : 0.0F);
      } else {
         moveEvent.setDirection(0.0);
      }
   }
}
