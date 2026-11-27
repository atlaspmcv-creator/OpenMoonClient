package net.minecraft.client.renderer;

import java.util.BitSet;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ReportedException;
import net.minecraft.util.Vec3i;
import net.minecraft.world.IBlockAccess;

public class BlockModelRenderer {
   private static float akh = 0.2F;
   private static boolean aki = false;
   private static final EnumWorldBlockLayer[] akj = new EnumWorldBlockLayer[]{
      EnumWorldBlockLayer.CUTOUT, EnumWorldBlockLayer.CUTOUT_MIPPED, EnumWorldBlockLayer.TRANSLUCENT
   };

   public boolean renderModel(IBlockAccess var1, IBakedModel var2, IBlockState var3, BlockPos var4, WorldRenderer var5) {
      Block var6 = var3.getBlock();
      var6.setBlockBoundsBasedOnState(var1, var4);
      return this.renderModel(var1, var2, var3, var4, var5, true);
   }

   public boolean renderModel(IBlockAccess var1, IBakedModel var2, IBlockState var3, BlockPos var4, WorldRenderer var5, boolean var6) {
      boolean var7 = Minecraft.Ix() && var3.getBlock().getLightValue() == 0 && var2.isAmbientOcclusion();

      try {
         if (cak.axp()) {
            cwd.b(var3, var4, var1, var5);
         }

         cvc var8 = var5.b(var3, var4);
         var2 = cud.a(var2, var3, var8);
         boolean var13 = var7 ? this.b(var1, var2, var3, var4, var5, var6) : this.c(var1, var2, var3, var4, var5, var6);
         if (var13) {
            this.a(var1, var2, var3, var4, var5, var6, 0L, var8, var7);
         }

         if (cak.axp()) {
            cwd.d(var5);
         }

         return var13;
      } catch (Throwable var11) {
         CrashReport var9 = CrashReport.makeCrashReport(var11, "Tesselating block model");
         CrashReportCategory var10 = var9.makeCategory("Block model being tesselated");
         CrashReportCategory.addBlockInfo(var10, var4, var3);
         var10.addCrashSection("Using AO", var7);
         throw new ReportedException(var9);
      }
   }

   public boolean a(IBlockAccess var1, IBakedModel var2, Block var3, BlockPos var4, WorldRenderer var5, boolean var6) {
      IBlockState var7 = var1.getBlockState(var4);
      return this.b(var1, var2, var7, var4, var5, var6);
   }

   private boolean b(IBlockAccess var1, IBakedModel var2, IBlockState var3, BlockPos var4, WorldRenderer var5, boolean var6) {
      boolean var7 = false;
      Block var8 = var3.getBlock();
      cvc var9 = var5.b(var3, var4);
      EnumWorldBlockLayer var10 = var5.Gp();

      for (EnumFacing var14 : EnumFacing.VALUES) {
         List var15 = var2.getFaceQuads(var14);
         if (!var15.isEmpty()) {
            BlockPos var16 = var4.offset(var14);
            if (!var6 || var8.shouldSideBeRendered(var1, var16, var14)) {
               var15 = cud.a(var15, var1, var3, var4, var14, var10, 0L, var9);
               this.a(var1, var3, var4, var5, var15, var9);
               var7 = true;
            }
         }
      }

      List var17 = var2.getGeneralQuads();
      if (var17.size() > 0) {
         var17 = cud.a(var17, var1, var3, var4, null, var10, 0L, var9);
         this.a(var1, var3, var4, var5, var17, var9);
         var7 = true;
      }

      return var7;
   }

   public boolean b(IBlockAccess var1, IBakedModel var2, Block var3, BlockPos var4, WorldRenderer var5, boolean var6) {
      IBlockState var7 = var1.getBlockState(var4);
      return this.c(var1, var2, var7, var4, var5, var6);
   }

   public boolean c(IBlockAccess var1, IBakedModel var2, IBlockState var3, BlockPos var4, WorldRenderer var5, boolean var6) {
      boolean var7 = false;
      Block var8 = var3.getBlock();
      cvc var9 = var5.b(var3, var4);
      EnumWorldBlockLayer var10 = var5.Gp();

      for (EnumFacing var14 : EnumFacing.VALUES) {
         List var15 = var2.getFaceQuads(var14);
         if (!var15.isEmpty()) {
            BlockPos var16 = var4.offset(var14);
            if (!var6 || var8.shouldSideBeRendered(var1, var16, var14)) {
               int var17 = var8.getMixedBrightnessForBlock(var1, var16);
               var15 = cud.a(var15, var1, var3, var4, var14, var10, 0L, var9);
               this.a(var1, var3, var4, var14, var17, false, var5, var15, var9);
               var7 = true;
            }
         }
      }

      List var18 = var2.getGeneralQuads();
      if (var18.size() > 0) {
         var18 = cud.a(var18, var1, var3, var4, null, var10, 0L, var9);
         this.a(var1, var3, var4, null, -1, true, var5, var18, var9);
         var7 = true;
      }

      return var7;
   }

