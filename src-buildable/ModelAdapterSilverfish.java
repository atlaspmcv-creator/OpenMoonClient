import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelSilverfish;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderSilverfish;
import net.minecraft.entity.monster.EntitySilverfish;

public class ModelAdapterSilverfish extends ModelAdapter {
   public ModelAdapterSilverfish() {
      super(EntitySilverfish.class, "silverfish", 0.3F);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelSilverfish();
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (!(modelBase instanceof ModelSilverfish modelSilverfish)) {
         return null;
      } else {
         String text2 = "body";
         if (text.startsWith(text2)) {
            ModelRenderer[] modelRendererArray = modelSilverfish.silverfishBodyParts;
            if (modelRendererArray == null) {
               return null;
            }

            String text3 = text.substring(text2.length());
            int value = OptiFineConfig.parseInt(text3, -1);
            value--;
            return value >= 0 && value < modelRendererArray.length ? modelRendererArray[value] : null;
         } else {
            String text4 = "wing";
            if (text.startsWith(text4)) {
               ModelRenderer[] modelRendererArray2 = modelSilverfish.silverfishWings;
               if (modelRendererArray2 == null) {
                  return null;
               }

               String text5 = text.substring(text4.length());
               int value2 = OptiFineConfig.parseInt(text5, -1);
               value2--;
               return value2 >= 0 && value2 < modelRendererArray2.length ? modelRendererArray2[value2] : null;
            } else {
               return null;
            }
         }
      }
   }

   @Override
   public String[] getModelRendererNames() {
      return new String[]{"body1", "body2", "body3", "body4", "body5", "body6", "body7", "wing1", "wing2", "wing3"};
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase modelBase, float floatValue) {
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      RenderSilverfish renderSilverfish = new RenderSilverfish(renderManager);
      renderSilverfish.mainModel = modelBase;
      renderSilverfish.shadowSize = floatValue;
      return renderSilverfish;
   }
}
