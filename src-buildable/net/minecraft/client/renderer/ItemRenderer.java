package net.minecraft.client.renderer;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemMap;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.MapData;
import org.lwjgl.opengl.GL11;

public class ItemRenderer {
   private static final ResourceLocation RES_MAP_BACKGROUND = new ResourceLocation("textures/map/map_background.png");
   private static final ResourceLocation RES_UNDERWATER_OVERLAY = new ResourceLocation("textures/misc/underwater.png");
   private final Minecraft mc;
   private ItemStack itemToRender;
   private float equippedProgress;
   private float prevEquippedProgress;
   private final RenderManager renderManager;
   private final RenderItem itemRenderer;
   private int equippedItemSlot = -1;
   private Animations animations;

   public ItemRenderer(Minecraft var1) {
      this.mc = var1;
      this.renderManager = var1.getRenderManager();
      this.itemRenderer = var1.getRenderItem();
   }

   public void renderItem(EntityLivingBase var1, ItemStack var2, ItemCameraTransforms.TransformType var3) {
      if (var2 != null) {
         Item var4 = var2.getItem();
         Block var5 = Block.getBlockFromItem(var4);
         GlStateManager.pushMatrix();
         if (this.itemRenderer.shouldRenderItemIn3D(var2)) {
            GlStateManager.scale(2.0F, 2.0F, 2.0F);
            if (this.isBlockTranslucent(var5) && (!cak.axp() || !cwl.bhu)) {
               GlStateManager.depthMask(false);
            }
         } else {
            if (this.animations == null) {
               this.animations = MoonClient.getInstance().getModuleManager().getByClass(Animations.class);
            }

            if (this.animations.isEnabled() && var3 == ItemCameraTransforms.TransformType.FIRST_PERSON) {
               float var6 = this.animations.kg().getValue();
               GlStateManager.scale(var6, var6, var6);
            }
         }

         this.itemRenderer.renderItemModelForEntity(var2, var1, var3);
         if (this.isBlockTranslucent(var5)) {
            GlStateManager.depthMask(true);
         }

         GlStateManager.popMatrix();
      }
   }

   private boolean isBlockTranslucent(Block var1) {
      return var1 != null && var1.getBlockLayer() == EnumWorldBlockLayer.TRANSLUCENT;
   }

   private void rotateArroundXAndY(float var1, float var2) {
      GlStateManager.pushMatrix();
      GlStateManager.rotate(var1, 1.0F, 0.0F, 0.0F);
      GlStateManager.rotate(var2, 0.0F, 1.0F, 0.0F);
      RenderHelper.enableStandardItemLighting();
      GlStateManager.popMatrix();
   }

