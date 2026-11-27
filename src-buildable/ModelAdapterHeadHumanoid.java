import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelHumanoidHead;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelSkeletonHead;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySkullRenderer;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntitySkull;

public class ModelAdapterHeadHumanoid extends ModelAdapter {
   public ModelAdapterHeadHumanoid() {
      super(TileEntitySkull.class, "head_humanoid", 0.0F);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelHumanoidHead();
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (modelBase instanceof ModelHumanoidHead modelHumanoidHead) {
         return text.equals("head") ? modelHumanoidHead.skeletonHead : (text.equals("head2") ? modelHumanoidHead.head : null);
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
      TileEntityRendererDispatcher tileEntityRendererDispatcher = TileEntityRendererDispatcher.instance;
      TileEntitySpecialRenderer tileEntitySpecialRenderer = tileEntityRendererDispatcher.getSpecialRendererByClass(TileEntitySkull.class);
      if (!(tileEntitySpecialRenderer instanceof TileEntitySkullRenderer)) {
         return null;
      }

      if (tileEntitySpecialRenderer.Vk() == null) {
         tileEntitySpecialRenderer = new TileEntitySkullRenderer();
         tileEntitySpecialRenderer.setRendererDispatcher(tileEntityRendererDispatcher);
      }

      ((TileEntitySkullRenderer)tileEntitySpecialRenderer).humanoidHead = (ModelSkeletonHead)modelBase;
      return tileEntitySpecialRenderer;
   }
}
