import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;

public class EmissiveTextures {
   private static String suffixEmissive = null;
   private static String suffixEmissivePng = null;
   private static boolean active = false;
   private static boolean render = false;
   private static boolean hasEmissive = false;
   private static boolean renderEmissive = false;
   private static float lightMapX;
   private static float lightMapY;
   private static final String SUFFIX_PNG = ".png";
   private static final ResourceLocation LOCATION_EMPTY = new ResourceLocation("mcpatcher/ctm/default/empty.png");

   public static boolean isActive() {
      return active;
   }

   public static String getSuffixEmissive() {
      return suffixEmissive;
   }

   public static void beginRender() {
      render = true;
      hasEmissive = false;
   }

   public static ITextureObject getEmissiveTexture(ITextureObject iTextureObject, Map<ResourceLocation, ITextureObject> map) {
      if (!render) {
         return iTextureObject;
      }

      if (iTextureObject instanceof SimpleTexture simpleTexture) {
         ResourceLocation location = simpleTexture.locationEmissive;
         if (!renderEmissive) {
            if (location != null) {
               hasEmissive = true;
            }

            return iTextureObject;
         } else {
            if (location == null) {
               location = LOCATION_EMPTY;
            }

            ITextureObject iTextureObject2 = (ITextureObject)map.get(location);
            if (iTextureObject2 == null) {
               iTextureObject2 = new SimpleTexture(location);
               TextureManager textureManager = OptiFineConfig.getTextureManager();
               textureManager.loadTexture(location, iTextureObject2);
            }

            return iTextureObject2;
         }
      } else {
         return iTextureObject;
      }
   }

   public static boolean hasEmissive() {
      return hasEmissive;
   }

   public static void beginRenderEmissive() {
      lightMapX = OpenGlHelper.lastBrightnessX;
      lightMapY = OpenGlHelper.lastBrightnessY;
      OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.alC, 240.0F, lightMapY);
      renderEmissive = true;
   }

   public static void endRenderEmissive() {
      renderEmissive = false;
      OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.alC, lightMapX, lightMapY);
   }

   public static void endRender() {
      render = false;
      hasEmissive = false;
   }

   public static void update() {
      active = false;
      suffixEmissive = null;
      suffixEmissivePng = null;
      if (OptiFineConfig.axm()) {
         try {
            String text = "optifine/emissive.properties";
            ResourceLocation location = new ResourceLocation(text);
            InputStream inputStream = OptiFineConfig.getResourceStream(location);
            if (inputStream == null) {
               return;
            }

            dbg("Loading " + text);
            PropertiesOrdered propertiesOrdered = new PropertiesOrdered();
            propertiesOrdered.load(inputStream);
            inputStream.close();
            suffixEmissive = propertiesOrdered.getProperty("suffix.emissive");
            if (suffixEmissive != null) {
               suffixEmissivePng = suffixEmissive + ".png";
            }

            active = suffixEmissive != null;
         } catch (FileNotFoundException fileNotFoundException) {
         } catch (IOException iOException) {
            iOException.printStackTrace();
         }
      }
   }

   private static void dbg(String text) {
      OptiFineConfig.dbg("EmissiveTextures: " + text);
   }

   private static void warn(String text) {
      OptiFineConfig.warn("EmissiveTextures: " + text);
   }

   public static boolean isEmissive(ResourceLocation location) {
      return suffixEmissivePng != null && location.getResourcePath().endsWith(suffixEmissivePng);
   }

   public static void loadTexture(ResourceLocation location, SimpleTexture simpleTexture) {
      if (location != null && simpleTexture != null) {
         simpleTexture.isEmissive = false;
         simpleTexture.locationEmissive = null;
         if (suffixEmissivePng != null) {
            String text = location.getResourcePath();
            if (text.endsWith(".png")) {
               if (text.endsWith(suffixEmissivePng)) {
                  simpleTexture.isEmissive = true;
               } else {
                  String text2 = text.substring(0, text.length() - ".png".length()) + suffixEmissivePng;
                  ResourceLocation location2 = new ResourceLocation(location.getResourceDomain(), text2);
                  if (OptiFineConfig.hasResource(location2)) {
                     simpleTexture.locationEmissive = location2;
                  }
               }
            }
         }
      }
   }
}
