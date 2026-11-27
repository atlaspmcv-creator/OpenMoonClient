import java.util.HashMap;
import java.util.Map;

public class Smoother {
   private static final Map<Integer, SmoothFloat> mapSmoothValues = new HashMap<>();
   private static final CounterInt counterIds = new CounterInt(1);

   public static float getSmoothValue(int value, float floatValue, float floatValue2, float floatValue3) {
      synchronized (mapSmoothValues) {
         Integer integerValue = value;
         SmoothFloat smoothFloat = mapSmoothValues.get(integerValue);
         if (smoothFloat == null) {
            smoothFloat = new SmoothFloat(floatValue, floatValue2, floatValue3);
            mapSmoothValues.put(integerValue, smoothFloat);
         }

         return smoothFloat.getSmoothValue(floatValue, floatValue2, floatValue3);
      }
   }

   public static int getNextId() {
      synchronized (counterIds) {
         return counterIds.nextValue();
      }
   }

   public static void resetValues() {
      synchronized (mapSmoothValues) {
         mapSmoothValues.clear();
      }
   }
}
