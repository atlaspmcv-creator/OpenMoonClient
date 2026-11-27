import com.google.common.collect.AbstractIterator;
import java.util.Iterator;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3i;

public class BlockPosM extends BlockPos {
   private int posX;
   private int posY;
   private int posZ;
   private final int level;
   private BlockPosM[] facings;
   private boolean needsUpdate;

   public BlockPosM(int value, int value2, int value3) {
      this(value, value2, value3, 0);
   }

   public BlockPosM(double doubleValue, double doubleValue2, double doubleValue3) {
      this(MathHelper.floor_double(doubleValue), MathHelper.floor_double(doubleValue2), MathHelper.floor_double(doubleValue3));
   }

   public BlockPosM(int value, int value2, int value3, int value4) {
      super(0, 0, 0);
      this.posX = value;
      this.posY = value2;
      this.posZ = value3;
      this.level = value4;
   }

   public int getPosX() {
      return this.posX;
   }

   public int getPosY() {
      return this.posY;
   }

   public int getPosZ() {
      return this.posZ;
   }

   public void setXyz(int value, int value2, int value3) {
      this.posX = value;
      this.posY = value2;
      this.posZ = value3;
      this.needsUpdate = true;
   }

   public void setXyz(double doubleValue, double doubleValue2, double doubleValue3) {
      this.setXyz(MathHelper.floor_double(doubleValue), MathHelper.floor_double(doubleValue2), MathHelper.floor_double(doubleValue3));
   }

   public BlockPosM set(Vec3i vec3i) {
      this.setXyz(vec3i.getX(), vec3i.getY(), vec3i.getZ());
      return this;
   }

   public BlockPosM set(int value, int value2, int value3) {
      this.setXyz(value, value2, value3);
      return this;
   }

   public BlockPos offsetMutable(EnumFacing facing) {
      return this.offsetMutableCached(facing);
   }

   public BlockPos offsetMutableCached(EnumFacing facing) {
      if (this.level <= 0) {
         return super.offset(facing, 1);
      }

      if (this.facings == null) {
         this.facings = new BlockPosM[EnumFacing.VALUES.length];
      }

      if (this.needsUpdate) {
         this.update();
      }

      int value = facing.getIndex();
      BlockPosM blockPosM = this.facings[value];
      if (blockPosM == null) {
         int value2 = this.posX + facing.getFrontOffsetX();
         int value3 = this.posY + facing.getFrontOffsetY();
         int value4 = this.posZ + facing.getFrontOffsetZ();
         blockPosM = new BlockPosM(value2, value3, value4, this.level - 1);
         this.facings[value] = blockPosM;
      }

      return blockPosM;
   }

   public BlockPos offsetByCached(EnumFacing facing, int value) {
      return value == 1 ? this.offsetMutableCached(facing) : super.offset(facing, value);
   }

   private void update() {
      for (int value = 0; value < 6; value++) {
         BlockPosM blockPosM = this.facings[value];
         if (blockPosM != null) {
            EnumFacing facing = EnumFacing.VALUES[value];
            int value2 = this.posX + facing.getFrontOffsetX();
            int value3 = this.posY + facing.getFrontOffsetY();
            int value4 = this.posZ + facing.getFrontOffsetZ();
            blockPosM.setXyz(value2, value3, value4);
         }
      }

      this.needsUpdate = false;
   }

   public BlockPos toImmutable() {
      return new BlockPos(this.posX, this.posY, this.posZ);
   }

   public static Iterable getAllInBoxMutable(BlockPos pos, BlockPos pos2) {
      final BlockPos pos3 = new BlockPos(Math.min(pos.getX(), pos2.getX()), Math.min(pos.getY(), pos2.getY()), Math.min(pos.getZ(), pos2.getZ()));
      final BlockPos pos4 = new BlockPos(Math.max(pos.getX(), pos2.getX()), Math.max(pos.getY(), pos2.getY()), Math.max(pos.getZ(), pos2.getZ()));
      return new Iterable() {
         @Override
         public Iterator iterator() {
            return new AbstractIterator() {
               private BlockPosM currentPos = null;

               private BlockPosM nextBlockPos() {
                  if (this.currentPos == null) {
                     this.currentPos = new BlockPosM(pos3.getX(), pos3.getY(), pos3.getZ(), 3);
                     return this.currentPos;
                  }

                  if (this.currentPos.equals(pos4)) {
                     return (BlockPosM)this.endOfData();
                  }

                  int value = this.currentPos.getPosX();
                  int value2 = this.currentPos.getPosY();
                  int value3 = this.currentPos.getPosZ();
                  if (value < pos4.getX()) {
                     value++;
                  } else if (value2 < pos4.getY()) {
                     value = pos3.getX();
                     value2++;
                  } else if (value3 < pos4.getZ()) {
                     value = pos3.getX();
                     value2 = pos3.getY();
                     value3++;
                  }

                  this.currentPos.setXyz(value, value2, value3);
                  return this.currentPos;
               }

               protected Object computeNext() {
                  return this.nextBlockPos();
               }
            };
         }
      };
   }
}
