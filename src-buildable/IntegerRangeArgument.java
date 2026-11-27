import lombok.Generated;

public class IntegerRangeArgument extends CommandArgument<Integer> {
   private int min;
   private int max;

   public static IntegerRangeArgumentBuilder builder() {
      return new IntegerRangeArgumentBuilder();
   }

   @Override
   public boolean parse(String text) {
      try {
         int value2 = Integer.parseInt(text);
         if (value2 >= this.min && value2 <= this.max) {
            this.value = value2;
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

   @Generated
   public IntegerRangeArgument setMin(int value2) {
      this.min = value2;
      return this;
   }

   @Generated
   public IntegerRangeArgument setMax(int value2) {
      this.max = value2;
      return this;
   }
}
