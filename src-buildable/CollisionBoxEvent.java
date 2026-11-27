import java.util.List;
import lombok.Generated;
import net.minecraft.block.Block;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;

public class CollisionBoxEvent extends Event {
   private Block block;
   private BlockPos.MutableBlockPos pos;
   private List<AxisAlignedBB> collisionBoxes;

   @Generated
   public Block getBlock() {
      return this.block;
   }

   @Generated
   public BlockPos.MutableBlockPos getPos() {
      return this.pos;
   }

   @Generated
   public List<AxisAlignedBB> getCollisionBoxes() {
      return this.collisionBoxes;
   }

   @Generated
   public CollisionBoxEvent setBlock(Block block2) {
      this.block = block2;
      return this;
   }

   @Generated
   public CollisionBoxEvent setPos(BlockPos.MutableBlockPos mutableBlockPos) {
      this.pos = mutableBlockPos;
      return this;
   }

   @Generated
   public CollisionBoxEvent setCollisionBoxes(List<AxisAlignedBB> list) {
      this.collisionBoxes = list;
      return this;
   }

   @Generated
   public CollisionBoxEvent(Block block2, BlockPos.MutableBlockPos mutableBlockPos, List<AxisAlignedBB> list) {
      this.block = block2;
      this.pos = mutableBlockPos;
      this.collisionBoxes = list;
   }
}
