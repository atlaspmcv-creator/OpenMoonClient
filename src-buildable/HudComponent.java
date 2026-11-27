import net.minecraft.client.Minecraft;

public interface HudComponent {
   Minecraft minecraft = Minecraft.getMinecraft();

   void renderRect(RenderTask task);

   void renderRoundedRect(RenderTask task);

   void renderOverlay(RenderTask task);

   void renderContent(RenderTask task);

   void renderFallbackText();

   default int getColor(float floatValue, HUD hUD, HUD.ColorMode colorMode, int value, int value2) {
      return this.getColor(floatValue, 4500.0, hUD, colorMode, value, value2);
   }

   default int getColor(float floatValue, double doubleValue, HUD hUD, HUD.ColorMode colorMode, int value, int value2) {
      int value3 = colorMode.ordinal();
      if (colorMode == HUD.ColorMode.SYNC) {
         value = HudColors.getPrimaryColor();
         value2 = HudColors.getSecondaryColor();
         value3 = HudColors.getTextColorMode().ordinal() + 1;
      }

      int value4 = -1;
      long longValue = System.currentTimeMillis();
      switch (value3) {
         case 2:
            long longValue2 = (long)(1.5 * doubleValue);
            int[] valueArray = new int[]{value, value2, value, value2, value, value2, value};
            value4 = ColorUtils.getGradientColor(valueArray, (float)((longValue + (int)floatValue * -100L) % longValue2) / ((float)longValue2 / 2.0F));
            break;
         case 3:
            long longValue3 = (long)(1.5 * doubleValue);
            int value5 = new java.awt.Color(value).darker().darker().getRGB();
            int[] valueArray2 = new int[]{value, value5, value, value5, value, value5, value};
            value4 = ColorUtils.getGradientColor(valueArray2, (float)((longValue + (int)floatValue * -100L) % longValue3) / ((float)longValue3 / 2.0F));
            break;
         default:
            return value;
      }

      return value4;
   }
}
