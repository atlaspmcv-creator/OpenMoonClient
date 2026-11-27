import com.google.common.collect.AbstractIterator;
import java.util.Objects;
import net.minecraft.util.BlockPos;

class MutableBlockPosRangeIterator extends AbstractIterator<BlockPos.MutableBlockPos> {
   private BlockPos.MutableBlockPos theBlockPos;

   MutableBlockPosRangeIterator(<unrepresentable> var1, BlockPos var2, BlockPos var3) {
      super.val$blockpos = var2;
      super.val$blockpos1 = var3;
      Objects.requireNonNull(var1);
      super();
      super.theBlockPos = null;
   }

   protected BlockPos.MutableBlockPos azK() {
      if (super.theBlockPos == null) {
         super.theBlockPos = new BlockPos.MutableBlockPos(super.val$blockpos.getX(), super.val$blockpos.getY(), super.val$blockpos.getZ());
         return super.theBlockPos;
      }

      if (super.theBlockPos.equals(super.val$blockpos1)) {
         return (BlockPos.MutableBlockPos)this.endOfData();
      }

      int var1 = super.theBlockPos.getX();
      int var2 = super.theBlockPos.getY();
      int var3 = super.theBlockPos.getZ();
      if (var1 < super.val$blockpos1.getX()) {
         var1++;
      } else if (var2 < super.val$blockpos1.getY()) {
         var1 = super.val$blockpos.getX();
         var2++;
      } else if (var3 < super.val$blockpos1.getZ()) {
         var1 = super.val$blockpos.getX();
         var2 = super.val$blockpos.getY();
         var3++;
      }

      super.theBlockPos.x = var1;
      super.theBlockPos.y = var2;
      super.theBlockPos.z = var3;
      return super.theBlockPos;
   }
}
