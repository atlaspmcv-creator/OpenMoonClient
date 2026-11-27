public class ModuleTooltip extends Tooltip {
   private final ModuleButton YI;

   public ModuleTooltip(ModuleButton moduleButton) {
      super(moduleButton.module().getDescription());
      this.YI = moduleButton;
   }

   @Override
   protected String Aw() {
      boolean flag = this.YI.yB().stream().anyMatch(settingComponent -> settingComponent.qL());
      return (flag ? "Right-click: settings   |   " : "") + "Middle-click: bind";
   }

   @Override
   public boolean Ax() {
      return this.YI.AT();
   }
}
