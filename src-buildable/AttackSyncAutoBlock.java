public class AttackSyncAutoBlock extends AutoBlockHandler {
   @Override
   public void onPacket(PacketEvent packetEvent) {
   }

   @Override
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE && this.isHoldingSword()) {
         boolean flag = this.killAura.eZ().hasTarget();
         int value = this.killAura.fb().getElapsedTicks();
         double doubleValue = this.killAura.fb().getNextClickTicks();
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
      boolean flag = this.killAura.eZ().hasTarget();
      if (flag) {
         this.pressUseKey();
      }
   }
}
