import net.minecraft.util.EnumFacing;

public class QuadBounds {
   private float minX = Float.MAX_VALUE;
   private float minY = Float.MAX_VALUE;
   private float minZ = Float.MAX_VALUE;
   private float bba = -Float.MAX_VALUE;
   private float bbb = -Float.MAX_VALUE;
   private float bbc = -Float.MAX_VALUE;

   public QuadBounds(int[] valueArray) {
      int value = valueArray.length / 4;

      for (int value2 = 0; value2 < 4; value2++) {
         int value3 = value2 * value;
         float floatValue = Float.intBitsToFloat(valueArray[value3]);
         float floatValue2 = Float.intBitsToFloat(valueArray[value3 + 1]);
         float floatValue3 = Float.intBitsToFloat(valueArray[value3 + 2]);
         if (this.minX > floatValue) {
            this.minX = floatValue;
         }

         if (this.minY > floatValue2) {
            this.minY = floatValue2;
         }

         if (this.minZ > floatValue3) {
            this.minZ = floatValue3;
         }

         if (this.bba < floatValue) {
            this.bba = floatValue;
         }

         if (this.bbb < floatValue2) {
            this.bbb = floatValue2;
         }

         if (this.bbc < floatValue3) {
            this.bbc = floatValue3;
         }
      }
   }

   public float getMinX() {
      return this.minX;
   }

   public float getMinY() {
      return this.minY;
   }

   public float getMinZ() {
      return this.minZ;
   }

   public float getMaxX() {
      return this.bba;
   }

   public float getMaxY() {
      return this.bbb;
   }

   public float getMaxZ() {
      return this.bbc;
   }

   public boolean x(EnumFacing facing) {
      float floatValue;
      float floatValue2;
      float floatValue3;
      switch (facing) {
         case DOWN:
            floatValue = this.getMinY();
            floatValue2 = this.getMaxY();
            floatValue3 = 0.0F;
            break;
         case UP:
            floatValue = this.getMinY();
            floatValue2 = this.getMaxY();
            floatValue3 = 1.0F;
            break;
         case NORTH:
            floatValue = this.getMinZ();
            floatValue2 = this.getMaxZ();
            floatValue3 = 0.0F;
            break;
         case SOUTH:
            floatValue = this.getMinZ();
            floatValue2 = this.getMaxZ();
            floatValue3 = 1.0F;
            break;
         case WEST:
            floatValue = this.getMinX();
            floatValue2 = this.getMaxX();
            floatValue3 = 0.0F;
            break;
         case EAST:
            floatValue = this.getMinX();
            floatValue2 = this.getMaxX();
            floatValue3 = 1.0F;
            break;
         default:
            return false;
      }

      return floatValue == floatValue3 && floatValue2 == floatValue3;
   }

   public boolean y(EnumFacing facing) {
      float floatValue;
      float floatValue2;
      float floatValue3;
      float floatValue4;
      switch (facing) {
         case DOWN:
         case UP:
            floatValue = this.getMinX();
            floatValue2 = this.getMaxX();
            floatValue3 = this.getMinZ();
            floatValue4 = this.getMaxZ();
            break;
         case NORTH:
         case SOUTH:
            floatValue = this.getMinX();
            floatValue2 = this.getMaxX();
            floatValue3 = this.getMinY();
            floatValue4 = this.getMaxY();
            break;
         case WEST:
         case EAST:
            floatValue = this.getMinY();
            floatValue2 = this.getMaxY();
            floatValue3 = this.getMinZ();
            floatValue4 = this.getMaxZ();
            break;
         default:
            return false;
      }

      return floatValue == 0.0F && floatValue2 == 1.0F && floatValue3 == 0.0F && floatValue4 == 1.0F;
   }
}
