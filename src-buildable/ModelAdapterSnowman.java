import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelSnowMan;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderSnowMan;
import net.minecraft.entity.monster.EntitySnowman;

public class ModelAdapterSnowman extends ModelAdapter {
   public ModelAdapterSnowman() {
      super(EntitySnowman.class, "snow_golem", 0.5F);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelSnowMan();
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (modelBase instanceof ModelSnowMan modelSnowMan) {
         return text.equals("body")
            ? modelSnowMan.body
            : (
               text.equals("body_bottom")
                  ? modelSnowMan.bottomBody
                  : (text.equals("head") ? modelSnowMan.head : (text.equals("left_hand") ? modelSnowMan.leftHand : (text.equals("right_hand") ? modelSnowMan.rightHand : null)))
            );
      } else {
         return null;
      }
   }

   @Override
   public String[] getModelRendererNames() {
      return new String[]{"body", "body_bottom", "head", "right_hand", "left_hand"};
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase modelBase, float floatValue) {
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      RenderSnowMan renderSnowMan = new RenderSnowMan(renderManager);
      renderSnowMan.mainModel = modelBase;
      renderSnowMan.shadowSize = floatValue;
      return renderSnowMan;
   }
}
