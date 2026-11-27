package net.minecraft.client.renderer.entity;

import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import org.lwjgl.opengl.GL11;

public abstract class Render<T extends Entity> implements cpq {
   private static final ResourceLocation shadowTextures = new ResourceLocation("textures/misc/shadow.png");
   protected final RenderManager renderManager;
   public float shadowSize;
   protected float shadowOpaque = 1.0F;
   private Class entityClass = null;
   private final BlockPos.MutableBlockPos shadowPos = new BlockPos.MutableBlockPos();
   private final BlockPos.MutableBlockPos shadowBelowPos = new BlockPos.MutableBlockPos();
   private ResourceLocation locationTextureCustom = null;

   protected Render(RenderManager var1) {
      this.renderManager = var1;
   }

   public static void renderOffsetAABB(AxisAlignedBB var0, double var1, double var3, double var5) {
      GlStateManager.disableTexture2D();
      Tessellator var7 = Tessellator.getInstance();
      WorldRenderer var8 = var7.getWorldRenderer();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      var8.setTranslation(var1, var3, var5);
      var8.begin(7, DefaultVertexFormats.aqG);
      var8.pos(var0.minX, var0.maxY, var0.minZ).normal(0.0F, 0.0F, -1.0F).endVertex();
      var8.pos(var0.maxX, var0.maxY, var0.minZ).normal(0.0F, 0.0F, -1.0F).endVertex();
      var8.pos(var0.maxX, var0.minY, var0.minZ).normal(0.0F, 0.0F, -1.0F).endVertex();
      var8.pos(var0.minX, var0.minY, var0.minZ).normal(0.0F, 0.0F, -1.0F).endVertex();
      var8.pos(var0.minX, var0.minY, var0.maxZ).normal(0.0F, 0.0F, 1.0F).endVertex();
      var8.pos(var0.maxX, var0.minY, var0.maxZ).normal(0.0F, 0.0F, 1.0F).endVertex();
      var8.pos(var0.maxX, var0.maxY, var0.maxZ).normal(0.0F, 0.0F, 1.0F).endVertex();
      var8.pos(var0.minX, var0.maxY, var0.maxZ).normal(0.0F, 0.0F, 1.0F).endVertex();
      var8.pos(var0.minX, var0.minY, var0.minZ).normal(0.0F, -1.0F, 0.0F).endVertex();
      var8.pos(var0.maxX, var0.minY, var0.minZ).normal(0.0F, -1.0F, 0.0F).endVertex();
      var8.pos(var0.maxX, var0.minY, var0.maxZ).normal(0.0F, -1.0F, 0.0F).endVertex();
      var8.pos(var0.minX, var0.minY, var0.maxZ).normal(0.0F, -1.0F, 0.0F).endVertex();
      var8.pos(var0.minX, var0.maxY, var0.maxZ).normal(0.0F, 1.0F, 0.0F).endVertex();
      var8.pos(var0.maxX, var0.maxY, var0.maxZ).normal(0.0F, 1.0F, 0.0F).endVertex();
      var8.pos(var0.maxX, var0.maxY, var0.minZ).normal(0.0F, 1.0F, 0.0F).endVertex();
      var8.pos(var0.minX, var0.maxY, var0.minZ).normal(0.0F, 1.0F, 0.0F).endVertex();
      var8.pos(var0.minX, var0.minY, var0.maxZ).normal(-1.0F, 0.0F, 0.0F).endVertex();
      var8.pos(var0.minX, var0.maxY, var0.maxZ).normal(-1.0F, 0.0F, 0.0F).endVertex();
      var8.pos(var0.minX, var0.maxY, var0.minZ).normal(-1.0F, 0.0F, 0.0F).endVertex();
      var8.pos(var0.minX, var0.minY, var0.minZ).normal(-1.0F, 0.0F, 0.0F).endVertex();
      var8.pos(var0.maxX, var0.minY, var0.minZ).normal(1.0F, 0.0F, 0.0F).endVertex();
      var8.pos(var0.maxX, var0.maxY, var0.minZ).normal(1.0F, 0.0F, 0.0F).endVertex();
      var8.pos(var0.maxX, var0.maxY, var0.maxZ).normal(1.0F, 0.0F, 0.0F).endVertex();
      var8.pos(var0.maxX, var0.minY, var0.maxZ).normal(1.0F, 0.0F, 0.0F).endVertex();
      var7.draw();
      var8.setTranslation(0.0, 0.0, 0.0);
      GlStateManager.enableTexture2D();
   }

