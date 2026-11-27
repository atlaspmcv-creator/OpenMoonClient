import java.util.Comparator;
import net.minecraft.util.MathHelper;
import net.minecraft.world.ChunkCoordIntPair;

public class ChunkPosComparator implements Comparator<ChunkCoordIntPair> {
   private final int chunkPosX;
   private final int chunkPosZ;
   private final double yawRad;
   private final double pitchNorm;

   public ChunkPosComparator(int value, int value2, double doubleValue, double doubleValue2) {
      this.chunkPosX = value;
      this.chunkPosZ = value2;
      this.yawRad = doubleValue;
      this.pitchNorm = 1.0 - MathHelper.P(Math.abs(doubleValue2) / (Math.PI / 2), 0.0, 1.0);
   }

   public int compare(ChunkCoordIntPair chunkCoordIntPair, ChunkCoordIntPair chunkCoordIntPair2) {
      int value = this.getDistSq(chunkCoordIntPair);
      int value2 = this.getDistSq(chunkCoordIntPair2);
      return value - value2;
   }

   private int getDistSq(ChunkCoordIntPair chunkCoordIntPair) {
      int value = chunkCoordIntPair.chunkXPos - this.chunkPosX;
      int value2 = chunkCoordIntPair.chunkZPos - this.chunkPosZ;
      int value3 = value * value + value2 * value2;
      double doubleValue = MathHelper.O(value2, value);
      double doubleValue2 = Math.abs(doubleValue - this.yawRad);
      if (doubleValue2 > Math.PI) {
         doubleValue2 = (Math.PI * 2) - doubleValue2;
      }

      return (int)(value3 * 1000.0 * this.pitchNorm * doubleValue2 * doubleValue2);
   }
}
