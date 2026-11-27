public class SettingTooltip extends Tooltip {
   private final SettingComponent YJ;

   public SettingTooltip(SettingComponent settingComponent) {
      super(settingComponent.AU().getTooltip());
      this.YJ = settingComponent;
   }

   @Override
   public boolean shouldShow() {
      return this.YJ.AT();
   }
}
