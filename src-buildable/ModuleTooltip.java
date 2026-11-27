public class ModuleTooltip extends Tooltip {
   private final ModuleButton YI;

   public ModuleTooltip(ModuleButton moduleButton) {
      super(moduleButton.module().getDescription());
      this.YI = moduleButton;
   }

   @Override
   protected String getDescription() {
      boolean flag = this.YI.getSettingComponents().stream().anyMatch(settingComponent -> settingComponent.isVisible());
      return (flag ? "Right-click: settings   |   " : "") + "Middle-click: bind";
   }

   @Override
   public boolean shouldShow() {
      return this.YI.AT();
   }
}
