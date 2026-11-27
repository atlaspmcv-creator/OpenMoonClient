public class FunctionBool implements IExpressionBool {
   private final FunctionType type;
   private final IExpression[] arguments;

   public FunctionBool(FunctionType functionType, IExpression[] iExpressionArray) {
      this.type = functionType;
      this.arguments = iExpressionArray;
   }

   @Override
   public boolean eval() {
      return this.type.evalBool(this.arguments);
   }

   @Override
   public ExpressionType getExpressionType() {
      return ExpressionType.BOOL;
   }

   @Override
   public String toString() {
      return this.type + "()";
   }
}
