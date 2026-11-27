import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S27PacketExplosion;
import net.minecraft.potion.Potion;

public class SpeedOldNCP extends ModuleReference<Speed> {
   private boolean wasOnGround;
   private double moveSpeed;
   private boolean velocityApplied;
   private double velocitySpeed;

   public SpeedOldNCP() {
      super(Speed.class);
   }

   @Override
   public void onEnable() {
      this.moveSpeed = 0.0;
      super.onEnable();
   }

   @Override
   public void onDisable() {
      super.onDisable();
   }

   @Subscribe
   public void onMove(MoveEvent moveEvent) {
      boolean flag = minecraft.thePlayer.isPotionActive(Potion.moveSpeed);
      double doubleValue = minecraft.thePlayer.previousHorizontalSpeed;
      if (minecraft.thePlayer.Lx()) {
         double doubleValue2 = this.getBaseMoveSpeed();
         if (minecraft.thePlayer.onGround && !this.wasOnGround) {
            double doubleValue3 = flag ? 2.63F : 2.2;
            this.moveSpeed = doubleValue2 * doubleValue3;
            double doubleValue4 = 0.4F;
            if (minecraft.thePlayer.isPotionActive(Potion.jump)) {
               doubleValue4 += (minecraft.thePlayer.getActivePotionEffect(Potion.jump).getAmplifier() + 1) * 0.101F;
            }

            moveEvent.setY(minecraft.thePlayer.motionY = doubleValue4);
            this.wasOnGround = true;
         } else if (this.wasOnGround) {
            this.wasOnGround = false;
            double doubleValue5 = flag ? 0.57F : 0.64F;
            double doubleValue6 = doubleValue5 * (doubleValue - doubleValue2);
            this.moveSpeed = doubleValue - doubleValue6;
         } else {
            this.moveSpeed = doubleValue - doubleValue / 159.9;
         }

         if (this.velocityApplied) {
            if (this.module().getOldNcpDamageBoostSetting().getValue()) {
               this.moveSpeed = Math.max(this.moveSpeed, this.velocitySpeed * this.module().getOldNcpDamageBoostStrengthSetting().getValue().floatValue());
            }

            this.velocityApplied = false;
         }

         this.moveSpeed = Math.max(this.moveSpeed, doubleValue2);
         moveEvent.setDirection(this.moveSpeed);
      }
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (packetEvent.getPacket() instanceof S27PacketExplosion s27PacketExplosion) {
         float floatValue = s27PacketExplosion.func_149149_c();
         float floatValue2 = s27PacketExplosion.func_149147_e();
         this.velocityApplied = floatValue != 0.0F || s27PacketExplosion.func_149144_d() != 0.0F || floatValue2 != 0.0F;
         this.velocitySpeed = Math.hypot(floatValue, floatValue2);
      } else if (packetEvent.getPacket() instanceof S12PacketEntityVelocity s12PacketEntityVelocity) {
         if (s12PacketEntityVelocity.getEntityID() != minecraft.thePlayer.getEntityId()) {
            return;
         }

         double doubleValue = s12PacketEntityVelocity.getMotionX() / 8000.0;
         double doubleValue2 = s12PacketEntityVelocity.getMotionZ() / 8000.0;
         this.velocityApplied = doubleValue != 0.0 || doubleValue2 != 0.0 || s12PacketEntityVelocity.getMotionY() != 0;
         this.velocitySpeed = Math.hypot(doubleValue, doubleValue2);
      }
   }

   private double getBaseMoveSpeed() {
      double doubleValue = 0.2873;
      if (minecraft.thePlayer.isPotionActive(Potion.moveSpeed)) {
         doubleValue *= 1.0 + 0.2 * minecraft.thePlayer.getActivePotionEffect(Potion.moveSpeed).getAmplifier();
      }

      return doubleValue;
   }
}
