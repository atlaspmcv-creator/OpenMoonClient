import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelSpider;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderSpider;
import net.minecraft.entity.monster.EntitySpider;

public class ModelAdapterSpider extends ModelAdapter {
   public ModelAdapterSpider() {
      super(EntitySpider.class, "spider", 1.0F);
   }

   protected ModelAdapterSpider(Class clazz, String text, float floatValue) {
      super(clazz, text, floatValue);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelSpider();
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (modelBase instanceof ModelSpider modelSpider) {
         return text.equals("head")
            ? modelSpider.spiderHead
            : (
               text.equals("neck")
                  ? modelSpider.spiderNeck
                  : (
                     text.equals("body")
                        ? modelSpider.spiderBody
                        : (
                           text.equals("leg1")
                              ? modelSpider.spiderLeg1
                              : (
                                 text.equals("leg2")
                                    ? modelSpider.spiderLeg2
                                    : (
                                       text.equals("leg3")
                                          ? modelSpider.spiderLeg3
                                          : (
                                             text.equals("leg4")
                                                ? modelSpider.spiderLeg4
                                                : (
                                                   text.equals("leg5")
                                                      ? modelSpider.spiderLeg5
                                                      : (
                                                         text.equals("leg6")
                                                            ? modelSpider.spiderLeg6
                                                            : (text.equals("leg7") ? modelSpider.spiderLeg7 : (text.equals("leg8") ? modelSpider.spiderLeg8 : null))
                                                      )
                                                )
                                          )
                                    )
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
      return new String[]{"head", "neck", "body", "leg1", "leg2", "leg3", "leg4", "leg5", "leg6", "leg7", "leg8"};
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase modelBase, float floatValue) {
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      RenderSpider renderSpider = new RenderSpider(renderManager);
      renderSpider.mainModel = modelBase;
      renderSpider.shadowSize = floatValue;
      return renderSpider;
   }
}
