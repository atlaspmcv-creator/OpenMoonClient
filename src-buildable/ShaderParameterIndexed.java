public class ShaderParameterIndexed implements IExpressionFloat {
   private final ShaderParameterFloat brw;
   private final int brx;
   private final int bry;

   public ShaderParameterIndexed(ShaderParameterFloat shaderParameterFloat) {
      this(shaderParameterFloat, 0, 0);
   }

   public ShaderParameterIndexed(ShaderParameterFloat shaderParameterFloat, int value) {
      this(shaderParameterFloat, value, 0);
   }

   public ShaderParameterIndexed(ShaderParameterFloat shaderParameterFloat, int value, int value2) {
      this.brw = shaderParameterFloat;
      this.brx = value;
      this.bry = value2;
   }

   @Override
   public float eval() {
      return this.brw.eval(this.brx, this.bry);
   }

   @Override
   public ExpressionType getExpressionType() {
      return ExpressionType.FLOAT;
   }

   @Override
   public String toString() {
      return this.brw.getIndexNames1() == null
         ? this.brw + ""
         : (
            this.brw.getIndexNames2() == null
               ? this.brw + "." + this.brw.getIndexNames1()[this.brx]
               : this.brw + "." + this.brw.getIndexNames1()[this.brx] + "." + this.brw.getIndexNames2()[this.bry]
         );
   }
}
