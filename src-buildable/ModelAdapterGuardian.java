import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelGuardian;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderGuardian;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.monster.EntityGuardian;

public class ModelAdapterGuardian extends ModelAdapter {
   public ModelAdapterGuardian() {
      super(EntityGuardian.class, "guardian", 0.5F);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelGuardian();
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (!(modelBase instanceof ModelGuardian modelGuardian)) {
         return null;
      } else {
         if (text.equals("body")) {
            return modelGuardian.guardianBody;
         }

         if (text.equals("eye")) {
            return modelGuardian.guardianEye;
         }

         String text2 = "spine";
         if (text.startsWith(text2)) {
            ModelRenderer[] modelRendererArray = modelGuardian.guardianSpines;
            if (modelRendererArray == null) {
               return null;
            }

            String text3 = text.substring(text2.length());
            int value = OptiFineConfig.parseInt(text3, -1);
            value--;
            return value >= 0 && value < modelRendererArray.length ? modelRendererArray[value] : null;
         } else {
            String text4 = "tail";
            if (text.startsWith(text4)) {
               ModelRenderer[] modelRendererArray2 = modelGuardian.guardianTail;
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
      return new String[]{
         "body",
         "eye",
         "spine1",
         "spine2",
         "spine3",
         "spine4",
         "spine5",
         "spine6",
         "spine7",
         "spine8",
         "spine9",
         "spine10",
         "spine11",
         "spine12",
         "tail1",
         "tail2",
         "tail3"
      };
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase modelBase, float floatValue) {
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      RenderGuardian renderGuardian = new RenderGuardian(renderManager);
      renderGuardian.mainModel = modelBase;
      renderGuardian.shadowSize = floatValue;
      return renderGuardian;
   }
}