   private void setLightMapFromPlayer(AbstractClientPlayer var1) {
      int var2 = this.mc.theWorld.a(new BlockPos(var1.posX, var1.posY + var1.getEyeHeight(), var1.posZ), 0);
      if (cak.axI()) {
         var2 = cnx.f(this.mc.getRenderViewEntity(), var2);
      }

      float var3 = var2 & 65535;
      float var4 = var2 >> 16;
      OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.alC, var3, var4);
   }

   private void rotateWithPlayerRotations(EntityPlayerSP var1, float var2) {
      float var3 = var1.prevRenderArmPitch + (var1.renderArmPitch - var1.prevRenderArmPitch) * var2;
      float var4 = var1.prevRenderArmYaw + (var1.renderArmYaw - var1.prevRenderArmYaw) * var2;
      GlStateManager.rotate((var1.rotationPitch - var3) * 0.1F, 1.0F, 0.0F, 0.0F);
      GlStateManager.rotate((var1.rotationYaw - var4) * 0.1F, 0.0F, 1.0F, 0.0F);
   }

   private float getMapAngleFromPitch(float var1) {
      float var2 = 1.0F - var1 / 45.0F + 0.1F;
      var2 = MathHelper.clamp_float(var2, 0.0F, 1.0F);
      return -MathHelper.cos(var2 * (float) Math.PI) * 0.5F + 0.5F;
   }

   private void renderRightArm(RenderPlayer var1) {
      GlStateManager.pushMatrix();
      GlStateManager.rotate(54.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.rotate(64.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.rotate(-62.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.translate(0.25F, -0.85F, 0.75F);
      var1.e(this.mc.thePlayer);
      GlStateManager.popMatrix();
   }

   private void renderLeftArm(RenderPlayer var1) {
      GlStateManager.pushMatrix();
      GlStateManager.rotate(92.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.rotate(45.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.rotate(41.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.translate(-0.3F, -1.1F, 0.45F);
      var1.f(this.mc.thePlayer);
      GlStateManager.popMatrix();
   }

   private void renderPlayerArms(AbstractClientPlayer var1) {
      this.mc.getTextureManager().f(var1.getLocationSkin());
      Render var2 = this.renderManager.getEntityRenderObject(this.mc.thePlayer);
      RenderPlayer var3 = (RenderPlayer)var2;
      if (!var1.isInvisible()) {
         GlStateManager.disableCull();
         this.renderRightArm(var3);
         this.renderLeftArm(var3);
         GlStateManager.enableCull();
      }
   }

   private void renderItemMap(AbstractClientPlayer var1, float var2, float var3, float var4) {
      float var5 = -0.4F * MathHelper.eS(MathHelper.sqrt_float(var4) * (float) Math.PI);
      float var6 = 0.2F * MathHelper.eS(MathHelper.sqrt_float(var4) * (float) Math.PI * 2.0F);
      float var7 = -0.2F * MathHelper.eS(var4 * (float) Math.PI);
      GlStateManager.translate(var5, var6, var7);
      float var8 = this.getMapAngleFromPitch(var2);
      GlStateManager.translate(0.0F, 0.04F, -0.72F);
      GlStateManager.translate(0.0F, var3 * -1.2F, 0.0F);
      GlStateManager.translate(0.0F, var8 * -0.5F, 0.0F);
      GlStateManager.rotate(90.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.rotate(var8 * -85.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.rotate(0.0F, 1.0F, 0.0F, 0.0F);
      this.renderPlayerArms(var1);
      float var9 = MathHelper.eS(var4 * var4 * (float) Math.PI);
      float var10 = MathHelper.eS(MathHelper.sqrt_float(var4) * (float) Math.PI);
      GlStateManager.rotate(var9 * -20.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.rotate(var10 * -20.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.rotate(var10 * -80.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.scale(0.38F, 0.38F, 0.38F);
      GlStateManager.rotate(90.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.rotate(180.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.rotate(0.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.translate(-1.0F, -1.0F, 0.0F);
      GlStateManager.scale(0.015625F, 0.015625F, 0.015625F);
      this.mc.getTextureManager().f(RES_MAP_BACKGROUND);
      Tessellator var11 = Tessellator.getInstance();
      WorldRenderer var12 = var11.getWorldRenderer();
      GL11.glNormal3f(0.0F, 0.0F, -1.0F);
      var12.begin(7, DefaultVertexFormats.aqF);
      var12.pos(-7.0, 135.0, 0.0).tex(0.0, 1.0).endVertex();
      var12.pos(135.0, 135.0, 0.0).tex(1.0, 1.0).endVertex();
      var12.pos(135.0, -7.0, 0.0).tex(1.0, 0.0).endVertex();
      var12.pos(-7.0, -7.0, 0.0).tex(0.0, 0.0).endVertex();
      var11.draw();
      MapData var13 = Items.filled_map.getMapData(this.itemToRender, this.mc.theWorld);
      if (var13 != null) {
         this.mc.entityRenderer.getMapItemRenderer().renderMap(var13, false);
      }
   }

   private void renderPlayerArm(AbstractClientPlayer var1, float var2, float var3) {
      float var4 = -0.3F * MathHelper.eS(MathHelper.sqrt_float(var3) * (float) Math.PI);
      float var5 = 0.4F * MathHelper.eS(MathHelper.sqrt_float(var3) * (float) Math.PI * 2.0F);
      float var6 = -0.4F * MathHelper.eS(var3 * (float) Math.PI);
      GlStateManager.translate(var4, var5, var6);
      GlStateManager.translate(0.64000005F, -0.6F, -0.71999997F);
      GlStateManager.translate(0.0F, var2 * -0.6F, 0.0F);
      GlStateManager.rotate(45.0F, 0.0F, 1.0F, 0.0F);
      float var7 = MathHelper.eS(var3 * var3 * (float) Math.PI);
      float var8 = MathHelper.eS(MathHelper.sqrt_float(var3) * (float) Math.PI);
      GlStateManager.rotate(var8 * 70.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.rotate(var7 * -20.0F, 0.0F, 0.0F, 1.0F);
      this.mc.getTextureManager().f(var1.getLocationSkin());
      GlStateManager.translate(-1.0F, 3.6F, 3.5F);
      GlStateManager.rotate(120.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.rotate(200.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.rotate(-135.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.scale(1.0F, 1.0F, 1.0F);
      GlStateManager.translate(5.6F, 0.0F, 0.0F);
      Render var9 = this.renderManager.getEntityRenderObject(this.mc.thePlayer);
      GlStateManager.disableCull();
      RenderPlayer var10 = (RenderPlayer)var9;
      var10.e(this.mc.thePlayer);
      GlStateManager.enableCull();
   }

   private void doItemUsedTransformations(float var1) {
      float var2 = -0.4F * MathHelper.eS(MathHelper.sqrt_float(var1) * (float) Math.PI);
      float var3 = 0.2F * MathHelper.eS(MathHelper.sqrt_float(var1) * (float) Math.PI * 2.0F);
      float var4 = -0.2F * MathHelper.eS(var1 * (float) Math.PI);
      GlStateManager.translate(var2, var3, var4);
   }

   private void performDrinking(AbstractClientPlayer var1, float var2) {
      float var3 = var1.getItemInUseCount() - var2 + 1.0F;
      float var4 = var3 / this.itemToRender.getMaxItemUseDuration();
      float var5 = MathHelper.abs(MathHelper.cos(var3 / 4.0F * (float) Math.PI) * 0.1F);
      if (var4 >= 0.8F) {
         var5 = 0.0F;
      }

      GlStateManager.translate(0.0F, var5, 0.0F);
      float var6 = 1.0F - (float)Math.pow(var4, 27.0);
      GlStateManager.translate(var6 * 0.6F, var6 * -0.5F, var6 * 0.0F);
      GlStateManager.rotate(var6 * 90.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.rotate(var6 * 10.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.rotate(var6 * 30.0F, 0.0F, 0.0F, 1.0F);
   }

   private void D(float var1, float var2) {
      GlStateManager.translate(0.56F, -0.52F, -0.71999997F);
      GlStateManager.translate(0.0F, var1 * -0.6F, 0.0F);
      GlStateManager.rotate(45.0F, 0.0F, 1.0F, 0.0F);
      float var3 = MathHelper.eS(var2 * var2 * (float) Math.PI);
      float var4 = MathHelper.eS(MathHelper.sqrt_float(var2) * (float) Math.PI);
      GlStateManager.rotate(var3 * -20.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.rotate(var4 * -20.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.rotate(var4 * -80.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.scale(0.4F, 0.4F, 0.4F);
   }

   private void doBowTransformations(float var1, AbstractClientPlayer var2) {
      GlStateManager.rotate(-18.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.rotate(-12.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.rotate(-8.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.translate(-0.9F, 0.2F, 0.0F);
      float var3 = this.itemToRender.getMaxItemUseDuration() - (var2.getItemInUseCount() - var1 + 1.0F);
      float var4 = var3 / 20.0F;
      var4 = (var4 * var4 + var4 * 2.0F) / 3.0F;
      if (var4 > 1.0F) {
         var4 = 1.0F;
      }

      if (var4 > 0.1F) {
         float var5 = MathHelper.eS((var3 - 0.1F) * 1.3F);
         float var6 = var4 - 0.1F;
         float var7 = var5 * var6;
         GlStateManager.translate(var7 * 0.0F, var7 * 0.01F, var7 * 0.0F);
      }

      GlStateManager.translate(var4 * 0.0F, var4 * 0.0F, var4 * 0.1F);
      GlStateManager.scale(1.0F, 1.0F, 1.0F + var4 * 0.2F);
   }

   private void Sp() {
      GlStateManager.translate(-0.5F, 0.2F, 0.0F);
      GlStateManager.rotate(30.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.rotate(-80.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.rotate(60.0F, 0.0F, 1.0F, 0.0F);
   }

   public void dF(float var1) {
      if (!cak.axp() || !cwl.aOo()) {
         if (this.animations == null) {
            this.animations = MoonClient.getInstance().getModuleManager().getByClass(Animations.class);
         }

         float var2 = 1.0F - (this.prevEquippedProgress + (this.equippedProgress - this.prevEquippedProgress) * var1);
         EntityPlayerSP var3 = this.mc.thePlayer;
         float var4 = var3.getSwingProgress(var1);
         float var5 = var3.prevRotationPitch + (var3.rotationPitch - var3.prevRotationPitch) * var1;
         float var6 = var3.prevRotationYaw + (var3.rotationYaw - var3.prevRotationYaw) * var1;
         this.rotateArroundXAndY(var5, var6);
         this.setLightMapFromPlayer(var3);
         this.rotateWithPlayerRotations(var3, var1);
         GlStateManager.enableRescaleNormal();
         GlStateManager.pushMatrix();
         if (this.itemToRender != null) {
            fg var7 = new fg();
            MoonClient.getInstance().getEventBus().publish(var7);
            if (this.animations.isEnabled() && this.animations.kd().getValue()) {
               GlStateManager.translate(this.animations.ke().getValue(), this.animations.kf().getValue(), 0.0F);
            }

            if (this.itemToRender.getItem() instanceof ItemMap) {
               this.renderItemMap(var3, var5, var2, var4);
            } else if (var3.getItemInUseCount() <= 0 && !var7.dD()) {
               this.doItemUsedTransformations(var4);
               this.D(var2, var4);
            } else {
               EnumAction var8 = this.itemToRender.getItemUseAction();
               label46:
               switch (var8) {
                  case NONE:
                     this.D(var2, 0.0F);
                     break;
                  case EAT:
                  case DRINK:
                     this.performDrinking(var3, var1);
                     this.D(var2, 0.0F);
                     break;
                  case BLOCK:
                     if (this.animations.isEnabled()) {
                        if (!this.animations.kd().getValue()) {
                           GlStateManager.translate(this.animations.ke().getValue(), this.animations.kf().getValue(), 0.0F);
                        }

                        double var9 = Math.PI;
                        float var11 = (float)var9;
                        switch ((Animations.Mode)this.animations.ka().getValue()) {
                           case V1_8:
                              this.D(var2, 0.0F);
                              this.Sp();
                              break label46;
                           case V1_7:
                              this.D(var2 - 0.3F, var4);
                              this.Sp();
                              break label46;
                           case SLIDE:
                              this.D(0.0F, 0.0F);
                              this.Sp();
                              float var17 = MathHelper.eS((float)(MathHelper.sqrt_float(var4) * var9));
                              GlStateManager.translate(-0.05F, -0.0F, 0.35F);
                              GlStateManager.rotate(-var17 * 60.0F / 2.0F, -15.0F, -0.0F, 9.0F);
                              GlStateManager.rotate(-var17 * 70.0F, 1.0F, -0.4F, -0.0F);
                              break label46;
                           case XIV:
                              this.D(var2, 0.0F);
                              this.Sp();
                              float var16 = MathHelper.eS((float)(var4 * var4 * var9));
                              float var13 = MathHelper.eS((float)(MathHelper.sqrt_float(var4) * var9));
                              GlStateManager.rotate(-var16 * 20.0F, 0.0F, 1.0F, 0.0F);
                              GlStateManager.rotate(-var13 * 20.0F, 0.0F, 0.0F, 1.0F);
                              GlStateManager.rotate(-var13 * 80.0F, 1.0F, 0.0F, 0.0F);
                              break label46;
                           case EXHIBITION:
                              float var15 = MathHelper.eS(MathHelper.sqrt_float(var4) * var11);
                              GL11.glTranslated(-0.1, 0.15, 0.0);
                              this.D(var2 / 2.0F, 0.0F);
                              GlStateManager.rotate(-var15 * 45.0F / 1.5F, var15 / 1.5F, -0.0F, 9.0F);
                              GlStateManager.rotate(-var15 * 55.0F, 1.0F, var15 / 2.0F, -0.0F);
                              this.Sp();
                              break label46;
                           case OLD_EXHIBITION:
                              float var14 = MathHelper.eS(MathHelper.sqrt_float(var4) * var11);
                              GL11.glTranslated(-0.1, 0.1, 0.0);
                              this.D(var2 / 2.0F, 0.0F);
                              GlStateManager.rotate(-var14 * 40.0F / 2.0F, var14 / 2.0F, -0.0F, 9.0F);
                              GlStateManager.rotate(-var14 * 30.0F, 1.0F, var14 / 2.0F, -0.0F);
                              this.Sp();
                              break label46;
                           case WINGY:
                              float var12 = MathHelper.eS(MathHelper.sqrt_float(var4) * var11);
                              GlStateManager.translate(0.1F, 0.1F, 0.1F);
                              GlStateManager.rotate(-var12 * 30.0F, -8.0F, -0.2F, 9.0F);
                              this.D(var2, var4);
                              this.Sp();
                        }
                     } else {
                        this.D(var2, 0.0F);
                        this.Sp();
                     }
                     break;
                  case BOW:
                     this.D(var2, 0.0F);
                     this.doBowTransformations(var1, var3);
               }
            }

            this.renderItem(var3, this.itemToRender, ItemCameraTransforms.TransformType.FIRST_PERSON);
         } else if (!var3.isInvisible()) {
            this.renderPlayerArm(var3, var2, var4);
         }

         GlStateManager.popMatrix();
         GlStateManager.disableRescaleNormal();
         RenderHelper.disableStandardItemLighting();
      }
   }

   public void renderOverlays(float var1) {
      GlStateManager.Rz();
      if (this.mc.thePlayer.isEntityInsideOpaqueBlock()) {
         IBlockState var2 = this.mc.theWorld.getBlockState(new BlockPos(this.mc.thePlayer));
         new BlockPos(this.mc.thePlayer);
         EntityPlayerSP var4 = this.mc.thePlayer;

         for (int var5 = 0; var5 < 8; var5++) {
            double var6 = var4.posX + (var5 % 2 - 0.5F) * var4.width * 0.8F;
            double var8 = var4.posY + ((var5 >> 1) % 2 - 0.5F) * 0.1F;
            double var10 = var4.posZ + ((var5 >> 2) % 2 - 0.5F) * var4.width * 0.8F;
            BlockPos var12 = new BlockPos(var6, var8 + var4.getEyeHeight(), var10);
            IBlockState var13 = this.mc.theWorld.getBlockState(var12);
            if (var13.getBlock().isVisuallyOpaque()) {
               var2 = var13;
            }
         }

         if (var2.getBlock().getRenderType() != -1) {
            this.renderBlockInHand(var1, this.mc.getBlockRendererDispatcher().getBlockModelShapes().getTexture(var2));
         }
      }

      if (!this.mc.thePlayer.isSpectator()) {
         if (this.mc.thePlayer.isInsideOfMaterial(Material.water)) {
            this.renderWaterOverlayTexture(var1);
         }

         if (this.mc.thePlayer.isBurning()) {
            this.renderFireInFirstPerson(var1);
         }
      }

      GlStateManager.LH();
   }

   private void renderBlockInHand(float var1, TextureAtlasSprite var2) {
      this.mc.getTextureManager().f(TextureMap.locationBlocksTexture);
      Tessellator var3 = Tessellator.getInstance();
      WorldRenderer var4 = var3.getWorldRenderer();
      float var5 = 0.1F;
      GlStateManager.color(0.1F, 0.1F, 0.1F, 0.5F);
      GlStateManager.pushMatrix();
      float var6 = -1.0F;
      float var7 = 1.0F;
      float var8 = -1.0F;
      float var9 = 1.0F;
      float var10 = -0.5F;
      float var11 = var2.getMinU();
      float var12 = var2.getMaxU();
      float var13 = var2.getMinV();
      float var14 = var2.getMaxV();
      var4.begin(7, DefaultVertexFormats.aqF);
      var4.pos(-1.0, -1.0, -0.5).tex(var12, var14).endVertex();
      var4.pos(1.0, -1.0, -0.5).tex(var11, var14).endVertex();
      var4.pos(1.0, 1.0, -0.5).tex(var11, var13).endVertex();
      var4.pos(-1.0, 1.0, -0.5).tex(var12, var13).endVertex();
      var3.draw();
      GlStateManager.popMatrix();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private void renderWaterOverlayTexture(float var1) {
      if (!cak.axp() || cwl.aMR()) {
         this.mc.getTextureManager().f(RES_UNDERWATER_OVERLAY);
         Tessellator var2 = Tessellator.getInstance();
         WorldRenderer var3 = var2.getWorldRenderer();
         float var4 = this.mc.thePlayer.getBrightness(var1);
         GlStateManager.color(var4, var4, var4, 0.5F);
         GlStateManager.RH();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GlStateManager.pushMatrix();
         float var5 = 4.0F;
         float var6 = -1.0F;
         float var7 = 1.0F;
         float var8 = -1.0F;
         float var9 = 1.0F;
         float var10 = -0.5F;
         float var11 = -this.mc.thePlayer.rotationYaw / 64.0F;
         float var12 = this.mc.thePlayer.rotationPitch / 64.0F;
         var3.begin(7, DefaultVertexFormats.aqF);
         var3.pos(-1.0, -1.0, -0.5).tex(4.0F + var11, 4.0F + var12).endVertex();
         var3.pos(1.0, -1.0, -0.5).tex(0.0F + var11, 4.0F + var12).endVertex();
         var3.pos(1.0, 1.0, -0.5).tex(0.0F + var11, 0.0F + var12).endVertex();
         var3.pos(-1.0, 1.0, -0.5).tex(4.0F + var11, 0.0F + var12).endVertex();
         var2.draw();
         GlStateManager.popMatrix();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.RG();
      }
   }

   private void renderFireInFirstPerson(float var1) {
      Tessellator var2 = Tessellator.getInstance();
      WorldRenderer var3 = var2.getWorldRenderer();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 0.9F);
      GlStateManager.depthFunc(519);
      GlStateManager.depthMask(false);
      GlStateManager.RH();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      float var4 = 1.0F;

      for (int var5 = 0; var5 < 2; var5++) {
         GlStateManager.pushMatrix();
         TextureAtlasSprite var6 = this.mc.getTextureMapBlocks().getAtlasSprite("minecraft:blocks/fire_layer_1");
         this.mc.getTextureManager().f(TextureMap.locationBlocksTexture);
         float var7 = var6.getMinU();
         float var8 = var6.getMaxU();
         float var9 = var6.getMinV();
         float var10 = var6.getMaxV();
         float var11 = (0.0F - var4) / 2.0F;
         float var12 = var11 + var4;
         float var13 = 0.0F - var4 / 2.0F;
         float var14 = var13 + var4;
         float var15 = -0.5F;
         GlStateManager.translate(-(var5 * 2 - 1) * 0.24F, -0.3F, 0.0F);
         GlStateManager.rotate((var5 * 2 - 1) * 10.0F, 0.0F, 1.0F, 0.0F);
         var3.begin(7, DefaultVertexFormats.aqF);
         var3.c(var6);
         var3.pos(var11, var13, var15).tex(var8, var10).endVertex();
         var3.pos(var12, var13, var15).tex(var7, var10).endVertex();
         var3.pos(var12, var14, var15).tex(var7, var9).endVertex();
         var3.pos(var11, var14, var15).tex(var8, var9).endVertex();
         var2.draw();
         GlStateManager.popMatrix();
      }

      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.RG();
      GlStateManager.depthMask(true);
      GlStateManager.depthFunc(515);
   }

   public void updateEquippedItem() {
      this.prevEquippedProgress = this.equippedProgress;
      EntityPlayerSP var1 = this.mc.thePlayer;
      ItemStack var2 = var1.inventory.akq();
      boolean var3 = false;
      if (this.itemToRender != null && var2 != null) {
         if (!this.itemToRender.aJ(var2)) {
            var3 = true;
         }
      } else {
         var3 = this.itemToRender != null || var2 != null;
      }

      float var4 = 0.4F;
      float var5 = var3 ? 0.0F : 1.0F;
      float var6 = MathHelper.clamp_float(var5 - this.equippedProgress, -var4, var4);
      this.equippedProgress += var6;
      if (this.equippedProgress < 0.1F) {
         this.itemToRender = var2;
         this.equippedItemSlot = var1.inventory.currentItem;
         if (cak.axp()) {
            cwl.bd(var2);
         }
      }
   }

   public void resetEquippedProgress() {
      this.equippedProgress = 0.0F;
   }

   public void resetEquippedProgress2() {
      this.equippedProgress = 0.0F;
   }
}
