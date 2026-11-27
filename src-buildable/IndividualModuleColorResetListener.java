import lombok.Generated;

public class IndividualModuleColorResetListener implements SettingChangeListener<Integer> {
   private final HUD hud;
   private final HudModuleList moduleList;

   public void accept(Integer integerValue, Integer integerValue2) {
      this.hud.clearComponents(this.moduleList);
   }

   @Generated
   public IndividualModuleColorResetListener(HUD hUD, HudModuleList hudModuleList) {
      this.hud = hUD;
      this.moduleList = hudModuleList;
   }
}
