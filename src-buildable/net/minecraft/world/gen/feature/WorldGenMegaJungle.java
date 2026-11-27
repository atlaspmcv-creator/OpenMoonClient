package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.BlockVine;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class WorldGenMegaJungle extends WorldGenHugeTrees {
   public WorldGenMegaJungle(boolean var1, int var2, int var3, IBlockState var4, IBlockState var5) {
      super(var1, var2, var3, var4, var5);
   }

   @Override
   public boolean generate(World var1, Random var2, BlockPos var3) {
      int var4 = this.func_150533_a(var2);
      if (!this.func_175929_a(var1, var2, var3, var4)) {
         return false;
      }

      this.func_175930_c(var1, var3.up(var4), 2);

      for (int var5 = var3.getY() + var4 - 2 - var2.nextInt(4); var5 > var3.getY() + var4 / 2; var5 -= 2 + var2.nextInt(4)) {
         float var6 = var2.nextFloat() * (float) Math.PI * 2.0F;
         int var7 = var3.getX() + (int)(0.5F + MathHelper.cos(var6) * 4.0F);
         int var8 = var3.getZ() + (int)(0.5F + MathHelper.eS(var6) * 4.0F);

         for (int var9 = 0; var9 < 5; var9++) {
            var7 = var3.getX() + (int)(1.5F + MathHelper.cos(var6) * var9);
            var8 = var3.getZ() + (int)(1.5F + MathHelper.eS(var6) * var9);
            this.setBlockAndNotifyAdequately(var1, new BlockPos(var7, var5 - 3 + var9 / 2, var8), this.woodMetadata);
         }

         int var16 = 1 + var2.nextInt(2);

         for (int var10 = var5 - var16; var10 <= var5; var10++) {
            int var11 = var10 - var5;
            this.func_175928_b(var1, new BlockPos(var7, var10, var8), 1 - var11);
         }
      }

      for (int var12 = 0; var12 < var4; var12++) {
         BlockPos var13 = var3.up(var12);
         if (this.func_150523_a(var1.getBlockState(var13).getBlock())) {
            this.setBlockAndNotifyAdequately(var1, var13, this.woodMetadata);
            if (var12 > 0) {
               this.func_181632_a(var1, var2, var13.west(), BlockVine.EAST);
               this.func_181632_a(var1, var2, var13.north(), BlockVine.SOUTH);
            }
         }

         if (var12 < var4 - 1) {
            BlockPos var14 = var13.east();
            if (this.func_150523_a(var1.getBlockState(var14).getBlock())) {
               this.setBlockAndNotifyAdequately(var1, var14, this.woodMetadata);
               if (var12 > 0) {
                  this.func_181632_a(var1, var2, var14.east(), BlockVine.WEST);
                  this.func_181632_a(var1, var2, var14.north(), BlockVine.SOUTH);
               }
            }

            BlockPos var15 = var13.south().east();
            if (this.func_150523_a(var1.getBlockState(var15).getBlock())) {
               this.setBlockAndNotifyAdequately(var1, var15, this.woodMetadata);
               if (var12 > 0) {
                  this.func_181632_a(var1, var2, var15.east(), BlockVine.WEST);
                  this.func_181632_a(var1, var2, var15.south(), BlockVine.NORTH);
               }
            }

            BlockPos var17 = var13.south();
            if (this.func_150523_a(var1.getBlockState(var17).getBlock())) {
               this.setBlockAndNotifyAdequately(var1, var17, this.woodMetadata);
               if (var12 > 0) {
                  this.func_181632_a(var1, var2, var17.west(), BlockVine.EAST);
                  this.func_181632_a(var1, var2, var17.south(), BlockVine.NORTH);
               }
            }
         }
      }

      return true;
   }

   private void func_181632_a(World var1, Random var2, BlockPos var3, PropertyBool var4) {
      if (var2.nextInt(3) > 0 && var1.ar(var3)) {
         this.setBlockAndNotifyAdequately(var1, var3, Blocks.vine.getDefaultState().withProperty(var4, Boolean.TRUE));
      }
   }

   private void func_175930_c(World var1, BlockPos var2, int var3) {
      byte var4 = 2;

      for (int var5 = -var4; var5 <= 0; var5++) {
         this.func_175925_a(var1, var2.up(var5), var3 + 1 - var5);
      }
   }
}
