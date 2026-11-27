import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelSquid;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderSquid;
import net.minecraft.entity.passive.EntitySquid;

public class ModelAdapterSquid extends ModelAdapter {
   public ModelAdapterSquid() {
      super(EntitySquid.class, "squid", 0.7F);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelSquid();
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (modelBase instanceof ModelSquid modelSquid) {
         if (text.equals("body")) {
            return modelSquid.squidBody;
         }

         String text2 = "tentacle";
         if (text.startsWith(text2)) {
            ModelRenderer[] modelRendererArray = modelSquid.squidTentacles;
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
      return new String[]{"body", "tentacle1", "tentacle2", "tentacle3", "tentacle4", "tentacle5", "tentacle6", "tentacle7", "tentacle8"};
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase modelBase, float floatValue) {
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      return new RenderSquid(renderManager, modelBase, floatValue);
   }
}