   private void a(IBlockAccess var1, IBlockState var2, BlockPos var3, WorldRenderer var4, List<BakedQuad> var5, cvc var6) {
      Block var7 = var2.getBlock();
      float[] var8 = var6.aLz();
      BitSet var9 = var6.aLA();
      BlockModelRenderer.AmbientOcclusionFace var10 = var6.aLB();
      double var11 = var3.getX();
      double var13 = var3.getY();
      double var15 = var3.getZ();
      Block.EnumOffsetType var17 = var7.getOffsetType();
      if (var17 != Block.EnumOffsetType.NONE) {
         long var18 = MathHelper.getPositionRandom(var3);
         var11 += ((float)(var18 >> 16 & 15L) / 15.0F - 0.5) * 0.5;
         var15 += ((float)(var18 >> 24 & 15L) / 15.0F - 0.5) * 0.5;
         if (var17 == Block.EnumOffsetType.XYZ) {
            var13 += ((float)(var18 >> 20 & 15L) / 15.0F - 1.0) * 0.2;
         }
      }

      for (BakedQuad var19 : var5) {
         this.fillQuadBounds(var7, var19.getVertexData(), var19.getFace(), var8, var9);
         var10.updateVertexBrightness(var1, var7, var3, var19.getFace(), var8, var9);
         if (var19.TP().isEmissive) {
            var10.QV();
         }

         if (var4.isColorDisabled()) {
            var4.addVertexData(var19.TU());
         } else {
            var4.addVertexData(var19.getVertexData());
         }

         var4.b(var19.TP());
         var4.putBrightness4(var10.vertexBrightness[0], var10.vertexBrightness[1], var10.vertexBrightness[2], var10.vertexBrightness[3]);
         int var20 = cnj.a(var19, var2, var1, var3, var6);
         if (!var19.hasTintIndex() && var20 == -1) {
            if (aki) {
               var4.d(1.0F, 1.0F, 1.0F, var10.vertexColorMultiplier[0], 4);
               var4.d(1.0F, 1.0F, 1.0F, var10.vertexColorMultiplier[1], 3);
               var4.d(1.0F, 1.0F, 1.0F, var10.vertexColorMultiplier[2], 2);
               var4.d(1.0F, 1.0F, 1.0F, var10.vertexColorMultiplier[3], 1);
            } else {
               var4.putColorMultiplier(var10.vertexColorMultiplier[0], var10.vertexColorMultiplier[0], var10.vertexColorMultiplier[0], 4);
               var4.putColorMultiplier(var10.vertexColorMultiplier[1], var10.vertexColorMultiplier[1], var10.vertexColorMultiplier[1], 3);
               var4.putColorMultiplier(var10.vertexColorMultiplier[2], var10.vertexColorMultiplier[2], var10.vertexColorMultiplier[2], 2);
               var4.putColorMultiplier(var10.vertexColorMultiplier[3], var10.vertexColorMultiplier[3], var10.vertexColorMultiplier[3], 1);
            }
         } else {
            int var21;
            if (var20 != -1) {
               var21 = var20;
            } else {
               var21 = var7.colorMultiplier(var1, var3, var19.getTintIndex());
            }

            if (EntityRenderer.anaglyphEnable) {
               var21 = TextureUtil.anaglyphColor(var21);
            }

            float var22 = (var21 >> 16 & 0xFF) / 255.0F;
            float var23 = (var21 >> 8 & 0xFF) / 255.0F;
            float var24 = (var21 & 0xFF) / 255.0F;
            if (aki) {
               var4.d(var22, var23, var24, var10.vertexColorMultiplier[0], 4);
               var4.d(var22, var23, var24, var10.vertexColorMultiplier[1], 3);
               var4.d(var22, var23, var24, var10.vertexColorMultiplier[2], 2);
               var4.d(var22, var23, var24, var10.vertexColorMultiplier[3], 1);
            } else {
               var4.putColorMultiplier(
                  var10.vertexColorMultiplier[0] * var22, var10.vertexColorMultiplier[0] * var23, var10.vertexColorMultiplier[0] * var24, 4
               );
               var4.putColorMultiplier(
                  var10.vertexColorMultiplier[1] * var22, var10.vertexColorMultiplier[1] * var23, var10.vertexColorMultiplier[1] * var24, 3
               );
               var4.putColorMultiplier(
                  var10.vertexColorMultiplier[2] * var22, var10.vertexColorMultiplier[2] * var23, var10.vertexColorMultiplier[2] * var24, 2
               );
               var4.putColorMultiplier(
                  var10.vertexColorMultiplier[3] * var22, var10.vertexColorMultiplier[3] * var23, var10.vertexColorMultiplier[3] * var24, 1
               );
            }
         }

         var4.putPosition(var11, var13, var15);
      }
   }

