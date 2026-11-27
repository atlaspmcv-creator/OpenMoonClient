import net.minecraft.client.gui.GuiOptionSlider;
import net.minecraft.client.settings.GameSettings;

public class GuiOptionSliderOF extends GuiOptionSlider implements IOptionControl {
   private GameSettings.Options option = null;

   public GuiOptionSliderOF(int value, int value2, int value3, GameSettings.Options options) {
      super(value, value2, value3, options);
      this.option = options;
   }

   @Override
   public GameSettings.Options getOption() {
      return this.option;
   }
}
