public class ConstantFloat implements IExpressionFloat {
   private final float value;

   public ConstantFloat(float floatValue) {
      this.value = floatValue;
   }

   @Override
   public float eval() {
      return this.value;
   }

   @Override
   public ExpressionType getExpressionType() {
      return ExpressionType.FLOAT;
   }

   @Override
   public String toString() {
      return this.value + "";
   }
}
