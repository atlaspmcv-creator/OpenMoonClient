import java.util.Arrays;
import java.util.BitSet;
import net.minecraft.client.Minecraft;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;

public class OcclusionTracer {
   private static final Minecraft minecraft = Minecraft.getMinecraft();
   private static final int maskMinX = 1;
   private static final int maskMaxX = 2;
   private static final int maskMinY = 4;
   private static final int maskMaxY = 8;
   private static final int maskMinZ = 16;
   private static final int maskMaxZ = 32;
   private final int size;
   private final double epsilon;
   private final VoxelOcclusionStore store;
   private final BitSet visited = new BitSet();
   private final MutableVector3d[] corners = new MutableVector3d[15];
   private final MutableVector3d samplePoint = new MutableVector3d(0.0, 0.0, 0.0);
   private final int[] origin = new int[3];
   private final boolean[] cornerFlags = new boolean[14];
   private boolean cacheValid = false;
   private final int[] blockedBlock = new int[3];

   public OcclusionTracer(int value) {
      this(value, new BitVoxelOcclusionStore(value), 0.1);
   }

   public OcclusionTracer(int value, VoxelOcclusionStore voxelOcclusionStore, double doubleValue) {
      this.size = value;
      this.store = voxelOcclusionStore;
      this.epsilon = doubleValue;

      for (int value2 = 0; value2 < this.corners.length; value2++) {
         this.corners[value2] = new MutableVector3d(0.0, 0.0, 0.0);
      }
   }

   public boolean isVisible(MutableVector3d mutableVector3d, MutableVector3d mutableVector3d2, MutableVector3d mutableVector3d3) {
      try {
         int value = MathHelper.floor_double(mutableVector3d2.x + this.epsilon);
         int value2 = MathHelper.floor_double(mutableVector3d2.y + this.epsilon);
         int value3 = MathHelper.floor_double(mutableVector3d2.z + this.epsilon);
         int value4 = MathHelper.floor_double(mutableVector3d.x - this.epsilon);
         int value5 = MathHelper.floor_double(mutableVector3d.y - this.epsilon);
         int value6 = MathHelper.floor_double(mutableVector3d.z - this.epsilon);
         this.origin[0] = MathHelper.floor_double(mutableVector3d3.x);
         this.origin[1] = MathHelper.floor_double(mutableVector3d3.y);
         this.origin[2] = MathHelper.floor_double(mutableVector3d3.z);
         OcclusionTracer.AxisRelation axisRelation = OcclusionTracer.AxisRelation.from(value4, value, this.origin[0]);
         OcclusionTracer.AxisRelation axisRelation2 = OcclusionTracer.AxisRelation.from(value5, value2, this.origin[1]);
         OcclusionTracer.AxisRelation axisRelation3 = OcclusionTracer.AxisRelation.from(value6, value3, this.origin[2]);
         if (axisRelation == OcclusionTracer.AxisRelation.INSIDE && axisRelation2 == OcclusionTracer.AxisRelation.INSIDE && axisRelation3 == OcclusionTracer.AxisRelation.INSIDE) {
            return true;
         }

         this.visited.clear();
         int value7 = 0;

         for (int value8 = value4; value8 <= value; value8++) {
            for (int value9 = value5; value9 <= value2; value9++) {
               for (int value10 = value6; value10 <= value3; value10++) {
                  int value11 = this.getOcclusionValue(value8, value9, value10);
                  if (value11 == 1) {
                     return true;
                  }

                  if (value11 != 0) {
                     this.visited.set(value7);
                  }

                  value7++;
               }
            }
         }

         this.cacheValid = false;
         value7 = 0;

         for (int value12 = value4; value12 <= value; value12++) {
            byte byteValue = 0;
            byte byteValue2 = 0;
            byteValue2 = (byte)(byteValue2 | (value12 == value4 ? 1 : 0));
            byteValue2 = (byte)(byteValue2 | (value12 == value ? 2 : 0));
            byteValue = (byte)(byteValue | (value12 == value4 && axisRelation == OcclusionTracer.AxisRelation.POSITIVE ? 1 : 0));
            byteValue = (byte)(byteValue | (value12 == value && axisRelation == OcclusionTracer.AxisRelation.NEGATIVE ? 2 : 0));

            for (int value13 = value5; value13 <= value2; value13++) {
               byte byteValue3 = byteValue2;
               byte byteValue4 = byteValue;
               byteValue3 = (byte)(byteValue3 | (value13 == value5 ? 4 : 0));
               byteValue3 = (byte)(byteValue3 | (value13 == value2 ? 8 : 0));
               byteValue4 = (byte)(byteValue4 | (value13 == value5 && axisRelation2 == OcclusionTracer.AxisRelation.POSITIVE ? 4 : 0));
               byteValue4 = (byte)(byteValue4 | (value13 == value2 && axisRelation2 == OcclusionTracer.AxisRelation.NEGATIVE ? 8 : 0));

               for (int value14 = value6; value14 <= value3; value14++) {
                  byte byteValue5 = byteValue3;
                  byte byteValue6 = byteValue4;
                  byteValue5 = (byte)(byteValue5 | (value14 == value6 ? 16 : 0));
                  byteValue5 = (byte)(byteValue5 | (value14 == value3 ? 32 : 0));
                  byteValue6 = (byte)(byteValue6 | (value14 == value6 && axisRelation3 == OcclusionTracer.AxisRelation.POSITIVE ? 16 : 0));
                  byteValue6 = (byte)(byteValue6 | (value14 == value3 && axisRelation3 == OcclusionTracer.AxisRelation.NEGATIVE ? 32 : 0));
                  if (this.visited.get(value7)) {
                     value7++;
                  } else {
                     if (byteValue6 != 0) {
                        this.samplePoint.set(value12, value13, value14);
                        if (this.isBoxVisible(mutableVector3d3, this.samplePoint, byteValue5, byteValue6)) {
                           return true;
                        }
                     }

                     value7++;
                  }
               }
            }
         }

         return false;
      } catch (Throwable throwable) {
         throwable.printStackTrace();
         return true;
      }
   }