   public static void a(RenderBiped var0, ModelBiped var1) {
      var0.modelBipedMain = var1;
   }

   public boolean shouldRender(T var1, ICamera var2, double var3, double var5, double var7) {
      if (!var1.isInRangeToRender3d(var3, var5, var7)) {
         return false;
      }

      if (var1.ignoreFrustumCheck) {
         return true;
      }

      AxisAlignedBB var9 = var1.getEntityBoundingBox();
      if (var9.hasNaN() || var9.getAverageEdgeLength() == 0.0) {
         var9 = new AxisAlignedBB(var1.posX - 2.0, var1.posY - 2.0, var1.posZ - 2.0, var1.posX + 2.0, var1.posY + 2.0, var1.posZ + 2.0);
      }

      return var2.isBoundingBoxInFrustum(var9);
   }

   public void doRender(T var1, double var2, double var4, double var6, float var8, float var9) {
      this.renderName((T)var1, var2, var4, var6);
   }

   protected void renderName(T var1, double var2, double var4, double var6) {
      fx var8 = new fx(var1);
      MoonClient.getInstance().getEventBus().publish(var8);
      if (!var8.cF()) {
         if (this.canRenderName((T)var1)) {
            this.renderLivingLabel((T)var1, var1.ach(), var2, var4, var6, 64);
         }
      }
   }

   protected boolean canRenderName(T var1) {
      return var1.getAlwaysRenderNameTagForRender() && var1.hasCustomName();
   }

   protected void renderOffsetLivingLabel(T var1, double var2, double var4, double var6, String var8, float var9, double var10) {
      this.renderLivingLabel((T)var1, var8, var2, var4, var6, 64);
   }

   protected abstract ResourceLocation getEntityTexture(T var1);

   protected boolean F(T var1) {
      ResourceLocation var2 = this.getEntityTexture((T)var1);
      if (this.locationTextureCustom != null) {
         var2 = this.locationTextureCustom;
      }

      if (var2 == null) {
         return false;
      }

      this.bindTexture(var2);
      return true;
   }

   public void bindTexture(ResourceLocation var1) {
      this.renderManager.renderEngine.f(var1);
   }