   private void fillQuadBounds(Block var1, int[] var2, EnumFacing var3, float[] var4, BitSet var5) {
      float var6 = 32.0F;
      float var7 = 32.0F;
      float var8 = 32.0F;
      float var9 = -32.0F;
      float var10 = -32.0F;
      float var11 = -32.0F;
      int var12 = var2.length / 4;

      for (int var13 = 0; var13 < 4; var13++) {
         float var14 = Float.intBitsToFloat(var2[var13 * var12]);
         float var15 = Float.intBitsToFloat(var2[var13 * var12 + 1]);
         float var16 = Float.intBitsToFloat(var2[var13 * var12 + 2]);
         var6 = Math.min(var6, var14);
         var7 = Math.min(var7, var15);
         var8 = Math.min(var8, var16);
         var9 = Math.max(var9, var14);
         var10 = Math.max(var10, var15);
         var11 = Math.max(var11, var16);
      }

      if (var4 != null) {
         var4[EnumFacing.WEST.getIndex()] = var6;
         var4[EnumFacing.EAST.getIndex()] = var9;
         var4[EnumFacing.DOWN.getIndex()] = var7;
         var4[EnumFacing.UP.getIndex()] = var10;
         var4[EnumFacing.NORTH.getIndex()] = var8;
         var4[EnumFacing.SOUTH.getIndex()] = var11;
         int var17 = EnumFacing.VALUES.length;
         var4[EnumFacing.WEST.getIndex() + var17] = 1.0F - var6;
         var4[EnumFacing.EAST.getIndex() + var17] = 1.0F - var9;
         var4[EnumFacing.DOWN.getIndex() + var17] = 1.0F - var7;
         var4[EnumFacing.UP.getIndex() + var17] = 1.0F - var10;
         var4[EnumFacing.NORTH.getIndex() + var17] = 1.0F - var8;
         var4[EnumFacing.SOUTH.getIndex() + var17] = 1.0F - var11;
      }

      float var18 = 1.0E-4F;
      float var19 = 0.9999F;
      switch (var3) {
         case DOWN:
            var5.set(1, var6 >= 1.0E-4F || var8 >= 1.0E-4F || var9 <= 0.9999F || var11 <= 0.9999F);
            var5.set(0, (var7 < 1.0E-4F || var1.isFullCube()) && var7 == var10);
            break;
         case UP:
            var5.set(1, var6 >= 1.0E-4F || var8 >= 1.0E-4F || var9 <= 0.9999F || var11 <= 0.9999F);
            var5.set(0, (var10 > 0.9999F || var1.isFullCube()) && var7 == var10);
            break;
         case NORTH:
            var5.set(1, var6 >= 1.0E-4F || var7 >= 1.0E-4F || var9 <= 0.9999F || var10 <= 0.9999F);
            var5.set(0, (var8 < 1.0E-4F || var1.isFullCube()) && var8 == var11);
            break;
         case SOUTH:
            var5.set(1, var6 >= 1.0E-4F || var7 >= 1.0E-4F || var9 <= 0.9999F || var10 <= 0.9999F);
            var5.set(0, (var11 > 0.9999F || var1.isFullCube()) && var8 == var11);
            break;
         case WEST:
            var5.set(1, var7 >= 1.0E-4F || var8 >= 1.0E-4F || var10 <= 0.9999F || var11 <= 0.9999F);
            var5.set(0, (var6 < 1.0E-4F || var1.isFullCube()) && var6 == var9);
            break;
         case EAST:
            var5.set(1, var7 >= 1.0E-4F || var8 >= 1.0E-4F || var10 <= 0.9999F || var11 <= 0.9999F);
            var5.set(0, (var9 > 0.9999F || var1.isFullCube()) && var6 == var9);
      }
   }

   private void a(
      IBlockAccess var1, IBlockState var2, BlockPos var3, EnumFacing var4, int var5, boolean var6, WorldRenderer var7, List<BakedQuad> var8, cvc var9
   ) {
      Block var10 = var2.getBlock();
      BitSet var11 = var9.aLA();
      double var12 = var3.getX();
      double var14 = var3.getY();
      double var16 = var3.getZ();
      Block.EnumOffsetType var18 = var10.getOffsetType();
      if (var18 != Block.EnumOffsetType.NONE) {
         int var19 = var3.getX();
         int var20 = var3.getZ();
         long var21 = var19 * 3129871L ^ var20 * 116129781L;
         var21 = var21 * var21 * 42317861L + var21 * 11L;
         var12 += ((float)(var21 >> 16 & 15L) / 15.0F - 0.5) * 0.5;
         var16 += ((float)(var21 >> 24 & 15L) / 15.0F - 0.5) * 0.5;
         if (var18 == Block.EnumOffsetType.XYZ) {
            var14 += ((float)(var21 >> 20 & 15L) / 15.0F - 1.0) * 0.2;
         }
      }

      for (BakedQuad var27 : var8) {
         if (var6) {
            this.fillQuadBounds(var10, var27.getVertexData(), var27.getFace(), null, var11);
            var5 = var11.get(0) ? var10.getMixedBrightnessForBlock(var1, var3.offset(var27.getFace())) : var10.getMixedBrightnessForBlock(var1, var3);
         }

         if (var27.TP().isEmissive) {
            var5 |= 240;
         }

         if (var7.isColorDisabled()) {
            var7.addVertexData(var27.TU());
         } else {
            var7.addVertexData(var27.getVertexData());
         }

         var7.b(var27.TP());
         var7.putBrightness4(var5, var5, var5, var5);
         int var29 = cnj.a(var27, var2, var1, var3, var9);
         if (var27.hasTintIndex() || var29 != -1) {
            int var22;
            if (var29 != -1) {
               var22 = var29;
            } else {
               var22 = var10.colorMultiplier(var1, var3, var27.getTintIndex());
            }

            if (EntityRenderer.anaglyphEnable) {
               var22 = TextureUtil.anaglyphColor(var22);
            }

            float var23 = (var22 >> 16 & 0xFF) / 255.0F;
            float var24 = (var22 >> 8 & 0xFF) / 255.0F;
            float var25 = (var22 & 0xFF) / 255.0F;
            var7.putColorMultiplier(var23, var24, var25, 4);
            var7.putColorMultiplier(var23, var24, var25, 3);
            var7.putColorMultiplier(var23, var24, var25, 2);
            var7.putColorMultiplier(var23, var24, var25, 1);
         }

         var7.putPosition(var12, var14, var16);
      }
   }

   public void renderModelBrightnessColor(IBakedModel var1, float var2, float var3, float var4, float var5) {
      for (EnumFacing var9 : EnumFacing.VALUES) {
         this.renderModelBrightnessColorQuads(var2, var3, var4, var5, var1.getFaceQuads(var9));
      }

      this.renderModelBrightnessColorQuads(var2, var3, var4, var5, var1.getGeneralQuads());
   }

