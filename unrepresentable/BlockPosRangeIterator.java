import com.google.common.collect.AbstractIterator;
import java.util.Objects;
import net.minecraft.util.BlockPos;

class BlockPosRangeIterator extends AbstractIterator<BlockPos> {
   private BlockPos lastReturned;

   BlockPosRangeIterator(<unrepresentable> var1, BlockPos var2, BlockPos var3) {
      super.val$blockpos = var2;
      super.val$blockpos1 = var3;
      Objects.requireNonNull(var1);
      super();
      super.lastReturned = null;
   }

   protected BlockPos azJ() {
      if (super.lastReturned == null) {
         super.lastReturned = super.val$blockpos;
         return super.lastReturned;
      }

      if (super.lastReturned.equals(super.val$blockpos1)) {
         return (BlockPos)this.endOfData();
      }

      int var1 = super.lastReturned.getX();
      int var2 = super.lastReturned.getY();
      int var3 = super.lastReturned.getZ();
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

      super.lastReturned = new BlockPos(var1, var2, var3);
      return super.lastReturned;
   }
}
