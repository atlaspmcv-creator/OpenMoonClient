public class HoldAutoBlock extends AutoBlockHandler {
   @Override
   public void onPacket(PacketEvent packetEvent) {
   }

   @Override
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE && this.isHoldingSword()) {
         boolean flag = this.killAura.getTargetSelector().hasTarget();
         if (flag) {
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
