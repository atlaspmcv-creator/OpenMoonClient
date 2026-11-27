import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBoat;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderBoat;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.item.EntityBoat;

public class ModelAdapterBoat extends ModelAdapter {
   public ModelAdapterBoat() {
      super(EntityBoat.class, "boat", 0.5F);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelBoat();
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (modelBase instanceof ModelBoat modelBoat) {
         return text.equals("bottom")
            ? modelBoat.boatSides[0]
            : (
               text.equals("back")
                  ? modelBoat.boatSides[1]
                  : (text.equals("front") ? modelBoat.boatSides[2] : (text.equals("right") ? modelBoat.boatSides[3] : (text.equals("left") ? modelBoat.boatSides[4] : null)))
            );
      } else {
         return null;
      }
   }

   @Override
   public String[] getModelRendererNames() {
      return new String[]{"bottom", "back", "front", "right", "left"};
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase modelBase, float floatValue) {
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      RenderBoat renderBoat = new RenderBoat(renderManager);
      renderBoat.modelBoat = modelBase;
      renderBoat.shadowSize = floatValue;
      return renderBoat;
   }
}
