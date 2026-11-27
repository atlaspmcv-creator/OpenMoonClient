import net.minecraft.client.gui.GuiOptionButton;
import net.minecraft.client.settings.GameSettings;

public class GuiOptionButtonOF extends GuiOptionButton implements IOptionControl {
   private GameSettings.Options option = null;

   public GuiOptionButtonOF(int value, int value2, int value3, GameSettings.Options options, String text) {
      super(value, value2, value3, options, text);
      this.option = options;
   }

   @Override
   public GameSettings.Options getOption() {
      return this.option;
   }
}
