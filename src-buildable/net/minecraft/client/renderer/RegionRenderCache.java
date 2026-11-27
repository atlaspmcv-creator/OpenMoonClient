package net.minecraft.client.renderer;

import java.util.ArrayDeque;
import java.util.Arrays;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3i;
import net.minecraft.world.ChunkCache;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;

public class RegionRenderCache extends ChunkCache {
   private static final IBlockState DEFAULT_STATE = Blocks.air.getDefaultState();
   private final BlockPos position;
   private final int[] combinedLights;
   private final IBlockState[] blockStates;
   private static final ArrayDeque<int[]> amu = new ArrayDeque<>();
   private static final ArrayDeque<IBlockState[]> amv = new ArrayDeque<>();
   private static final int amw = cak.D(Runtime.getRuntime().availableProcessors(), 1, 32);

   public RegionRenderCache(World var1, BlockPos var2, BlockPos var3, int var4) {
      super(var1, var2, var3, var4);
      this.position = var2.subtract(new Vec3i(var4, var4, var4));
      short var5 = 8000;
      this.combinedLights = dn(8000);
      Arrays.fill(this.combinedLights, -1);
      this.blockStates = do(8000);
   }

   @Override
   public TileEntity getTileEntity(BlockPos var1) {
      int var2 = (var1.getX() >> 4) - this.chunkX;
      int var3 = (var1.getZ() >> 4) - this.chunkZ;
      return this.chunkArray[var2][var3].getTileEntity(var1, Chunk.EnumCreateEntityType.QUEUED);
   }

   @Override
   public int getCombinedLight(BlockPos var1, int var2) {
      int var3 = this.getPositionIndex(var1);
      int var4 = this.combinedLights[var3];
      if (var4 == -1) {
         var4 = super.getCombinedLight(var1, var2);
         if (cak.axI() && !this.getBlockState(var1).getBlock().isOpaqueCube()) {
            var4 = cnx.a(var1, var4);
         }

         this.combinedLights[var3] = var4;
      }

      return var4;
   }

   @Override
   public IBlockState getBlockState(BlockPos var1) {
      int var2 = this.getPositionIndex(var1);
      IBlockState var3 = this.blockStates[var2];
      if (var3 == null) {
         var3 = this.s(var1);
         this.blockStates[var2] = var3;
      }

      return var3;
   }

   private IBlockState s(BlockPos var1) {
      return super.getBlockState(var1);
   }

   private int getPositionIndex(BlockPos var1) {
      int var2 = var1.getX() - this.position.getX();
      int var3 = var1.getY() - this.position.getY();
      int var4 = var1.getZ() - this.position.getZ();
      return var2 * 400 + var4 * 20 + var3;
   }

   public void SB() {
      a(this.combinedLights);
      a(this.blockStates);
   }

   private static int[] dn(int var0) {
      synchronized (amu) {
         int[] var2 = amu.pollLast();
         if (var2 == null || var2.length < var0) {
            var2 = new int[var0];
         }

         return var2;
      }
   }

   public static void a(int[] var0) {
      synchronized (amu) {
         if (amu.size() < amw) {
            amu.add(var0);
         }
      }
   }

   private static IBlockState[] do(int var0) {
      synchronized (amv) {
         IBlockState[] var2 = amv.pollLast();
         if (var2 != null && var2.length >= var0) {
            Arrays.fill(var2, null);
         } else {
            var2 = new IBlockState[var0];
         }

         return var2;
      }
   }

   public static void a(IBlockState[] var0) {
      synchronized (amv) {
         if (amv.size() < amw) {
            amv.add(var0);
         }
      }
   }
}
