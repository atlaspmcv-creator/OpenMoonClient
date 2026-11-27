import net.minecraft.client.Minecraft;

public interface HudComponent {
   Minecraft yM = Minecraft.getMinecraft();

   void e(RenderTask task);

   void f(RenderTask task);

   void g(RenderTask task);

   void h(RenderTask task);

   void qJ();

   default int a(float floatValue, HUD hUD, HUD.ColorMode colorMode, int value, int value2) {
      return this.a(floatValue, 4500.0, hUD, colorMode, value, value2);
   }

   default int a(float floatValue, double doubleValue, HUD hUD, HUD.ColorMode colorMode, int value, int value2) {
      int value3 = colorMode.ordinal();
      if (colorMode == HUD.ColorMode.SYNC) {
         value = HudColors.qV();
         value2 = HudColors.qW();
         value3 = HudColors.qX().ordinal() + 1;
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
