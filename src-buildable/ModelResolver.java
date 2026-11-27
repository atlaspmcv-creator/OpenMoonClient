import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.tileentity.TileEntity;

public class ModelResolver implements IModelResolver {
   private final ModelAdapter modelAdapter;
   private final ModelBase model;
   private final CustomModelRenderer[] customModelRenderers;
   private ModelRenderer thisModelRenderer;
   private ModelRenderer partModelRenderer;
   private final IRenderResolver renderResolver;

   public ModelResolver(ModelAdapter modelAdapter2, ModelBase modelBase, CustomModelRenderer[] customModelRendererArray) {
      this.modelAdapter = modelAdapter2;
      this.model = modelBase;
      this.customModelRenderers = customModelRendererArray;
      Class clazz = modelAdapter2.getEntityClass();
      if (TileEntity.class.isAssignableFrom(clazz)) {
         this.renderResolver = new RenderResolverTileEntity();
      } else {
         this.renderResolver = new RenderResolverEntity();
      }
   }

   @Override
   public IExpression getExpression(String text) {
      ModelVariableFloat modelVariableFloat = this.getModelVariable(text);
      return modelVariableFloat != null ? modelVariableFloat : this.renderResolver.resolve(text);
   }

   @Override
   public ModelRenderer getModelRenderer(String text) {
      if (text == null) {
         return null;
      }

      if (text.contains(":")) {
         String[] textArray = OptiFineConfig.z(text, ":");
         ModelRenderer modelRenderer = this.getModelRenderer(textArray[0]);

         for (int value = 1; value < textArray.length; value++) {
            String text2 = textArray[value];
            ModelRenderer modelRenderer2 = modelRenderer.db(text2);
            if (modelRenderer2 == null) {
               return null;
            }

            modelRenderer = modelRenderer2;
         }

         return modelRenderer;
      } else {
         if (this.thisModelRenderer != null && text.equals("this")) {
            return this.thisModelRenderer;
         }

         if (this.partModelRenderer != null && text.equals("part")) {
            return this.partModelRenderer;
         }

         ModelRenderer modelRenderer3 = this.modelAdapter.getModelRenderer(this.model, text);
         if (modelRenderer3 != null) {
            return modelRenderer3;
         }

         for (CustomModelRenderer customModelRenderer : this.customModelRenderers) {
            ModelRenderer modelRenderer4 = customModelRenderer.getModelRenderer();
            if (text.equals(modelRenderer4.V())) {
               return modelRenderer4;
            }

            ModelRenderer modelRenderer5 = modelRenderer4.db(text);
            if (modelRenderer5 != null) {
               return modelRenderer5;
            }
         }

         return null;
      }
   }

   @Override
   public ModelVariableFloat getModelVariable(String text) {
      String[] textArray = OptiFineConfig.z(text, ".");
      if (textArray.length != 2) {
         return null;
      }

      String text2 = textArray[0];
      String text3 = textArray[1];
      ModelRenderer modelRenderer = this.getModelRenderer(text2);
      if (modelRenderer == null) {
         return null;
      }

      ModelVariableType modelVariableType = ModelVariableType.parse(text3);
      return modelVariableType == null ? null : new ModelVariableFloat(text, modelRenderer, modelVariableType);
   }

   public void setPartModelRenderer(ModelRenderer modelRenderer) {
      this.partModelRenderer = modelRenderer;
   }

   public void setThisModelRenderer(ModelRenderer modelRenderer) {
      this.thisModelRenderer = modelRenderer;
   }
}
