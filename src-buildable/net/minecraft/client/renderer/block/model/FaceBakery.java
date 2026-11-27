package net.minecraft.client.renderer.block.model;

import java.util.Objects;
import net.minecraft.client.renderer.EnumFaceDirection;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.ModelRotation;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3i;
import org.lwjgl.util.vector.d;
import org.lwjgl.util.vector.l;
import org.lwjgl.util.vector.m;

public class FaceBakery {
   private static final float SCALE_ROTATION_22_5 = 1.0F / (float)Math.cos((float) (Math.PI / 8)) - 1.0F;
   private static final float SCALE_ROTATION_GENERAL = 1.0F / (float)Math.cos(Math.PI / 4) - 1.0F;

   public BakedQuad a(
      l var1, l var2, BlockPartFace var3, TextureAtlasSprite var4, EnumFacing var5, ModelRotation var6, BlockPartRotation var7, boolean var8, boolean var9
   ) {
      return this.a(var1, var2, var3, var4, var5, (cmq)var6, var7, var8, var9);
   }

   public BakedQuad a(
      l var1, l var2, BlockPartFace var3, TextureAtlasSprite var4, EnumFacing var5, cmq var6, BlockPartRotation var7, boolean var8, boolean var9
   ) {
      int[] var10 = this.a(var3, var4, var5, this.c(var1, var2), var6, var7, var8, var9);
      EnumFacing var11 = getFacingFromVertexData(var10);
      if (var8) {
         this.lockUv(var10, var11, var3.blockFaceUV, var4);
      }

      if (var7 == null) {
         this.applyFacing(var10, var11);
      }

      return new BakedQuad(var10, var3.tintIndex, var11);
   }

   private int[] a(BlockPartFace var1, TextureAtlasSprite var2, EnumFacing var3, float[] var4, cmq var5, BlockPartRotation var6, boolean var7, boolean var8) {
      byte var9 = 28;
      if (cak.axp()) {
         var9 = 56;
      }

      int[] var10 = new int[var9];

      for (int var11 = 0; var11 < 4; var11++) {
         this.a(var10, var11, var3, var1, var4, var2, var5, var6, var7, var8);
      }

      return var10;
   }

   private int getFaceShadeColor(EnumFacing var1) {
      float var2 = getFaceBrightness(var1);
      int var3 = MathHelper.H((int)(var2 * 255.0F), 0, 255);
      return 0xFF000000 | var3 << 16 | var3 << 8 | var3;
   }

   public static float getFaceBrightness(EnumFacing var0) {
      switch (var0) {
         case DOWN:
            if (cak.axp()) {
               return cwl.bnr;
            }

            return 0.5F;
         case NORTH:
         case SOUTH:
            if (cak.axp()) {
               return cwl.bnt;
            }

            return 0.8F;
         case WEST:
         case EAST:
            if (cak.axp()) {
               return cwl.bns;
            }

            return 0.6F;
         default:
            return 1.0F;
      }
   }

   private float[] c(l var1, l var2) {
      float[] var3 = new float[EnumFacing.values().length];
      var3[EnumFaceDirection.Constants.WEST_INDEX] = var1.x / 16.0F;
      var3[EnumFaceDirection.Constants.DOWN_INDEX] = var1.y / 16.0F;
      var3[EnumFaceDirection.Constants.NORTH_INDEX] = var1.z / 16.0F;
      var3[EnumFaceDirection.Constants.EAST_INDEX] = var2.x / 16.0F;
      var3[EnumFaceDirection.Constants.UP_INDEX] = var2.y / 16.0F;
      var3[EnumFaceDirection.Constants.SOUTH_INDEX] = var2.z / 16.0F;
      return var3;
   }

   private void a(
      int[] var1,
      int var2,
      EnumFacing var3,
      BlockPartFace var4,
      float[] var5,
      TextureAtlasSprite var6,
      cmq var7,
      BlockPartRotation var8,
      boolean var9,
      boolean var10
   ) {
      EnumFacing var11 = var7.rotate(var3);
      int var12 = var10 ? this.getFaceShadeColor(var11) : -1;
      EnumFaceDirection.VertexInformation var13 = EnumFaceDirection.getFacing(var3).getVertexInformation(var2);
      l var14 = new l(var5[var13.xIndex], var5[var13.yIndex], var5[var13.zIndex]);
      this.a(var14, var8);
      int var15 = this.a(var14, var3, var2, var7, var9);
      cue.e(var14);
      this.a(var1, var15, var2, var14, var12, var6, var4.blockFaceUV);
   }

   private void a(int[] var1, int var2, int var3, l var4, int var5, TextureAtlasSprite var6, BlockFaceUV var7) {
      int var8 = var1.length / 4;
      int var9 = var2 * var8;
      var1[var9] = Float.floatToRawIntBits(var4.x);
      var1[var9 + 1] = Float.floatToRawIntBits(var4.y);
      var1[var9 + 2] = Float.floatToRawIntBits(var4.z);
      var1[var9 + 3] = var5;
      var1[var9 + 4] = Float.floatToRawIntBits(var6.getInterpolatedU(var7.func_178348_a(var3) * 0.999 + var7.func_178348_a((var3 + 2) % 4) * 0.001));
      var1[var9 + 4 + 1] = Float.floatToRawIntBits(var6.getInterpolatedV(var7.func_178346_b(var3) * 0.999 + var7.func_178346_b((var3 + 2) % 4) * 0.001));
   }

