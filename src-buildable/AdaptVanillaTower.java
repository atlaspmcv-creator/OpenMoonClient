import net.minecraft.potion.Potion;
import net.minecraft.util.AxisAlignedBB;

/**
 * Vanilla tower ported from Adapt Advanced's tower mode "VANILLA".
 *
 * <p>Adapt's state machine, kept as-is: dip onto the ground, jump at the block
 * boundary, re-orient horizontal motion toward the movement input, then keep
 * topping up the jump until the block below is gone. Runs on Moon's update
 * event so it ticks every player update, both while standing still and while
 * moving (the stock move event only behaves predictably while moving).</p>
 */
public class AdaptVanillaTower extends ScaffoldTowerHandler {
   private int phase;

   @Override
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() != UpdateEvent.Phase.BEFORE) {
         return;
      }

      if (!this.canTower()) {
         this.phase = 0;
         return;
      }

      if (minecraft.thePlayer.isInWater() || minecraft.thePlayer.hurtTime > 5 || minecraft.thePlayer.isPotionActive(Potion.jump)) {
         this.phase = 0;
         return;
      }

      int boundary = (int)(minecraft.thePlayer.posY % 1.0 * 100.0);
      switch (this.phase) {
         case 0:
            if (minecraft.thePlayer.onGround) {
               this.phase = 1;
               minecraft.thePlayer.motionY = -0.0784000015258789;
            }

            return;
         case 1:
            if (boundary == 0 && this.hasCollisionBelow()) {
               this.phase = 2;
               minecraft.thePlayer.motionY = 0.42F;
               float forward = minecraft.thePlayer.movementInput.moveForward;
               float strafe = minecraft.thePlayer.movementInput.moveStrafe;
               if (forward != 0.0F || strafe != 0.0F) {
                  float yaw = movementYawForInput(minecraft.thePlayer.rotationYaw, forward, strafe);
                  double speed = Math.hypot(minecraft.thePlayer.motionX, minecraft.thePlayer.motionZ);
                  minecraft.thePlayer.motionX = -Math.sin(Math.toRadians(yaw)) * speed;
                  minecraft.thePlayer.motionZ = Math.cos(Math.toRadians(yaw)) * speed;
               } else {
                  minecraft.thePlayer.motionX = 0.0;
                  minecraft.thePlayer.motionZ = 0.0;
               }
            } else {
               this.phase = 0;
            }

            return;
         case 2:
            this.phase = 3;
            minecraft.thePlayer.motionY = 0.75 - minecraft.thePlayer.posY % 1.0;
            return;
         case 3:
            this.phase = 1;
            minecraft.thePlayer.motionY = 1.0 - minecraft.thePlayer.posY % 1.0;
            return;
         default:
            this.phase = 0;
      }
   }

   @Override
   public void onMove(MoveEvent moveEvent) {
   }

   @Override
   public void tower() {
   }

   private boolean hasCollisionBelow() {
      AxisAlignedBB box = minecraft.thePlayer.getEntityBoundingBox().offset(0.0, -0.05, 0.0).expand(-1.0E-3, -1.0E-3, -1.0E-3);
      return !minecraft.theWorld.getCollidingBoundingBoxes(minecraft.thePlayer, box).isEmpty();
   }

   private static float movementYawForInput(float yaw, float forward, float strafe) {
      if (forward < 0.0F) {
         yaw += 180.0F;
      }

      float offset = forward < 0.0F ? -45.0F : (forward > 0.0F ? 45.0F : 90.0F);
      if (strafe > 0.0F) {
         yaw -= offset;
      }

      if (strafe < 0.0F) {
         yaw += offset;
      }

      return yaw;
   }
}
