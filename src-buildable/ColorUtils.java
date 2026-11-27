public class ColorUtils {
   public static int getGradientColor(int[] valueArray, double doubleValue) {
      int value = valueArray.length;
      if (doubleValue > 1.0) {
         doubleValue = 1.0 - doubleValue % 1.0;
      }

      if (doubleValue == 1.0) {
         return valueArray[0];
      }

      if (doubleValue == 0.0) {
         return valueArray[value - 1];
      }

      double doubleValue2 = Math.max(0.0, (1.0 - doubleValue) * (value - 1));
      int value2 = (int)doubleValue2;
      int value3 = valueArray[value2];
      int value4 = valueArray[value2 + 1];
      return blendWrapped(value3, value4, doubleValue2 - value2);
   }

   public static int blendWrapped(int value, int value2, double doubleValue) {
      if (doubleValue > 1.0) {
         doubleValue = 1.0 - doubleValue % 1.0;
      }

      return blend(value, value2, doubleValue);
   }

   public static int blend(int value, int value2, double doubleValue) {
      double doubleValue2 = 1.0 - doubleValue;
      int value3 = (int)((value >> 16 & 0xFF) * doubleValue2 + (value2 >> 16 & 0xFF) * doubleValue);
      int value4 = (int)((value >> 8 & 0xFF) * doubleValue2 + (value2 >> 8 & 0xFF) * doubleValue);
      int value5 = (int)((value & 0xFF) * doubleValue2 + (value2 & 0xFF) * doubleValue);
      int value6 = (int)((value >> 24 & 0xFF) * doubleValue2 + (value2 >> 24 & 0xFF) * doubleValue);
      return (value6 & 0xFF) << 24 | (value3 & 0xFF) << 16 | (value4 & 0xFF) << 8 | value5 & 0xFF;
   }

   public static float[] toFloats(int value) {
      return new float[]{(value >> 16 & 0xFF) / 255.0F, (value >> 8 & 0xFF) / 255.0F, (value & 0xFF) / 255.0F, (value >> 24 & 0xFF) / 255.0F};
   }
}
