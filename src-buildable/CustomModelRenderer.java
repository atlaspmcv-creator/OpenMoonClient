import net.minecraft.client.model.ModelRenderer;

public class CustomModelRenderer {
   private final String modelPart;
   private final boolean attach;
   private final ModelRenderer modelRenderer;
   private final ModelUpdater modelUpdater;

   public CustomModelRenderer(String text, boolean flag, ModelRenderer modelRenderer2, ModelUpdater modelUpdater2) {
      this.modelPart = text;
      this.attach = flag;
      this.modelRenderer = modelRenderer2;
      this.modelUpdater = modelUpdater2;
   }

   public ModelRenderer getModelRenderer() {
      return this.modelRenderer;
   }

   public String getModelPart() {
      return this.modelPart;
   }

   public boolean isAttach() {
      return this.attach;
   }

   public ModelUpdater getModelUpdater() {
      return this.modelUpdater;
   }
}
