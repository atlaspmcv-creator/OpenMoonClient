import lombok.Generated;

public class ClickInterval {
   private double accumulator;
   private double remaining;

   public double consume(double doubleValue) {
      doubleValue = Math.min(this.remaining, doubleValue);
      double doubleValue2 = this.distribute(doubleValue, 0.0);
      this.remaining -= doubleValue;
      return doubleValue2;
   }

   public double distribute(double doubleValue, double doubleValue2) {
      double doubleValue3 = Math.floor(doubleValue);
      double doubleValue4 = doubleValue - doubleValue3;
      this.remaining += doubleValue4 * doubleValue2;
      doubleValue4 -= doubleValue4 * doubleValue2;
      this.accumulator += doubleValue4 * (1.0 - doubleValue2);
      return doubleValue3 + this.takeWhole();
   }

   public double takeWhole() {
      double doubleValue = Math.floor(this.accumulator);
      this.accumulator -= doubleValue;
      return doubleValue;
   }

   @Generated
   public double getAccumulator() {
      return this.accumulator;
   }

   @Generated
   public double getRemaining() {
      return this.remaining;
   }
}
