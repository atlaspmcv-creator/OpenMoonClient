import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelChest;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityEnderChestRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntityEnderChest;

public class ModelAdapterEnderChest extends ModelAdapter {
   public ModelAdapterEnderChest() {
      super(TileEntityEnderChest.class, "ender_chest", 0.0F);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelChest();
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (modelBase instanceof ModelChest modelChest) {
         return text.equals("lid") ? modelChest.chestLid : (text.equals("base") ? modelChest.chestBelow : (text.equals("knob") ? modelChest.chestKnob : null));
      } else {
         return null;
      }
   }

   @Override
   public String[] getModelRendererNames() {
      return new String[]{"lid", "base", "knob"};
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase modelBase, float floatValue) {
      TileEntityRendererDispatcher tileEntityRendererDispatcher = TileEntityRendererDispatcher.instance;
      TileEntitySpecialRenderer tileEntitySpecialRenderer = tileEntityRendererDispatcher.getSpecialRendererByClass(TileEntityEnderChest.class);
      if (!(tileEntitySpecialRenderer instanceof TileEntityEnderChestRenderer)) {
         return null;
      }

      if (tileEntitySpecialRenderer.Vk() == null) {
         tileEntitySpecialRenderer = new TileEntityEnderChestRenderer();
         tileEntitySpecialRenderer.setRendererDispatcher(tileEntityRendererDispatcher);
      }

      ((TileEntityEnderChestRenderer)tileEntitySpecialRenderer).field_147521_c = (ModelChest)modelBase;
      return tileEntitySpecialRenderer;
   }
}
