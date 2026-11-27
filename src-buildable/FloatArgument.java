import lombok.Generated;

public class FloatArgument extends CommandArgument<Float> {
   private float min;
   private float max;

   @Override
   public boolean parse(String text) {
      try {
         float floatValue = Float.parseFloat(text);
         if (!(floatValue < this.min) && !(floatValue > this.max)) {
            this.value = floatValue;
            return true;
         } else {
            return false;
         }
      } catch (NumberFormatException numberFormatException) {
         return false;
      }
   }

   @Override
   public String getUsage(String text) {
      return "[<" + this.min + "-" + this.max + ">]";
   }

   @Override
   public ArgumentSeparator getSeparator() {
      return ArgumentSeparator.SPACE;
   }

   @Override
   public boolean isGreedy() {
      return false;
   }

   public static FloatArgumentBuilder builder() {
      return new FloatArgumentBuilder();
   }

   @Generated
   public FloatArgument setMin(float floatValue) {
      this.min = floatValue;
      return this;
   }

   @Generated
   public FloatArgument setMax(float floatValue) {
      this.max = floatValue;
      return this;
   }
}
