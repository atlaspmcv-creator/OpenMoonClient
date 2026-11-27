public class ScaffoldTowerHypixel extends ScaffoldTowerHandler {
   private float yaw;
   private boolean jumped;
   private double jumpStartY;

   @Override
   public void onUpdate(UpdateEvent updateEvent) {
      if (this.canTower() && minecraft.thePlayer.Lx()) {
         if (minecraft.thePlayer.onGround) {
            this.yaw = minecraft.thePlayer.rotationYaw;
         }

         if (minecraft.thePlayer.onGround && updateEvent.getPhase() == UpdateEvent.Phase.BEFORE) {
            minecraft.thePlayer.motionY = 0.41988;
            this.jumpStartY = minecraft.thePlayer.posY;
            this.jumped = true;
         } else {
            boolean flag = MathUtil.round(minecraft.thePlayer.posY, 2) == Math.round(minecraft.thePlayer.posY);
            if (updateEvent.getPhase() == UpdateEvent.Phase.PRE && this.jumped && flag) {
               minecraft.thePlayer.motionY = 0.0;
               this.jumped = false;
            }
         }
      }
   }

   @Override
   public void onMove(MoveEvent moveEvent) {
      if (this.canTower() && minecraft.thePlayer.Lx()) {
         moveEvent.setForward(1.0F);
         moveEvent.setStrafe(0.0F);
         moveEvent.setYaw(this.yaw);
         moveEvent.setDirection(0.19);
      }
   }

   @Override
   public void tower() {
      this.jumped = true;
   }
}
