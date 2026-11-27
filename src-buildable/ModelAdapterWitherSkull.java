import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelSkeletonHead;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.tileentity.RenderWitherSkull;
import net.minecraft.entity.projectile.EntityWitherSkull;

public class ModelAdapterWitherSkull extends ModelAdapter {
   public ModelAdapterWitherSkull() {
      super(EntityWitherSkull.class, "wither_skull", 0.0F);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelSkeletonHead();
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (modelBase instanceof ModelSkeletonHead modelSkeletonHead) {
         return text.equals("head") ? modelSkeletonHead.skeletonHead : null;
      } else {
         return null;
      }
   }

   @Override
   public String[] getModelRendererNames() {
      return new String[]{"head"};
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase modelBase, float floatValue) {
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      RenderWitherSkull renderWitherSkull = new RenderWitherSkull(renderManager);
      renderWitherSkull.skeletonHeadModel = (ModelSkeletonHead)modelBase;
      renderWitherSkull.shadowSize = floatValue;
      return renderWitherSkull;
   }
}
