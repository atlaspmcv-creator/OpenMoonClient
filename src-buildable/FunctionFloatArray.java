public class FunctionFloatArray implements IExpressionFloatArray {
   private final FunctionType type;
   private final IExpression[] arguments;

   public FunctionFloatArray(FunctionType functionType, IExpression[] iExpressionArray) {
      this.type = functionType;
      this.arguments = iExpressionArray;
   }

   @Override
   public float[] eval() {
      return this.type.evalFloatArray(this.arguments);
   }

   @Override
   public ExpressionType getExpressionType() {
      return ExpressionType.FLOAT_ARRAY;
   }

   @Override
   public String toString() {
      return this.type + "()";
   }
}
