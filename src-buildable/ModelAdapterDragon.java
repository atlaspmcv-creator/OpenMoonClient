import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelDragon;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderDragon;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.boss.EntityDragon;

public class ModelAdapterDragon extends ModelAdapter {
   public ModelAdapterDragon() {
      super(EntityDragon.class, "dragon", 0.5F);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelDragon(0.0F);
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (modelBase instanceof ModelDragon modelDragon) {
         return text.equals("head")
            ? modelDragon.head
            : (
               text.equals("spine")
                  ? modelDragon.spine
                  : (
                     text.equals("jaw")
                        ? modelDragon.jaw
                        : (
                           text.equals("body")
                              ? modelDragon.body
                              : (
                                 text.equals("rear_leg")
                                    ? modelDragon.rearLeg
                                    : (
                                       text.equals("front_leg")
                                          ? modelDragon.frontLeg
                                          : (
                                             text.equals("rear_leg_tip")
                                                ? modelDragon.rearLegTip
                                                : (
                                                   text.equals("front_leg_tip")
                                                      ? modelDragon.frontLegTip
                                                      : (
                                                         text.equals("rear_foot")
                                                            ? modelDragon.rearFoot
                                                            : (
                                                               text.equals("front_foot")
                                                                  ? modelDragon.frontFoot
                                                                  : (text.equals("wing") ? modelDragon.wing : (text.equals("wing_tip") ? modelDragon.wingTip : null))
                                                            )
                                                      )
                                                )
                                          )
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
      return new String[]{
         "head", "spine", "jaw", "body", "rear_leg", "front_leg", "rear_leg_tip", "front_leg_tip", "rear_foot", "front_foot", "wing", "wing_tip"
      };
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase modelBase, float floatValue) {
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      RenderDragon renderDragon = new RenderDragon(renderManager);
      renderDragon.mainModel = modelBase;
      renderDragon.shadowSize = floatValue;
      return renderDragon;
   }
}
