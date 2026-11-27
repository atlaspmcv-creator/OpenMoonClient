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
         double doubleValue = ek.thePlayer.posX - ek.thePlayer.lastTickPosX;
         double doubleValue2 = ek.thePlayer.posZ - ek.thePlayer.lastTickPosZ;
         this.lastSpeed = Math.sqrt(doubleValue * doubleValue + doubleValue2 * doubleValue2);
      }
   }

   @Subscribe
   public void onStrafe(StrafeEvent strafeEvent) {
      if (!this.module().hl().getValue() && ek.thePlayer.Lx()) {
         if (ek.thePlayer.onGround) {
            ek.thePlayer.jump();
         }

         float floatValue = MoveUtils.getMovementYawFromInput(this.yaw, this.strafe, this.forward);
         if (this.module().hm().getValue() && ek.thePlayer.hurtTime == 9) {
            MoveUtils.setMotion(this.module().hn().getValue() * 0.2F, floatValue);
         }

         MoveUtils.setMotion(MoveUtils.getHorizontalSpeed(), floatValue);
      } else if (!this.module().hl().getValue()) {
         ek.thePlayer.motionX = 0.0;
         ek.thePlayer.motionZ = 0.0;
      }
   }

   @Subscribe
   public void onMove(MoveEvent moveEvent) {
      this.strafe = moveEvent.getForward();
      this.forward = moveEvent.getStrafe();
      this.yaw = moveEvent.getYaw();
      if (this.module().hl().getValue() && ek.thePlayer.Lx()) {
         this.stage++;
         boolean flag = this.stage == 1 && ek.thePlayer.onGround;
         boolean flag2 = this.stage == 2;
         float floatValue = 0.6F;
         this.moveSpeed = this.lastSpeed;
         this.moveSpeed *= 0.91F;
         if (flag2) {
            this.moveSpeed *= floatValue;
         }

         if (flag) {
            this.moveSpeed += 0.2F;
            this.moveSpeed = this.moveSpeed + ek.thePlayer.getAIMoveSpeed() * 0.16277136F / (float)Math.pow(0.91F * floatValue, 3.0);
         } else {
            this.moveSpeed += 0.025999999F;
         }

         switch (this.stage) {
            case 1:
               float floatValue2 = 0.42F;
               if (ek.thePlayer.onGround && ek.thePlayer.Lx()) {
                  if (ek.thePlayer.isPotionActive(Potion.jump)) {
                     floatValue2 += (ek.thePlayer.getActivePotionEffect(Potion.jump).getAmplifier() + 1) * 0.1F;
                  }

                  moveEvent.setY(ek.thePlayer.motionY = floatValue2);
               }
            case 2:
               break;
            default:
               AxisAlignedBB box = ek.thePlayer.getEntityBoundingBox().offset(0.0, ek.thePlayer.motionY, 0.0);
               boolean flag3 = ek.thePlayer.isCollidedVertically;
               if ((ek.theWorld.getCollidingBoundingBoxes(ek.thePlayer, box).size() > 0 || flag3) && this.stage > 0) {
                  this.stage = 0;
               }
         }

         this.moveSpeed = Math.max(this.moveSpeed, MoveUtils.getMoveSpeed(true));
         moveEvent.setDirection(this.moveSpeed);
      }
   }
}
