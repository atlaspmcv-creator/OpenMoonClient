import net.minecraft.client.gui.ScaledResolution;

public class ClickGuiState {
   public static boolean RE;
   public static float RF;
   public static boolean RH;
   public static String RI = "";

   public static float getGuiWidth() {
      ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
      return scaledResolution.getScaledWidth() / AB();
   }

   public static float AA() {
      ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
      return scaledResolution.getScaledHeight() / AB();
   }

   private static float AB() {
      return RF <= 0.0F ? 1.0F : RF;
   }
}