   public void renderModelBrightness(IBakedModel var1, IBlockState var2, float var3, boolean var4) {
      Block var5 = var2.getBlock();
      var5.setBlockBoundsForItemRender();
      GlStateManager.rotate(90.0F, 0.0F, 1.0F, 0.0F);
      int var6 = var5.getRenderColor(var5.getStateForEntityRender(var2));
      if (EntityRenderer.anaglyphEnable) {
         var6 = TextureUtil.anaglyphColor(var6);
      }

      float var7 = (var6 >> 16 & 0xFF) / 255.0F;
      float var8 = (var6 >> 8 & 0xFF) / 255.0F;
      float var9 = (var6 & 0xFF) / 255.0F;
      if (!var4) {
         GlStateManager.color(var3, var3, var3, 1.0F);
      }

      this.renderModelBrightnessColor(var1, var3, var7, var8, var9);
   }

   private void renderModelBrightnessColorQuads(float var1, float var2, float var3, float var4, List<BakedQuad> var5) {
      Tessellator var6 = Tessellator.getInstance();
      WorldRenderer var7 = var6.getWorldRenderer();

      for (BakedQuad var9 : var5) {
         var7.begin(7, DefaultVertexFormats.aqy);
         var7.addVertexData(var9.getVertexData());
         var7.b(var9.TP());
         if (var9.hasTintIndex()) {
            var7.putColorRGB_F4(var2 * var1, var3 * var1, var4 * var1);
         } else {
            var7.putColorRGB_F4(var1, var1, var1);
         }

         Vec3i var10 = var9.getFace().getDirectionVec();
         var7.putNormal(var10.getX(), var10.getY(), var10.getZ());
         var6.draw();
      }
   }

   public static float dr(float var0) {
      return var0 == 0.2F ? akh : var0;
   }

   public static void QU() {
      akh = 1.0F - cak.awx() * 0.8F;
      aki = cak.axp() && cwl.aMX();
   }

   private void a(IBlockAccess var1, IBakedModel var2, IBlockState var3, BlockPos var4, WorldRenderer var5, boolean var6, long var7, cvc var9, boolean var10) {
      if (var9.aLK()) {
         for (EnumWorldBlockLayer var14 : akj) {
            cuf var15 = var9.k(var14);
            if (var15.size() > 0) {
               RegionRenderCacheBuilder var16 = var9.UC();
               if (var16 != null) {
                  WorldRenderer var17 = var16.getWorldRendererByLayer(var14);
                  if (!var17.TI()) {
                     var17.begin(7, DefaultVertexFormats.aqx);
                     var17.setTranslation(var5.TJ(), var5.TK(), var5.TL());
                  }

                  for (int var18 = 0; var18 < var15.size(); var18++) {
                     BakedQuad var19 = var15.jI(var18);
                     List var20 = var15.e(var19);
                     IBlockState var21 = var15.iD(var18);
                     if (var19.Ud() != null) {
                        var15.a(var19.Ud(), var21);
                     }

                     var9.c(var21, var4);
                     if (var10) {
                        this.a(var1, var21, var4, var17, var20, var9);
                     } else {
                        int var22 = var21.getBlock().getMixedBrightnessForBlock(var1, var4.offset(var19.getFace()));
                        this.a(var1, var21, var4, var19.getFace(), var22, false, var17, var20, var9);
                     }
                  }
               }

               var15.clear();
            }
         }
      }

      if (cak.awV() && !var9.aLC() && cmx.a(var1, var3, var4)) {
         IBakedModel var23 = cmx.aIh();
         IBlockState var24 = cmx.aIi();
         this.renderModel(var1, var23, var24, var4, var5, var6);
      }
   }

   public static class AmbientOcclusionFace {
      private final float[] vertexColorMultiplier = new float[4];
      private final int[] vertexBrightness = new int[4];

      public AmbientOcclusionFace() {
         this(null);
      }

      public AmbientOcclusionFace(BlockModelRenderer var1) {
      }

      public void QV() {
         short var1 = 240;
         this.vertexBrightness[0] = this.vertexBrightness[0] | var1;
         this.vertexBrightness[1] = this.vertexBrightness[1] | var1;
         this.vertexBrightness[2] = this.vertexBrightness[2] | var1;
         this.vertexBrightness[3] = this.vertexBrightness[3] | var1;
         this.vertexColorMultiplier[0] = 1.0F;
         this.vertexColorMultiplier[1] = 1.0F;
         this.vertexColorMultiplier[2] = 1.0F;
         this.vertexColorMultiplier[3] = 1.0F;
      }

