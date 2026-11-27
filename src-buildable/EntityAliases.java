import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class EntityAliases {
   private static int[] bed = null;
   private static boolean updateOnResourcesReloaded;

   public static int getEntityAliasId(int value) {
      if (bed == null) {
         return -1;
      } else {
         return value >= 0 && value < bed.length ? bed[value] : -1;
      }
   }

   public static void resourcesReloaded() {
      if (updateOnResourcesReloaded) {
         updateOnResourcesReloaded = false;
         update(Shaders.getShaderPack());
      }
   }

   public static void update(IShaderPack iShaderPack) {
      reset();
      if (iShaderPack != null) {
         ArrayList list = new ArrayList();
         String text = "/shaders/entity.properties";
         InputStream inputStream = iShaderPack.getResourceAsStream(text);
         if (inputStream != null) {
            loadEntityAliases(inputStream, text, list);
         }

         if (list.size() > 0) {
            bed = toArray(list);
         }
      }
   }

   private static void loadEntityAliases(InputStream inputStream, String text, List<Integer> list) {
      if (inputStream != null) {
         try {
            inputStream = MacroProcessor.process(inputStream, text);
            PropertiesOrdered propertiesOrdered = new PropertiesOrdered();
            propertiesOrdered.load(inputStream);
            inputStream.close();
            OptiFineConfig.dbg("[Shaders] Parsing entity mappings: " + text);
            ConnectedParser connectedParser = new ConnectedParser("Shaders");

            for (String text2 : (Iterable<String>)(Iterable)propertiesOrdered.keySet()) {
               String text3 = propertiesOrdered.getProperty(text2);
               String text4 = "entity.";
               if (!text2.startsWith(text4)) {
                  OptiFineConfig.warn("[Shaders] Invalid entity ID: " + text2);
               } else {
                  String text5 = StrUtils.removePrefix(text2, text4);
                  int value = OptiFineConfig.parseInt(text5, -1);
                  if (value < 0) {
                     OptiFineConfig.warn("[Shaders] Invalid entity alias ID: " + value);
                  } else {
                     int[] valueArray = connectedParser.parseEntities(text3);
                     if (valueArray != null && valueArray.length >= 1) {
                        for (int value2 : valueArray) {
                           addToList(list, value2, value);
                        }
                     } else {
                        OptiFineConfig.warn("[Shaders] Invalid entity ID mapping: " + text2 + "=" + text3);
                     }
                  }
               }
            }
         } catch (IOException iOException) {
            OptiFineConfig.warn("[Shaders] Error reading: " + text);
         }
      }
   }

   private static void addToList(List<Integer> list, int value, int value2) {
      while (list.size() <= value) {
         list.add(-1);
      }

      list.set(value, value2);
   }

   private static int[] toArray(List<Integer> list) {
      int[] valueArray = new int[list.size()];

      for (int value = 0; value < valueArray.length; value++) {
         valueArray[value] = (Integer)list.get(value);
      }

      return valueArray;
   }

   public static void reset() {
      bed = null;
   }
}
