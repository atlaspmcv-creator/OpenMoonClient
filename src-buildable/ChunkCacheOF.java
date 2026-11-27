import java.util.Arrays;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.ChunkCache;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.BiomeGenBase;

public class ChunkCacheOF implements IBlockAccess {
   private final ChunkCache bbe;
   private final int bbf;
   private final int bbg;
   private final int bbh;
   private final int bbi;
   private final int bbj;
   private final int bbk;
   private final int bbl;
   private int[] combinedLights;
   private IBlockState[] blockStates;
   private final int bbm;
   private final boolean bbn = OptiFineConfig.isDynamicLights();
   private static final ArrayCache bbo = new ArrayCache(int.class, 16);
   private static final ArrayCache bbp = new ArrayCache(IBlockState.class, 16);

   public ChunkCacheOF(ChunkCache chunkCache, BlockPos pos, BlockPos pos2, int value) {
      this.bbe = chunkCache;
      int value2 = pos.getX() - value >> 4;
      int value3 = pos.getY() - value >> 4;
      int value4 = pos.getZ() - value >> 4;
      int value5 = pos2.getX() + value >> 4;
      int value6 = pos2.getY() + value >> 4;
      int value7 = pos2.getZ() + value >> 4;
      this.bbi = value5 - value2 + 1 << 4;
      this.bbj = value6 - value3 + 1 << 4;
      this.bbk = value7 - value4 + 1 << 4;
      this.bbl = this.bbi * this.bbj;
      this.bbm = this.bbi * this.bbj * this.bbk;
      this.bbf = value2 << 4;
      this.bbg = value3 << 4;
      this.bbh = value4 << 4;
   }

   private int getPositionIndex(BlockPos pos) {
      int value = pos.getX() - this.bbf;
      if (value >= 0 && value < this.bbi) {
         int value2 = pos.getY() - this.bbg;
         if (value2 >= 0 && value2 < this.bbj) {
            int value3 = pos.getZ() - this.bbh;
            return value3 >= 0 && value3 < this.bbk ? value3 * this.bbl + value2 * this.bbi + value : -1;
         } else {
            return -1;
         }
      } else {
         return -1;
      }
   }

   public int getCombinedLight(BlockPos pos, int value) {
      int value2 = this.getPositionIndex(pos);
      if (value2 >= 0 && value2 < this.bbm && this.combinedLights != null) {
         int value3 = this.combinedLights[value2];
         if (value3 == -1) {
            value3 = this.getCombinedLightRaw(pos, value);
            this.combinedLights[value2] = value3;
         }

         return value3;
      } else {
         return this.getCombinedLightRaw(pos, value);
      }
   }

   private int getCombinedLightRaw(BlockPos pos, int value) {
      int value2 = this.bbe.getCombinedLight(pos, value);
      if (this.bbn && !this.getBlockState(pos).getBlock().isOpaqueCube()) {
         value2 = DynamicLights.getCombinedLight(pos, value2);
      }

      return value2;
   }

   public IBlockState getBlockState(BlockPos pos) {
      int value = this.getPositionIndex(pos);
      if (value >= 0 && value < this.bbm && this.blockStates != null) {
         IBlockState state = this.blockStates[value];
         if (state == null) {
            state = this.bbe.getBlockState(pos);
            this.blockStates[value] = state;
         }

         return state;
      } else {
         return this.bbe.getBlockState(pos);
      }
   }

   public void renderStart() {
      if (this.combinedLights == null) {
         this.combinedLights = (int[])bbo.allocate(this.bbm);
      }

      Arrays.fill(this.combinedLights, -1);
      if (this.blockStates == null) {
         this.blockStates = (IBlockState[])bbp.allocate(this.bbm);
      }

      Arrays.fill(this.blockStates, null);
   }

   public void renderFinish() {
      bbo.free(this.combinedLights);
      this.combinedLights = null;
      bbp.free(this.blockStates);
      this.blockStates = null;
   }

   public boolean extendedLevelsInChunkCache() {
      return this.bbe.extendedLevelsInChunkCache();
   }

   public BiomeGenBase getBiomeGenForCoords(BlockPos pos) {
      return this.bbe.getBiomeGenForCoords(pos);
   }

   public int getStrongPower(BlockPos pos, EnumFacing facing) {
      return this.bbe.getStrongPower(pos, facing);
   }

   public TileEntity getTileEntity(BlockPos pos) {
      return this.bbe.getTileEntity(pos);
   }

   public WorldType getWorldType() {
      return this.bbe.getWorldType();
   }

   public boolean isAirBlock(BlockPos pos) {
      return this.bbe.isAirBlock(pos);
   }
}
