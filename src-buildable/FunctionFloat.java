public class FunctionFloat implements IExpressionFloat {
   private final FunctionType type;
   private final IExpression[] arguments;
   private int smoothId = -1;

   public FunctionFloat(FunctionType functionType, IExpression[] iExpressionArray) {
      this.type = functionType;
      this.arguments = iExpressionArray;
   }

   @Override
   public float eval() {
      IExpression[] iExpressionArray = this.arguments;
      if (this.type == FunctionType.SMOOTH) {
         IExpression iExpression = iExpressionArray[0];
         if (!(iExpression instanceof ConstantFloat)) {
            float floatValue = evalFloat(iExpressionArray, 0);
            float floatValue2 = iExpressionArray.length > 1 ? evalFloat(iExpressionArray, 1) : 1.0F;
            float floatValue3 = iExpressionArray.length > 2 ? evalFloat(iExpressionArray, 2) : floatValue2;
            if (this.smoothId < 0) {
               this.smoothId = Smoother.getNextId();
            }

            return Smoother.getSmoothValue(this.smoothId, floatValue, floatValue2, floatValue3);
         }
      }

      return this.type.evalFloat(this.arguments);
   }

   private static float evalFloat(IExpression[] iExpressionArray, int value) {
      IExpressionFloat iExpressionFloat = (IExpressionFloat)iExpressionArray[value];
      return iExpressionFloat.eval();
   }

   @Override
   public ExpressionType getExpressionType() {
      return ExpressionType.FLOAT;
   }

   @Override
   public String toString() {
      return this.type + "()";
   }
}
