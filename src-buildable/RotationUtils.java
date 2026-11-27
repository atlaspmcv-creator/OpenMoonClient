import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;

public class RotationUtils {
   private static final Minecraft minecraft = Minecraft.getMinecraft();
   public static float piValue = (float) Math.PI;
   public static float DEG_TO_RAD = piValue / 180.0F;
   public static float radToDeg = 180.0F / piValue;
   private AntiBot antiBot = MoonClient.getInstance().getModuleManager().getByClass(AntiBot.class);

   public static double getYawDifference(EntityLivingBase entity) {
      if (entity != null) {
         Vec3 vec = entity.getPositionVector()
            .addVector(0.0, entity.getEyeHeight() / 2.0F, 0.0)
            .subtract(Minecraft.getMinecraft().thePlayer.getPositionVector().addVector(0.0, Minecraft.getMinecraft().thePlayer.getEyeHeight(), 0.0));
         double doubleValue = Math.abs(Minecraft.getMinecraft().thePlayer.rotationYaw - (Math.toDegrees(Math.atan2(vec.zCoord, vec.xCoord)) - 90.0)) % 360.0;
         return doubleValue > 180.0 ? 360.0 - doubleValue : doubleValue;
      } else {
         return 0.0;
      }
   }

   public static double getYawDifferenceAlt(EntityLivingBase entity) {
      if (entity != null) {
         Vec3 vec = entity.getPositionVector()
            .addVector(0.0, entity.getEyeHeight() / 2.0F, 0.0)
            .subtract(Minecraft.getMinecraft().thePlayer.getPositionVector().addVector(0.0, Minecraft.getMinecraft().thePlayer.getEyeHeight(), 0.0));
         double doubleValue = Math.abs(Minecraft.getMinecraft().thePlayer.rotationYaw - (Math.toDegrees(Math.atan2(vec.zCoord, vec.xCoord)) - 90.0)) % 360.0;
         return doubleValue > 180.0 ? 360.0 - doubleValue : doubleValue;
      } else {
         return 0.0;
      }
   }

   public static double getYawDifferenceFromLastReported(EntityLivingBase entity) {
      if (entity != null) {
         Vec3 vec = entity.getPositionVector()
            .addVector(0.0, entity.getEyeHeight() / 2.0F, 0.0)
            .subtract(Minecraft.getMinecraft().thePlayer.getPositionVector().addVector(0.0, Minecraft.getMinecraft().thePlayer.getEyeHeight(), 0.0));
         double doubleValue = Math.abs(Minecraft.getMinecraft().thePlayer.lastReportedYaw - (Math.toDegrees(Math.atan2(vec.zCoord, vec.xCoord)) - 90.0)) % 360.0;
         return doubleValue > 180.0 ? 360.0 - doubleValue : doubleValue;
      } else {
         return 0.0;
      }
   }

   public static float approachAngle(float floatValue, float floatValue2, float floatValue3) {
      float floatValue4 = MathHelper.wrapAngleTo180_float(floatValue2 - floatValue);
      if (floatValue4 > floatValue3) {
         floatValue4 = floatValue3;
      }

      if (floatValue4 < -floatValue3) {
         floatValue4 = -floatValue3;
      }

      return floatValue + floatValue4;
   }

   public static float[] getMovementInput(float floatValue, float floatValue2) {
      float floatValue3 = minecraft.thePlayer.movementInput.moveForward > 0.0F ? 1.0F : (minecraft.thePlayer.movementInput.moveForward < 0.0F ? -1.0F : 0.0F);
      float floatValue4 = minecraft.thePlayer.movementInput.moveStrafe > 0.0F ? 1.0F : (minecraft.thePlayer.movementInput.moveStrafe < 0.0F ? -1.0F : 0.0F);
      double doubleValue = floatValue4 * Math.cos(Math.toRadians(floatValue)) - floatValue3 * Math.sin(Math.toRadians(floatValue));
      double doubleValue2 = floatValue3 * Math.cos(Math.toRadians(floatValue)) + floatValue4 * Math.sin(Math.toRadians(floatValue));
      double[] doubleValueArray = getClosestDirection(floatValue2, doubleValue, doubleValue2);
      return new float[]{(float)doubleValueArray[1], (float)doubleValueArray[2]};
   }

   private static double[] getClosestDirection(float floatValue, double doubleValue, double doubleValue2) {
      double[] doubleValueArray = null;

      for (int value = -1; value <= 1; value++) {
         for (int value2 = -1; value2 <= 1; value2++) {
            double doubleValue3 = value2 * Math.cos(Math.toRadians(floatValue)) - value * Math.sin(Math.toRadians(floatValue));
            double doubleValue4 = value * Math.cos(Math.toRadians(floatValue)) + value2 * Math.sin(Math.toRadians(floatValue));
            double doubleValue5 = doubleValue3 - doubleValue;
            double doubleValue6 = doubleValue4 - doubleValue2;
            double doubleValue7 = Math.sqrt(doubleValue5 * doubleValue5 + doubleValue6 * doubleValue6);
            if (doubleValueArray == null || doubleValueArray[0] > doubleValue7) {
               doubleValueArray = new double[]{doubleValue7, value, value2};
            }
         }
      }

      return doubleValueArray;
   }

   public static float getMovementYaw() {
      float floatValue = MathHelper.eS(minecraft.thePlayer.rotationYaw * DEG_TO_RAD);
      float floatValue2 = MathHelper.cos(minecraft.thePlayer.rotationYaw * DEG_TO_RAD);
      float floatValue3 = minecraft.thePlayer.moveStrafing * floatValue2 - minecraft.thePlayer.moveForward * floatValue;
      float floatValue4 = minecraft.thePlayer.moveForward * floatValue2 + minecraft.thePlayer.moveStrafing * floatValue;
      return MathHelper.O(floatValue4, floatValue3) * radToDeg - 90.0F;
   }

   public static float getMouseSensitivity() {
      float floatValue = minecraft.gameSettings.mouseSensitivity * 0.6F + 0.2F;
      return floatValue * floatValue * floatValue * 8.0F;
   }

   public double getYawDifferenceInstance(EntityLivingBase entity) {
      if (entity != null) {
         Vec3 vec = entity.getPositionVector()
            .addVector(0.0, entity.getEyeHeight() / 2.0F, 0.0)
            .subtract(Minecraft.getMinecraft().thePlayer.getPositionVector().addVector(0.0, Minecraft.getMinecraft().thePlayer.getEyeHeight(), 0.0));
         double doubleValue = Math.abs(Minecraft.getMinecraft().thePlayer.rotationYaw - (Math.toDegrees(Math.atan2(vec.zCoord, vec.xCoord)) - 90.0)) % 360.0;
         return doubleValue > 180.0 ? 360.0 - doubleValue : doubleValue;
      } else {
         return 0.0;
      }
   }
}
