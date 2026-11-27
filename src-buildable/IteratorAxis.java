import java.util.Iterator;
import java.util.NoSuchElementException;
import net.minecraft.util.BlockPos;

public class IteratorAxis implements Iterator<BlockPos> {
   private final double bev;
   private final double bew;
   private final int bex;
   private final int bey;
   private double bez;
   private double yEnd;
   private double zStart;
   private double zEnd;
   private int xNext;
   private double yNext;
   private double zNext;
   private final BlockPosM pos = new BlockPosM(0, 0, 0);
   private boolean hasNext = false;

   public IteratorAxis(BlockPos pos2, BlockPos pos3, double doubleValue, double doubleValue2) {
      this.bev = doubleValue;
      this.bew = doubleValue2;
      this.bex = pos2.getX();
      this.bey = pos3.getX();
      this.bez = pos2.getY();
      this.yEnd = pos3.getY() - 0.5;
      this.zStart = pos2.getZ();
      this.zEnd = pos3.getZ() - 0.5;
      this.xNext = this.bex;
      this.yNext = this.bez;
      this.zNext = this.zStart;
      this.hasNext = this.xNext < this.bey && this.yNext < this.yEnd && this.zNext < this.zEnd;
   }

   @Override
   public boolean hasNext() {
      return this.hasNext;
   }

   public BlockPos next() {
      if (!this.hasNext) {
         throw new NoSuchElementException();
      }

      this.pos.setXyz(this.xNext, this.yNext, this.zNext);
      this.nextPos();
      this.hasNext = this.xNext < this.bey && this.yNext < this.yEnd && this.zNext < this.zEnd;
      return this.pos;
   }

   private void nextPos() {
      this.zNext++;
      if (this.zNext >= this.zEnd) {
         this.zNext = this.zStart;
         this.yNext++;
         if (this.yNext >= this.yEnd) {
            this.yNext = this.bez;
            this.bez = this.bez + this.bev;
            this.yEnd = this.yEnd + this.bev;
            this.yNext = this.bez;
            this.zStart = this.zStart + this.bew;
            this.zEnd = this.zEnd + this.bew;
            this.zNext = this.zStart;
            this.xNext++;
            if (this.xNext >= this.bey) {
            }
         }
      }
   }

   @Override
   public void remove() {
      throw new RuntimeException("Not implemented");
   }

   public static void main(String[] textArray) throws Exception {
      BlockPos pos2 = new BlockPos(-2, 10, 20);
      BlockPos pos3 = new BlockPos(2, 12, 22);
      double doubleValue = -0.5;
      double doubleValue2 = 0.5;
      IteratorAxis iteratorAxis = new IteratorAxis(pos2, pos3, doubleValue, doubleValue2);
      System.out.println("Start: " + pos2 + ", end: " + pos3 + ", yDelta: " + doubleValue + ", zDelta: " + doubleValue2);

      while (iteratorAxis.hasNext()) {
         BlockPos pos4 = iteratorAxis.next();
         System.out.println(pos4 + "");
      }
   }
}
