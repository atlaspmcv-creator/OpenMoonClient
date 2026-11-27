import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelWitch;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderWitch;
import net.minecraft.entity.monster.EntityWitch;

public class ModelAdapterWitch extends ModelAdapter {
   public ModelAdapterWitch() {
      super(EntityWitch.class, "witch", 0.5F);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelWitch(0.0F);
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (modelBase instanceof ModelWitch modelWitch) {
         return text.equals("mole")
            ? modelWitch.field_82901_h
            : (
               text.equals("hat")
                  ? modelWitch.witchHat
                  : (
                     text.equals("head")
                        ? modelWitch.villagerHead
                        : (
                           text.equals("body")
                              ? modelWitch.villagerBody
                              : (
                                 text.equals("arms")
                                    ? modelWitch.villagerArms
                                    : (
                                       text.equals("left_leg")
                                          ? modelWitch.leftVillagerLeg
                                          : (text.equals("right_leg") ? modelWitch.rightVillagerLeg : (text.equals("nose") ? modelWitch.villagerNose : null))
                                    )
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
      return new String[]{"mole", "head", "body", "arms", "right_leg", "left_leg", "nose"};
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase modelBase, float floatValue) {
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      RenderWitch renderWitch = new RenderWitch(renderManager);
      renderWitch.mainModel = modelBase;
      renderWitch.shadowSize = floatValue;
      return renderWitch;
   }
}
