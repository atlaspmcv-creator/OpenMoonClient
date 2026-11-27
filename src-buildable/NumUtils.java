public class NumUtils {
   public static float limit(float floatValue, float floatValue2, float floatValue3) {
      return floatValue < floatValue2 ? floatValue2 : Math.min(floatValue, floatValue3);
   }

   public static int mod(int value, int value2) {
      int value3 = value % value2;
      if (value3 < 0) {
         value3 += value2;
      }

      return value3;
   }
}
