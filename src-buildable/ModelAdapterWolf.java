import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelWolf;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderWolf;
import net.minecraft.entity.passive.EntityWolf;

public class ModelAdapterWolf extends ModelAdapter {
   public ModelAdapterWolf() {
      super(EntityWolf.class, "wolf", 0.5F);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelWolf();
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (modelBase instanceof ModelWolf modelWolf) {
         return text.equals("head")
            ? modelWolf.wolfHeadMain
            : (
               text.equals("body")
                  ? modelWolf.wolfBody
                  : (
                     text.equals("leg1")
                        ? modelWolf.wolfLeg1
                        : (
                           text.equals("leg2")
                              ? modelWolf.wolfLeg2
                              : (
                                 text.equals("leg3")
                                    ? modelWolf.wolfLeg3
                                    : (
                                       text.equals("leg4")
                                          ? modelWolf.wolfLeg4
                                          : (text.equals("tail") ? modelWolf.wolfTail : (text.equals("mane") ? modelWolf.wolfMane : null))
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
      return new String[]{"head", "body", "leg1", "leg2", "leg3", "leg4", "tail", "mane"};
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase modelBase, float floatValue) {
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      return new RenderWolf(renderManager, modelBase, floatValue);
   }
}
