import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Properties;
import javax.imageio.ImageIO;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.ResourceLocation;

public class TextureAnimations {
   private static TextureAnimation[] textureAnimations = null;
   private static int countAnimationsActive = 0;
   private static int frameCountAnimations = 0;

   public static void reset() {
      textureAnimations = null;
   }

   public static void update() {
      textureAnimations = null;
      countAnimationsActive = 0;
      IResourcePack[] iResourcePackArray = OptiFineConfig.awy();
      textureAnimations = getTextureAnimations(iResourcePackArray);
      updateAnimations();
   }

   public static void updateAnimations() {
      if (textureAnimations != null && OptiFineConfig.axc()) {
         int value = 0;

         for (TextureAnimation textureAnimation : textureAnimations) {
            textureAnimation.updateTexture();
            if (textureAnimation.isActive()) {
               value++;
            }
         }

         int value2 = OptiFineConfig.getMinecraft().entityRenderer.frameCount;
         if (value2 != frameCountAnimations) {
            countAnimationsActive = value;
            frameCountAnimations = value2;
         }

         if (SmartAnimations.isActive()) {
            SmartAnimations.resetTexturesRendered();
         }
      } else {
         countAnimationsActive = 0;
      }
   }

   private static TextureAnimation[] getTextureAnimations(IResourcePack[] iResourcePackArray) {
      ArrayList list = new ArrayList();

      for (IResourcePack iResourcePack : iResourcePackArray) {
         TextureAnimation[] textureAnimationArray = getTextureAnimations(iResourcePack);
         if (textureAnimationArray != null) {
            list.addAll(Arrays.asList(textureAnimationArray));
         }
      }

      return (TextureAnimation[])list.toArray(new TextureAnimation[0]);
   }

   private static TextureAnimation[] getTextureAnimations(IResourcePack iResourcePack) {
      String[] textArray = ResUtils.collectFiles(iResourcePack, "mcpatcher/anim/", ".properties", null);
      if (textArray.length == 0) {
         return null;
      }

      ArrayList list = new ArrayList();

      for (String text : textArray) {
         OptiFineConfig.dbg("Texture animation: " + text);

         try {
            ResourceLocation location = new ResourceLocation(text);
            InputStream inputStream = iResourcePack.getInputStream(location);
            PropertiesOrdered propertiesOrdered = new PropertiesOrdered();
            propertiesOrdered.load(inputStream);
            inputStream.close();
            TextureAnimation textureAnimation = makeTextureAnimation(propertiesOrdered, location);
            if (textureAnimation != null) {
               ResourceLocation location2 = new ResourceLocation(textureAnimation.getDstTex());
               if (OptiFineConfig.getDefiningResourcePack(location2) != iResourcePack) {
                  OptiFineConfig.dbg("Skipped: " + text + ", target texture not loaded from same resource pack");
               } else {
                  list.add(textureAnimation);
               }
            }
         } catch (FileNotFoundException fileNotFoundException) {
            OptiFineConfig.warn("File not found: " + fileNotFoundException.getMessage());
         } catch (IOException iOException) {
            iOException.printStackTrace();
         }
      }

      return (TextureAnimation[])list.toArray(new TextureAnimation[0]);
   }

   private static TextureAnimation makeTextureAnimation(Properties properties, ResourceLocation location) {
      String text = properties.getProperty("from");
      String text2 = properties.getProperty("to");
      int value = OptiFineConfig.parseInt(properties.getProperty("ClientboundLocationPacket"), -1);
      int value2 = OptiFineConfig.parseInt(properties.getProperty("ClientboundPitEventsPacket"), -1);
      int value3 = OptiFineConfig.parseInt(properties.getProperty("ClientboundGameStartPacket"), -1);
      int value4 = OptiFineConfig.parseInt(properties.getProperty("PacketErrorHandler"), -1);
      if (text == null || text2 == null) {
         OptiFineConfig.warn("TextureAnimation: Source or target texture not specified");
         return null;
      }

      if (value >= 0 && value2 >= 0 && value3 >= 0 && value4 >= 0) {
         text = text.trim();
         text2 = text2.trim();
         String text3 = TextureUtils.getBasePath(location.getResourcePath());
         text = TextureUtils.fixResourcePath(text, text3);
         text2 = TextureUtils.fixResourcePath(text2, text3);
         byte[] byteValueArray = getCustomTextureData(text, value3);
         if (byteValueArray == null) {
            OptiFineConfig.warn("TextureAnimation: Source texture not found: " + text2);
            return null;
         }

         int value5 = byteValueArray.length / 4;
         int value6 = value5 / (value3 * value4);
         int value7 = value6 * value3 * value4;
         if (value5 != value7) {
            OptiFineConfig.warn("TextureAnimation: Source texture has invalid number of frames: " + text + ", frames: " + (float)value5 / (value3 * value4));
            return null;
         }

         ResourceLocation location2 = new ResourceLocation(text2);

         try {
            InputStream inputStream = OptiFineConfig.getResourceStream(location2);
            if (inputStream == null) {
               OptiFineConfig.warn("TextureAnimation: Target texture not found: " + text2);
               return null;
            }

            BufferedImage bufferedImage = readTextureImage(inputStream);
            if (value + value3 <= bufferedImage.getWidth() && value2 + value4 <= bufferedImage.getHeight()) {
               return new TextureAnimation(text, byteValueArray, text2, location2, value, value2, value3, value4, properties);
            }

            OptiFineConfig.warn("TextureAnimation: Animation coordinates are outside the target texture: " + text2);
            return null;
         } catch (IOException iOException) {
            OptiFineConfig.warn("TextureAnimation: Target texture not found: " + text2);
            return null;
         }
      } else {
         OptiFineConfig.warn("TextureAnimation: Invalid coordinates");
         return null;
      }
   }

