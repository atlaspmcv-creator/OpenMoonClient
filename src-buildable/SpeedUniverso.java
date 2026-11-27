import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import net.minecraft.potion.Potion;
import net.minecraft.util.AxisAlignedBB;

public class SpeedUniverso extends ModuleReference<Speed> {
   private int stage;
   private double moveSpeed;
   private double lastHorizontalSpeed;
   private int lastVelocityTick;

   public SpeedUniverso() {
      super(Speed.class);
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         double doubleValue = ek.thePlayer.posX - ek.thePlayer.lastTickPosX;
         double doubleValue2 = ek.thePlayer.posZ - ek.thePlayer.lastTickPosZ;
         this.lastHorizontalSpeed = Math.sqrt(doubleValue * doubleValue + doubleValue2 * doubleValue2);
      }
   }

   @Subscribe
   public void onMove(MoveEvent moveEvent) {
      if (ek.thePlayer.Lx()) {
         this.stage++;
         boolean flag = this.stage == 1 && ek.thePlayer.onGround;
         boolean flag2 = this.stage == 2;
         float floatValue = 0.6F;
         this.moveSpeed = this.lastHorizontalSpeed;
         this.moveSpeed *= 0.91F;
         if (flag2) {
            this.moveSpeed *= floatValue;
         }

         if (flag) {
            this.moveSpeed += 0.2F;
            this.moveSpeed = this.moveSpeed + ek.thePlayer.getAIMoveSpeed() * 0.16277136F / (float)Math.pow(0.91F * floatValue, 3.0);
            this.moveSpeed *= 0.98F;
         } else {
            this.moveSpeed += 0.025999999F;
         }

         switch (this.stage) {
            case 1:
               float floatValue2 = 0.4F;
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

         int value = ek.thePlayer.ticksExisted - this.lastVelocityTick;
         if (value > 0
            && value < 5
            && !ek.thePlayer.isBurning()
            && !ek.thePlayer.isInLava()
            && !ek.thePlayer.isInWater()
            && this.module().universoDamageBoost.getValue()) {
            moveEvent.setDirection(MoveUtils.getBaseSpeed() * Math.max(this.module().universoDamageBoostAmount.getValue() - value * 0.08F, 1.0F));
            this.moveSpeed *= 0.8F;
         } else {
            this.moveSpeed = Math.max(this.moveSpeed, MoveUtils.getMoveSpeedWithMultiplier(0.01F));
            moveEvent.setDirection(this.moveSpeed);
         }
      }
   }

   @Subscribe(priority = Priority.HIGHEST)
   public void onVelocity(VelocityEvent velocityEvent) {
      MutableVector3d mutableVector3d = velocityEvent.getMotion();
      double doubleValue = mutableVector3d.getX();
      double doubleValue2 = mutableVector3d.getZ();
      double doubleValue3 = Math.hypot(doubleValue, doubleValue2);
      if (doubleValue3 > 0.1 && !velocityEvent.isExplosion()) {
         this.moveSpeed = 0.216 + doubleValue3;
         this.lastVelocityTick = ek.thePlayer.ticksExisted;
      }
   }

   @Subscribe
   public void onJump(JumpEvent jumpEvent) {
      jumpEvent.setCancelled(true);
   }
}