      public void updateVertexBrightness(IBlockAccess var1, Block var2, BlockPos var3, EnumFacing var4, float[] var5, BitSet var6) {
         BlockPos var7 = var6.get(0) ? var3.offset(var4) : var3;
         BlockModelRenderer.EnumNeighborInfo var8 = BlockModelRenderer.EnumNeighborInfo.getNeighbourInfo(var4);
         BlockPos var9 = var7.offset(var8.field_178276_g[0]);
         BlockPos var10 = var7.offset(var8.field_178276_g[1]);
         BlockPos var11 = var7.offset(var8.field_178276_g[2]);
         BlockPos var12 = var7.offset(var8.field_178276_g[3]);
         int var13 = var2.getMixedBrightnessForBlock(var1, var9);
         int var14 = var2.getMixedBrightnessForBlock(var1, var10);
         int var15 = var2.getMixedBrightnessForBlock(var1, var11);
         int var16 = var2.getMixedBrightnessForBlock(var1, var12);
         float var17 = BlockModelRenderer.dr(var1.getBlockState(var9).getBlock().getAmbientOcclusionLightValue());
         float var18 = BlockModelRenderer.dr(var1.getBlockState(var10).getBlock().getAmbientOcclusionLightValue());
         float var19 = BlockModelRenderer.dr(var1.getBlockState(var11).getBlock().getAmbientOcclusionLightValue());
         float var20 = BlockModelRenderer.dr(var1.getBlockState(var12).getBlock().getAmbientOcclusionLightValue());
         boolean var21 = var1.getBlockState(var9.offset(var4)).getBlock().isTranslucent();
         boolean var22 = var1.getBlockState(var10.offset(var4)).getBlock().isTranslucent();
         boolean var23 = var1.getBlockState(var11.offset(var4)).getBlock().isTranslucent();
         boolean var24 = var1.getBlockState(var12.offset(var4)).getBlock().isTranslucent();
         float var25;
         int var26;
         if (!var23 && !var21) {
            var25 = var17;
            var26 = var13;
         } else {
            BlockPos var27 = var9.offset(var8.field_178276_g[2]);
            var25 = BlockModelRenderer.dr(var1.getBlockState(var27).getBlock().getAmbientOcclusionLightValue());
            var26 = var2.getMixedBrightnessForBlock(var1, var27);
         }

         float var28;
         int var60;
         if (!var24 && !var21) {
            var28 = var17;
            var60 = var13;
         } else {
            BlockPos var29 = var9.offset(var8.field_178276_g[3]);
            var28 = BlockModelRenderer.dr(var1.getBlockState(var29).getBlock().getAmbientOcclusionLightValue());
            var60 = var2.getMixedBrightnessForBlock(var1, var29);
         }

         float var30;
         int var61;
         if (!var23 && !var22) {
            var30 = var18;
            var61 = var14;
         } else {
            BlockPos var31 = var10.offset(var8.field_178276_g[2]);
            var30 = BlockModelRenderer.dr(var1.getBlockState(var31).getBlock().getAmbientOcclusionLightValue());
            var61 = var2.getMixedBrightnessForBlock(var1, var31);
         }

         float var32;
         int var62;
         if (!var24 && !var22) {
            var32 = var18;
            var62 = var14;
         } else {
            BlockPos var33 = var10.offset(var8.field_178276_g[3]);
            var32 = BlockModelRenderer.dr(var1.getBlockState(var33).getBlock().getAmbientOcclusionLightValue());
            var62 = var2.getMixedBrightnessForBlock(var1, var33);
         }

         int var63 = var2.getMixedBrightnessForBlock(var1, var3);
         if (var6.get(0) || !var1.getBlockState(var3.offset(var4)).getBlock().isOpaqueCube()) {
            var63 = var2.getMixedBrightnessForBlock(var1, var3.offset(var4));
         }

         float var34 = var6.get(0)
            ? var1.getBlockState(var7).getBlock().getAmbientOcclusionLightValue()
            : var1.getBlockState(var3).getBlock().getAmbientOcclusionLightValue();
         var34 = BlockModelRenderer.dr(var34);
         BlockModelRenderer.VertexTranslations var35 = BlockModelRenderer.VertexTranslations.getVertexTranslations(var4);
         if (var6.get(1) && var8.field_178289_i) {
            float var65 = (var20 + var17 + var28 + var34) * 0.25F;
            float var66 = (var19 + var17 + var25 + var34) * 0.25F;
            float var67 = (var19 + var18 + var30 + var34) * 0.25F;
            float var68 = (var20 + var18 + var32 + var34) * 0.25F;
            float var40 = var5[var8.field_178286_j[0].field_178229_m] * var5[var8.field_178286_j[1].field_178229_m];
            float var41 = var5[var8.field_178286_j[2].field_178229_m] * var5[var8.field_178286_j[3].field_178229_m];
            float var42 = var5[var8.field_178286_j[4].field_178229_m] * var5[var8.field_178286_j[5].field_178229_m];
            float var43 = var5[var8.field_178286_j[6].field_178229_m] * var5[var8.field_178286_j[7].field_178229_m];
            float var44 = var5[var8.field_178287_k[0].field_178229_m] * var5[var8.field_178287_k[1].field_178229_m];
            float var45 = var5[var8.field_178287_k[2].field_178229_m] * var5[var8.field_178287_k[3].field_178229_m];
            float var46 = var5[var8.field_178287_k[4].field_178229_m] * var5[var8.field_178287_k[5].field_178229_m];
            float var47 = var5[var8.field_178287_k[6].field_178229_m] * var5[var8.field_178287_k[7].field_178229_m];
            float var48 = var5[var8.field_178284_l[0].field_178229_m] * var5[var8.field_178284_l[1].field_178229_m];
            float var49 = var5[var8.field_178284_l[2].field_178229_m] * var5[var8.field_178284_l[3].field_178229_m];
            float var50 = var5[var8.field_178284_l[4].field_178229_m] * var5[var8.field_178284_l[5].field_178229_m];
            float var51 = var5[var8.field_178284_l[6].field_178229_m] * var5[var8.field_178284_l[7].field_178229_m];
            float var52 = var5[var8.field_178285_m[0].field_178229_m] * var5[var8.field_178285_m[1].field_178229_m];
            float var53 = var5[var8.field_178285_m[2].field_178229_m] * var5[var8.field_178285_m[3].field_178229_m];
            float var54 = var5[var8.field_178285_m[4].field_178229_m] * var5[var8.field_178285_m[5].field_178229_m];
            float var55 = var5[var8.field_178285_m[6].field_178229_m] * var5[var8.field_178285_m[7].field_178229_m];
            this.vertexColorMultiplier[var35.field_178191_g] = var65 * var40 + var66 * var41 + var67 * var42 + var68 * var43;
            this.vertexColorMultiplier[var35.field_178200_h] = var65 * var44 + var66 * var45 + var67 * var46 + var68 * var47;
            this.vertexColorMultiplier[var35.field_178201_i] = var65 * var48 + var66 * var49 + var67 * var50 + var68 * var51;
            this.vertexColorMultiplier[var35.field_178198_j] = var65 * var52 + var66 * var53 + var67 * var54 + var68 * var55;
            int var56 = this.getAoBrightness(var16, var13, var60, var63);
            int var57 = this.getAoBrightness(var15, var13, var26, var63);
            int var58 = this.getAoBrightness(var15, var14, var61, var63);
            int var59 = this.getAoBrightness(var16, var14, var62, var63);
            this.vertexBrightness[var35.field_178191_g] = this.getVertexBrightness(var56, var57, var58, var59, var40, var41, var42, var43);
            this.vertexBrightness[var35.field_178200_h] = this.getVertexBrightness(var56, var57, var58, var59, var44, var45, var46, var47);
            this.vertexBrightness[var35.field_178201_i] = this.getVertexBrightness(var56, var57, var58, var59, var48, var49, var50, var51);
            this.vertexBrightness[var35.field_178198_j] = this.getVertexBrightness(var56, var57, var58, var59, var52, var53, var54, var55);
         } else {
            float var36 = (var20 + var17 + var28 + var34) * 0.25F;
            float var37 = (var19 + var17 + var25 + var34) * 0.25F;
            float var38 = (var19 + var18 + var30 + var34) * 0.25F;
            float var39 = (var20 + var18 + var32 + var34) * 0.25F;
            this.vertexBrightness[var35.field_178191_g] = this.getAoBrightness(var16, var13, var60, var63);
            this.vertexBrightness[var35.field_178200_h] = this.getAoBrightness(var15, var13, var26, var63);
            this.vertexBrightness[var35.field_178201_i] = this.getAoBrightness(var15, var14, var61, var63);
            this.vertexBrightness[var35.field_178198_j] = this.getAoBrightness(var16, var14, var62, var63);
            this.vertexColorMultiplier[var35.field_178191_g] = var36;
            this.vertexColorMultiplier[var35.field_178200_h] = var37;
            this.vertexColorMultiplier[var35.field_178201_i] = var38;
            this.vertexColorMultiplier[var35.field_178198_j] = var39;
         }
      }

