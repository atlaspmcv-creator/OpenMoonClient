import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import net.minecraft.util.ResourceLocation;

public class FontUtils {
   public static Properties readFontProperties(ResourceLocation location) {
      String text = location.getResourcePath();
      PropertiesOrdered propertiesOrdered = new PropertiesOrdered();
      String text2 = ".png";
      if (text.endsWith(text2)) {
         String text3 = text.substring(0, text.length() - text2.length()) + ".properties";

         try {
            ResourceLocation location2 = new ResourceLocation(location.getResourceDomain(), text3);
            InputStream inputStream = OptiFineConfig.getResourceStream(OptiFineConfig.getResourceManager(), location2);
            if (inputStream == null) {
               return propertiesOrdered;
            }

            OptiFineConfig.log("Loading " + text3);
            propertiesOrdered.load(inputStream);
            inputStream.close();
         } catch (FileNotFoundException fileNotFoundException) {
         } catch (IOException iOException) {
            iOException.printStackTrace();
         }
      }

      return propertiesOrdered;
   }

   public static void readCustomCharWidths(Properties properties, float[] floatValueArray) {
      for (String text : (Iterable<String>)(Iterable)properties.keySet()) {
         String text2 = "width.";
         if (text.startsWith(text2)) {
            String text3 = text.substring(text2.length());
            int value = OptiFineConfig.parseInt(text3, -1);
            if (value >= 0 && value < floatValueArray.length) {
               String text4 = properties.getProperty(text);
               float floatValue = OptiFineConfig.parseFloat(text4, -1.0F);
               if (floatValue >= 0.0F) {
                  floatValueArray[value] = floatValue;
               }
            }
         }
      }
   }

   public static float readFloat(Properties properties, String text, float floatValue) {
      String text2 = properties.getProperty(text);
      if (text2 == null) {
         return floatValue;
      } else {
         float floatValue2 = OptiFineConfig.parseFloat(text2, Float.MIN_VALUE);
         if (floatValue2 == Float.MIN_VALUE) {
            OptiFineConfig.warn("Invalid value for " + text + ": " + text2);
            return floatValue;
         } else {
            return floatValue2;
         }
      }
   }

   public static boolean readBoolean(Properties properties, String text, boolean flag) {
      String text2 = properties.getProperty(text);
      if (text2 == null) {
         return flag;
      } else {
         String text3 = text2.toLowerCase().trim();
         if (text3.equals("true") || text3.equals("DraggableComponentProperties")) {
            return true;
         } else if (!text3.equals("false") && !text3.equals("off")) {
            OptiFineConfig.warn("Invalid value for " + text + ": " + text2);
            return flag;
         } else {
            return false;
         }
      }
   }

   public static ResourceLocation getHdFontLocation(ResourceLocation location) {
      if (!OptiFineConfig.axi()) {
         return location;
      }

      if (location == null) {
         return location;
      }

      if (!OptiFineConfig.isMinecraftThread()) {
         return location;
      }

      String text = location.getResourcePath();
      String text2 = "textures/";
      String text3 = "mcpatcher/";
      if (!text.startsWith(text2)) {
         return location;
      }

      text = text.substring(text2.length());
      text = text3 + text;
      ResourceLocation location2 = new ResourceLocation(location.getResourceDomain(), text);
      return OptiFineConfig.hasResource(OptiFineConfig.getResourceManager(), location2) ? location2 : location;
   }
}
