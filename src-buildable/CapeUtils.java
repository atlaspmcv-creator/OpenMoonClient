import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;

public class CapeUtils {
   private static final Pattern bbv = Pattern.compile("[a-zA-Z0-9_]+");

   public static void downloadCape(AbstractClientPlayer abstractClientPlayer) {
      String text = abstractClientPlayer.La();
      if (text != null && !text.isEmpty() && !text.contains("\u0000") && bbv.matcher(text).matches()) {
         String text2 = "http://s.optifine.net/capes/" + text + ".png";
         ResourceLocation location = new ResourceLocation("capeof/" + text);
         TextureManager textureManager = Minecraft.getMinecraft().getTextureManager();
         if (textureManager.getTexture(location) instanceof ThreadDownloadImageData threadDownloadImageData && threadDownloadImageData.imageFound != null) {
            if (threadDownloadImageData.imageFound) {
               abstractClientPlayer.d(location);
               if (threadDownloadImageData.Tr() instanceof CapeImageBuffer capeImageBuffer) {
                  abstractClientPlayer.aS(capeImageBuffer.isElytraOfCape());
               }
            }

            return;
         }

         CapeImageBuffer capeImageBuffer2 = new CapeImageBuffer(abstractClientPlayer, location);
         ThreadDownloadImageData threadDownloadImageData2 = new ThreadDownloadImageData(null, text2, null, capeImageBuffer2);
         threadDownloadImageData2.pipeline = true;
         textureManager.loadTexture(location, threadDownloadImageData2);
      }
   }

   public static BufferedImage parseCape(BufferedImage bufferedImage) {
      byte byteValue = 64;
      byte byteValue2 = 32;
      int value = bufferedImage.getWidth();

      for (int value2 = bufferedImage.getHeight(); byteValue < value || byteValue2 < value2; byteValue2 *= 2) {
         byteValue *= 2;
      }

      BufferedImage bufferedImage2 = new BufferedImage(byteValue, byteValue2, 2);
      Graphics graphics = bufferedImage2.getGraphics();
      graphics.drawImage(bufferedImage, 0, 0, null);
      graphics.dispose();
      return bufferedImage2;
   }

   public static boolean isElytraCape(BufferedImage bufferedImage, BufferedImage bufferedImage2) {
      return bufferedImage.getWidth() > bufferedImage2.getHeight();
   }

   public static void reloadCape(AbstractClientPlayer abstractClientPlayer) {
      String text = abstractClientPlayer.La();
      ResourceLocation location = new ResourceLocation("capeof/" + text);
      TextureManager textureManager = OptiFineConfig.getTextureManager();
      if (textureManager.getTexture(location) instanceof SimpleTexture simpleTexture) {
         simpleTexture.deleteGlTexture();
         textureManager.deleteTexture(location);
      }

      abstractClientPlayer.d(null);
      abstractClientPlayer.aS(false);
      downloadCape(abstractClientPlayer);
   }
}
