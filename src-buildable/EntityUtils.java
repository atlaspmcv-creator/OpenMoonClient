import java.util.HashMap;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;

public class EntityUtils {
   private static final Map<Class, Integer> bsk = new HashMap<>();
   private static final Map<String, Integer> bsl = new HashMap<>();
   private static final Map<String, Class> bsm = new HashMap<>();

   public static int getEntityIdByClass(Entity entity) {
      return entity == null ? -1 : getEntityIdByClass(entity.getClass());
   }

   public static int getEntityIdByClass(Class clazz) {
      Integer integerValue = bsk.get(clazz);
      return integerValue == null ? -1 : integerValue;
   }

   public static int getEntityIdByName(String text) {
      Integer integerValue = bsl.get(text);
      return integerValue == null ? -1 : integerValue;
   }

   public static Class getEntityClassByName(String text) {
      return bsm.get(text);
   }

   static {
      for (int value = 0; value < 1000; value++) {
         Class clazz = EntityList.getClassFromID(value);
         if (clazz != null) {
            String text = EntityList.getStringFromID(value);
            if (text != null) {
               if (bsk.containsKey(clazz)) {
                  OptiFineConfig.warn("Duplicate entity class: " + clazz + ", id1: " + bsk.get(clazz) + ", id2: " + value);
               }

               if (bsl.containsKey(text)) {
                  OptiFineConfig.warn("Duplicate entity name: " + text + ", id1: " + bsl.get(text) + ", id2: " + value);
               }

               if (bsm.containsKey(text)) {
                  OptiFineConfig.warn("Duplicate entity name: " + text + ", class1: " + bsm.get(text) + ", class2: " + clazz);
               }

               bsk.put(clazz, value);
               bsl.put(text, value);
               bsm.put(text, clazz);
            }
         }
      }
   }
}