   private void a(l var1, BlockPartRotation var2) {
      if (var2 != null) {
         d var3 = this.Ug();
         l var4 = new l(0.0F, 0.0F, 0.0F);
         switch (var2.axis) {
            case X:
               d.a(var2.angle * (float) (Math.PI / 180.0), new l(1.0F, 0.0F, 0.0F), var3, var3);
               var4.x(0.0F, 1.0F, 1.0F);
               break;
            case Y:
               d.a(var2.angle * (float) (Math.PI / 180.0), new l(0.0F, 1.0F, 0.0F), var3, var3);
               var4.x(1.0F, 0.0F, 1.0F);
               break;
            case Z:
               d.a(var2.angle * (float) (Math.PI / 180.0), new l(0.0F, 0.0F, 1.0F), var3, var3);
               var4.x(1.0F, 1.0F, 0.0F);
         }

         if (var2.rescale) {
            if (Math.abs(var2.angle) == 22.5F) {
               var4.fE(SCALE_ROTATION_22_5);
            } else {
               var4.fE(SCALE_ROTATION_GENERAL);
            }

            l.a(var4, new l(1.0F, 1.0F, 1.0F), var4);
         } else {
            var4.x(1.0F, 1.0F, 1.0F);
         }

         this.a(var1, new l(var2.origin), var3, var4);
      }
   }

   public int a(l var1, EnumFacing var2, int var3, ModelRotation var4, boolean var5) {
      return this.a(var1, var2, var3, var4, var5);
   }

   public int a(l var1, EnumFacing var2, int var3, cmq var4, boolean var5) {
      if (var4 == ModelRotation.X0_Y0) {
         return var3;
      }

      this.a(var1, new l(0.5F, 0.5F, 0.5F), ((ModelRotation)var4).getMatrix4d(), new l(1.0F, 1.0F, 1.0F));
      return var4.rotate(var2, var3);
   }

   private void a(l var1, l var2, d var3, l var4) {
      m var5 = new m(var1.x - var2.x, var1.y - var2.y, var1.z - var2.z, 1.0F);
      d.a(var3, var5, var5);
      var5.x = var5.x * var4.x;
      var5.y = var5.y * var4.y;
      var5.z = var5.z * var4.z;
      var1.x(var5.x + var2.x, var5.y + var2.y, var5.z + var2.z);
   }

   private d Ug() {
      d var1 = new d();
      var1.aUe();
      return var1;
   }

   public static EnumFacing getFacingFromVertexData(int[] var0) {
      int var1 = var0.length / 4;
      int var2 = var1 * 2;
      int var3 = var1 * 3;
      l var4 = new l(Float.intBitsToFloat(var0[0]), Float.intBitsToFloat(var0[1]), Float.intBitsToFloat(var0[2]));
      l var5 = new l(Float.intBitsToFloat(var0[var1]), Float.intBitsToFloat(var0[var1 + 1]), Float.intBitsToFloat(var0[var1 + 2]));
      l var6 = new l(Float.intBitsToFloat(var0[var2]), Float.intBitsToFloat(var0[var2 + 1]), Float.intBitsToFloat(var0[var2 + 2]));
      l var7 = new l();
      l var8 = new l();
      l var9 = new l();
      l.b(var4, var5, var7);
      l.b(var6, var5, var8);
      l.c(var8, var7, var9);
      float var10 = (float)Math.sqrt(var9.x * var9.x + var9.y * var9.y + var9.z * var9.z);
      var9.x /= var10;
      var9.y /= var10;
      var9.z /= var10;
      EnumFacing var11 = null;
      float var12 = 0.0F;

      for (EnumFacing var16 : EnumFacing.values()) {
         Vec3i var17 = var16.getDirectionVec();
         l var18 = new l(var17.getX(), var17.getY(), var17.getZ());
         float var19 = l.a(var9, var18);
         if (var19 >= 0.0F && var19 > var12) {
            var12 = var19;
            var11 = var16;
         }
      }

      return Objects.requireNonNullElse(var11, EnumFacing.UP);
   }

   public void lockUv(int[] var1, EnumFacing var2, BlockFaceUV var3, TextureAtlasSprite var4) {
      for (int var5 = 0; var5 < 4; var5++) {
         this.lockVertexUv(var5, var1, var2, var3, var4);
      }
   }

