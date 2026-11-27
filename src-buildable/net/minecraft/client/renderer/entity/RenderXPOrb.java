package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class RenderXPOrb extends Render<EntityXPOrb> {
   private static final ResourceLocation experienceOrbTextures = new ResourceLocation("textures/entity/experience_orb.png");

   public RenderXPOrb(RenderManager var1) {
      super(var1);
      this.shadowSize = 0.15F;
      this.shadowOpaque = 0.75F;
   }

   public void doRender(EntityXPOrb var1, double var2, double var4, double var6, float var8, float var9) {
      GlStateManager.pushMatrix();
      GlStateManager.translate((float)var2, (float)var4, (float)var6);
      this.F(var1);
      int var10 = var1.getTextureByXP();
      float var11 = var10 % 4 * 16 / 64.0F;
      float var12 = (var10 % 4 * 16 + 16) / 64.0F;
      float var13 = var10 / 4 * 16 / 64.0F;
      float var14 = (var10 / 4 * 16 + 16) / 64.0F;
      float var15 = 1.0F;
      float var16 = 0.5F;
      float var17 = 0.25F;
      int var18 = var1.getBrightnessForRender(var9);
      int var19 = var18 % 65536;
      int var20 = var18 / 65536;
      OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.alC, var19, var20);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      float var21 = 255.0F;
      float var22 = (var1.xpColor + var9) / 2.0F;
      if (cak.axg()) {
         var22 = cnj.fp(var22);
      }

      var20 = (int)((MathHelper.eS(var22 + 0.0F) + 1.0F) * 0.5F * 255.0F);
      short var23 = 255;
      int var24 = (int)((MathHelper.eS(var22 + (float) (Math.PI * 4.0 / 3.0)) + 1.0F) * 0.1F * 255.0F);
      GlStateManager.rotate(180.0F - this.renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
      GlStateManager.rotate(-this.renderManager.playerViewX, 1.0F, 0.0F, 0.0F);
      float var25 = 0.3F;
      GlStateManager.scale(0.3F, 0.3F, 0.3F);
      Tessellator var26 = Tessellator.getInstance();
      WorldRenderer var27 = var26.getWorldRenderer();
      var27.begin(7, DefaultVertexFormats.aqK);
      int var28 = var20;
      int var29 = 255;
      int var30 = var24;
      if (cak.axg()) {
         int var31 = cnj.fq(var22);
         if (var31 >= 0) {
            var28 = var31 >> 16 & 0xFF;
            var29 = var31 >> 8 & 0xFF;
            var30 = var31 & 0xFF;
         }
      }

      var27.pos(0.0F - var16, 0.0F - var17, 0.0).tex(var11, var14).color(var28, var29, var30, 128).normal(0.0F, 1.0F, 0.0F).endVertex();
      var27.pos(var15 - var16, 0.0F - var17, 0.0).tex(var12, var14).color(var28, var29, var30, 128).normal(0.0F, 1.0F, 0.0F).endVertex();
      var27.pos(var15 - var16, 1.0F - var17, 0.0).tex(var12, var13).color(var28, var29, var30, 128).normal(0.0F, 1.0F, 0.0F).endVertex();
      var27.pos(0.0F - var16, 1.0F - var17, 0.0).tex(var11, var13).color(var28, var29, var30, 128).normal(0.0F, 1.0F, 0.0F).endVertex();
      var26.draw();
      GlStateManager.RG();
      GlStateManager.disableRescaleNormal();
      GlStateManager.popMatrix();
      super.doRender(var1, var2, var4, var6, var8, var9);
   }

   protected ResourceLocation getEntityTexture(EntityXPOrb var1) {
      return experienceOrbTextures;
   }
}
