import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;

public abstract class ModelAdapterBiped extends ModelAdapter {
   public ModelAdapterBiped(Class clazz, String text, float floatValue) {
      super(clazz, text, floatValue);
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (modelBase instanceof ModelBiped modelBiped) {
         return text.equals("head")
            ? modelBiped.bipedHead
            : (
               text.equals("headwear")
                  ? modelBiped.bipedHeadwear
                  : (
                     text.equals("body")
                        ? modelBiped.bipedBody
                        : (
                           text.equals("left_arm")
                              ? modelBiped.bipedLeftArm
                              : (
                                 text.equals("right_arm")
                                    ? modelBiped.bipedRightArm
                                    : (text.equals("left_leg") ? modelBiped.bipedLeftLeg : (text.equals("right_leg") ? modelBiped.bipedRightLeg : null))
                              )
                        )
                  )
            );
      } else {
         return null;
      }
   }

   @Override
   public String[] getModelRendererNames() {
      return new String[]{"head", "headwear", "body", "left_arm", "right_arm", "left_leg", "right_leg"};
   }
}
