package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.RenderSpider;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.util.ResourceLocation;

public class LayerSpiderEyes implements LayerRenderer<EntitySpider> {
   private static final ResourceLocation SPIDER_EYES = new ResourceLocation("textures/entity/spider_eyes.png");
   private final RenderSpider spiderRenderer;

   public LayerSpiderEyes(RenderSpider var1) {
      this.spiderRenderer = var1;
   }

   public void doRenderLayer(EntitySpider var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (!Minecraft.getMinecraft().getRenderManager().Vx()) {
         this.spiderRenderer.bindTexture(SPIDER_EYES);
         GlStateManager.RH();
         GlStateManager.Rz();
         GlStateManager.blendFunc(1, 1);
         GlStateManager.depthMask(!var1.isInvisible());
         int var9 = 61680;
         int var10 = var9 % 65536;
         int var11 = var9 / 65536;
         OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.alC, var10, var11);
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         if (cak.axp()) {
            cwl.aNF();
         }

         cak.awB().renderOverlayEyes = true;
         this.spiderRenderer.getMainModel().render(var1, var2, var3, var5, var6, var7, var8);
         cak.awB().renderOverlayEyes = false;
         if (cak.axp()) {
            cwl.aNG();
         }

         var9 = var1.getBrightnessForRender(var4);
         var10 = var9 % 65536;
         var11 = var9 / 65536;
         OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.alC, var10, var11);
         this.spiderRenderer.setLightmap(var1, var4);
         GlStateManager.RG();
         GlStateManager.LH();
      }
   }

   @Override
   public boolean shouldCombineTextures() {
      return false;
   }
}