   private boolean isBoxVisible(MutableVector3d mutableVector3d, MutableVector3d mutableVector3d2, byte byteValue, byte byteValue2) {
      int value = 0;
      Arrays.fill(this.cornerFlags, false);
      if ((byteValue2 & 1) == 1) {
         this.cornerFlags[0] = true;
         if ((byteValue & -2) != 0) {
            this.cornerFlags[1] = true;
            this.cornerFlags[4] = true;
            this.cornerFlags[5] = true;
         }

         this.cornerFlags[8] = true;
      }

      if ((byteValue2 & 4) == 4) {
         this.cornerFlags[0] = true;
         if ((byteValue & -5) != 0) {
            this.cornerFlags[3] = true;
            this.cornerFlags[4] = true;
            this.cornerFlags[7] = true;
         }

         this.cornerFlags[9] = true;
      }

      if ((byteValue2 & 16) == 16) {
         this.cornerFlags[0] = true;
         if ((byteValue & -17) != 0) {
            this.cornerFlags[1] = true;
            this.cornerFlags[4] = true;
            this.cornerFlags[5] = true;
         }

         this.cornerFlags[10] = true;
      }

      if ((byteValue2 & 2) == 2) {
         this.cornerFlags[4] = true;
         if ((byteValue & -3) != 0) {
            this.cornerFlags[5] = true;
            this.cornerFlags[6] = true;
            this.cornerFlags[7] = true;
         }

         this.cornerFlags[11] = true;
      }

      if ((byteValue2 & 8) == 8) {
         this.cornerFlags[1] = true;
         if ((byteValue & -9) != 0) {
            this.cornerFlags[2] = true;
            this.cornerFlags[5] = true;
            this.cornerFlags[6] = true;
         }

         this.cornerFlags[12] = true;
      }

      if ((byteValue2 & 32) == 32) {
         this.cornerFlags[2] = true;
         if ((byteValue & -33) != 0) {
            this.cornerFlags[3] = true;
            this.cornerFlags[6] = true;
            this.cornerFlags[7] = true;
         }

         this.cornerFlags[13] = true;
      }

      if (this.cornerFlags[0]) {
         this.corners[value++].setFromOffset(mutableVector3d2, 0.05, 0.05, 0.05);
      }

      if (this.cornerFlags[1]) {
         this.corners[value++].setFromOffset(mutableVector3d2, 0.05, 0.95, 0.05);
      }

      if (this.cornerFlags[2]) {
         this.corners[value++].setFromOffset(mutableVector3d2, 0.05, 0.95, 0.95);
      }

      if (this.cornerFlags[3]) {
         this.corners[value++].setFromOffset(mutableVector3d2, 0.05, 0.05, 0.95);
      }

      if (this.cornerFlags[4]) {
         this.corners[value++].setFromOffset(mutableVector3d2, 0.95, 0.05, 0.05);
      }

      if (this.cornerFlags[5]) {
         this.corners[value++].setFromOffset(mutableVector3d2, 0.95, 0.95, 0.05);
      }

      if (this.cornerFlags[6]) {
         this.corners[value++].setFromOffset(mutableVector3d2, 0.95, 0.95, 0.95);
      }

      if (this.cornerFlags[7]) {
         this.corners[value++].setFromOffset(mutableVector3d2, 0.95, 0.05, 0.95);
      }

      if (this.cornerFlags[8]) {
         this.corners[value++].setFromOffset(mutableVector3d2, 0.05, 0.5, 0.5);
      }

      if (this.cornerFlags[9]) {
         this.corners[value++].setFromOffset(mutableVector3d2, 0.5, 0.05, 0.5);
      }

      if (this.cornerFlags[10]) {
         this.corners[value++].setFromOffset(mutableVector3d2, 0.5, 0.5, 0.05);
      }

      if (this.cornerFlags[11]) {
         this.corners[value++].setFromOffset(mutableVector3d2, 0.95, 0.5, 0.5);
      }

      if (this.cornerFlags[12]) {
         this.corners[value++].setFromOffset(mutableVector3d2, 0.5, 0.95, 0.5);
      }

      if (this.cornerFlags[13]) {
         this.corners[value++].setFromOffset(mutableVector3d2, 0.5, 0.5, 0.95);
      }

      return this.intersectsSamples(mutableVector3d, this.corners, value);
   }

