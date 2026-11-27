import net.minecraft.client.Minecraft;
import net.minecraft.potion.Potion;

public class MoveUtils {
   private static final Minecraft minecraft = Minecraft.getMinecraft();

   public static double applyDrag(double doubleValue, int value) {
      double doubleValue2 = doubleValue;

      for (int value2 = 0; value2 < value; value2++) {
         doubleValue2 = (doubleValue2 - 0.08) * 0.98F;
      }

      return doubleValue2;
   }

   public static double getHorizontalSpeed() {
      return Math.hypot(minecraft.thePlayer.motionX, minecraft.thePlayer.motionZ);
   }

   public static void setSpeed(double doubleValue) {
      minecraft.thePlayer.motionX = -Math.sin(getMovementYaw()) * doubleValue;
      minecraft.thePlayer.motionZ = Math.cos(getMovementYaw()) * doubleValue;
   }

   public static void setMotion(double doubleValue, float floatValue) {
      minecraft.thePlayer.motionX = -Math.sin(floatValue) * doubleValue;
      minecraft.thePlayer.motionZ = Math.cos(floatValue) * doubleValue;
   }

   public static void setMotionFromInput(double doubleValue, float floatValue, float floatValue2, float floatValue3) {
      minecraft.thePlayer.motionX = -Math.sin(getMovementYawFromInput(floatValue, floatValue2, floatValue3)) * doubleValue;
      minecraft.thePlayer.motionZ = Math.cos(getMovementYawFromInput(floatValue, floatValue2, floatValue3)) * doubleValue;
   }

   public static float getMovementYaw() {
      if (minecraft.thePlayer == null) {
         return 0.0F;
      }

      float floatValue = minecraft.thePlayer.rotationYaw;
      float floatValue2 = minecraft.thePlayer.moveForward;
      float floatValue3 = minecraft.thePlayer.moveStrafing;
      int value = floatValue2 < 0.0F ? -45 : (floatValue2 == 0.0F ? 90 : 45);
      floatValue += floatValue2 < 0.0F ? 180.0F : 0.0F;
      if (floatValue3 < 0.0F) {
         floatValue += value;
      }

      if (floatValue3 > 0.0F) {
         floatValue -= value;
      }

      return (float)(floatValue * (Math.PI / 180.0));
   }

   public static float getMovementYawFromBase(float floatValue) {
      if (minecraft.thePlayer == null) {
         return 0.0F;
      }

      float floatValue2 = minecraft.thePlayer.moveForward;
      float floatValue3 = minecraft.thePlayer.moveStrafing;
      int value = floatValue2 < 0.0F ? -45 : (floatValue2 == 0.0F ? 90 : 45);
      floatValue += floatValue2 < 0.0F ? 180.0F : 0.0F;
      if (floatValue3 < 0.0F) {
         floatValue += value;
      }

      if (floatValue3 > 0.0F) {
         floatValue -= value;
      }

      return (float)(floatValue * (Math.PI / 180.0));
   }

   public static float getMovementYawFromInput(float floatValue, float floatValue2, float floatValue3) {
      if (minecraft.thePlayer == null) {
         return 0.0F;
      }

      int value = floatValue2 < 0.0F ? -45 : (floatValue2 == 0.0F ? 90 : 45);
      floatValue += floatValue2 < 0.0F ? 180.0F : 0.0F;
      if (floatValue3 < 0.0F) {
         floatValue += value;
      }

      if (floatValue3 > 0.0F) {
         floatValue -= value;
      }

      return (float)(floatValue * (Math.PI / 180.0));
   }

   public static double getBaseSpeed() {
      double doubleValue = minecraft.thePlayer.isSprinting() ? 0.2873 : 0.216;
      if (minecraft.thePlayer.isPotionActive(Potion.moveSpeed)) {
         doubleValue *= 1.0 + 0.2 * minecraft.thePlayer.getActivePotionEffect(Potion.moveSpeed).getAmplifier();
      }

      return doubleValue;
   }

   public static double getMoveSpeed(boolean flag) {
      double doubleValue = !minecraft.thePlayer.isSprinting() && !flag ? 0.216 : 0.2873;
      if (minecraft.thePlayer.isPotionActive(Potion.moveSpeed)) {
         doubleValue *= 1.0 + 0.2 * minecraft.thePlayer.getActivePotionEffect(Potion.moveSpeed).getAmplifier();
      }

      return doubleValue;
   }

   public static double getMoveSpeedWithMultiplier(double doubleValue) {
      double doubleValue2 = minecraft.thePlayer.isSprinting() ? 0.2873 : 0.216;
      if (minecraft.thePlayer.isPotionActive(Potion.moveSpeed)) {
         doubleValue2 *= 1.0 + doubleValue * minecraft.thePlayer.getActivePotionEffect(Potion.moveSpeed).getAmplifier();
      }

      return doubleValue2;
   }
}
