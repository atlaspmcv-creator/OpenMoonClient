import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;

public class FrameEvent {
   private static final Map<String, Integer> bsn = new HashMap<>();

   public static boolean isActive(String text, int value) {
      synchronized (bsn) {
         int value2 = Minecraft.getMinecraft().entityRenderer.frameCount;
         Integer integerValue = bsn.computeIfAbsent(text, text2 -> value2);
         int value3 = integerValue;
         if (value2 > value3 && value2 < value3 + value) {
            return false;
         }

         bsn.put(text, value2);
         return true;
      }
   }
}
