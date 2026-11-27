import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBook;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityEnchantmentTableRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntityEnchantmentTable;

public class ModelAdapterBook extends ModelAdapter {
   public ModelAdapterBook() {
      super(TileEntityEnchantmentTable.class, "book", 0.0F);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelBook();
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (modelBase instanceof ModelBook modelBook) {
         return text.equals("cover_right")
            ? modelBook.coverRight
            : (
               text.equals("cover_left")
                  ? modelBook.coverLeft
                  : (
                     text.equals("pages_right")
                        ? modelBook.pagesRight
                        : (
                           text.equals("pages_left")
                              ? modelBook.pagesLeft
                              : (
                                 text.equals("flipping_page_right")
                                    ? modelBook.flippingPageRight
                                    : (text.equals("flipping_page_left") ? modelBook.flippingPageLeft : (text.equals("book_spine") ? modelBook.bookSpine : null))
                              )
                        )
                  )
            );
      } else {
         return null;
      }
   }

   @Override
   public String[] getModelRendererNames() {
      return new String[]{"cover_right", "cover_left", "pages_right", "pages_left", "flipping_page_right", "flipping_page_left", "book_spine"};
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase modelBase, float floatValue) {
      TileEntityRendererDispatcher tileEntityRendererDispatcher = TileEntityRendererDispatcher.instance;
      TileEntitySpecialRenderer tileEntitySpecialRenderer = tileEntityRendererDispatcher.getSpecialRendererByClass(TileEntityEnchantmentTable.class);
      if (!(tileEntitySpecialRenderer instanceof TileEntityEnchantmentTableRenderer)) {
         return null;
      }

      if (tileEntitySpecialRenderer.Vk() == null) {
         tileEntitySpecialRenderer = new TileEntityEnchantmentTableRenderer();
         tileEntitySpecialRenderer.setRendererDispatcher(tileEntityRendererDispatcher);
      }

      ((TileEntityEnchantmentTableRenderer)tileEntitySpecialRenderer).field_147541_c = (ModelBook)modelBase;
      return tileEntitySpecialRenderer;
   }
}
