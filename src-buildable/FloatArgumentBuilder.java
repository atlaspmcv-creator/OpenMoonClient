public class FloatArgumentBuilder extends CommandArgumentBuilder<FloatArgument> {
   public FloatArgumentBuilder() {
      this.cb = new FloatArgument();
      this.cb.c(Float.class);
   }

   public FloatArgumentBuilder b(float floatValue, float floatValue2) {
      this.cb.a(floatValue);
      this.cb.b(floatValue2);
      return this;
   }
}
