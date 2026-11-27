package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.util.MathHelper;

public class LayerCape implements LayerRenderer<AbstractClientPlayer> {
   private final RenderPlayer playerRenderer;

   public LayerCape(RenderPlayer var1) {
      this.playerRenderer = var1;
   }

   public void doRenderLayer(AbstractClientPlayer var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (var1.hasPlayerInfo() && !var1.isInvisible() && var1.isWearing(EnumPlayerModelParts.CAPE) && var1.KX() != null) {
         fw var9 = new fw(var1, false, false);
         MoonClient.getInstance().getEventBus().publish(var9);
         if (var9.dO()) {
            float var10 = 2.0F;
            GlStateManager.scale(1.0F / var10, 1.0F / var10, 1.0F / var10);
            GlStateManager.translate(0.0F, 24.0F * var8, 0.0F);
         }

         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         this.playerRenderer.bindTexture(var1.KX());
         GlStateManager.pushMatrix();
         GlStateManager.translate(0.0F, 0.0F, 0.125F);
         double var25 = var1.prevChasingPosX + (var1.chasingPosX - var1.prevChasingPosX) * var4 - (var1.prevPosX + (var1.posX - var1.prevPosX) * var4);
         double var12 = var1.prevChasingPosY + (var1.chasingPosY - var1.prevChasingPosY) * var4 - (var1.prevPosY + (var1.posY - var1.prevPosY) * var4);
         double var14 = var1.prevChasingPosZ + (var1.chasingPosZ - var1.prevChasingPosZ) * var4 - (var1.prevPosZ + (var1.posZ - var1.prevPosZ) * var4);
         float var16 = var1.prevRenderYawOffset + (var1.renderYawOffset - var1.prevRenderYawOffset) * var4;
         double var17 = MathHelper.eS(var16 * (float) Math.PI / 180.0F);
         double var19 = -MathHelper.cos(var16 * (float) Math.PI / 180.0F);
         float var21 = (float)var12 * 10.0F;
         var21 = MathHelper.clamp_float(var21, -6.0F, 32.0F);
         float var22 = (float)(var25 * var17 + var14 * var19) * 100.0F;
         float var23 = (float)(var25 * var19 - var14 * var17) * 100.0F;
         if (var22 < 0.0F) {
            var22 = 0.0F;
         }

         if (var22 > 165.0F) {
            var22 = 165.0F;
         }

         if (var21 < -5.0F) {
            var21 = -5.0F;
         }

         float var24 = var1.prevCameraYaw + (var1.cameraYaw - var1.prevCameraYaw) * var4;
         var21 += MathHelper.eS((var1.prevDistanceWalkedModified + (var1.distanceWalkedModified - var1.prevDistanceWalkedModified) * var4) * 6.0F)
            * 32.0F
            * var24;
         if (var1.isSneaking()) {
            var21 += 25.0F;
            GlStateManager.translate(0.0F, 0.142F, -0.0178F);
         }

         GlStateManager.rotate(6.0F + var22 / 2.0F + var21, 1.0F, 0.0F, 0.0F);
         GlStateManager.rotate(var23 / 2.0F, 0.0F, 0.0F, 1.0F);
         GlStateManager.rotate(-var23 / 2.0F, 0.0F, 1.0F, 0.0F);
         GlStateManager.rotate(180.0F, 0.0F, 1.0F, 0.0F);
         this.playerRenderer.getMainModel().renderCape(0.0625F);
         GlStateManager.popMatrix();
      }
   }

   @Override
   public boolean shouldCombineTextures() {
      return false;
   }
}
