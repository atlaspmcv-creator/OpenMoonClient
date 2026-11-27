import java.util.function.Supplier;
import lombok.Generated;

public class IndividualModuleColorPredicate implements Supplier<Boolean> {
   private final HUD pB;

   public Boolean get() {
      return this.pB.nc().getValue() && HudColors.qX() == HUD.TextColorMode.INDIVIDUAL;
   }

   @Generated
   public IndividualModuleColorPredicate(HUD hUD) {
      this.pB = hUD;
   }
}
