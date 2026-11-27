public class NumberUtils {
   public static Double toDouble(Object object) {
      Double doubleValue = null;
      if (object instanceof Number) {
         doubleValue = ((Number)object).doubleValue();
      }

      return doubleValue;
   }

   public static Float toFloat(Object object) {
      Float floatValue = null;
      if (object instanceof Number) {
         floatValue = ((Number)object).floatValue();
      }

      return floatValue;
   }

   public static Integer toInteger(Object object) {
      Integer integerValue = null;
      if (object instanceof Number) {
         integerValue = ((Number)object).intValue();
      }

      return integerValue;
   }

   public static Short toShort(Object object) {
      Short shortValue = null;
      if (object instanceof Number) {
         shortValue = ((Number)object).shortValue();
      }

      return shortValue;
   }
}
