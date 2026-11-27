package net.minecraft.block;

import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class BlockAir extends Block {
   private static final Map abX = new IdentityHashMap();

   protected BlockAir() {
      super(Material.air);
   }

   @Override
   public int getRenderType() {
      return -1;
   }

   @Override
   public AxisAlignedBB getCollisionBoundingBox(World var1, BlockPos var2, IBlockState var3) {
      return null;
   }

   @Override
   public boolean isOpaqueCube() {
      return false;
   }

   @Override
   public boolean canCollideCheck(IBlockState var1, boolean var2) {
      return false;
   }

   @Override
   public void dropBlockAsItemWithChance(World var1, BlockPos var2, IBlockState var3, float var4, int var5) {
   }

   @Override
   public boolean isReplaceable(World var1, BlockPos var2) {
      return true;
   }

   public static void a(Block var0, int var1) {
      if (!abX.containsKey(var0)) {
         abX.put(var0, var0.lightOpacity);
      }

      var0.lightOpacity = var1;
   }

   public static void f(Block var0) {
      if (abX.containsKey(var0)) {
         int var1 = (Integer)abX.get(var0);
         a(var0, var1);
      }
   }
}
