import net.minecraft.util.MathHelper;

public class MathUtilsTest {
   public static void main(String[] textArray) throws Exception {
      MathUtilsTest.TrigFunction[] trigFunctionArray = MathUtilsTest.TrigFunction.values();

      for (MathUtilsTest.TrigFunction trigFunction : trigFunctionArray) {
         dbg("******** " + trigFunction + " ***********");
         test(trigFunction, false);
      }
   }

   private static void test(MathUtilsTest.TrigFunction trigFunction, boolean flag) {
      MathHelper.aJw = flag;
      double doubleValue;
      double doubleValue2;
      switch (trigFunction) {
         case SIN:
         case COS:
            doubleValue = -MathHelper.aJq;
            doubleValue2 = MathHelper.aJq;
            break;
         case ASIN:
         case ACOS:
            doubleValue = -1.0;
            doubleValue2 = 1.0;
            break;
         default:
            return;
      }

      byte byteValue = 10;

      for (int value = 0; value <= byteValue; value++) {
         double doubleValue3 = doubleValue + value * (doubleValue2 - doubleValue) / byteValue;
         float floatValue;
         float floatValue2;
         switch (trigFunction) {
            case SIN:
               floatValue = (float)Math.sin(doubleValue3);
               floatValue2 = MathHelper.eS((float)doubleValue3);
               break;
            case COS:
               floatValue = (float)Math.cos(doubleValue3);
               floatValue2 = MathHelper.cos((float)doubleValue3);
               break;
            case ASIN:
               floatValue = (float)Math.asin(doubleValue3);
               floatValue2 = MathUtils.asin((float)doubleValue3);
               break;
            case ACOS:
               floatValue = (float)Math.acos(doubleValue3);
               floatValue2 = MathUtils.acos((float)doubleValue3);
               break;
            default:
               return;
         }

         dbg(String.format("%.2f, Math: %f, Helper: %f, diff: %f", doubleValue3, floatValue, floatValue2, Math.abs(floatValue - floatValue2)));
      }
   }

   public static void dbg(String text) {
      System.out.println(text);
   }

   private enum TrigFunction {
      SIN,
      COS,
      ASIN,
      ACOS;
   }
}
