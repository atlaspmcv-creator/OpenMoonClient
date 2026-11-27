import com.google.common.base.Charsets;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufInputStream;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.base64.Base64;
import java.awt.image.BufferedImage;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.lang3.Validate;

public class ServerIcon {
   private static final Minecraft minecraft = Minecraft.getMinecraft();
   private final ResourceLocation location;
   private final ServerData serverData;
   private DynamicTexture texture;
   private boolean valid = false;

   public ServerIcon(ServerData serverData2) {
      this.serverData = serverData2;
      this.location = new ResourceLocation("servers/" + serverData2.serverIP + "/icon");
      ITextureObject iTextureObject = minecraft.getTextureManager().getTexture(this.location);
      if (iTextureObject != null) {
         this.texture = (DynamicTexture)iTextureObject;
      }

      this.loadIcon();
   }

   private void loadIcon() {
      if (this.serverData.getBase64EncodedIconData() == null) {
         minecraft.getTextureManager().deleteTexture(this.location);
      } else {
         ByteBuf byteBuf = Unpooled.copiedBuffer(this.serverData.getBase64EncodedIconData(), Charsets.UTF_8);
         ByteBuf byteBuf2 = Base64.decode(byteBuf);

         BufferedImage bufferedImage;
         label68: {
            try {
               bufferedImage = TextureUtil.readBufferedImage(new ByteBufInputStream(byteBuf2));
               Validate.validState(bufferedImage.getWidth() == 64, "Must be 64 pixels wide", new Object[0]);
               Validate.validState(bufferedImage.getHeight() == 64, "Must be 64 pixels high", new Object[0]);
               break label68;
            } catch (Throwable throwable) {
               this.valid = false;
               this.serverData.setBase64EncodedIconData(null);
            } finally {
               byteBuf.release();
               byteBuf2.release();
            }

            return;
         }

         if (this.texture == null) {
            DynamicTexture dynamicTexture = new DynamicTexture(bufferedImage.getWidth(), bufferedImage.getHeight());
            minecraft.getTextureManager().loadTexture(this.location, dynamicTexture);
         }

         if (this.texture == null) {
            return;
         }

         bufferedImage.getRGB(0, 0, bufferedImage.getWidth(), bufferedImage.getHeight(), this.texture.getTextureData(), 0, bufferedImage.getWidth());
         this.texture.updateDynamicTexture();
         this.valid = true;
      }
   }

   @Generated
   public ResourceLocation getLocation() {
      return this.location;
   }

   @Generated
   public ServerData getServerData() {
      return this.serverData;
   }

   @Generated
   public DynamicTexture getTexture() {
      return this.texture;
   }

   @Generated
   public boolean isValid() {
      return this.valid;
   }
}
