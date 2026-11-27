import java.awt.image.BufferedImage;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.ImageBufferDownload;
import net.minecraft.util.ResourceLocation;

public class CapeImageBuffer extends ImageBufferDownload {
   private AbstractClientPlayer bbt;
   private final ResourceLocation bbu;
   private boolean elytraOfCape;

   public CapeImageBuffer(AbstractClientPlayer abstractClientPlayer, ResourceLocation location) {
      this.bbt = abstractClientPlayer;
      this.bbu = location;
   }

   public BufferedImage parseUserSkin(BufferedImage bufferedImage) {
      BufferedImage bufferedImage2 = CapeUtils.parseCape(bufferedImage);
      this.elytraOfCape = CapeUtils.isElytraCape(bufferedImage, bufferedImage2);
      return bufferedImage2;
   }

   public void applyCape() {
      if (this.bbt != null) {
         this.bbt.d(this.bbu);
         this.bbt.aS(this.elytraOfCape);
      }

      this.cleanup();
   }

   public void cleanup() {
      this.bbt = null;
   }

   public boolean isElytraOfCape() {
      return this.elytraOfCape;
   }
}
