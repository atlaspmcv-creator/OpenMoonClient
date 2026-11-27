import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.world.biome.BiomeGenBase;

public class RandomTileEntity implements IRandomEntity {
   private TileEntity tileEntity;

   @Override
   public int getId() {
      return OptiFineConfig.getRandom(this.tileEntity.getPos(), this.tileEntity.getBlockMetadata());
   }

   @Override
   public BlockPos getSpawnPosition() {
      return this.tileEntity.getPos();
   }

   @Override
   public String getName() {
      return TileEntityUtils.getTileEntityName(this.tileEntity);
   }

   @Override
   public BiomeGenBase getSpawnBiome() {
      return this.tileEntity.getWorld().getBiomeGenForCoords(this.tileEntity.getPos());
   }

   @Override
   public int getHealth() {
      return -1;
   }

   @Override
   public int getMaxHealth() {
      return -1;
   }

   public TileEntity getTileEntity() {
      return this.tileEntity;
   }

   public void setTileEntity(TileEntity tileEntity2) {
      this.tileEntity = tileEntity2;
   }
}
