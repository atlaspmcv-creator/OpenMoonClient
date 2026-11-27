import lombok.Generated;

public class ThemeSection extends SettingsSection {
   public static final int PE = -16744453;
   private final ColorSetting accent = ColorSetting.builder("accent")
      .defaultValue("Accent", -16744453)
      .tooltip("Used by menus, buttons and notifications")
      .build();

   public ThemeSection() {
      super("theme", "Theme", "Accent color used by menus, buttons and notifications", "\ue40a");
   }

   public int getAccentColor() {
      return this.accent.getValue() | 0xFF000000;
   }

   @Generated
   public ColorSetting getAccent() {
      return this.accent;
   }
}
