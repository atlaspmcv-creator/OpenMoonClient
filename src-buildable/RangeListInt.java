public class RangeListInt {
   private RangeInt[] ranges = new RangeInt[0];

   public RangeListInt() {
   }

   public RangeListInt(RangeInt rangeInt) {
      this.addRange(rangeInt);
   }

   public void addRange(RangeInt rangeInt) {
      this.ranges = (RangeInt[])OptiFineConfig.addObjectToArray(this.ranges, rangeInt);
   }

   public boolean isInRange(int value) {
      for (RangeInt rangeInt : this.ranges) {
         if (rangeInt.isInRange(value)) {
            return true;
         }
      }

      return false;
   }

   public int getCountRanges() {
      return this.ranges.length;
   }

   public RangeInt getRange(int value) {
      return this.ranges[value];
   }

   @Override
   public String toString() {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("[");

      for (int value = 0; value < this.ranges.length; value++) {
         RangeInt rangeInt = this.ranges[value];
         if (value > 0) {
            stringBuilder.append(", ");
         }

         stringBuilder.append(rangeInt.toString());
      }

      stringBuilder.append("]");
      return stringBuilder.toString();
   }
}
