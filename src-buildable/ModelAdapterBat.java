import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBat;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderBat;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.passive.EntityBat;

public class ModelAdapterBat extends ModelAdapter {
   public ModelAdapterBat() {
      super(EntityBat.class, "net/minecraft/client/resources/DefaultPlayerSkin", 0.25F);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelBat();
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (modelBase instanceof ModelBat modelBat) {
         return text.equals("head")
            ? modelBat.batHead
            : (
               text.equals("body")
                  ? modelBat.batBody
                  : (
                     text.equals("right_wing")
                        ? modelBat.batRightWing
                        : (
                           text.equals("left_wing")
                              ? modelBat.batLeftWing
                              : (text.equals("outer_right_wing") ? modelBat.batOuterRightWing : (text.equals("outer_left_wing") ? modelBat.batOuterLeftWing : null))
                        )
                  )
            );
      } else {
         return null;
      }
   }

   @Override
   public String[] getModelRendererNames() {
      return new String[]{"head", "body", "right_wing", "left_wing", "outer_right_wing", "outer_left_wing"};
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase modelBase, float floatValue) {
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      RenderBat renderBat = new RenderBat(renderManager);
      renderBat.mainModel = modelBase;
      renderBat.shadowSize = floatValue;
      return renderBat;
   }
}