      private int getAoBrightness(int var1, int var2, int var3, int var4) {
         if (var1 == 0) {
            var1 = var4;
         }

         if (var2 == 0) {
            var2 = var4;
         }

         if (var3 == 0) {
            var3 = var4;
         }

         return var1 + var2 + var3 + var4 >> 2 & 16711935;
      }

      private int getVertexBrightness(int var1, int var2, int var3, int var4, float var5, float var6, float var7, float var8) {
         int var9 = (int)((var1 >> 16 & 0xFF) * var5 + (var2 >> 16 & 0xFF) * var6 + (var3 >> 16 & 0xFF) * var7 + (var4 >> 16 & 0xFF) * var8) & 0xFF;
         int var10 = (int)((var1 & 0xFF) * var5 + (var2 & 0xFF) * var6 + (var3 & 0xFF) * var7 + (var4 & 0xFF) * var8) & 0xFF;
         return var9 << 16 | var10;
      }
   }

   public enum EnumNeighborInfo {
      DOWN(
         new EnumFacing[]{EnumFacing.WEST, EnumFacing.EAST, EnumFacing.NORTH, EnumFacing.SOUTH},
         0.5F,
         false,
         new BlockModelRenderer.Orientation[0],
         new BlockModelRenderer.Orientation[0],
         new BlockModelRenderer.Orientation[0],
         new BlockModelRenderer.Orientation[0]
      ),
      UP(
         new EnumFacing[]{EnumFacing.EAST, EnumFacing.WEST, EnumFacing.NORTH, EnumFacing.SOUTH},
         1.0F,
         false,
         new BlockModelRenderer.Orientation[0],
         new BlockModelRenderer.Orientation[0],
         new BlockModelRenderer.Orientation[0],
         new BlockModelRenderer.Orientation[0]
      ),
      NORTH(
         new EnumFacing[]{EnumFacing.UP, EnumFacing.DOWN, EnumFacing.EAST, EnumFacing.WEST},
         0.8F,
         true,
         new BlockModelRenderer.Orientation[]{
            BlockModelRenderer.Orientation.UP,
            BlockModelRenderer.Orientation.FLIP_WEST,
            BlockModelRenderer.Orientation.UP,
            BlockModelRenderer.Orientation.WEST,
            BlockModelRenderer.Orientation.FLIP_UP,
            BlockModelRenderer.Orientation.WEST,
            BlockModelRenderer.Orientation.FLIP_UP,
            BlockModelRenderer.Orientation.FLIP_WEST
         },
         new BlockModelRenderer.Orientation[]{
            BlockModelRenderer.Orientation.UP,
            BlockModelRenderer.Orientation.FLIP_EAST,
            BlockModelRenderer.Orientation.UP,
            BlockModelRenderer.Orientation.EAST,
            BlockModelRenderer.Orientation.FLIP_UP,
            BlockModelRenderer.Orientation.EAST,
            BlockModelRenderer.Orientation.FLIP_UP,
            BlockModelRenderer.Orientation.FLIP_EAST
         },
         new BlockModelRenderer.Orientation[]{
            BlockModelRenderer.Orientation.DOWN,
            BlockModelRenderer.Orientation.FLIP_EAST,
            BlockModelRenderer.Orientation.DOWN,
            BlockModelRenderer.Orientation.EAST,
            BlockModelRenderer.Orientation.FLIP_DOWN,
            BlockModelRenderer.Orientation.EAST,
            BlockModelRenderer.Orientation.FLIP_DOWN,
            BlockModelRenderer.Orientation.FLIP_EAST
         },
         new BlockModelRenderer.Orientation[]{
            BlockModelRenderer.Orientation.DOWN,
            BlockModelRenderer.Orientation.FLIP_WEST,
            BlockModelRenderer.Orientation.DOWN,
            BlockModelRenderer.Orientation.WEST,
            BlockModelRenderer.Orientation.FLIP_DOWN,
            BlockModelRenderer.Orientation.WEST,
            BlockModelRenderer.Orientation.FLIP_DOWN,
            BlockModelRenderer.Orientation.FLIP_WEST
         }
      ),
      SOUTH(
         new EnumFacing[]{EnumFacing.WEST, EnumFacing.EAST, EnumFacing.DOWN, EnumFacing.UP},
         0.8F,
         true,
         new BlockModelRenderer.Orientation[]{
            BlockModelRenderer.Orientation.UP,
            BlockModelRenderer.Orientation.FLIP_WEST,
            BlockModelRenderer.Orientation.FLIP_UP,
            BlockModelRenderer.Orientation.FLIP_WEST,
            BlockModelRenderer.Orientation.FLIP_UP,
            BlockModelRenderer.Orientation.WEST,
            BlockModelRenderer.Orientation.UP,
            BlockModelRenderer.Orientation.WEST
         },
         new BlockModelRenderer.Orientation[]{
            BlockModelRenderer.Orientation.DOWN,
            BlockModelRenderer.Orientation.FLIP_WEST,
            BlockModelRenderer.Orientation.FLIP_DOWN,
            BlockModelRenderer.Orientation.FLIP_WEST,
            BlockModelRenderer.Orientation.FLIP_DOWN,
            BlockModelRenderer.Orientation.WEST,
            BlockModelRenderer.Orientation.DOWN,
            BlockModelRenderer.Orientation.WEST
         },
         new BlockModelRenderer.Orientation[]{
            BlockModelRenderer.Orientation.DOWN,
            BlockModelRenderer.Orientation.FLIP_EAST,
            BlockModelRenderer.Orientation.FLIP_DOWN,
            BlockModelRenderer.Orientation.FLIP_EAST,
            BlockModelRenderer.Orientation.FLIP_DOWN,
            BlockModelRenderer.Orientation.EAST,
            BlockModelRenderer.Orientation.DOWN,
            BlockModelRenderer.Orientation.EAST
         },
         new BlockModelRenderer.Orientation[]{
            BlockModelRenderer.Orientation.UP,
            BlockModelRenderer.Orientation.FLIP_EAST,
            BlockModelRenderer.Orientation.FLIP_UP,
            BlockModelRenderer.Orientation.FLIP_EAST,
            BlockModelRenderer.Orientation.FLIP_UP,
            BlockModelRenderer.Orientation.EAST,
            BlockModelRenderer.Orientation.UP,
            BlockModelRenderer.Orientation.EAST
         }
      ),
      WEST(
         new EnumFacing[]{EnumFacing.UP, EnumFacing.DOWN, EnumFacing.NORTH, EnumFacing.SOUTH},
         0.6F,
         true,
         new BlockModelRenderer.Orientation[]{
            BlockModelRenderer.Orientation.UP,
            BlockModelRenderer.Orientation.SOUTH,
            BlockModelRenderer.Orientation.UP,
            BlockModelRenderer.Orientation.FLIP_SOUTH,
            BlockModelRenderer.Orientation.FLIP_UP,
            BlockModelRenderer.Orientation.FLIP_SOUTH,
            BlockModelRenderer.Orientation.FLIP_UP,
            BlockModelRenderer.Orientation.SOUTH
         },
         new BlockModelRenderer.Orientation[]{
            BlockModelRenderer.Orientation.UP,
            BlockModelRenderer.Orientation.NORTH,
            BlockModelRenderer.Orientation.UP,
            BlockModelRenderer.Orientation.FLIP_NORTH,
            BlockModelRenderer.Orientation.FLIP_UP,
            BlockModelRenderer.Orientation.FLIP_NORTH,
            BlockModelRenderer.Orientation.FLIP_UP,
            BlockModelRenderer.Orientation.NORTH
         },
         new BlockModelRenderer.Orientation[]{
            BlockModelRenderer.Orientation.DOWN,
            BlockModelRenderer.Orientation.NORTH,
            BlockModelRenderer.Orientation.DOWN,
            BlockModelRenderer.Orientation.FLIP_NORTH,
            BlockModelRenderer.Orientation.FLIP_DOWN,
            BlockModelRenderer.Orientation.FLIP_NORTH,
            BlockModelRenderer.Orientation.FLIP_DOWN,
            BlockModelRenderer.Orientation.NORTH
         },
         new BlockModelRenderer.Orientation[]{
            BlockModelRenderer.Orientation.DOWN,
            BlockModelRenderer.Orientation.SOUTH,
            BlockModelRenderer.Orientation.DOWN,
            BlockModelRenderer.Orientation.FLIP_SOUTH,
            BlockModelRenderer.Orientation.FLIP_DOWN,
            BlockModelRenderer.Orientation.FLIP_SOUTH,
            BlockModelRenderer.Orientation.FLIP_DOWN,
            BlockModelRenderer.Orientation.SOUTH
         }
      ),
      EAST(
         new EnumFacing[]{EnumFacing.DOWN, EnumFacing.UP, EnumFacing.NORTH, EnumFacing.SOUTH},
         0.6F,
         true,
         new BlockModelRenderer.Orientation[]{
            BlockModelRenderer.Orientation.FLIP_DOWN,
            BlockModelRenderer.Orientation.SOUTH,
            BlockModelRenderer.Orientation.FLIP_DOWN,
            BlockModelRenderer.Orientation.FLIP_SOUTH,
            BlockModelRenderer.Orientation.DOWN,
            BlockModelRenderer.Orientation.FLIP_SOUTH,
            BlockModelRenderer.Orientation.DOWN,
            BlockModelRenderer.Orientation.SOUTH
         },
         new BlockModelRenderer.Orientation[]{
            BlockModelRenderer.Orientation.FLIP_DOWN,
            BlockModelRenderer.Orientation.NORTH,
            BlockModelRenderer.Orientation.FLIP_DOWN,
            BlockModelRenderer.Orientation.FLIP_NORTH,
            BlockModelRenderer.Orientation.DOWN,
            BlockModelRenderer.Orientation.FLIP_NORTH,
            BlockModelRenderer.Orientation.DOWN,
            BlockModelRenderer.Orientation.NORTH
         },
         new BlockModelRenderer.Orientation[]{
            BlockModelRenderer.Orientation.FLIP_UP,
            BlockModelRenderer.Orientation.NORTH,
            BlockModelRenderer.Orientation.FLIP_UP,
            BlockModelRenderer.Orientation.FLIP_NORTH,
            BlockModelRenderer.Orientation.UP,
            BlockModelRenderer.Orientation.FLIP_NORTH,
            BlockModelRenderer.Orientation.UP,
            BlockModelRenderer.Orientation.NORTH
         },
         new BlockModelRenderer.Orientation[]{
            BlockModelRenderer.Orientation.FLIP_UP,
            BlockModelRenderer.Orientation.SOUTH,
            BlockModelRenderer.Orientation.FLIP_UP,
            BlockModelRenderer.Orientation.FLIP_SOUTH,
            BlockModelRenderer.Orientation.UP,
            BlockModelRenderer.Orientation.FLIP_SOUTH,
            BlockModelRenderer.Orientation.UP,
            BlockModelRenderer.Orientation.SOUTH
         }
      );

