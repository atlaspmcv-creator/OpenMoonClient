public class IntegerRangeArgumentBuilder extends CommandArgumentBuilder<IntegerRangeArgument> {
   public IntegerRangeArgumentBuilder() {
      this.argument = new IntegerRangeArgument();
      this.argument.setType(Integer.class);
   }

   public IntegerRangeArgumentBuilder withRange(int value, int value2) {
      this.argument.setMin(value);
      this.argument.setMax(value2);
      return this;
   }
}
