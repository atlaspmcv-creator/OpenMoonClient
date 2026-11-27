import java.util.function.Supplier;
import lombok.Generated;

public class IndividualModuleColorPredicate implements Supplier<Boolean> {
   private final HUD hud;

   public Boolean get() {
      return this.hud.getAlEnabled().getValue() && HudColors.getTextColorMode() == HUD.TextColorMode.INDIVIDUAL;
   }

   @Generated
   public IndividualModuleColorPredicate(HUD hUD) {
      this.hud = hUD;
   }
}
