import java.util.Random;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;

public class MathUtil {
   public static float piValue = (float) Math.PI;
   public static float twoPi = 2.0F * piValue;
   public static float goldenRatio = (float)((1.0 + Math.sqrt(5.0)) / 2.0);
   public static float sqrt2 = (float)Math.sqrt(2.0);
   public static float DEG_TO_RAD = piValue / 180.0F;
   public static float radToDeg = 180.0F / piValue;
   public static final float defaultFriction = 0.91F;
   public static final float gravity = 0.08F;
   public static final float minSpeed = 0.02F;
   public static final float defaultSlipperiness = 0.8F;
   public static final float half = 0.5F;
   private static final Random random = new Random();

   public static float magnitude(float... floatValueArray) {
      return MathHelper.sqrt_float(magnitudeSquared(floatValueArray));
   }

   public static float magnitude(double... doubleValueArray) {
      return MathHelper.sqrt_float(magnitudeSquared(doubleValueArray));
   }

   public static float magnitudeSquared(float... floatValueArray) {
      float floatValue = 0.0F;

      for (float floatValue2 : floatValueArray) {
         floatValue += floatValue2 * floatValue2;
      }

      return floatValue;
   }

   public static float magnitudeSquared(double... doubleValueArray) {
      float floatValue = 0.0F;

      for (double doubleValue : doubleValueArray) {
         floatValue = (float)(floatValue + doubleValue * doubleValue);
      }

      return floatValue;
   }

   public static float[] getRotations(Vector3f vector3f, Vector3f vector3f2) {
      Vector3f vector3f3 = vector3f2.sub(vector3f);
      float floatValue = MathHelper.sqrt_float(vector3f3.x() * vector3f3.x() + vector3f3.z() * vector3f3.z());
      float floatValue2 = MathHelper.O(vector3f3.z(), vector3f3.x()) * radToDeg - 90.0F;
      float floatValue3 = -MathHelper.O(vector3f3.y(), floatValue) * radToDeg;
      return new float[]{floatValue2, floatValue3};
   }

   public static Vec3 vectorFromAngles(float floatValue, float floatValue2) {
      float floatValue3 = MathHelper.cos(-floatValue * RotationUtils.DEG_TO_RAD - RotationUtils.piValue);
      float floatValue4 = MathHelper.eS(-floatValue * RotationUtils.DEG_TO_RAD - RotationUtils.piValue);
      float floatValue5 = -MathHelper.cos(-floatValue2 * RotationUtils.DEG_TO_RAD);
      float floatValue6 = MathHelper.eS(-floatValue2 * RotationUtils.DEG_TO_RAD);
      return new Vec3(floatValue4 * floatValue5, floatValue6, floatValue3 * floatValue5);
   }

   public static double round(double doubleValue, int value) {
      double doubleValue2 = Math.pow(10.0, value);
      return Math.round(doubleValue * doubleValue2) / doubleValue2;
   }

   public static float roundToHalf(float floatValue) {
      return Math.round(floatValue * 2.0F) / 2.0F;
   }

   public static float randomFloat(float floatValue, float floatValue2) {
      return (floatValue2 - floatValue) * random.nextFloat() + floatValue;
   }

   public static double randomDouble(double doubleValue, double doubleValue2) {
      return (doubleValue2 - doubleValue) * random.nextDouble() + doubleValue;
   }

   public static int randomInt(int value, int value2) {
      return random.nextInt(value2 - value + 1) + value;
   }
}
