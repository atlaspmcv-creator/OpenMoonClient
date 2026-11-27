import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiOptionButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;

public class GuiPerformanceSettingsOF extends GuiScreen {
   private static final GameSettings.Options[] options = new GameSettings.Options[]{
      GameSettings.Options.SMOOTH_FPS,
      GameSettings.Options.SMOOTH_WORLD,
      GameSettings.Options.FAST_MATH,
      GameSettings.Options.CHUNK_UPDATES,
      GameSettings.Options.CHUNK_UPDATES_DYNAMIC,
      GameSettings.Options.RENDER_REGIONS,
      GameSettings.Options.LAZY_CHUNK_LOADING,
      GameSettings.Options.SMART_ANIMATIONS
   };
   private final GuiScreen prevScreen;
   private final GameSettings gameSettings;
   private final TooltipManager settings = new TooltipManager(this, new TooltipProviderOptions());
   protected String title;

   public GuiPerformanceSettingsOF(GuiScreen guiScreen, GameSettings gameSettings2) {
      this.prevScreen = guiScreen;
      this.gameSettings = gameSettings2;
   }

   public void initGui() {
      this.title = I18n.format("of.options.performanceTitle");
      this.buttonList.clear();

      for (int value = 0; value < options.length; value++) {
         GameSettings.Options options2 = options[value];
         int value2 = this.width / 2 - 155 + value % 2 * 160;
         int value3 = this.height / 6 + 21 * (value / 2) - 12;
         if (!options2.getEnumFloat()) {
            this.buttonList.add(new GuiOptionButtonOF(options2.returnEnumOrdinal(), value2, value3, options2, this.gameSettings.getKeyBinding(options2)));
         } else {
            this.buttonList.add(new GuiOptionSliderOF(options2.returnEnumOrdinal(), value2, value3, options2));
         }
      }

      this.buttonList.add(new GuiButton(200, this.width / 2 - 100, this.height / 6 + 168 + 11, I18n.format("gui.done")));
   }

   protected void actionPerformed(GuiButton guiButton) {
      if (guiButton.enabled) {
         if (guiButton.id < 200 && guiButton instanceof GuiOptionButton) {
            this.gameSettings.setOptionValue(((GuiOptionButton)guiButton).returnEnumOptions(), 1);
            guiButton.displayString = this.gameSettings.getKeyBinding(GameSettings.Options.getEnumOptions(guiButton.id));
         }

         if (guiButton.id == 200) {
            this.mc.gameSettings.YH();
            this.mc.displayGuiScreen(this.prevScreen);
         }
      }
   }

   public void drawScreen(int value, int value2, float floatValue) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, this.title, this.width / 2, 15, 16777215);
      super.drawScreen(value, value2, floatValue);
      this.settings.drawTooltips(value, value2, this.buttonList);
   }
}
