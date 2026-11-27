public class Parameters implements IParameters {
   private final ExpressionType[] parameterTypes;

   public Parameters(ExpressionType[] expressionTypeArray) {
      this.parameterTypes = expressionTypeArray;
   }

   @Override
   public ExpressionType[] getParameterTypes(IExpression[] iExpressionArray) {
      return this.parameterTypes;
   }
}
