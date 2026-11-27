import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class CustomSky {
   private static CustomSkyLayer[][] worldSkyLayers = null;

   public static void reset() {
      worldSkyLayers = null;
   }

   public static void update() {
      reset();
      if (OptiFineConfig.axh()) {
         worldSkyLayers = readCustomSkies();
      }
   }

   private static CustomSkyLayer[][] readCustomSkies() {
      CustomSkyLayer[][] customSkyLayerArray = new CustomSkyLayer[10][0];
      String text = "mcpatcher/sky/world";
      int value = -1;

      for (int value2 = 0; value2 < customSkyLayerArray.length; value2++) {
         String text2 = text + value2 + "/sky";
         ArrayList list = new ArrayList();

         for (int value3 = 1; value3 < 1000; value3++) {
            String text3 = text2 + value3 + ".properties";

            try {
               ResourceLocation location = new ResourceLocation(text3);
               InputStream inputStream = OptiFineConfig.getResourceStream(location);
               if (inputStream == null) {
                  break;
               }

               PropertiesOrdered propertiesOrdered = new PropertiesOrdered();
               propertiesOrdered.load(inputStream);
               inputStream.close();
               OptiFineConfig.dbg("CustomSky properties: " + text3);
               String text4 = text2 + value3 + ".png";
               CustomSkyLayer customSkyLayer = new CustomSkyLayer(propertiesOrdered, text4);
               if (customSkyLayer.isValid(text3)) {
                  ResourceLocation location2 = new ResourceLocation(customSkyLayer.source);
                  ITextureObject iTextureObject = TextureUtils.getTexture(location2);
                  if (iTextureObject == null) {
                     OptiFineConfig.log("CustomSky: Texture not found: " + location2);
                  } else {
                     customSkyLayer.textureId = iTextureObject.getGlTextureId();
                     list.add(customSkyLayer);
                     inputStream.close();
                  }
               }
            } catch (FileNotFoundException fileNotFoundException) {
               break;
            } catch (IOException iOException) {
               iOException.printStackTrace();
            }
         }

         if (list.size() > 0) {
            CustomSkyLayer[] customSkyLayerArray2 = (CustomSkyLayer[])list.toArray(new CustomSkyLayer[0]);
            customSkyLayerArray[value2] = customSkyLayerArray2;
            value = value2;
         }
      }

      if (value < 0) {
         return null;
      }

      int value4 = value + 1;
      CustomSkyLayer[][] customSkyLayerArray3 = new CustomSkyLayer[value4][0];
      System.arraycopy(customSkyLayerArray, 0, customSkyLayerArray3, 0, customSkyLayerArray3.length);
      return customSkyLayerArray3;
   }

   public static void renderSky(World world, TextureManager textureManager, float floatValue) {
      if (worldSkyLayers != null) {
         int value = world.provider.getDimensionId();
         if (value >= 0 && value < worldSkyLayers.length) {
            CustomSkyLayer[] customSkyLayerArray = worldSkyLayers[value];
            if (customSkyLayerArray != null) {
               long longValue = world.getWorldTime();
               int value2 = (int)(longValue % 24000L);
               float floatValue2 = world.getCelestialAngle(floatValue);
               float floatValue3 = world.getRainStrength(floatValue);
               float floatValue4 = world.getThunderStrength(floatValue);
               if (floatValue3 > 0.0F) {
                  floatValue4 /= floatValue3;
               }

               for (CustomSkyLayer customSkyLayer : customSkyLayerArray) {
                  if (customSkyLayer.isActive(world, value2)) {
                     customSkyLayer.render(world, value2, floatValue2, floatValue3, floatValue4);
                  }
               }

               float floatValue5 = 1.0F - floatValue3;
               Blender.clearBlend(floatValue5);
            }
         }
      }
   }

   public static boolean hasSkyLayers(World world) {
      if (worldSkyLayers == null) {
         return false;
      } else {
         int value = world.provider.getDimensionId();
         if (value >= 0 && value < worldSkyLayers.length) {
            CustomSkyLayer[] customSkyLayerArray = worldSkyLayers[value];
            return customSkyLayerArray != null && customSkyLayerArray.length > 0;
         } else {
            return false;
         }
      }
   }
}
