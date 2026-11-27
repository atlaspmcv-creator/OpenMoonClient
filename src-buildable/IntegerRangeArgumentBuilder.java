public class IntegerRangeArgumentBuilder extends CommandArgumentBuilder<IntegerRangeArgument> {
   public IntegerRangeArgumentBuilder() {
      this.cb = new IntegerRangeArgument();
      this.cb.c(Integer.class);
   }

   public IntegerRangeArgumentBuilder withRange(int value, int value2) {
      this.cb.setMin(value);
      this.cb.setMax(value2);
      return this;
   }
}
