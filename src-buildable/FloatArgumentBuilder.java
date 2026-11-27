public class FloatArgumentBuilder extends CommandArgumentBuilder<FloatArgument> {
   public FloatArgumentBuilder() {
      this.argument = new FloatArgument();
      this.argument.setType(Float.class);
   }

   public FloatArgumentBuilder range(float floatValue, float floatValue2) {
      this.argument.setMin(floatValue);
      this.argument.setMax(floatValue2);
      return this;
   }
}
