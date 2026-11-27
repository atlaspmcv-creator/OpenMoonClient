public final class Settings {
   public static GlobalSettings getGlobalSettings() {
      return MoonClient.getInstance().getGlobalSettings();
   }

   public static ThemeSection getTheme() {
      return getGlobalSettings().getTheme();
   }

   public static EffectsSection getEffects() {
      return getGlobalSettings().getEffects();
   }

   public static GeneralSection getGeneral() {
      return getGlobalSettings().getGeneral();
   }

   public static InventorySection getInventory() {
      return getGlobalSettings().getInventory();
   }
}
