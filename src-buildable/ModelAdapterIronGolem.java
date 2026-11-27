import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelIronGolem;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderIronGolem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.monster.EntityIronGolem;

public class ModelAdapterIronGolem extends ModelAdapter {
   public ModelAdapterIronGolem() {
      super(EntityIronGolem.class, "iron_golem", 0.5F);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelIronGolem();
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (modelBase instanceof ModelIronGolem modelIronGolem) {
         return text.equals("head")
            ? modelIronGolem.ironGolemHead
            : (
               text.equals("body")
                  ? modelIronGolem.ironGolemBody
                  : (
                     text.equals("left_arm")
                        ? modelIronGolem.ironGolemLeftArm
                        : (
                           text.equals("right_arm")
                              ? modelIronGolem.ironGolemRightArm
                              : (text.equals("left_leg") ? modelIronGolem.ironGolemLeftLeg : (text.equals("right_leg") ? modelIronGolem.ironGolemRightLeg : null))
                        )
                  )
            );
      } else {
         return null;
      }
   }

   @Override
   public String[] getModelRendererNames() {
      return new String[]{"head", "body", "right_arm", "left_arm", "left_leg", "right_leg"};
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase modelBase, float floatValue) {
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      RenderIronGolem renderIronGolem = new RenderIronGolem(renderManager);
      renderIronGolem.mainModel = modelBase;
      renderIronGolem.shadowSize = floatValue;
      return renderIronGolem;
   }
}
