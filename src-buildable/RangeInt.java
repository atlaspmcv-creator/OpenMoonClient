public class RangeInt {
   private final int min;
   private final int max;

   public RangeInt(int value, int value2) {
      this.min = Math.min(value, value2);
      this.max = Math.max(value, value2);
   }

   public boolean isInRange(int value) {
      return value >= this.min && value <= this.max;
   }

   public int getMin() {
      return this.min;
   }

   public int getMax() {
      return this.max;
   }

   @Override
   public String toString() {
      return "min: " + this.min + ", max: " + this.max;
   }
}
