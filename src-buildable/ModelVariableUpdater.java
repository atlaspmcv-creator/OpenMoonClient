public class ModelVariableUpdater {
   private final String modelVariableName;
   private final String expressionText;
   private ModelVariableFloat modelVariable;
   private IExpressionFloat expression;

   public boolean initialize(IModelResolver iModelResolver) {
      this.modelVariable = iModelResolver.getModelVariable(this.modelVariableName);
      if (this.modelVariable == null) {
         OptiFineConfig.warn("Model variable not found: " + this.modelVariableName);
         return false;
      }

      try {
         ExpressionParser expressionParser = new ExpressionParser(iModelResolver);
         this.expression = expressionParser.parseFloat(this.expressionText);
         return true;
      } catch (ParseException parseException) {
         OptiFineConfig.warn("Error parsing expression: " + this.expressionText);
         OptiFineConfig.warn(parseException.getClass().getName() + ": " + parseException.getMessage());
         return false;
      }
   }

   public ModelVariableUpdater(String text, String text2) {
      this.modelVariableName = text;
      this.expressionText = text2;
   }

   public void update() {
      float floatValue = this.expression.eval();
      this.modelVariable.setValue(floatValue);
   }
}
