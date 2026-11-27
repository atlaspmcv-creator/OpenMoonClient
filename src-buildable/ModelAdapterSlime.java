import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelSlime;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderSlime;
import net.minecraft.entity.monster.EntitySlime;

public class ModelAdapterSlime extends ModelAdapter {
   public ModelAdapterSlime() {
      super(EntitySlime.class, "slime", 0.25F);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelSlime(16);
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (modelBase instanceof ModelSlime modelSlime) {
         return text.equals("body")
            ? modelSlime.slimeBodies
            : (text.equals("left_eye") ? modelSlime.slimeLeftEye : (text.equals("right_eye") ? modelSlime.slimeRightEye : (text.equals("mouth") ? modelSlime.slimeMouth : null)));
      } else {
         return null;
      }
   }

   @Override
   public String[] getModelRendererNames() {
      return new String[]{"body", "left_eye", "right_eye", "mouth"};
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase modelBase, float floatValue) {
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      return new RenderSlime(renderManager, modelBase, floatValue);
   }
}
