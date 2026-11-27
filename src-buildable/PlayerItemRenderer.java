import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;

public class PlayerItemRenderer {
   private int bcz = 0;
   private ModelRenderer modelRenderer = null;

   public PlayerItemRenderer(int value, ModelRenderer modelRenderer2) {
      this.bcz = value;
      this.modelRenderer = modelRenderer2;
   }

   public ModelRenderer getModelRenderer() {
      return this.modelRenderer;
   }

   public void render(ModelBiped modelBiped, float floatValue) {
      ModelRenderer modelRenderer2 = PlayerItemModel.getAttachModel(modelBiped, this.bcz);
      if (modelRenderer2 != null) {
         modelRenderer2.postRender(floatValue);
      }

      this.modelRenderer.render(floatValue);
   }
}