   private static byte[] getCustomTextureData(String text, int value) {
      byte[] byteValueArray = x(text, value);
      if (byteValueArray == null) {
         byteValueArray = x("/anim" + text, value);
      }

      return byteValueArray;
   }

   private static byte[] x(String text, int value) {
      GameSettings gameSettings = OptiFineConfig.axq();

      try {
         ResourceLocation location = new ResourceLocation(text);
         InputStream inputStream = OptiFineConfig.getResourceStream(location);
         if (inputStream == null) {
            return null;
         }

         BufferedImage bufferedImage = readTextureImage(inputStream);
         inputStream.close();
         if (bufferedImage == null) {
            return null;
         }

         if (value > 0 && bufferedImage.getWidth() != value) {
            double doubleValue = bufferedImage.getHeight() / bufferedImage.getWidth();
            int value2 = (int)(value * doubleValue);
            bufferedImage = scaleBufferedImage(bufferedImage, value, value2);
         }

         int value3 = bufferedImage.getWidth();
         int value4 = bufferedImage.getHeight();
         int[] valueArray = new int[value3 * value4];
         byte[] byteValueArray = new byte[value3 * value4 * 4];
         bufferedImage.getRGB(0, 0, value3, value4, valueArray, 0, value3);

         for (int value5 = 0; value5 < valueArray.length; value5++) {
            int value6 = valueArray[value5] >> 24 & 0xFF;
            int value7 = valueArray[value5] >> 16 & 0xFF;
            int value8 = valueArray[value5] >> 8 & 0xFF;
            int value9 = valueArray[value5] & 0xFF;
            if (gameSettings != null && gameSettings.anaglyph) {
               int value10 = (value7 * 30 + value8 * 59 + value9 * 11) / 100;
               int value11 = (value7 * 30 + value8 * 70) / 100;
               int value12 = (value7 * 30 + value9 * 70) / 100;
               value7 = value10;
               value8 = value11;
               value9 = value12;
            }

            byteValueArray[value5 * 4] = (byte)value7;
            byteValueArray[value5 * 4 + 1] = (byte)value8;
            byteValueArray[value5 * 4 + 2] = (byte)value9;
            byteValueArray[value5 * 4 + 3] = (byte)value6;
         }

         return byteValueArray;
      } catch (FileNotFoundException fileNotFoundException) {
         return null;
      } catch (Exception exception) {
         exception.printStackTrace();
         return null;
      }
   }

   private static BufferedImage readTextureImage(InputStream inputStream) throws IOException {
      BufferedImage bufferedImage = ImageIO.read(inputStream);
      inputStream.close();
      return bufferedImage;
   }

   private static BufferedImage scaleBufferedImage(BufferedImage bufferedImage, int value, int value2) {
      BufferedImage bufferedImage2 = new BufferedImage(value, value2, 2);
      Graphics2D graphics2D = bufferedImage2.createGraphics();
      graphics2D.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
      graphics2D.drawImage(bufferedImage, 0, 0, value, value2, null);
      return bufferedImage2;
   }

   public static int getCountAnimations() {
      return textureAnimations == null ? 0 : textureAnimations.length;
   }

   public static int getCountAnimationsActive() {
      return countAnimationsActive;
   }
}
