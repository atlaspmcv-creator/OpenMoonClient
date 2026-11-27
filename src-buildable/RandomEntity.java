import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.BlockPos;
import net.minecraft.world.biome.BiomeGenBase;

public class RandomEntity implements IRandomEntity {
   private Entity entity;

   @Override
   public int getId() {
      UUID uUID = this.entity.getUniqueID();
      long longValue = uUID.getLeastSignificantBits();
      return (int)(longValue & 2147483647L);
   }

   @Override
   public BlockPos getSpawnPosition() {
      return this.entity.getDataWatcher().spawnPosition;
   }

   @Override
   public BiomeGenBase getSpawnBiome() {
      return this.entity.getDataWatcher().spawnBiome;
   }

   @Override
   public String getName() {
      return this.entity.hasCustomName() ? this.entity.getCustomNameTag() : null;
   }

   @Override
   public int getHealth() {
      return this.entity instanceof EntityLiving entityLiving ? (int)entityLiving.getHealth() : 0;
   }

   @Override
   public int getMaxHealth() {
      return this.entity instanceof EntityLiving entityLiving ? (int)entityLiving.getMaxHealth() : 0;
   }

   public Entity getEntity() {
      return this.entity;
   }

   public void setEntity(Entity entity2) {
      this.entity = entity2;
   }
}
