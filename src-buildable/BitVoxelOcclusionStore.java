import java.util.Arrays;

public class BitVoxelOcclusionStore implements VoxelOcclusionStore {
   private final int dimension;
   private final byte[] bits;
   private int index;
   private int byteIndex;
   private int bitShift;

   public BitVoxelOcclusionStore(int value) {
      this.dimension = value * 2;
      this.bits = new byte[this.dimension * this.dimension * this.dimension / 4];
   }

   @Override
   public void clear() {
      Arrays.fill(this.bits, (byte)0);
   }

   @Override
   public void markClear(int value, int value2, int value3) {
      this.index = value + value2 * this.dimension + value3 * this.dimension * this.dimension;
      this.byteIndex = this.index / 4;
      this.bitShift = this.index % 4 * 2;
      this.bits[this.byteIndex] = (byte)(this.bits[this.byteIndex] | 1 << this.bitShift);
   }

   @Override
   public void markOccluded(int value, int value2, int value3) {
      this.index = value + value2 * this.dimension + value3 * this.dimension * this.dimension;
      this.byteIndex = this.index / 4;
      this.bitShift = this.index % 4 * 2;
      this.bits[this.byteIndex] = (byte)(this.bits[this.byteIndex] | 1 << this.bitShift + 1);
   }

   @Override
   public int getState(int value, int value2, int value3) {
      this.index = value + value2 * this.dimension + value3 * this.dimension * this.dimension;
      this.byteIndex = this.index / 4;
      this.bitShift = this.index % 4 * 2;
      return this.bits[this.byteIndex] >> this.bitShift & 3;
   }

   @Override
   public void markLastClear() {
      this.bits[this.byteIndex] = (byte)(this.bits[this.byteIndex] | 1 << this.bitShift);
   }

   @Override
   public void markLastOccluded() {
      this.bits[this.byteIndex] = (byte)(this.bits[this.byteIndex] | 1 << this.bitShift + 1);
   }
}