      private final EnumFacing[] field_178276_g;
      private final float field_178288_h;
      private final boolean field_178289_i;
      private final BlockModelRenderer.Orientation[] field_178286_j;
      private final BlockModelRenderer.Orientation[] field_178287_k;
      private final BlockModelRenderer.Orientation[] field_178284_l;
      private final BlockModelRenderer.Orientation[] field_178285_m;
      private static final BlockModelRenderer.EnumNeighborInfo[] VALUES = new BlockModelRenderer.EnumNeighborInfo[6];

      EnumNeighborInfo(
         EnumFacing[] var3,
         float var4,
         boolean var5,
         BlockModelRenderer.Orientation[] var6,
         BlockModelRenderer.Orientation[] var7,
         BlockModelRenderer.Orientation[] var8,
         BlockModelRenderer.Orientation[] var9
      ) {
         this.field_178276_g = var3;
         this.field_178288_h = var4;
         this.field_178289_i = var5;
         this.field_178286_j = var6;
         this.field_178287_k = var7;
         this.field_178284_l = var8;
         this.field_178285_m = var9;
      }

      public static BlockModelRenderer.EnumNeighborInfo getNeighbourInfo(EnumFacing var0) {
         return VALUES[var0.getIndex()];
      }

      static {
         VALUES[EnumFacing.DOWN.getIndex()] = DOWN;
         VALUES[EnumFacing.UP.getIndex()] = UP;
         VALUES[EnumFacing.NORTH.getIndex()] = NORTH;
         VALUES[EnumFacing.SOUTH.getIndex()] = SOUTH;
         VALUES[EnumFacing.WEST.getIndex()] = WEST;
         VALUES[EnumFacing.EAST.getIndex()] = EAST;
      }
   }

