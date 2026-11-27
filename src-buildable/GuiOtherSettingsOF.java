import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiOptionButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;

public class GuiOtherSettingsOF extends GuiScreen implements GuiYesNoCallback {
   private final GuiScreen prevScreen;
   protected String title;
   private final GameSettings settings;
   private static final GameSettings.Options[] enumOptions = new GameSettings.Options[]{
      GameSettings.Options.LAGOMETER,
      GameSettings.Options.PROFILER,
      GameSettings.Options.SHOW_FPS,
      GameSettings.Options.ADVANCED_TOOLTIPS,
      GameSettings.Options.WEATHER,
      GameSettings.Options.TIME,
      GameSettings.Options.USE_FULLSCREEN,
      GameSettings.Options.FULLSCREEN_MODE,
      GameSettings.Options.ANAGLYPH,
      GameSettings.Options.AUTOSAVE_TICKS,
      GameSettings.Options.SCREENSHOT_SIZE,
      GameSettings.Options.SHOW_GL_ERRORS
   };
   private final TooltipManager tooltipManager = new TooltipManager(this, new TooltipProviderOptions());

   public GuiOtherSettingsOF(GuiScreen guiScreen, GameSettings gameSettings) {
      this.prevScreen = guiScreen;
      this.settings = gameSettings;
   }

   public void initGui() {
      this.title = I18n.format("of.options.otherTitle");
      this.buttonList.clear();

      for (int value = 0; value < enumOptions.length; value++) {
         GameSettings.Options options = enumOptions[value];
         int value2 = this.width / 2 - 155 + value % 2 * 160;
         int value3 = this.height / 6 + 21 * (value / 2) - 12;
         if (!options.getEnumFloat()) {
            this.buttonList.add(new GuiOptionButtonOF(options.returnEnumOrdinal(), value2, value3, options, this.settings.getKeyBinding(options)));
         } else {
            this.buttonList.add(new GuiOptionSliderOF(options.returnEnumOrdinal(), value2, value3, options));
         }
      }

      this.buttonList.add(new GuiButton(210, this.width / 2 - 100, this.height / 6 + 168 + 11 - 44, I18n.format("of.options.other.reset")));
      this.buttonList.add(new GuiButton(200, this.width / 2 - 100, this.height / 6 + 168 + 11, I18n.format("gui.done")));
   }

   protected void actionPerformed(GuiButton guiButton) {
      if (guiButton.enabled) {
         if (guiButton.id < 200 && guiButton instanceof GuiOptionButton) {
            this.settings.setOptionValue(((GuiOptionButton)guiButton).returnEnumOptions(), 1);
            guiButton.displayString = this.settings.getKeyBinding(GameSettings.Options.getEnumOptions(guiButton.id));
         }

         if (guiButton.id == 200) {
            this.mc.gameSettings.YH();
            this.mc.displayGuiScreen(this.prevScreen);
         }

         if (guiButton.id == 210) {
            this.mc.gameSettings.YH();
            GuiYesNo guiYesNo = new GuiYesNo(this, I18n.format("of.message.other.reset"), "", 9999);
            this.mc.displayGuiScreen(guiYesNo);
         }
      }
   }

   @Override
   public void confirmClicked(boolean flag, int value) {
      if (flag) {
         this.mc.gameSettings.YP();
      }

      this.mc.displayGuiScreen(this);
   }

   public void drawScreen(int value, int value2, float floatValue) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, this.title, this.width / 2, 15, 16777215);
      super.drawScreen(value, value2, floatValue);
      this.tooltipManager.drawTooltips(value, value2, this.buttonList);
   }
}
