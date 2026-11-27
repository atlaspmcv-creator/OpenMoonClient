import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelCreeper;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderCreeper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.monster.EntityCreeper;

public class ModelAdapterCreeper extends ModelAdapter {
   public ModelAdapterCreeper() {
      super(EntityCreeper.class, "creeper", 0.5F);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelCreeper();
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (modelBase instanceof ModelCreeper modelCreeper) {
         return text.equals("head")
            ? modelCreeper.head
            : (
               text.equals("armor")
                  ? modelCreeper.creeperArmor
                  : (
                     text.equals("body")
                        ? modelCreeper.body
                        : (
                           text.equals("leg1")
                              ? modelCreeper.leg1
                              : (text.equals("leg2") ? modelCreeper.leg2 : (text.equals("leg3") ? modelCreeper.leg3 : (text.equals("leg4") ? modelCreeper.leg4 : null)))
                        )
                  )
            );
      } else {
         return null;
      }
   }

   @Override
   public String[] getModelRendererNames() {
      return new String[]{"head", "armor", "body", "leg1", "leg2", "leg3", "leg4"};
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase modelBase, float floatValue) {
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      RenderCreeper renderCreeper = new RenderCreeper(renderManager);
      renderCreeper.mainModel = modelBase;
      renderCreeper.shadowSize = floatValue;
      return renderCreeper;
   }
}