   private boolean intersectsBox(int[] valueArray, MutableVector3d mutableVector3d, MutableVector3d mutableVector3d2) {
      MutableVector3d mutableVector3d3 = new MutableVector3d(1.0, 1.0, 1.0).divide(mutableVector3d2);
      double doubleValue = (valueArray[0] - mutableVector3d.x) * mutableVector3d3.x;
      double doubleValue2 = (valueArray[0] + 1 - mutableVector3d.x) * mutableVector3d3.x;
      double doubleValue3 = (valueArray[1] - mutableVector3d.y) * mutableVector3d3.y;
      double doubleValue4 = (valueArray[1] + 1 - mutableVector3d.y) * mutableVector3d3.y;
      double doubleValue5 = (valueArray[2] - mutableVector3d.z) * mutableVector3d3.z;
      double doubleValue6 = (valueArray[2] + 1 - mutableVector3d.z) * mutableVector3d3.z;
      double doubleValue7 = Math.max(Math.max(Math.min(doubleValue, doubleValue2), Math.min(doubleValue3, doubleValue4)), Math.min(doubleValue5, doubleValue6));
      double doubleValue8 = Math.min(Math.min(Math.max(doubleValue, doubleValue2), Math.max(doubleValue3, doubleValue4)), Math.max(doubleValue5, doubleValue6));
      return doubleValue8 > 0.0 ? false : !(doubleValue7 > doubleValue8);
   }

   private boolean intersectsSamples(MutableVector3d mutableVector3d, MutableVector3d[] mutableVector3dArray, int value) {
      int value2 = this.origin[0];
      int value3 = this.origin[1];
      int value4 = this.origin[2];

      for (int value5 = 0; value5 < value; value5++) {
         MutableVector3d mutableVector3d2 = mutableVector3dArray[value5];
         double doubleValue = mutableVector3d.x - mutableVector3d2.getX();
         double doubleValue2 = mutableVector3d.y - mutableVector3d2.getY();
         double doubleValue3 = mutableVector3d.z - mutableVector3d2.getZ();
         if (!this.cacheValid || !this.intersectsBox(this.blockedBlock, mutableVector3d, new MutableVector3d(doubleValue, doubleValue2, doubleValue3).normalize())) {
            double doubleValue4 = Math.abs(doubleValue);
            double doubleValue5 = Math.abs(doubleValue2);
            double doubleValue6 = Math.abs(doubleValue3);
            double doubleValue7 = 1.0 / doubleValue4;
            double doubleValue8 = 1.0 / doubleValue5;
            double doubleValue9 = 1.0 / doubleValue6;
            int value6 = 1;
            byte byteValue;
            double doubleValue10;
            if (doubleValue4 == 0.0) {
               byteValue = 0;
               doubleValue10 = doubleValue7;
            } else if (mutableVector3d2.x > mutableVector3d.x) {
               byteValue = 1;
               value6 += MathHelper.floor_double(mutableVector3d2.x) - value2;
               doubleValue10 = (float)((value2 + 1 - mutableVector3d.x) * doubleValue7);
            } else {
               byteValue = -1;
               value6 += value2 - MathHelper.floor_double(mutableVector3d2.x);
               doubleValue10 = (float)((mutableVector3d.x - value2) * doubleValue7);
            }

            byte byteValue2;
            double doubleValue11;
            if (doubleValue5 == 0.0) {
               byteValue2 = 0;
               doubleValue11 = doubleValue8;
            } else if (mutableVector3d2.y > mutableVector3d.y) {
               byteValue2 = 1;
               value6 += MathHelper.floor_double(mutableVector3d2.y) - value3;
               doubleValue11 = (float)((value3 + 1 - mutableVector3d.y) * doubleValue8);
            } else {
               byteValue2 = -1;
               value6 += value3 - MathHelper.floor_double(mutableVector3d2.y);
               doubleValue11 = (float)((mutableVector3d.y - value3) * doubleValue8);
            }

            byte byteValue3;
            double doubleValue12;
            if (doubleValue6 == 0.0) {
               byteValue3 = 0;
               doubleValue12 = doubleValue9;
            } else if (mutableVector3d2.z > mutableVector3d.z) {
               byteValue3 = 1;
               value6 += MathHelper.floor_double(mutableVector3d2.z) - value4;
               doubleValue12 = (float)((value4 + 1 - mutableVector3d.z) * doubleValue9);
            } else {
               byteValue3 = -1;
               value6 += value4 - MathHelper.floor_double(mutableVector3d2.z);
               doubleValue12 = (float)((mutableVector3d.z - value4) * doubleValue9);
            }

            boolean flag = this.traceRay(mutableVector3d, value2, value3, value4, doubleValue7, doubleValue8, doubleValue9, value6, byteValue, byteValue2, byteValue3, doubleValue11, doubleValue10, doubleValue12);
            if (flag) {
               this.setOcclusionValueAt(mutableVector3dArray[0], true);
               return true;
            }

            this.cacheValid = true;
         }
      }

      this.setOcclusionValueAt(mutableVector3dArray[0], false);
      return false;
   }

