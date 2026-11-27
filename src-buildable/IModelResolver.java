import net.minecraft.client.model.ModelRenderer;

public interface IModelResolver extends IExpressionResolver {
   ModelRenderer getModelRenderer(String text);

   ModelVariableFloat getModelVariable(String text);
}
