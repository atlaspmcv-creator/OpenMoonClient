import lombok.Generated;

public class GeneralSection extends SettingsSection {
   private final BooleanSetting applyConfigTheme = BooleanSetting.builder("apply-config-theme")
      .defaultValue("Load Config Theme", true)
      .tooltip("When disabled, loading a config keeps your theme and effects")
      .build();

   public GeneralSection() {
      super("general", "General", "How configs are applied", "\ue8b8");
   }

   @Generated
   public BooleanSetting getApplyConfigTheme() {
      return this.applyConfigTheme;
   }
}
