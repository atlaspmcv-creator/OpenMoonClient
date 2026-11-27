import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Properties;
import java.util.Random;
import net.minecraft.util.ResourceLocation;

public class CustomPanorama {
   private static CustomPanoramaProperties customPanoramaProperties = null;
   private static final Random random = new Random();

   public static CustomPanoramaProperties getCustomPanoramaProperties() {
      return customPanoramaProperties;
   }

   public static void update() {
      customPanoramaProperties = null;
      String[] textArray = getPanoramaFolders();
      if (textArray.length > 1) {
         Properties[] propertiesArray = getPanoramaProperties(textArray);
         int[] valueArray = getWeights(propertiesArray);
         int value = getRandomIndex(valueArray);
         String text = textArray[value];
         Properties properties = propertiesArray[value];
         if (properties == null) {
            properties = propertiesArray[0];
         }

         if (properties == null) {
            properties = new PropertiesOrdered();
         }

         customPanoramaProperties = new CustomPanoramaProperties(text, properties);
      }
   }

   private static String[] getPanoramaFolders() {
      ArrayList list = new ArrayList();
      list.add("textures/gui/title/background");

      for (int value = 0; value < 100; value++) {
         String text = "optifine/gui/background" + value;
         String text2 = text + "/panorama_0.png";
         ResourceLocation location = new ResourceLocation(text2);
         if (OptiFineConfig.hasResource(location)) {
            list.add(text);
         }
      }

      return (String[])list.toArray(new String[0]);
   }

   private static Properties[] getPanoramaProperties(String[] textArray) {
      Properties[] propertiesArray = new Properties[textArray.length];

      for (int value = 0; value < textArray.length; value++) {
         String text = textArray[value];
         if (value == 0) {
            text = "optifine/gui";
         } else {
            OptiFineConfig.dbg("CustomPanorama: " + text);
         }

         ResourceLocation location = new ResourceLocation(text + "/background.properties");

         try {
            InputStream inputStream = OptiFineConfig.getResourceStream(location);
            if (inputStream != null) {
               PropertiesOrdered propertiesOrdered = new PropertiesOrdered();
               propertiesOrdered.load(inputStream);
               OptiFineConfig.dbg("CustomPanorama: " + location.getResourcePath());
               propertiesArray[value] = propertiesOrdered;
               inputStream.close();
            }
         } catch (IOException iOException) {
         }
      }

      return propertiesArray;
   }

   private static int[] getWeights(Properties[] propertiesArray) {
      int[] valueArray = new int[propertiesArray.length];

      for (int value = 0; value < valueArray.length; value++) {
         Properties properties = propertiesArray[value];
         if (properties == null) {
            properties = propertiesArray[0];
         }

         if (properties == null) {
            valueArray[value] = 1;
         } else {
            String text = properties.getProperty("weight", null);
            valueArray[value] = OptiFineConfig.parseInt(text, 1);
         }
      }

      return valueArray;
   }

   private static int getRandomIndex(int[] valueArray) {
      int value = MathUtils.getSum(valueArray);
      int value2 = random.nextInt(value);
      int value3 = 0;

      for (int value4 = 0; value4 < valueArray.length; value4++) {
         value3 += valueArray[value4];
         if (value3 > value2) {
            return value4;
         }
      }

      return valueArray.length - 1;
   }
}
