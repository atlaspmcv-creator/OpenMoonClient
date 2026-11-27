public class AttackSyncAutoBlock extends AutoBlockHandler {
   @Override
   public void onPacket(PacketEvent packetEvent) {
   }

   @Override
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE && this.isHoldingSword()) {
         boolean flag = this.killAura.getTargetSelector().hasTarget();
         int value = this.killAura.getClickScheduler().getElapsedTicks();
         double doubleValue = this.killAura.getClickScheduler().getNextClickTicks();
         if (flag && value < doubleValue - 1.0) {
            this.pressUseKey();
         } else {
            this.releaseUseKey();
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
      boolean flag = this.killAura.getTargetSelector().hasTarget();
      if (flag) {
         this.pressUseKey();
      }
   }
}
