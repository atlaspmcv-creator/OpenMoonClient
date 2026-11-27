package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.RenderEnderman;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.util.ResourceLocation;

public class LayerEndermanEyes implements LayerRenderer<EntityEnderman> {
   private static final ResourceLocation RES_ENDERMAN_EYES = new ResourceLocation("textures/entity/enderman/enderman_eyes.png");
   private final RenderEnderman endermanRenderer;

   public LayerEndermanEyes(RenderEnderman var1) {
      this.endermanRenderer = var1;
   }

   public void doRenderLayer(EntityEnderman var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (!Minecraft.getMinecraft().getRenderManager().Vx()) {
         this.endermanRenderer.bindTexture(RES_ENDERMAN_EYES);
         GlStateManager.RH();
         GlStateManager.Rz();
         GlStateManager.blendFunc(1, 1);
         GlStateManager.disableLighting();
         GlStateManager.depthMask(!var1.isInvisible());
         char var9 = '\uf0f0';
         int var10 = var9 % 65536;
         int var11 = var9 / 65536;
         OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.alC, var10, var11);
         GlStateManager.enableLighting();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         if (cak.axp()) {
            cwl.aNF();
         }

         cak.awB().renderOverlayEyes = true;
         this.endermanRenderer.getMainModel().render(var1, var2, var3, var5, var6, var7, var8);
         cak.awB().renderOverlayEyes = false;
         if (cak.axp()) {
            cwl.aNG();
         }

         this.endermanRenderer.setLightmap(var1, var4);
         GlStateManager.depthMask(true);
         GlStateManager.RG();
         GlStateManager.LH();
      }
   }

   @Override
   public boolean shouldCombineTextures() {
      return false;
   }
}
