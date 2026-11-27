import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.layers.LayerArrow;
import net.minecraft.client.renderer.entity.layers.LayerCape;
import net.minecraft.client.renderer.entity.layers.LayerDeadmau5Head;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.client.renderer.entity.layers.LayerHeldItemWitch;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.EntityLivingBase;

public final class LayerUtils {
   private static Camera moduleCamera;

   public static boolean isHiddenByLod(EntityLivingBase entity) {
      if (moduleCamera == null) {
         moduleCamera = MoonClient.getInstance().getModuleManager().getByClass(Camera.class);
      }

      if (moduleCamera.isEnabled() && moduleCamera.layerLod.getValue()) {
         Minecraft mc = Minecraft.getMinecraft();
         if (mc.thePlayer != null && entity != mc.thePlayer && (!mc.getRenderManager().VB() || mc.getRenderManager().Vx())) {
            double doubleValue = moduleCamera.layerLodDistance.getValue().intValue();
            return entity.getDistanceSqToEntity(mc.thePlayer) > doubleValue * doubleValue;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean isPlayerLayer(LayerRenderer<?> layerRenderer) {
      return layerRenderer instanceof LayerHeldItem
         || layerRenderer instanceof LayerHeldItemWitch
         || layerRenderer instanceof LayerArrow
         || layerRenderer instanceof LayerCape
         || layerRenderer instanceof LayerDeadmau5Head
         || layerRenderer instanceof PlayerItemsLayer;
   }
}
