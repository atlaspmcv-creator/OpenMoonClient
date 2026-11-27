import lombok.Generated;

public class IndividualModuleColorResetListener implements SettingChangeListener<Integer> {
   private final HUD pz;
   private final HudModuleList pA;

   public void accept(Integer integerValue, Integer integerValue2) {
      this.pz.a(this.pA);
   }

   @Generated
   public IndividualModuleColorResetListener(HUD hUD, HudModuleList hudModuleList) {
      this.pz = hUD;
      this.pA = hudModuleList;
   }
}