   private boolean traceRay(
      MutableVector3d mutableVector3d,
      int value,
      int value2,
      int value3,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      int value4,
      int value5,
      int value6,
      int value7,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6
   ) {
      while (value4 > 1) {
         int value8 = this.getOcclusionValue(value, value2, value3);
         if (value8 == 2) {
            this.blockedBlock[0] = value;
            this.blockedBlock[1] = value2;
            this.blockedBlock[2] = value3;
            return false;
         }

         if (value8 == 0) {
            int value9 = value >> 4;
            int value10 = value3 >> 4;
            if (minecraft.theWorld == null) {
               return false;
            }

            BlockPos pos = new BlockPos(value, value2, value3);
            if (minecraft.theWorld.getBlockState(pos).getBlock().isOpaqueCube()) {
               this.store.markLastOccluded();
               this.blockedBlock[0] = value;
               this.blockedBlock[1] = value2;
               this.blockedBlock[2] = value3;
               return false;
            }

            this.store.markLastClear();
         }

         if (doubleValue4 < doubleValue5 && doubleValue4 < doubleValue6) {
            value2 += value6;
            doubleValue4 += doubleValue2;
         } else if (doubleValue5 < doubleValue4 && doubleValue5 < doubleValue6) {
            value += value5;
            doubleValue5 += doubleValue;
         } else {
            value3 += value7;
            doubleValue6 += doubleValue3;
         }

         value4--;
      }

      return true;
   }

   private int getOcclusionValue(int value, int value2, int value3) {
      value -= this.origin[0];
      value2 -= this.origin[1];
      value3 -= this.origin[2];
      return Math.abs(value) <= this.size - 2 && Math.abs(value2) <= this.size - 2 && Math.abs(value3) <= this.size - 2
         ? this.store.getState(value + this.size, value2 + this.size, value3 + this.size)
         : -1;
   }

   private void setOcclusionValue(int value, int value2, int value3, boolean flag) {
      int value4 = value - this.origin[0] + this.size;
      int value5 = value2 - this.origin[1] + this.size;
      int value6 = value3 - this.origin[2] + this.size;
      if (flag) {
         this.store.markClear(value4, value5, value6);
      } else {
         this.store.markOccluded(value4, value5, value6);
      }
   }

   private void setOcclusionValueAt(MutableVector3d mutableVector3d, boolean flag) {
      int value = MathHelper.floor_double(mutableVector3d.x) - this.origin[0] + this.size;
      int value2 = MathHelper.floor_double(mutableVector3d.y) - this.origin[1] + this.size;
      int value3 = MathHelper.floor_double(mutableVector3d.z) - this.origin[2] + this.size;
      if (flag) {
         this.store.markClear(value, value2, value3);
      } else {
         this.store.markOccluded(value, value2, value3);
      }
   }

   public void reset() {
      this.store.clear();
   }

   private enum AxisRelation {
      INSIDE,
      POSITIVE,
      NEGATIVE;

      public static OcclusionTracer.AxisRelation from(int value, int value2, int value3) {
         if (value2 > value3 && value > value3) {
            return POSITIVE;
         } else {
            return value < value3 && value2 < value3 ? NEGATIVE : INSIDE;
         }
      }
   }
}
