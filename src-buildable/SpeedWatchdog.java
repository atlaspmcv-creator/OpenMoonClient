import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import net.minecraft.potion.Potion;

public class SpeedWatchdog extends ModuleReference<Speed> {
   private float lastStrafe;
   private float lastForward;
   private float lastYaw;
   private int airTicks = 0;
   private int lastVelocityTick = 0;
   private int jumpTicks = 0;
   private double moveSpeed;

   public SpeedWatchdog() {
      super(Speed.class);
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.jumpTicks = 0;
   }

   @Subscribe
   public void onStrafe(StrafeEvent strafeEvent) {
      MovementInputEvent movementInputEvent = new MovementInputEvent(minecraft.thePlayer.moveForward, minecraft.thePlayer.moveStrafing, minecraft.thePlayer.rotationYaw);
      MoonClient.getInstance().getEventBus().publish(movementInputEvent);
      strafeEvent.setYaw(movementInputEvent.getYaw());
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         this.airTicks = minecraft.thePlayer.onGround ? 0 : ++this.airTicks;
         if (minecraft.thePlayer.Lx()) {
            boolean flag = !minecraft.thePlayer.isInWater();
            if (minecraft.thePlayer.onGround) {
               minecraft.thePlayer.jump();
               if (flag) {
                  boolean flag2 = minecraft.thePlayer.isPotionActive(Potion.moveSpeed);
                  double doubleValue = flag2 ? 1.8 : 1.68;
                  if (flag2) {
                     int value = minecraft.thePlayer.getActivePotionEffect(Potion.moveSpeed).getAmplifier();
                     if (value > 0) {
                        doubleValue = 1.6;
                     }
                  }

                  if (flag2) {
                     doubleValue *= 1.0 + 0.07 * minecraft.thePlayer.getActivePotionEffect(Potion.moveSpeed).getAmplifier();
                  }

                  MovementInputEvent movementInputEvent = new MovementInputEvent(minecraft.thePlayer.moveForward, minecraft.thePlayer.moveStrafing, minecraft.thePlayer.rotationYaw);
                  MoonClient.getInstance().getEventBus().publish(movementInputEvent);
                  MoveUtils.setMotionFromInput(this.getBaseMoveSpeed() * doubleValue, movementInputEvent.getYaw(), movementInputEvent.getForward(), movementInputEvent.getStrafe());
               }

               this.jumpTicks++;
            }
         }
      }
   }

   @Subscribe
   public void onMove(MoveEvent moveEvent) {
      int value = minecraft.thePlayer.ticksExisted - this.lastVelocityTick;
      this.checkDirectionChange(moveEvent.getForward(), moveEvent.getStrafe(), moveEvent.getYaw());
      if (value == 1 && !minecraft.thePlayer.isBurning() && !minecraft.thePlayer.isInLava() && !minecraft.thePlayer.isInWater() && this.module().wdDamageBoost.getValue()) {
         moveEvent.setDirection(this.getBaseMoveSpeed() * Math.max(this.module().wdDamageBoostAmount.getValue() - value * 0.08F, 1.0F));
         this.moveSpeed *= 0.8F;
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
         this.lastVelocityTick = minecraft.thePlayer.ticksExisted;
      }
   }

   @Subscribe
   public void onJump(JumpEvent jumpEvent) {
      jumpEvent.setCancelled(true);
   }

   private void checkDirectionChange(float floatValue, float floatValue2, float floatValue3) {
      float floatValue4 = Math.abs(floatValue3);
      float floatValue5 = Math.abs(this.lastYaw);
      if (floatValue != this.lastStrafe || floatValue2 != this.lastForward || floatValue4 - floatValue5 >= 25.0F) {
         this.moveSpeed *= 0.91F;
      }

      this.lastStrafe = floatValue;
      this.lastForward = floatValue2;
      this.lastYaw = floatValue3;
   }

   private double getBaseMoveSpeed() {
      double doubleValue = minecraft.thePlayer.isSprinting() ? 0.2873 : 0.216;
      if (minecraft.thePlayer.isPotionActive(Potion.moveSpeed)) {
         doubleValue *= 1.0 + 0.2 * minecraft.thePlayer.getActivePotionEffect(Potion.moveSpeed).getAmplifier();
      }

      return doubleValue;
   }
}
