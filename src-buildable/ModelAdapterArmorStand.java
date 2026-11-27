import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelArmorStand;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.ArmorStandRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.item.EntityArmorStand;

public class ModelAdapterArmorStand extends ModelAdapterBiped {
   public ModelAdapterArmorStand() {
      super(EntityArmorStand.class, "armor_stand", 0.0F);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelArmorStand();
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase modelBase, String text) {
      if (modelBase instanceof ModelArmorStand modelArmorStand) {
         return text.equals("right")
            ? modelArmorStand.standRightSide
            : (
               text.equals("left")
                  ? modelArmorStand.standLeftSide
                  : (text.equals("waist") ? modelArmorStand.standWaist : (text.equals("base") ? modelArmorStand.standBase : super.getModelRenderer(modelArmorStand, text)))
            );
      } else {
         return null;
      }
   }

   @Override
   public String[] getModelRendererNames() {
      String[] textArray = super.getModelRendererNames();
      return (String[])OptiFineConfig.addObjectsToArray(textArray, new String[]{"right", "left", "waist", "base"});
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase modelBase, float floatValue) {
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      ArmorStandRenderer armorStandRenderer = new ArmorStandRenderer(renderManager);
      armorStandRenderer.mainModel = modelBase;
      armorStandRenderer.shadowSize = floatValue;
      return armorStandRenderer;
   }
}