   public enum Orientation {
      DOWN(EnumFacing.DOWN, false),
      UP(EnumFacing.UP, false),
      NORTH(EnumFacing.NORTH, false),
      SOUTH(EnumFacing.SOUTH, false),
      WEST(EnumFacing.WEST, false),
      EAST(EnumFacing.EAST, false),
      FLIP_DOWN(EnumFacing.DOWN, true),
      FLIP_UP(EnumFacing.UP, true),
      FLIP_NORTH(EnumFacing.NORTH, true),
      FLIP_SOUTH(EnumFacing.SOUTH, true),
      FLIP_WEST(EnumFacing.WEST, true),
      FLIP_EAST(EnumFacing.EAST, true);

      private final int field_178229_m;

      Orientation(EnumFacing var3, boolean var4) {
         this.field_178229_m = var3.getIndex() + (var4 ? EnumFacing.values().length : 0);
      }
   }

   enum VertexTranslations {
      DOWN(0, 1, 2, 3),
      UP(2, 3, 0, 1),
      NORTH(3, 0, 1, 2),
      SOUTH(0, 1, 2, 3),
      WEST(3, 0, 1, 2),
      EAST(1, 2, 3, 0);

      private final int field_178191_g;
      private final int field_178200_h;
      private final int field_178201_i;
      private final int field_178198_j;
      private static final BlockModelRenderer.VertexTranslations[] VALUES = new BlockModelRenderer.VertexTranslations[6];

      VertexTranslations(int var3, int var4, int var5, int var6) {
         this.field_178191_g = var3;
         this.field_178200_h = var4;
         this.field_178201_i = var5;
         this.field_178198_j = var6;
      }

      public static BlockModelRenderer.VertexTranslations getVertexTranslations(EnumFacing var0) {
         return VALUES[var0.getIndex()];
      }

      static {
         VALUES[EnumFacing.DOWN.getIndex()] = DOWN;
         VALUES[EnumFacing.UP.getIndex()] = UP;
         VALUES[EnumFacing.NORTH.getIndex()] = NORTH;
         VALUES[EnumFacing.SOUTH.getIndex()] = SOUTH;
         VALUES[EnumFacing.WEST.getIndex()] = WEST;
         VALUES[EnumFacing.EAST.getIndex()] = EAST;
      }
   }
}