   private void renderEntityOnFire(Entity var1, double var2, double var4, double var6, float var8) {
      GlStateManager.disableLighting();
      TextureMap var9 = Minecraft.getMinecraft().getTextureMapBlocks();
      TextureAtlasSprite var10 = var9.getAtlasSprite("minecraft:blocks/fire_layer_0");
      TextureAtlasSprite var11 = var9.getAtlasSprite("minecraft:blocks/fire_layer_1");
      GlStateManager.pushMatrix();
      GlStateManager.translate((float)var2, (float)var4, (float)var6);
      float var12 = var1.width;
      if (var1 instanceof EntityPlayer) {
         fw var13 = new fw(var1, false, false);
         MoonClient.getInstance().getEventBus().publish(var13);
         if (var13.dO()) {
            var12 *= 0.5F;
         }
      }

      float var29 = var12 * 1.4F;
      GlStateManager.scale(var29, var29, var29);
      Tessellator var14 = Tessellator.getInstance();
      WorldRenderer var15 = var14.getWorldRenderer();
      float var16 = 0.5F;
      float var17 = 0.0F;
      float var18 = var1.height / var29;
      float var19 = (float)(var1.posY - var1.getEntityBoundingBox().minY);
      GlStateManager.rotate(-this.renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
      GlStateManager.translate(0.0F, 0.0F, -0.3F + (int)var18 * 0.02F);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      float var20 = 0.0F;
      int var21 = 0;
      boolean var22 = cak.TF();
      if (var22) {
         var15.d(EnumWorldBlockLayer.SOLID);
      }

      this.bindTexture(TextureMap.locationBlocksTexture);
      var15.begin(7, DefaultVertexFormats.aqF);

      while (var18 > 0.0F) {
         TextureAtlasSprite var23 = var21 % 2 == 0 ? var10 : var11;
         var15.c(var23);
         float var24 = var23.getMinU();
         float var25 = var23.getMinV();
         float var26 = var23.getMaxU();
         float var27 = var23.getMaxV();
         if (var21 / 2 % 2 == 0) {
            float var28 = var26;
            var26 = var24;
            var24 = var28;
         }

         var15.pos(var16 - var17, 0.0F - var19, var20).tex(var26, var27).endVertex();
         var15.pos(-var16 - var17, 0.0F - var19, var20).tex(var24, var27).endVertex();
         var15.pos(-var16 - var17, 1.4F - var19, var20).tex(var24, var25).endVertex();
         var15.pos(var16 - var17, 1.4F - var19, var20).tex(var26, var25).endVertex();
         var18 -= 0.45F;
         var19 -= 0.45F;
         var16 *= 0.9F;
         var20 += 0.03F;
         var21++;
      }

      var14.draw();
      if (var22) {
         var15.d(null);
         GlStateManager.Sd();
      }

      GlStateManager.popMatrix();
      GlStateManager.enableLighting();
   }

   private void renderShadow(Entity var1, double var2, double var4, double var6, float var8, float var9) {
      fy var10 = new fy(var1);
      MoonClient.getInstance().getEventBus().publish(var10);
      if (!var10.cF()) {
         if (!cak.axp() || !cwl.bkK) {
            GlStateManager.RH();
            GlStateManager.blendFunc(770, 771);
            this.renderManager.renderEngine.f(shadowTextures);
            World var11 = this.getWorldFromRenderManager();
            GlStateManager.depthMask(false);
            float var12 = this.shadowSize;
            if (var1 instanceof EntityLiving var13) {
               var12 *= var13.getRenderSizeModifier();
               if (var13.isChild()) {
                  var12 *= 0.5F;
               }
            }

            double var39 = var1.lastTickPosX + (var1.posX - var1.lastTickPosX) * var9;
            double var15 = var1.lastTickPosY + (var1.posY - var1.lastTickPosY) * var9;
            double var17 = var1.lastTickPosZ + (var1.posZ - var1.lastTickPosZ) * var9;
            int var19 = MathHelper.floor_double(var39 - var12);
            int var20 = MathHelper.floor_double(var39 + var12);
            int var21 = MathHelper.floor_double(var15 - var12);
            int var22 = MathHelper.floor_double(var15);
            int var23 = MathHelper.floor_double(var17 - var12);
            int var24 = MathHelper.floor_double(var17 + var12);
            double var25 = var2 - var39;
            double var27 = var4 - var15;
            double var29 = var6 - var17;
            Tessellator var31 = Tessellator.getInstance();
            WorldRenderer var32 = var31.getWorldRenderer();
            var32.begin(7, DefaultVertexFormats.aqH);
            BlockPos.MutableBlockPos var33 = this.shadowPos;
            BlockPos.MutableBlockPos var34 = this.shadowBelowPos;

            for (int var35 = var23; var35 <= var24; var35++) {
               for (int var36 = var21; var36 <= var22; var36++) {
                  for (int var37 = var19; var37 <= var20; var37++) {
                     Block var38 = var11.getBlockState(var34.set(var37, var36 - 1, var35)).getBlock();
                     if (var38.getRenderType() != -1 && var11.getLightFromNeighbors(var33.set(var37, var36, var35)) > 3) {
                        this.renderShadowBlock(var38, var2, var4, var6, var33, var8, var12, var25, var27, var29);
                     }
                  }
               }
            }

            var31.draw();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.RG();
            GlStateManager.depthMask(true);
         }
      }
   }

   private World getWorldFromRenderManager() {
      return this.renderManager.worldObj;
   }

   private void renderShadowBlock(
      Block var1, double var2, double var4, double var6, BlockPos var8, float var9, float var10, double var11, double var13, double var15
   ) {
      if (var1.isFullCube()) {
         Tessellator var17 = Tessellator.getInstance();
         WorldRenderer var18 = var17.getWorldRenderer();
         double var19 = (var9 - (var4 - (var8.getY() + var13)) / 2.0) * 0.5 * this.getWorldFromRenderManager().getLightBrightness(var8);
         if (var19 >= 0.0) {
            if (var19 > 1.0) {
               var19 = 1.0;
            }

            double var21 = var8.getX() + var1.getBlockBoundsMinX() + var11;
            double var23 = var8.getX() + var1.getBlockBoundsMaxX() + var11;
            double var25 = var8.getY() + var1.getBlockBoundsMinY() + var13 + 0.015625;
            double var27 = var8.getZ() + var1.getBlockBoundsMinZ() + var15;
            double var29 = var8.getZ() + var1.getBlockBoundsMaxZ() + var15;
            float var31 = (float)((var2 - var21) / 2.0 / var10 + 0.5);
            float var32 = (float)((var2 - var23) / 2.0 / var10 + 0.5);
            float var33 = (float)((var6 - var27) / 2.0 / var10 + 0.5);
            float var34 = (float)((var6 - var29) / 2.0 / var10 + 0.5);
            var18.pos(var21, var25, var27).tex(var31, var33).color(1.0F, 1.0F, 1.0F, (float)var19).endVertex();
            var18.pos(var21, var25, var29).tex(var31, var34).color(1.0F, 1.0F, 1.0F, (float)var19).endVertex();
            var18.pos(var23, var25, var29).tex(var32, var34).color(1.0F, 1.0F, 1.0F, (float)var19).endVertex();
            var18.pos(var23, var25, var27).tex(var32, var33).color(1.0F, 1.0F, 1.0F, (float)var19).endVertex();
         }
      }
   }

   public void doRenderShadowAndFire(Entity var1, double var2, double var4, double var6, float var8, float var9) {
      if (this.renderManager.options != null) {
         if (this.renderManager.options.entityShadows && this.shadowSize > 0.0F && !var1.isInvisible() && this.renderManager.isRenderShadow()) {
            double var10 = this.renderManager.getDistanceToCamera(var1.posX, var1.posY, var1.posZ);
            float var12 = (float)((1.0 - var10 / 256.0) * this.shadowOpaque);
            if (var12 > 0.0F) {
               this.renderShadow(var1, var2, var4, var6, var12, var9);
            }
         }

         if (var1.canRenderOnFire() && (!(var1 instanceof EntityPlayer) || !((EntityPlayer)var1).isSpectator())) {
            this.renderEntityOnFire(var1, var2, var4, var6, var9);
         }
      }
   }

   public FontRenderer getFontRendererFromRenderManager() {
      return this.renderManager.getFontRenderer();
   }

   protected void renderLivingLabel(T var1, String var2, double var3, double var5, double var7, int var9) {
      double var10 = var1.getDistanceSqToEntity(this.renderManager.livingPlayer);
      if (var10 <= var9 * var9) {
         FontRenderer var12 = this.getFontRendererFromRenderManager();
         float var13 = 1.6F;
         float var14 = 0.016666668F * var13;
         GlStateManager.pushMatrix();
         GlStateManager.translate((float)var3 + 0.0F, (float)var5 + var1.height + 0.5F, (float)var7);
         GL11.glNormal3f(0.0F, 1.0F, 0.0F);
         GlStateManager.rotate(-this.renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
         GlStateManager.rotate(this.renderManager.playerViewX, 1.0F, 0.0F, 0.0F);
         GlStateManager.scale(-var14, -var14, var14);
         GlStateManager.disableLighting();
         GlStateManager.depthMask(false);
         GlStateManager.disableDepth();
         GlStateManager.RH();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         Tessellator var15 = Tessellator.getInstance();
         WorldRenderer var16 = var15.getWorldRenderer();
         byte var17 = 0;
         if (var2.equals("deadmau5")) {
            var17 = -10;
         }

         int var18 = var12.getStringWidth(var2) / 2;
         GlStateManager.disableTexture2D();
         var16.begin(7, DefaultVertexFormats.aqE);
         var16.pos(-var18 - 1, -1 + var17, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
         var16.pos(-var18 - 1, 8 + var17, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
         var16.pos(var18 + 1, 8 + var17, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
         var16.pos(var18 + 1, -1 + var17, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
         var15.draw();
         GlStateManager.enableTexture2D();
         var12.b(var2, -var18, var17, 553648127);
         GlStateManager.enableDepth();
         GlStateManager.depthMask(true);
         var12.b(var2, -var18, var17, -1);
         GlStateManager.enableLighting();
         GlStateManager.RG();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.popMatrix();
      }
   }

   public RenderManager getRenderManager() {
      return this.renderManager;
   }

   public boolean Vj() {
      return false;
   }

   public void d(T var1, double var2, double var4, double var6, float var8, float var9) {
   }

   @Override
   public Class Vk() {
      return this.entityClass;
   }

   @Override
   public void i(Class var1) {
      this.entityClass = var1;
   }

   @Override
   public ResourceLocation Vl() {
      return this.locationTextureCustom;
   }

   @Override
   public void j(ResourceLocation var1) {
      this.locationTextureCustom = var1;
   }
}
