public final class HudColors {
   private static HUD hud;

   public static HUD getHud() {
      if (hud == null) {
         hud = MoonClient.getInstance().getModuleManager().getByClass(HUD.class);
      }

      return hud;
   }

   public static int getPrimaryColor() {
      return getHud().getAlClickguiColor().getValue() ? Settings.getTheme().getAccentColor() : getHud().getAlColorOne().getValue();
   }

   public static int getSecondaryColor() {
      return getHud().getAlColorTwo().getValue();
   }

   public static HUD.TextColorMode getTextColorMode() {
      return getHud().getAlTextColor().getValue();
   }

   public static float getFadeOffset() {
      return getHud().getAlFadeOffset().getValue();
   }

   public static int L(float floatValue) {
      int value = getPrimaryColor();
      int value2 = getSecondaryColor();
      long longValue = 6750L;
      double doubleValue = (float)((System.currentTimeMillis() + (int)floatValue * -100L) % longValue) / ((float)longValue / 2.0F);

      return switch (getTextColorMode()) {
         case GRADIENT -> ColorUtils.getGradientColor(new int[]{value, value2, value, value2, value, value2, value}, doubleValue);
         case PULSING -> {
            int value3 = new java.awt.Color(value).darker().darker().getRGB();
            yield ColorUtils.getGradientColor(new int[]{value, value3, value, value3, value, value3, value}, doubleValue);
         }
         default -> value;
      };
   }
}
