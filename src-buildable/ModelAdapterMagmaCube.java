import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelMagmaCube;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderMagmaCube;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.monster.EntityMagmaCube;

public class ModelAdapterMagmaCube extends ModelAdapter {
   public ModelAdapterMagmaCube() {
      super(EntityMagmaCube.class, "magma_cube", 0.5F);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelMagmaCube();
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (modelBase instanceof ModelMagmaCube modelMagmaCube) {
         if (text.equals("core")) {
            return modelMagmaCube.core;
         }

         String text2 = "segment";
         if (text.startsWith(text2)) {
            ModelRenderer[] modelRendererArray = modelMagmaCube.segments;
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
      return new String[]{"core", "segment1", "segment2", "segment3", "segment4", "segment5", "segment6", "segment7", "segment8"};
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase modelBase, float floatValue) {
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      RenderMagmaCube renderMagmaCube = new RenderMagmaCube(renderManager);
      renderMagmaCube.mainModel = modelBase;
      renderMagmaCube.shadowSize = floatValue;
      return renderMagmaCube;
   }
}
