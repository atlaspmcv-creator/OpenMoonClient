public final class HudColors {
   private static HUD pr;

   public static HUD qM() {
      if (pr == null) {
         pr = MoonClient.getInstance().getModuleManager().getByClass(HUD.class);
      }

      return pr;
   }

   public static int qV() {
      return qM().nl().getValue() ? Settings.zm().zK() : qM().nm().getValue();
   }

   public static int qW() {
      return qM().nn().getValue();
   }

   public static HUD.TextColorMode qX() {
      return qM().nk().getValue();
   }

   public static float qY() {
      return qM().no().getValue();
   }

   public static int L(float floatValue) {
      int value = qV();
      int value2 = qW();
      long longValue = 6750L;
      double doubleValue = (float)((System.currentTimeMillis() + (int)floatValue * -100L) % longValue) / ((float)longValue / 2.0F);

      return switch (qX()) {
         case GRADIENT -> ColorUtils.getGradientColor(new int[]{value, value2, value, value2, value, value2, value}, doubleValue);
         case PULSING -> {
            int value3 = new java.awt.Color(value).darker().darker().getRGB();
            yield ColorUtils.getGradientColor(new int[]{value, value3, value, value3, value, value3, value}, doubleValue);
         }
         default -> value;
      };
   }
}
