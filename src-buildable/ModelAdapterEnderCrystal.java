import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelEnderCrystal;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.tileentity.RenderEnderCrystal;
import net.minecraft.entity.item.EntityEnderCrystal;

public class ModelAdapterEnderCrystal extends ModelAdapter {
   public ModelAdapterEnderCrystal() {
      this("end_crystal");
   }

   protected ModelAdapterEnderCrystal(String text) {
      super(EntityEnderCrystal.class, text, 0.5F);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelEnderCrystal(0.0F, true);
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (modelBase instanceof ModelEnderCrystal modelEnderCrystal) {
         return text.equals("cube") ? modelEnderCrystal.cube : (text.equals("glass") ? modelEnderCrystal.glass : (text.equals("base") ? modelEnderCrystal.base : null));
      } else {
         return null;
      }
   }

   @Override
   public String[] getModelRendererNames() {
      return new String[]{"cube", "glass", "base"};
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase modelBase, float floatValue) {
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      Render render = renderManager.getSkinMap().get(EntityEnderCrystal.class);
      if (render instanceof RenderEnderCrystal renderEnderCrystal) {
         renderEnderCrystal.modelEnderCrystal = modelBase;
         renderEnderCrystal.shadowSize = floatValue;
         return renderEnderCrystal;
      } else {
         OptiFineConfig.warn("Not an instance of RenderEnderCrystal: " + render);
         return null;
      }
   }
}
