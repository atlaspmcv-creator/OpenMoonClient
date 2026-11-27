import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelMinecart;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderMinecart;
import net.minecraft.entity.item.EntityMinecart;

public class ModelAdapterMinecart extends ModelAdapter {
   public ModelAdapterMinecart() {
      super(EntityMinecart.class, "minecart", 0.5F);
   }

   protected ModelAdapterMinecart(Class clazz, String text, float floatValue) {
      super(clazz, text, floatValue);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelMinecart();
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (modelBase instanceof ModelMinecart modelMinecart) {
         return text.equals("bottom")
            ? modelMinecart.sideModels[0]
            : (
               text.equals("back")
                  ? modelMinecart.sideModels[1]
                  : (
                     text.equals("front")
                        ? modelMinecart.sideModels[2]
                        : (
                           text.equals("right")
                              ? modelMinecart.sideModels[3]
                              : (text.equals("left") ? modelMinecart.sideModels[4] : (text.equals("dirt") ? modelMinecart.sideModels[5] : null))
                        )
                  )
            );
      } else {
         return null;
      }
   }

   @Override
   public String[] getModelRendererNames() {
      return new String[]{"bottom", "back", "front", "right", "left", "dirt"};
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase modelBase, float floatValue) {
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      RenderMinecart renderMinecart = new RenderMinecart(renderManager);
      renderMinecart.modelMinecart = modelBase;
      renderMinecart.shadowSize = floatValue;
      return renderMinecart;
   }
}
