import java.util.Map;
import java.util.Set;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.model.ModelPlayer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.EntityLivingBase;

public class PlayerItemsLayer implements LayerRenderer {
   private RenderPlayer renderPlayer = null;

   public PlayerItemsLayer(RenderPlayer renderPlayer2) {
      this.renderPlayer = renderPlayer2;
   }

   public void doRenderLayer(EntityLivingBase entity, float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, float floatValue7) {
      this.renderEquippedItems(entity, floatValue7, floatValue3);
   }

   protected void renderEquippedItems(EntityLivingBase entity, float floatValue, float floatValue2) {
      if (OptiFineConfig.axj() && entity instanceof AbstractClientPlayer abstractClientPlayer) {
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.disableRescaleNormal();
         GlStateManager.enableCull();
         ModelPlayer modelPlayer = this.renderPlayer.getMainModel();
         PlayerConfigurations.renderPlayerItems(modelPlayer, abstractClientPlayer, floatValue, floatValue2);
         GlStateManager.disableCull();
      }
   }

   public boolean shouldCombineTextures() {
      return false;
   }

   public static void register(Map map) {
      Set set = map.keySet();
      boolean flag = false;

      for (Object object : set) {
         if (map.get(object) instanceof RenderPlayer renderPlayer2) {
            renderPlayer2.addLayer(new PlayerItemsLayer(renderPlayer2));
            flag = true;
         }
      }

      if (!flag) {
         OptiFineConfig.warn("PlayerItemsLayer not registered");
      }
   }
}
