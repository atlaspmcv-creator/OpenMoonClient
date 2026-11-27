package net.minecraft.client.renderer.block.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;

public class BakedQuad implements cmt {
   protected int[] vertexData;
   protected final int tintIndex;
   protected EnumFacing face;
   protected TextureAtlasSprite sprite;
   private int[] vertexDataSingle = null;
   private cui quadBounds;
   private boolean quadEmissiveChecked;
   private BakedQuad quadEmissive;

   public BakedQuad(int[] var1, int var2, EnumFacing var3, TextureAtlasSprite var4) {
      this.vertexData = var1;
      this.tintIndex = var2;
      this.face = var3;
      this.sprite = var4;
      this.TV();
   }

   public BakedQuad(int[] var1, int var2, EnumFacing var3) {
      this.vertexData = var1;
      this.tintIndex = var2;
      this.face = var3;
      this.TV();
   }

   public TextureAtlasSprite TP() {
      if (this.sprite == null) {
         this.sprite = c(this.getVertexData());
      }

      return this.sprite;
   }

   public int[] getVertexData() {
      this.TV();
      return this.vertexData;
   }

   public boolean hasTintIndex() {
      return this.tintIndex != -1;
   }

   public int getTintIndex() {
      return this.tintIndex;
   }

   public EnumFacing getFace() {
      if (this.face == null) {
         this.face = FaceBakery.getFacingFromVertexData(this.getVertexData());
      }

      return this.face;
   }

   public int[] TU() {
      if (this.vertexDataSingle == null) {
         this.vertexDataSingle = a(this.getVertexData(), this.TP());
      }

      return this.vertexDataSingle;
   }

   private static int[] a(int[] var0, TextureAtlasSprite var1) {
      int[] var2 = (int[])var0.clone();
      int var3 = var2.length / 4;

      for (int var4 = 0; var4 < 4; var4++) {
         int var5 = var4 * var3;
         float var6 = Float.intBitsToFloat(var2[var5 + 4]);
         float var7 = Float.intBitsToFloat(var2[var5 + 4 + 1]);
         float var8 = var1.dM(var6);
         float var9 = var1.dN(var7);
         var2[var5 + 4] = Float.floatToRawIntBits(var8);
         var2[var5 + 4 + 1] = Float.floatToRawIntBits(var9);
      }

      return var2;
   }

   private static TextureAtlasSprite c(int[] var0) {
      float var1 = 1.0F;
      float var2 = 1.0F;
      float var3 = 0.0F;
      float var4 = 0.0F;
      int var5 = var0.length / 4;

      for (int var6 = 0; var6 < 4; var6++) {
         int var7 = var6 * var5;
         float var8 = Float.intBitsToFloat(var0[var7 + 4]);
         float var9 = Float.intBitsToFloat(var0[var7 + 4 + 1]);
         var1 = Math.min(var1, var8);
         var2 = Math.min(var2, var9);
         var3 = Math.max(var3, var8);
         var4 = Math.max(var4, var9);
      }

      float var10 = (var1 + var3) / 2.0F;
      float var11 = (var2 + var4) / 2.0F;
      return Minecraft.getMinecraft().getTextureMapBlocks().g(var10, var11);
   }

   protected void TV() {
      if (cak.axp()) {
         if (this.vertexData.length == 28) {
            this.vertexData = d(this.vertexData);
         }
      } else if (this.vertexData.length == 56) {
         this.vertexData = e(this.vertexData);
      }
   }

   private static int[] d(int[] var0) {
      int var1 = var0.length / 4;
      int var2 = var1 * 2;
      int[] var3 = new int[var2 * 4];

      for (int var4 = 0; var4 < 4; var4++) {
         System.arraycopy(var0, var4 * var1, var3, var4 * var2, var1);
      }

      return var3;
   }

   private static int[] e(int[] var0) {
      int var1 = var0.length / 4;
      int var2 = var1 / 2;
      int[] var3 = new int[var2 * 4];

      for (int var4 = 0; var4 < 4; var4++) {
         System.arraycopy(var0, var4 * var1, var3, var4 * var2, var2);
      }

      return var3;
   }

   public cui TW() {
      if (this.quadBounds == null) {
         this.quadBounds = new cui(this.getVertexData());
      }

      return this.quadBounds;
   }

   public float TX() {
      cui var1 = this.TW();
      return (var1.aLa() + var1.aKX()) / 2.0F;
   }

   public double TY() {
      cui var1 = this.TW();
      return (var1.aLb() + var1.aKY()) / 2.0F;
   }

   public double TZ() {
      cui var1 = this.TW();
      return (var1.aLc() + var1.aKZ()) / 2.0F;
   }

   public boolean Ua() {
      cui var1 = this.TW();
      return var1.x(this.face);
   }

   public boolean Ub() {
      cui var1 = this.TW();
      return var1.y(this.face);
   }

   public boolean Uc() {
      return this.Ub() && this.Ua();
   }

   public BakedQuad Ud() {
      if (!this.quadEmissiveChecked) {
         if (this.quadEmissive == null && this.sprite != null && this.sprite.spriteEmissive != null) {
            this.quadEmissive = new BreakingFour(this, this.sprite.spriteEmissive);
         }

         this.quadEmissiveChecked = true;
      }

      return this.quadEmissive;
   }

   @Override
   public String toString() {
      return "vertex: " + this.vertexData.length / 7 + ", tint: " + this.tintIndex + ", facing: " + this.face + ", sprite: " + this.sprite;
   }

   @Override
   public void a(cms var1) {
   }
}
