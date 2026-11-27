package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderArrow extends Render<EntityArrow> {
   private static final ResourceLocation arrowTextures = new ResourceLocation("textures/entity/arrow.png");
   private static int anK;

   public RenderArrow(RenderManager var1) {
      super(var1);
   }

   public void doRender(EntityArrow var1, double var2, double var4, double var6, float var8, float var9) {
      this.F(var1);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.pushMatrix();
      GlStateManager.translate((float)var2, (float)var4, (float)var6);
      GlStateManager.rotate(var1.prevRotationYaw + (var1.rotationYaw - var1.prevRotationYaw) * var9 - 90.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.rotate(var1.prevRotationPitch + (var1.rotationPitch - var1.prevRotationPitch) * var9, 0.0F, 0.0F, 1.0F);
      Tessellator var10 = Tessellator.getInstance();
      WorldRenderer var11 = var10.getWorldRenderer();
      byte var12 = 0;
      float var13 = 0.0F;
      float var14 = 0.5F;
      float var15 = var12 * 10 / 32.0F;
      float var16 = (5 + var12 * 10) / 32.0F;
      float var17 = 0.0F;
      float var18 = 0.15625F;
      float var19 = (5 + var12 * 10) / 32.0F;
      float var20 = (10 + var12 * 10) / 32.0F;
      float var21 = 0.05625F;
      GlStateManager.enableRescaleNormal();
      float var22 = var1.arrowShake - var9;
      if (var22 > 0.0F) {
         float var23 = -MathHelper.eS(var22 * 3.0F) * var22;
         GlStateManager.rotate(var23, 0.0F, 0.0F, 1.0F);
      }

      GlStateManager.rotate(45.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.scale(var21, var21, var21);
      GlStateManager.translate(-4.0F, 0.0F, 0.0F);
      if (cak.axp()) {
         a(var10, var11, var13, var14, var15, var16, var17, var18, var19, var20, var21);
      } else {
         if (anK == 0) {
            anK = GLAllocation.generateDisplayLists(1);
            GL11.glNewList(anK, 4864);
            a(var10, var11, var13, var14, var15, var16, var17, var18, var19, var20, var21);
            GL11.glEndList();
         }

         GlStateManager.di(anK);
      }

      GlStateManager.disableRescaleNormal();
      GlStateManager.popMatrix();
      super.doRender(var1, var2, var4, var6, var8, var9);
   }

   private static void a(
      Tessellator var0, WorldRenderer var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10
   ) {
      GL11.glNormal3f(var10, 0.0F, 0.0F);
      var1.begin(7, DefaultVertexFormats.aqF);
      var1.pos(-7.0, -2.0, -2.0).tex(var6, var8).endVertex();
      var1.pos(-7.0, -2.0, 2.0).tex(var7, var8).endVertex();
      var1.pos(-7.0, 2.0, 2.0).tex(var7, var9).endVertex();
      var1.pos(-7.0, 2.0, -2.0).tex(var6, var9).endVertex();
      var0.draw();
      GL11.glNormal3f(-var10, 0.0F, 0.0F);
      var1.begin(7, DefaultVertexFormats.aqF);
      var1.pos(-7.0, 2.0, -2.0).tex(var6, var8).endVertex();
      var1.pos(-7.0, 2.0, 2.0).tex(var7, var8).endVertex();
      var1.pos(-7.0, -2.0, 2.0).tex(var7, var9).endVertex();
      var1.pos(-7.0, -2.0, -2.0).tex(var6, var9).endVertex();
      var0.draw();

      for (int var11 = 0; var11 < 4; var11++) {
         GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
         GL11.glNormal3f(0.0F, 0.0F, var10);
         var1.begin(7, DefaultVertexFormats.aqF);
         var1.pos(-8.0, -2.0, 0.0).tex(var2, var4).endVertex();
         var1.pos(8.0, -2.0, 0.0).tex(var3, var4).endVertex();
         var1.pos(8.0, 2.0, 0.0).tex(var3, var5).endVertex();
         var1.pos(-8.0, 2.0, 0.0).tex(var2, var5).endVertex();
         var0.draw();
      }
   }

   protected ResourceLocation getEntityTexture(EntityArrow var1) {
      return arrowTextures;
   }
}
