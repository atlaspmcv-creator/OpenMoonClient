public final class Settings {
   public static GlobalSettings zs() {
      return MoonClient.getInstance().getGlobalSettings();
   }

   public static ThemeSection zm() {
      return zs().zm();
   }

   public static EffectsSection zn() {
      return zs().zn();
   }

   public static GeneralSection zo() {
      return zs().zo();
   }

   public static InventorySection zp() {
      return zs().zp();
   }
}
