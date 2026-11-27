import lombok.Generated;

public class FloatArgument extends CommandArgument<Float> {
   private float ch;
   private float ci;

   @Override
   public boolean parse(String text) {
      try {
         float floatValue = Float.parseFloat(text);
         if (!(floatValue < this.ch) && !(floatValue > this.ci)) {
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
      return "[<" + this.ch + "-" + this.ci + ">]";
   }

   @Override
   public ArgumentSeparator getSeparator() {
      return ArgumentSeparator.SPACE;
   }

   @Override
   public boolean isGreedy() {
      return false;
   }

   public static FloatArgumentBuilder cp() {
      return new FloatArgumentBuilder();
   }

   @Generated
   public FloatArgument a(float floatValue) {
      this.ch = floatValue;
      return this;
   }

   @Generated
   public FloatArgument b(float floatValue) {
      this.ci = floatValue;
      return this;
   }
}
