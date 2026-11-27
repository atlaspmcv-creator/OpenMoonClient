import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelWither;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderWither;
import net.minecraft.entity.boss.EntityWither;

public class ModelAdapterWither extends ModelAdapter {
   public ModelAdapterWither() {
      super(EntityWither.class, "wither", 0.5F);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelWither(0.0F);
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (!(modelBase instanceof ModelWither modelWither)) {
         return null;
      } else {
         String text2 = "body";
         if (text.startsWith(text2)) {
            ModelRenderer[] modelRendererArray = modelWither.bodyParts;
            if (modelRendererArray == null) {
               return null;
            }

            String text3 = text.substring(text2.length());
            int value = OptiFineConfig.parseInt(text3, -1);
            value--;
            return value >= 0 && value < modelRendererArray.length ? modelRendererArray[value] : null;
         } else {
            String text4 = "head";
            if (text.startsWith(text4)) {
               ModelRenderer[] modelRendererArray2 = modelWither.heads;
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
      return new String[]{"body1", "body2", "body3", "head1", "head2", "head3"};
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase modelBase, float floatValue) {
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      RenderWither renderWither = new RenderWither(renderManager);
      renderWither.mainModel = modelBase;
      renderWither.shadowSize = floatValue;
      return renderWither;
   }
}
