import net.minecraft.client.model.ModelBanner;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityBannerRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntityBanner;

public class ModelAdapterBanner extends ModelAdapter {
   public ModelAdapterBanner() {
      super(TileEntityBanner.class, "banner", 0.0F);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelBanner();
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (modelBase instanceof ModelBanner modelBanner) {
         return text.equals("slate") ? modelBanner.bannerSlate : (text.equals("stand") ? modelBanner.bannerStand : (text.equals("top") ? modelBanner.bannerTop : null));
      } else {
         return null;
      }
   }

   @Override
   public String[] getModelRendererNames() {
      return new String[]{"slate", "stand", "top"};
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase modelBase, float floatValue) {
      TileEntityRendererDispatcher tileEntityRendererDispatcher = TileEntityRendererDispatcher.instance;
      TileEntitySpecialRenderer tileEntitySpecialRenderer = tileEntityRendererDispatcher.getSpecialRendererByClass(TileEntityBanner.class);
      if (!(tileEntitySpecialRenderer instanceof TileEntityBannerRenderer)) {
         return null;
      }

      if (tileEntitySpecialRenderer.Vk() == null) {
         tileEntitySpecialRenderer = new TileEntityBannerRenderer();
         tileEntitySpecialRenderer.setRendererDispatcher(tileEntityRendererDispatcher);
      }

      ((TileEntityBannerRenderer)tileEntitySpecialRenderer).bannerModel = (ModelBanner)modelBase;
      return tileEntitySpecialRenderer;
   }
}
