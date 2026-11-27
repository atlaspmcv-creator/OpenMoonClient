import java.util.Iterator;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;

public class Iterator3d implements Iterator<BlockPos> {
   private final IteratorAxis bem;
   private final BlockPosM ben = new BlockPosM(0, 0, 0);
   private int beo = 0;
   private final int bep;
   private final int beq;
   private final int ber;
   private static final int bes = 0;
   private static final int bet = 1;
   private static final int beu = 2;

   public Iterator3d(BlockPos pos, BlockPos pos2, int value, int value2) {
      boolean flag = pos.getX() > pos2.getX();
      boolean flag2 = pos.getY() > pos2.getY();
      boolean flag3 = pos.getZ() > pos2.getZ();
      pos = this.reverseCoord(pos, flag, flag2, flag3);
      pos2 = this.reverseCoord(pos2, flag, flag2, flag3);
      this.bep = flag ? -1 : 1;
      this.beq = flag2 ? -1 : 1;
      this.ber = flag3 ? -1 : 1;
      Vec3 vec = new Vec3(pos2.getX() - pos.getX(), pos2.getY() - pos.getY(), pos2.getZ() - pos.getZ());
      Vec3 vec2 = vec.normalize();
      Vec3 vec3 = new Vec3(1.0, 0.0, 0.0);
      double doubleValue = vec2.dotProduct(vec3);
      double doubleValue2 = Math.abs(doubleValue);
      Vec3 vec4 = new Vec3(0.0, 1.0, 0.0);
      double doubleValue3 = vec2.dotProduct(vec4);
      double doubleValue4 = Math.abs(doubleValue3);
      Vec3 vec5 = new Vec3(0.0, 0.0, 1.0);
      double doubleValue5 = vec2.dotProduct(vec5);
      double doubleValue6 = Math.abs(doubleValue5);
      if (doubleValue6 >= doubleValue4 && doubleValue6 >= doubleValue2) {
         this.beo = 2;
         BlockPos pos3 = new BlockPos(pos.getZ(), pos.getY() - value, pos.getX() - value2);
         BlockPos pos4 = new BlockPos(pos2.getZ(), pos.getY() + value + 1, pos.getX() + value2 + 1);
         int value3 = pos2.getZ() - pos.getZ();
         double doubleValue7 = (double)(pos2.getY() - pos.getY()) / value3;
         double doubleValue8 = (double)(pos2.getX() - pos.getX()) / value3;
         this.bem = new IteratorAxis(pos3, pos4, doubleValue7, doubleValue8);
      } else if (doubleValue4 >= doubleValue2 && doubleValue4 >= doubleValue6) {
         this.beo = 1;
         BlockPos pos5 = new BlockPos(pos.getY(), pos.getX() - value, pos.getZ() - value2);
         BlockPos pos6 = new BlockPos(pos2.getY(), pos.getX() + value + 1, pos.getZ() + value2 + 1);
         int value4 = pos2.getY() - pos.getY();
         double doubleValue9 = (double)(pos2.getX() - pos.getX()) / value4;
         double doubleValue10 = (double)(pos2.getZ() - pos.getZ()) / value4;
         this.bem = new IteratorAxis(pos5, pos6, doubleValue9, doubleValue10);
      } else {
         this.beo = 0;
         BlockPos pos7 = new BlockPos(pos.getX(), pos.getY() - value, pos.getZ() - value2);
         BlockPos pos8 = new BlockPos(pos2.getX(), pos.getY() + value + 1, pos.getZ() + value2 + 1);
         int value5 = pos2.getX() - pos.getX();
         double doubleValue11 = (double)(pos2.getY() - pos.getY()) / value5;
         double doubleValue12 = (double)(pos2.getZ() - pos.getZ()) / value5;
         this.bem = new IteratorAxis(pos7, pos8, doubleValue11, doubleValue12);
      }
   }

   private BlockPos reverseCoord(BlockPos pos, boolean flag, boolean flag2, boolean flag3) {
      if (flag) {
         pos = new BlockPos(-pos.getX(), pos.getY(), pos.getZ());
      }

      if (flag2) {
         pos = new BlockPos(pos.getX(), -pos.getY(), pos.getZ());
      }

      if (flag3) {
         pos = new BlockPos(pos.getX(), pos.getY(), -pos.getZ());
      }

      return pos;
   }

   @Override
   public boolean hasNext() {
      return this.bem.hasNext();
   }

   public BlockPos next() {
      BlockPos pos = this.bem.next();
      switch (this.beo) {
         case 1:
            this.ben.setXyz(pos.getY() * this.bep, pos.getX() * this.beq, pos.getZ() * this.ber);
            return this.ben;
         case 2:
            this.ben.setXyz(pos.getZ() * this.bep, pos.getY() * this.beq, pos.getX() * this.ber);
            return this.ben;
         default:
            this.ben.setXyz(pos.getX() * this.bep, pos.getY() * this.beq, pos.getZ() * this.ber);
            return this.ben;
      }
   }

   @Override
   public void remove() {
      throw new RuntimeException("Not supported");
   }

   public static void main(String[] textArray) {
      BlockPos pos = new BlockPos(10, 20, 30);
      BlockPos pos2 = new BlockPos(30, 40, 20);
      Iterator3d iterator3d = new Iterator3d(pos, pos2, 1, 1);

      while (iterator3d.hasNext()) {
         BlockPos pos3 = iterator3d.next();
         System.out.println(pos3 + "");
      }
   }
}
