import com.moon.events.subscription.Subscribe;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;

public class ScaledResolutionManager {
   private static final Minecraft aae = Minecraft.getMinecraft();
   private static ScaledResolution aaf = new ScaledResolution(aae);

   @Subscribe
   public void onResolution(ResolutionEvent resolutionEvent) {
      this.update();
   }

   @Subscribe
   public void onGuiScale(GuiScaleEvent guiScaleEvent) {
      this.update();
   }

   private void update() {
      aaf = new ScaledResolution(aae);
   }

   @Generated
   public static ScaledResolution getScaledResolution() {
      return aaf;
   }
}
