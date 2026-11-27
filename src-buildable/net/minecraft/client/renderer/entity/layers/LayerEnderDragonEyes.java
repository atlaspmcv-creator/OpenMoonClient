package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.RenderDragon;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.util.ResourceLocation;

public class LayerEnderDragonEyes implements LayerRenderer<EntityDragon> {
   private static final ResourceLocation TEXTURE = new ResourceLocation("textures/entity/enderdragon/dragon_eyes.png");
   private final RenderDragon dragonRenderer;

   public LayerEnderDragonEyes(RenderDragon var1) {
      this.dragonRenderer = var1;
   }

   public void doRenderLayer(EntityDragon var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (!Minecraft.getMinecraft().getRenderManager().Vx()) {
         this.dragonRenderer.bindTexture(TEXTURE);
         GlStateManager.RH();
         GlStateManager.Rz();
         GlStateManager.blendFunc(1, 1);
         GlStateManager.disableLighting();
         GlStateManager.depthFunc(514);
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
         this.dragonRenderer.getMainModel().render(var1, var2, var3, var5, var6, var7, var8);
         cak.awB().renderOverlayEyes = false;
         if (cak.axp()) {
            cwl.aNG();
         }

         this.dragonRenderer.setLightmap(var1, var4);
         GlStateManager.RG();
         GlStateManager.LH();
         GlStateManager.depthFunc(515);
      }
   }

   @Override
   public boolean shouldCombineTextures() {
      return false;
   }
}
