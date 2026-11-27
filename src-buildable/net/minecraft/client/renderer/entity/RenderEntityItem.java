package net.minecraft.client.renderer.entity;

import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class RenderEntityItem extends Render<EntityItem> {
   private static Camera moduleCamera;
   private final RenderItem itemRenderer;
   private final Random field_177079_e = new Random();

   public RenderEntityItem(RenderManager var1, RenderItem var2) {
      super(var1);
      this.itemRenderer = var2;
      this.shadowSize = 0.15F;
      this.shadowOpaque = 0.75F;
   }

   public boolean a(EntityItem var1, ICamera var2, double var3, double var5, double var7) {
      if (moduleCamera == null) {
         moduleCamera = MoonClient.getInstance().getModuleManager().getByClass(Camera.class);
      }

      return moduleCamera.hideGroundItems.getValue() ? false : super.shouldRender(var1, var2, var3, var5, var7);
   }

   private int func_177077_a(EntityItem var1, double var2, double var4, double var6, float var8, IBakedModel var9) {
      ItemStack var10 = var1.getEntityItem();
      Item var11 = var10.getItem();
      if (var11 == null) {
         return 0;
      }

      boolean var12 = var9.isGui3d();
      int var13 = this.func_177078_a(var10);
      float var14 = 0.25F;
      float var15 = MathHelper.eS((var1.getAge() + var8) / 10.0F + var1.hoverStart) * 0.1F + 0.1F;
      float var16 = var9.getItemCameraTransforms().getTransform(ItemCameraTransforms.TransformType.GROUND).scale.y;
      GlStateManager.translate((float)var2, (float)var4 + var15 + 0.25F * var16, (float)var6);
      if (var12 || this.renderManager.options != null) {
         float var17 = ((var1.getAge() + var8) / 20.0F + var1.hoverStart) * (180.0F / (float)Math.PI);
         GlStateManager.rotate(var17, 0.0F, 1.0F, 0.0F);
      }

      if (!var12) {
         float var20 = -0.0F * (var13 - 1) * 0.5F;
         float var18 = -0.0F * (var13 - 1) * 0.5F;
         float var19 = -0.046875F * (var13 - 1) * 0.5F;
         GlStateManager.translate(var20, var18, var19);
      }

      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      return var13;
   }

   private int func_177078_a(ItemStack var1) {
      return 1;
   }

   public void doRender(EntityItem var1, double var2, double var4, double var6, float var8, float var9) {
      if (!var1.occluded) {
         ItemStack var10 = var1.getEntityItem();
         this.field_177079_e.setSeed(187L);
         boolean var11 = false;
         if (this.F(var1)) {
            this.renderManager.renderEngine.getTexture(this.getEntityTexture(var1)).setBlurMipmap(false, false);
            var11 = true;
         }

         GlStateManager.enableRescaleNormal();
         boolean var12 = Minecraft.getMinecraft().getRenderManager().Vx();
         GlStateManager.alphaFunc(516, var12 ? 0.99F : 0.1F);
         GlStateManager.RH();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GlStateManager.pushMatrix();
         IBakedModel var13 = this.itemRenderer.getItemModelMesher().getItemModel(var10);
         int var14 = this.func_177077_a(var1, var2, var4, var6, var9, var13);

         for (int var15 = 0; var15 < var14; var15++) {
            if (var13.isGui3d()) {
               GlStateManager.pushMatrix();
               if (var15 > 0) {
                  float var16 = (this.field_177079_e.nextFloat() * 2.0F - 1.0F) * 0.15F;
                  float var17 = (this.field_177079_e.nextFloat() * 2.0F - 1.0F) * 0.15F;
                  float var18 = (this.field_177079_e.nextFloat() * 2.0F - 1.0F) * 0.15F;
                  GlStateManager.translate(var16, var17, var18);
               }

               GlStateManager.scale(0.5F, 0.5F, 0.5F);
               var13.getItemCameraTransforms().applyTransform(ItemCameraTransforms.TransformType.GROUND);
               this.itemRenderer.renderItem(var10, var13);
               GlStateManager.popMatrix();
            } else {
               GlStateManager.pushMatrix();
               var13.getItemCameraTransforms().applyTransform(ItemCameraTransforms.TransformType.GROUND);
               this.itemRenderer.renderItem(var10, var13);
               GlStateManager.popMatrix();
               float var19 = var13.getItemCameraTransforms().ground.scale.x;
               float var20 = var13.getItemCameraTransforms().ground.scale.y;
               float var21 = var13.getItemCameraTransforms().ground.scale.z;
               GlStateManager.translate(0.0F * var19, 0.0F * var20, 0.046875F * var21);
            }
         }

         GlStateManager.popMatrix();
         GlStateManager.disableRescaleNormal();
         GlStateManager.RG();
         this.F(var1);
         if (var11) {
            this.renderManager.renderEngine.getTexture(this.getEntityTexture(var1)).restoreLastBlurMipmap();
         }

         super.doRender(var1, var2, var4, var6, var8, var9);
      }
   }

   protected ResourceLocation getEntityTexture(EntityItem var1) {
      return TextureMap.locationBlocksTexture;
   }
}