   private void applyFacing(int[] var1, EnumFacing var2) {
      int[] var3 = new int[var1.length];
      System.arraycopy(var1, 0, var3, 0, var1.length);
      float[] var4 = new float[EnumFacing.values().length];
      var4[EnumFaceDirection.Constants.WEST_INDEX] = 999.0F;
      var4[EnumFaceDirection.Constants.DOWN_INDEX] = 999.0F;
      var4[EnumFaceDirection.Constants.NORTH_INDEX] = 999.0F;
      var4[EnumFaceDirection.Constants.EAST_INDEX] = -999.0F;
      var4[EnumFaceDirection.Constants.UP_INDEX] = -999.0F;
      var4[EnumFaceDirection.Constants.SOUTH_INDEX] = -999.0F;
      int var5 = var1.length / 4;

      for (int var6 = 0; var6 < 4; var6++) {
         int var7 = var5 * var6;
         float var8 = Float.intBitsToFloat(var3[var7]);
         float var9 = Float.intBitsToFloat(var3[var7 + 1]);
         float var10 = Float.intBitsToFloat(var3[var7 + 2]);
         if (var8 < var4[EnumFaceDirection.Constants.WEST_INDEX]) {
            var4[EnumFaceDirection.Constants.WEST_INDEX] = var8;
         }

         if (var9 < var4[EnumFaceDirection.Constants.DOWN_INDEX]) {
            var4[EnumFaceDirection.Constants.DOWN_INDEX] = var9;
         }

         if (var10 < var4[EnumFaceDirection.Constants.NORTH_INDEX]) {
            var4[EnumFaceDirection.Constants.NORTH_INDEX] = var10;
         }

         if (var8 > var4[EnumFaceDirection.Constants.EAST_INDEX]) {
            var4[EnumFaceDirection.Constants.EAST_INDEX] = var8;
         }

         if (var9 > var4[EnumFaceDirection.Constants.UP_INDEX]) {
            var4[EnumFaceDirection.Constants.UP_INDEX] = var9;
         }

         if (var10 > var4[EnumFaceDirection.Constants.SOUTH_INDEX]) {
            var4[EnumFaceDirection.Constants.SOUTH_INDEX] = var10;
         }
      }

      EnumFaceDirection var18 = EnumFaceDirection.getFacing(var2);

      for (int var19 = 0; var19 < 4; var19++) {
         int var20 = var5 * var19;
         EnumFaceDirection.VertexInformation var21 = var18.getVertexInformation(var19);
         float var22 = var4[var21.xIndex];
         float var11 = var4[var21.yIndex];
         float var12 = var4[var21.zIndex];
         var1[var20] = Float.floatToRawIntBits(var22);
         var1[var20 + 1] = Float.floatToRawIntBits(var11);
         var1[var20 + 2] = Float.floatToRawIntBits(var12);

         for (int var13 = 0; var13 < 4; var13++) {
            int var14 = var5 * var13;
            float var15 = Float.intBitsToFloat(var3[var14]);
            float var16 = Float.intBitsToFloat(var3[var14 + 1]);
            float var17 = Float.intBitsToFloat(var3[var14 + 2]);
            if (MathHelper.epsilonEquals(var22, var15) && MathHelper.epsilonEquals(var11, var16) && MathHelper.epsilonEquals(var12, var17)) {
               var1[var20 + 4] = var3[var14 + 4];
               var1[var20 + 4 + 1] = var3[var14 + 4 + 1];
            }
         }
      }
   }

   private void lockVertexUv(int var1, int[] var2, EnumFacing var3, BlockFaceUV var4, TextureAtlasSprite var5) {
      int var6 = var2.length / 4;
      int var7 = var6 * var1;
      float var8 = Float.intBitsToFloat(var2[var7]);
      float var9 = Float.intBitsToFloat(var2[var7 + 1]);
      float var10 = Float.intBitsToFloat(var2[var7 + 2]);
      if (var8 < -0.1F || var8 >= 1.1F) {
         var8 -= MathHelper.floor_float(var8);
      }

      if (var9 < -0.1F || var9 >= 1.1F) {
         var9 -= MathHelper.floor_float(var9);
      }

      if (var10 < -0.1F || var10 >= 1.1F) {
         var10 -= MathHelper.floor_float(var10);
      }

      float var11 = 0.0F;
      float var12 = 0.0F;
      switch (var3) {
         case DOWN:
            var11 = var8 * 16.0F;
            var12 = (1.0F - var10) * 16.0F;
            break;
         case NORTH:
            var11 = (1.0F - var8) * 16.0F;
            var12 = (1.0F - var9) * 16.0F;
            break;
         case SOUTH:
            var11 = var8 * 16.0F;
            var12 = (1.0F - var9) * 16.0F;
            break;
         case WEST:
            var11 = var10 * 16.0F;
            var12 = (1.0F - var9) * 16.0F;
            break;
         case EAST:
            var11 = (1.0F - var10) * 16.0F;
            var12 = (1.0F - var9) * 16.0F;
            break;
         case UP:
            var11 = var8 * 16.0F;
            var12 = var10 * 16.0F;
      }

      int var13 = var4.func_178345_c(var1) * var6;
      var2[var13 + 4] = Float.floatToRawIntBits(var5.getInterpolatedU(var11));
      var2[var13 + 4 + 1] = Float.floatToRawIntBits(var5.getInterpolatedV(var12));
   }
}
