import java.util.HashMap;
import java.util.Map;

public class TimedEvent {
   private static final Map<String, Long> mapEventTimes = new HashMap<>();

   public static boolean isActive(String text, long longValue) {
      synchronized (mapEventTimes) {
         long longValue2 = System.currentTimeMillis();
         Long longValue3 = mapEventTimes.computeIfAbsent(text, text2 -> longValue2);
         long longValue4 = longValue3;
         if (longValue2 < longValue4 + longValue) {
            return false;
         }

         mapEventTimes.put(text, longValue2);
         return true;
      }
   }
}
