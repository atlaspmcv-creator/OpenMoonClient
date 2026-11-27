import java.awt.Dimension;
import java.awt.image.BufferedImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;

public class PlayerItemModel {
   private Dimension textureSize = null;
   private boolean usePlayerTexture = false;
   private PlayerItemRenderer[] modelRenderers = new PlayerItemRenderer[0];
   private ResourceLocation textureLocation = null;
   private BufferedImage textureImage = null;
   private DynamicTexture texture = null;
   private final ResourceLocation locationMissing = new ResourceLocation("textures/blocks/wool_colored_red.png");
   public static final int ATTACH_BODY = 0;
   public static final int ATTACH_HEAD = 1;
   public static final int ATTACH_LEFT_ARM = 2;
   public static final int ATTACH_RIGHT_ARM = 3;
   public static final int ATTACH_LEFT_LEG = 4;
   public static final int ATTACH_RIGHT_LEG = 5;
   public static final int ATTACH_CAPE = 6;

   public PlayerItemModel(Dimension dimension, boolean flag, PlayerItemRenderer[] playerItemRendererArray) {
      this.textureSize = dimension;
      this.usePlayerTexture = flag;
      this.modelRenderers = playerItemRendererArray;
   }

   public void render(ModelBiped modelBiped, AbstractClientPlayer abstractClientPlayer, float floatValue, float floatValue2) {
      TextureManager textureManager = OptiFineConfig.getTextureManager();
      if (this.usePlayerTexture) {
         textureManager.f(abstractClientPlayer.getLocationSkin());
      } else if (this.textureLocation != null) {
         if (this.texture == null && this.textureImage != null) {
            this.texture = new DynamicTexture(this.textureImage);
            Minecraft.getMinecraft().getTextureManager().loadTexture(this.textureLocation, this.texture);
         }

         textureManager.f(this.textureLocation);
      } else {
         textureManager.f(this.locationMissing);
      }

      for (PlayerItemRenderer playerItemRenderer : this.modelRenderers) {
         GlStateManager.pushMatrix();
         if (abstractClientPlayer.isSneaking()) {
            GlStateManager.translate(0.0F, 0.2F, 0.0F);
         }

         playerItemRenderer.render(modelBiped, floatValue);
         GlStateManager.popMatrix();
      }
   }

   public static ModelRenderer getAttachModel(ModelBiped modelBiped, int value) {
      switch (value) {
         case 0:
            return modelBiped.bipedBody;
         case 1:
            return modelBiped.bipedHead;
         case 2:
            return modelBiped.bipedLeftArm;
         case 3:
            return modelBiped.bipedRightArm;
         case 4:
            return modelBiped.bipedLeftLeg;
         case 5:
            return modelBiped.bipedRightLeg;
         default:
            return null;
      }
   }

   public BufferedImage getTextureImage() {
      return this.textureImage;
   }

   public void setTextureImage(BufferedImage bufferedImage) {
      this.textureImage = bufferedImage;
   }

   public DynamicTexture getTexture() {
      return this.texture;
   }

   public ResourceLocation getTextureLocation() {
      return this.textureLocation;
   }

   public void setTextureLocation(ResourceLocation location) {
      this.textureLocation = location;
   }

   public boolean isUsePlayerTexture() {
      return this.usePlayerTexture;
   }
}
