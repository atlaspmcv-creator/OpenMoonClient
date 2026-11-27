import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelVillager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderVillager;
import net.minecraft.entity.passive.EntityVillager;

public class ModelAdapterVillager extends ModelAdapter {
   public ModelAdapterVillager() {
      super(EntityVillager.class, "villager", 0.5F);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelVillager(0.0F);
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (modelBase instanceof ModelVillager modelVillager) {
         return text.equals("head")
            ? modelVillager.villagerHead
            : (
               text.equals("body")
                  ? modelVillager.villagerBody
                  : (
                     text.equals("arms")
                        ? modelVillager.villagerArms
                        : (
                           text.equals("left_leg")
                              ? modelVillager.leftVillagerLeg
                              : (text.equals("right_leg") ? modelVillager.rightVillagerLeg : (text.equals("nose") ? modelVillager.villagerNose : null))
                        )
                  )
            );
      } else {
         return null;
      }
   }

   @Override
   public String[] getModelRendererNames() {
      return new String[]{"head", "body", "arms", "right_leg", "left_leg", "nose"};
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase modelBase, float floatValue) {
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      RenderVillager renderVillager = new RenderVillager(renderManager);
      renderVillager.mainModel = modelBase;
      renderVillager.shadowSize = floatValue;
      return renderVillager;
   }
}
