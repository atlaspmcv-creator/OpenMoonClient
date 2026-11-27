import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.MathHelper;

public class GuiShaderOptions extends GuiScreenOF {
   private final GuiScreen prevScreen;
   protected String title;
   private final GameSettings settings;
   private final TooltipManager tooltipManager = new TooltipManager(this, new TooltipProviderShaderOptions());
   private String screenName = null;
   private String screenText = null;
   private boolean changed = false;
   public static final String OPTION_PROFILE = "<profile>";
   public static final String OPTION_EMPTY = "<empty>";
   public static final String OPTION_REST = "*";

   public GuiShaderOptions(GuiScreen guiScreen, GameSettings gameSettings) {
      this.title = "Shader Options";
      this.prevScreen = guiScreen;
      this.settings = gameSettings;
   }

   public GuiShaderOptions(GuiScreen guiScreen, GameSettings gameSettings, String text) {
      this(guiScreen, gameSettings);
      this.screenName = text;
      if (text != null) {
         this.screenText = Shaders.translate("screen." + text, text);
      }
   }

   public void initGui() {
      this.title = I18n.format("of.options.shaderOptionsTitle");
      byte byteValue = 100;
      int value = 0;
      byte byteValue2 = 30;
      byte byteValue3 = 20;
      byte byteValue4 = 120;
      byte byteValue5 = 20;
      int value2 = Shaders.getShaderPackColumns(this.screenName, 2);
      ShaderOption[] shaderOptionArray = Shaders.getShaderPackOptions(this.screenName);
      if (shaderOptionArray != null) {
         int value3 = MathHelper.ceiling_double_int(shaderOptionArray.length / 9.0);
         if (value2 < value3) {
            value2 = value3;
         }

         for (int value4 = 0; value4 < shaderOptionArray.length; value4++) {
            ShaderOption shaderOption = shaderOptionArray[value4];
            if (shaderOption != null && shaderOption.isVisible()) {
               int value5 = value4 % value2;
               int value6 = value4 / value2;
               int value7 = Math.min(this.width / value2, 200);
               value = (this.width - value7 * value2) / 2;
               int value8 = value5 * value7 + 5 + value;
               int value9 = byteValue2 + value6 * byteValue3;
               int value10 = value7 - 10;
               String text = getButtonText(shaderOption, value10);
               GuiButtonShaderOption guiButtonShaderOption;
               if (Shaders.isShaderPackOptionSlider(shaderOption.getName())) {
                  guiButtonShaderOption = new GuiSliderShaderOption(byteValue + value4, value8, value9, value10, byteValue5, shaderOption, text);
               } else {
                  guiButtonShaderOption = new GuiButtonShaderOption(byteValue + value4, value8, value9, value10, byteValue5, shaderOption, text);
               }

               guiButtonShaderOption.enabled = shaderOption.isEnabled();
               this.buttonList.add(guiButtonShaderOption);
            }
         }
      }

      this.buttonList.add(new GuiButton(201, this.width / 2 - byteValue4 - 20, this.height / 6 + 168 + 11, byteValue4, byteValue5, I18n.format("controls.reset")));
      this.buttonList.add(new GuiButton(200, this.width / 2 + 20, this.height / 6 + 168 + 11, byteValue4, byteValue5, I18n.format("gui.done")));
   }

   public static String getButtonText(ShaderOption shaderOption, int value) {
      String text = shaderOption.getNameText();
      if (shaderOption instanceof ShaderOptionScreen shaderOptionScreen) {
         return text + "...";
      } else {
         FontRenderer fontRenderer = OptiFineConfig.getMinecraft().fontRendererObj;
         int value2 = fontRenderer.getStringWidth(": " + Lang.getOff()) + 5;

         while (fontRenderer.getStringWidth(text) + value2 >= value && text.length() > 0) {
            text = text.substring(0, text.length() - 1);
         }

         String text2 = shaderOption.isChanged() ? shaderOption.getValueColor(shaderOption.getValue()) : "";
         String text3 = shaderOption.getValueText(shaderOption.getValue());
         return text + ": " + text2 + text3;
      }
   }

   protected void actionPerformed(GuiButton guiButton) {
      if (guiButton.enabled) {
         if (guiButton.id < 200 && guiButton instanceof GuiButtonShaderOption guiButtonShaderOption) {
            ShaderOption shaderOption = guiButtonShaderOption.getShaderOption();
            if (shaderOption instanceof ShaderOptionScreen) {
               String text = shaderOption.getName();
               GuiShaderOptions guiShaderOptions = new GuiShaderOptions(this, this.settings, text);
               this.mc.displayGuiScreen(guiShaderOptions);
               return;
            }

            if (GuiScreen.isShiftKeyDown()) {
               shaderOption.resetValue();
            } else if (guiButtonShaderOption.isSwitchable()) {
               shaderOption.nextValue();
            }

            this.updateAllButtons();
            this.changed = true;
         }

         if (guiButton.id == 201) {
            ShaderOption[] shaderOptionArray = Shaders.getChangedOptions(Shaders.getShaderPackOptions());

            for (ShaderOption shaderOption2 : shaderOptionArray) {
               shaderOption2.resetValue();
               this.changed = true;
            }

            this.updateAllButtons();
         }

         if (guiButton.id == 200) {
            if (this.changed) {
               Shaders.saveShaderPackOptions();
               this.changed = false;
               Shaders.uninit();
            }

            this.mc.displayGuiScreen(this.prevScreen);
         }
      }
   }

   @Override
   protected void actionPerformedRightClick(GuiButton guiButton) {
      if (guiButton instanceof GuiButtonShaderOption guiButtonShaderOption) {
         ShaderOption shaderOption = guiButtonShaderOption.getShaderOption();
         if (GuiScreen.isShiftKeyDown()) {
            shaderOption.resetValue();
         } else if (guiButtonShaderOption.isSwitchable()) {
            shaderOption.prevValue();
         }

         this.updateAllButtons();
         this.changed = true;
      }
   }

   public void onGuiClosed() {
      super.onGuiClosed();
      if (this.changed) {
         Shaders.saveShaderPackOptions();
         this.changed = false;
         Shaders.uninit();
      }
   }

   private void updateAllButtons() {
      for (GuiButton guiButton : this.buttonList) {
         if (guiButton instanceof GuiButtonShaderOption guiButtonShaderOption) {
            ShaderOption shaderOption = guiButtonShaderOption.getShaderOption();
            if (shaderOption instanceof ShaderOptionProfile shaderOptionProfile) {
               shaderOptionProfile.updateProfile();
            }

            guiButtonShaderOption.displayString = getButtonText(shaderOption, guiButtonShaderOption.getButtonWidth());
            guiButtonShaderOption.valueChanged();
         }
      }
   }

   public void drawScreen(int value, int value2, float floatValue) {
      this.drawDefaultBackground();
      if (this.screenText != null) {
         this.drawCenteredString(this.fontRendererObj, this.screenText, this.width / 2, 15, 16777215);
      } else {
         this.drawCenteredString(this.fontRendererObj, this.title, this.width / 2, 15, 16777215);
      }

      super.drawScreen(value, value2, floatValue);
      this.tooltipManager.drawTooltips(value, value2, this.buttonList);
   }
}
