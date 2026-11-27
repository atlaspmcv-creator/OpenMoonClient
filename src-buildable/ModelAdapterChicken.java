import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelChicken;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderChicken;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.passive.EntityChicken;

public class ModelAdapterChicken extends ModelAdapter {
   public ModelAdapterChicken() {
      super(EntityChicken.class, "chicken", 0.3F);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelChicken();
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (modelBase instanceof ModelChicken modelChicken) {
         return text.equals("head")
            ? modelChicken.head
            : (
               text.equals("body")
                  ? modelChicken.body
                  : (
                     text.equals("right_leg")
                        ? modelChicken.rightLeg
                        : (
                           text.equals("left_leg")
                              ? modelChicken.leftLeg
                              : (
                                 text.equals("right_wing")
                                    ? modelChicken.rightWing
                                    : (text.equals("left_wing") ? modelChicken.leftWing : (text.equals("bill") ? modelChicken.bill : (text.equals("chin") ? modelChicken.chin : null)))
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
      return new String[]{"head", "body", "right_leg", "left_leg", "right_wing", "left_wing", "bill", "chin"};
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase modelBase, float floatValue) {
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      return new RenderChicken(renderManager, modelBase, floatValue);
   }
}
