import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBlaze;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderBlaze;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.monster.EntityBlaze;

public class ModelAdapterBlaze extends ModelAdapter {
   public ModelAdapterBlaze() {
      super(EntityBlaze.class, "blaze", 0.5F);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelBlaze();
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (modelBase instanceof ModelBlaze modelBlaze) {
         if (text.equals("head")) {
            return modelBlaze.blazeHead;
         }

         String text2 = "stick";
         if (text.startsWith(text2)) {
            ModelRenderer[] modelRendererArray = modelBlaze.blazeSticks;
            if (modelRendererArray == null) {
               return null;
            }

            String text3 = text.substring(text2.length());
            int value = OptiFineConfig.parseInt(text3, -1);
            value--;
            return value >= 0 && value < modelRendererArray.length ? modelRendererArray[value] : null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   @Override
   public String[] getModelRendererNames() {
      return new String[]{"head", "stick1", "stick2", "stick3", "stick4", "stick5", "stick6", "stick7", "stick8", "stick9", "stick10", "stick11", "stick12"};
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase modelBase, float floatValue) {
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      RenderBlaze renderBlaze = new RenderBlaze(renderManager);
      renderBlaze.mainModel = modelBase;
      renderBlaze.shadowSize = floatValue;
      return renderBlaze;
   }
}
