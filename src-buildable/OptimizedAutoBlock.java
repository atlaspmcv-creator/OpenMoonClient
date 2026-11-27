import net.minecraft.entity.EntityLivingBase;

public class OptimizedAutoBlock extends AutoBlockHandler {
   @Override
   public void onPacket(PacketEvent packetEvent) {
   }

   @Override
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE && this.isHoldingSword()) {
         boolean flag = this.killAura.getTargetSelector().hasTarget();
         EntityLivingBase entity = this.killAura.getTargetSelector().getTarget();
         int value = this.killAura.getClickScheduler().getElapsedTicks();
         double doubleValue = this.killAura.getClickScheduler().getNextClickTicks();
         if (!flag || !(value < doubleValue - 1.0) && entity.hurtResistantTime <= 13) {
            this.releaseUseKey();
         } else {
            this.pressUseKey();
         }
      }
   }

   @Override
   public void reset() {
   }

   @Override
   public void disable() {
      this.releaseUseKey();
   }

   @Override
   public void unblock() {
   }

   @Override
   public void reblock() {
   }
}
