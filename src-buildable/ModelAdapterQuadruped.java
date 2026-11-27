import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelQuadruped;
import net.minecraft.client.model.ModelRenderer;

public abstract class ModelAdapterQuadruped extends ModelAdapter {
   public ModelAdapterQuadruped(Class clazz, String text, float floatValue) {
      super(clazz, text, floatValue);
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (modelBase instanceof ModelQuadruped modelQuadruped) {
         return text.equals("head")
            ? modelQuadruped.head
            : (
               text.equals("body")
                  ? modelQuadruped.body
                  : (
                     text.equals("leg1")
                        ? modelQuadruped.leg1
                        : (text.equals("leg2") ? modelQuadruped.leg2 : (text.equals("leg3") ? modelQuadruped.leg3 : (text.equals("leg4") ? modelQuadruped.leg4 : null)))
                  )
            );
      } else {
         return null;
      }
   }

   @Override
   public String[] getModelRendererNames() {
      return new String[]{"head", "body", "leg1", "leg2", "leg3", "leg4"};
   }
}
