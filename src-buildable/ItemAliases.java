import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class ItemAliases {
   private static int[] bek = null;
   private static boolean updateOnResourcesReloaded;
   private static final int bel = Integer.MIN_VALUE;

   public static int getItemAliasId(int value) {
      if (bek == null) {
         return value;
      } else if (value >= 0 && value < bek.length) {
         int value2 = bek[value];
         return value2 == Integer.MIN_VALUE ? value : value2;
      } else {
         return value;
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
         String text = "/shaders/item.properties";
         InputStream inputStream = iShaderPack.getResourceAsStream(text);
         if (inputStream != null) {
            loadItemAliases(inputStream, text, list);
         }

         if (list.size() > 0) {
            bek = toArray(list);
         }
      }
   }

   private static void loadItemAliases(InputStream inputStream, String text, List<Integer> list) {
      if (inputStream != null) {
         try {
            inputStream = MacroProcessor.process(inputStream, text);
            PropertiesOrdered propertiesOrdered = new PropertiesOrdered();
            propertiesOrdered.load(inputStream);
            inputStream.close();
            OptiFineConfig.dbg("[Shaders] Parsing item mappings: " + text);
            ConnectedParser connectedParser = new ConnectedParser("Shaders");

            for (String text2 : (Iterable<String>)(Iterable)propertiesOrdered.keySet()) {
               String text3 = propertiesOrdered.getProperty(text2);
               String text4 = "item.";
               if (!text2.startsWith(text4)) {
                  OptiFineConfig.warn("[Shaders] Invalid item ID: " + text2);
               } else {
                  String text5 = StrUtils.removePrefix(text2, text4);
                  int value = OptiFineConfig.parseInt(text5, -1);
                  if (value < 0) {
                     OptiFineConfig.warn("[Shaders] Invalid item alias ID: " + value);
                  } else {
                     int[] valueArray = connectedParser.parseItems(text3);
                     if (valueArray != null && valueArray.length >= 1) {
                        for (int value2 : valueArray) {
                           addToList(list, value2, value);
                        }
                     } else {
                        OptiFineConfig.warn("[Shaders] Invalid item ID mapping: " + text2 + "=" + text3);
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
         list.add(Integer.MIN_VALUE);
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
      bek = null;
   }
}
