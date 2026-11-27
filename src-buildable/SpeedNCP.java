import com.moon.events.subscription.Subscribe;
import net.minecraft.potion.Potion;

public class SpeedNCP extends ModuleReference<Speed> {
   private float lastYaw;
   private float lastPitch;
   private float lastAngle;
   private boolean wasOnGround;
   private double moveSpeed;
   private int jumpTick;

   public SpeedNCP() {
      super(Speed.class);
   }

   @Override
   public void onEnable() {
      this.moveSpeed = 0.0;
      this.jumpTick = 0;
      super.onEnable();
   }

   @Override
   public void onDisable() {
      super.onDisable();
   }

   @Subscribe
   public void onMove(MoveEvent moveEvent) {
      boolean flag = minecraft.thePlayer.isPotionActive(Potion.moveSpeed);
      float floatValue = minecraft.thePlayer.moveForward;
      float floatValue2 = minecraft.thePlayer.moveStrafing;
      float floatValue3 = minecraft.thePlayer.rotationYaw;
      double doubleValue = minecraft.thePlayer.previousHorizontalSpeed;
      if (minecraft.thePlayer.Lx()) {
         double doubleValue2 = this.getBaseSpeed();
         if (minecraft.thePlayer.onGround && !this.wasOnGround) {
            this.jumpTick = minecraft.thePlayer.ticksExisted;
            double doubleValue3 = flag ? 2.08 : 2.14;
            this.moveSpeed = doubleValue2 * doubleValue3;
            double doubleValue4 = !this.module().getLowerJumpMotionSetting().getValue() ? 0.42F : 0.4F;
            if (minecraft.thePlayer.isPotionActive(Potion.jump)) {
               doubleValue4 += (minecraft.thePlayer.getActivePotionEffect(Potion.jump).getAmplifier() + 1) * 0.101F;
            }

            moveEvent.setY(minecraft.thePlayer.motionY = doubleValue4);
            this.wasOnGround = true;
         } else if (this.wasOnGround) {
            this.wasOnGround = false;
            double doubleValue5 = flag ? 0.597 : 0.78;
            double doubleValue6 = doubleValue5 * (doubleValue - doubleValue2);
            this.moveSpeed = doubleValue - doubleValue6;
         } else {
            this.moveSpeed = this.moveSpeed * 0.91F + 0.026F;
         }

         moveEvent.setDirection(this.moveSpeed);
      }
   }

   @Deprecated
   private boolean hasAngleChanged(float floatValue, float floatValue2, float floatValue3) {
      float floatValue4 = Math.abs(floatValue3);
      float floatValue5 = Math.abs(this.lastAngle);
      boolean flag = floatValue != this.lastYaw || floatValue2 != this.lastPitch || floatValue4 - floatValue5 >= 45.0F;
      if (flag) {
         this.moveSpeed = this.moveSpeed * 0.91F + 0.026F;
      }

      this.lastYaw = floatValue;
      this.lastPitch = floatValue2;
      this.lastAngle = floatValue3;
      return flag;
   }

   private double getBaseSpeed() {
      double doubleValue = minecraft.thePlayer.isSprinting() ? 0.2873 : 0.216;
      if (minecraft.thePlayer.isPotionActive(Potion.moveSpeed)) {
         doubleValue *= 1.0 + 0.2 * minecraft.thePlayer.getActivePotionEffect(Potion.moveSpeed).getAmplifier();
      }

      return doubleValue;
   }
}
