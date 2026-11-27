import net.minecraft.util.MathHelper;

public class MathUtils {
   public static final float bsz = (float) Math.PI;
   public static final float twoPi = (float) (Math.PI * 2);
   public static final float PId2 = (float) (Math.PI / 2);
   private static final float[] ASIN_TABLE = new float[65536];

   public static float asin(float floatValue) {
      return ASIN_TABLE[(int)((floatValue + 1.0F) * 32767.5) & 65535];
   }

   public static float acos(float floatValue) {
      return (float) (Math.PI / 2) - ASIN_TABLE[(int)((floatValue + 1.0F) * 32767.5) & 65535];
   }

   public static int getAverage(int[] valueArray) {
      if (valueArray.length == 0) {
         return 0;
      }

      int value = getSum(valueArray);
      return value / valueArray.length;
   }

   public static int getSum(int[] valueArray) {
      if (valueArray.length == 0) {
         return 0;
      }

      int value = 0;

      for (int value2 : valueArray) {
         value += value2;
      }

      return value;
   }

   public static int roundDownToPowerOfTwo(int value) {
      int value2 = MathHelper.roundUpToPowerOfTwo(value);
      return value == value2 ? value2 : value2 / 2;
   }

   public static boolean equalsDelta(float floatValue, float floatValue2, float floatValue3) {
      return Math.abs(floatValue - floatValue2) <= floatValue3;
   }

   public static float toDeg(float floatValue) {
      return floatValue * 180.0F / MathHelper.aJq;
   }

   public static float toRad(float floatValue) {
      return floatValue / 180.0F * MathHelper.aJq;
   }

   public static float roundToFloat(double doubleValue) {
      return (float)(Math.round(doubleValue * 1.0E8) / 1.0E8);
   }

   static {
      for (int value = 0; value < 65536; value++) {
         ASIN_TABLE[value] = (float)Math.asin(value / 32767.5 - 1.0);
      }

      for (int value2 = -1; value2 < 2; value2++) {
         ASIN_TABLE[(int)((value2 + 1.0) * 32767.5) & 65535] = (float)Math.asin(value2);
      }
   }
}
