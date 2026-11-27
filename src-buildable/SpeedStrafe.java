import com.moon.events.subscription.Subscribe;
import net.minecraft.potion.Potion;
import net.minecraft.util.AxisAlignedBB;

public class SpeedStrafe extends ModuleReference<Speed> {
   private int stage;
   private double moveSpeed;
   private double lastSpeed;
   private float strafe;
   private float forward;
   private float yaw;

   public SpeedStrafe() {
      super(Speed.class);
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         double doubleValue = minecraft.thePlayer.posX - minecraft.thePlayer.lastTickPosX;
         double doubleValue2 = minecraft.thePlayer.posZ - minecraft.thePlayer.lastTickPosZ;
         this.lastSpeed = Math.sqrt(doubleValue * doubleValue + doubleValue2 * doubleValue2);
      }
   }

   @Subscribe
   public void onStrafe(StrafeEvent strafeEvent) {
      if (!this.module().getStrafeFastSetting().getValue() && minecraft.thePlayer.Lx()) {
         if (minecraft.thePlayer.onGround) {
            minecraft.thePlayer.jump();
         }

         float floatValue = MoveUtils.getMovementYawFromInput(this.yaw, this.strafe, this.forward);
         if (this.module().getHurtTimeBoostSetting().getValue() && minecraft.thePlayer.hurtTime == 9) {
            MoveUtils.setMotion(this.module().getHurtTimeBoostAmountSetting().getValue() * 0.2F, floatValue);
         }

         MoveUtils.setMotion(MoveUtils.getHorizontalSpeed(), floatValue);
      } else if (!this.module().getStrafeFastSetting().getValue()) {
         minecraft.thePlayer.motionX = 0.0;
         minecraft.thePlayer.motionZ = 0.0;
      }
   }

   @Subscribe
   public void onMove(MoveEvent moveEvent) {
      this.strafe = moveEvent.getForward();
      this.forward = moveEvent.getStrafe();
      this.yaw = moveEvent.getYaw();
      if (this.module().getStrafeFastSetting().getValue() && minecraft.thePlayer.Lx()) {
         this.stage++;
         boolean flag = this.stage == 1 && minecraft.thePlayer.onGround;
         boolean flag2 = this.stage == 2;
         float floatValue = 0.6F;
         this.moveSpeed = this.lastSpeed;
         this.moveSpeed *= 0.91F;
         if (flag2) {
            this.moveSpeed *= floatValue;
         }

         if (flag) {
            this.moveSpeed += 0.2F;
            this.moveSpeed = this.moveSpeed + minecraft.thePlayer.getAIMoveSpeed() * 0.16277136F / (float)Math.pow(0.91F * floatValue, 3.0);
         } else {
            this.moveSpeed += 0.025999999F;
         }

         switch (this.stage) {
            case 1:
               float floatValue2 = 0.42F;
               if (minecraft.thePlayer.onGround && minecraft.thePlayer.Lx()) {
                  if (minecraft.thePlayer.isPotionActive(Potion.jump)) {
                     floatValue2 += (minecraft.thePlayer.getActivePotionEffect(Potion.jump).getAmplifier() + 1) * 0.1F;
                  }

                  moveEvent.setY(minecraft.thePlayer.motionY = floatValue2);
               }
            case 2:
               break;
            default:
               AxisAlignedBB box = minecraft.thePlayer.getEntityBoundingBox().offset(0.0, minecraft.thePlayer.motionY, 0.0);
               boolean flag3 = minecraft.thePlayer.isCollidedVertically;
               if ((minecraft.theWorld.getCollidingBoundingBoxes(minecraft.thePlayer, box).size() > 0 || flag3) && this.stage > 0) {
                  this.stage = 0;
               }
         }

         this.moveSpeed = Math.max(this.moveSpeed, MoveUtils.getMoveSpeed(true));
         moveEvent.setDirection(this.moveSpeed);
      }
   }
}
