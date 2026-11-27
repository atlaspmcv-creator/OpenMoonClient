import net.minecraft.client.model.ModelRenderer;

public class ModelVariableFloat implements IExpressionFloat {
   private final String name;
   private final ModelRenderer modelRenderer;
   private final ModelVariableType enumModelVariable;

   public ModelVariableFloat(String text, ModelRenderer modelRenderer2, ModelVariableType modelVariableType) {
      this.name = text;
      this.modelRenderer = modelRenderer2;
      this.enumModelVariable = modelVariableType;
   }

   @Override
   public ExpressionType getExpressionType() {
      return ExpressionType.FLOAT;
   }

   @Override
   public float eval() {
      return this.getValue();
   }

   public float getValue() {
      return this.enumModelVariable.getFloat(this.modelRenderer);
   }

   public void setValue(float floatValue) {
      this.enumModelVariable.setFloat(this.modelRenderer, floatValue);
   }

   @Override
   public String toString() {
      return this.name;
   }
}
