import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.ChatAllowedCharacters;
import org.lwjgl.input.d;

public class StringSettingWidget extends SettingComponent {
   private static final float TZ = 17.0F;
   private final StringSetting setting;
   private boolean focused;
   private boolean TJ;
   private boolean TK;
   private long TL;

   public StringSettingWidget(Expandable expandable, StringSetting stringSetting, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      super(expandable, floatValue, floatValue2, floatValue3, floatValue4);
      this.setting = stringSetting;
   }

   @Override
   public void renderHighlight(int value, int value2) {
      super.renderHighlight(value, value2);
   }

   @Override
   public void renderShadow(int value, int value2) {
      super.renderShadow(value, value2);
   }

   @Override
   public void render(int value, int value2) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      RenderTask task2 = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
      RenderTask task3 = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
      StencilUniforms stencilUniforms = StencilUniforms.of(floatValue + 4.0F, floatValue2 + 1.0F + font.M(7.0F), floatValue3 - 8.0F, 17.0F);
      task.addDrawCommand(RoundedRect.of(floatValue - 0.5F, floatValue2 + 1.0F + font.M(7.0F), floatValue3 + 1.0F, 17.0F, 3.0F, 1342177280));
      float floatValue4 = font.getStringWidth(this.setting.getValue(), 7.0F);
      float floatValue5 = floatValue4 - floatValue3 + 8.0F;
      font.drawText(task2, this.setting.displayName(), 7.0F, floatValue, floatValue2, -1);
      font.drawText(task3, this.setting.getValue(), 7.0F, floatValue + 4.0F + (floatValue5 > 0.0F ? -floatValue5 : 0.0F), floatValue2 + 1.0F + font.M(7.0F) + 8.5F - font.M(7.0F) / 2.0F + 0.5F, -1);
      if (this.TK) {
         float floatValue6 = Math.min(floatValue4 + 4.0F, floatValue3 - 4.0F);
         task.addDrawCommand(RoundedRect.of(floatValue + 2.0F, floatValue2 + 3.0F + font.M(7.0F), floatValue6, 13.0F, 2.0F, 1354480571));
      }

      if (this.focused) {
         if (System.currentTimeMillis() - this.TL > 500L) {
            this.TJ = !this.TJ;
            this.TL = System.currentTimeMillis();
         }

         float floatValue7 = floatValue4 + 4.0F;
         float floatValue8 = floatValue4 - floatValue3 + 8.0F;
         if (floatValue8 > 0.0F) {
            floatValue7 -= floatValue8;
         }

         if (this.TJ) {
            task.addDrawCommand(RoundedRect.of(floatValue + floatValue7, floatValue2 + 4.0F + font.M(7.0F), 2.0F, 11.0F, 0.5F, -1));
         }
      }

      task.render();
      task2.render();
      task3.addUniformBinder(stencilUniforms);
      task3.render();
      super.render(value, value2);
   }

   @Override
   public void mouseClicked(int value, int value2, int value3) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      this.focused = this.isInside(value, value2, floatValue, floatValue2 + 1.0F + font.M(7.0F), floatValue3, 17.0F) && value3 == 0;
      if (!this.focused) {
         this.TK = false;
      }

      super.mouseClicked(value, value2, value3);
   }

   @Override
   public void keyTyped(char character, int value) {
      if (this.focused) {
         if (isSelectAllShortcut(value)) {
            d.er(false);
            this.TK = true;
            return;
         }

         if (value == 28) {
            this.focused = false;
            this.TK = false;
            d.er(false);
            return;
         }

         if (value == 14) {
            if (!this.setting.getValue().isEmpty()) {
               d.er(true);
               this.setting.setValue(this.TK ? "" : this.setting.getValue().substring(0, Math.max(this.setting.getValue().length() - 1, 0)));
               this.TK = false;
            }

            return;
         }

         if (ChatAllowedCharacters.isAllowedCharacter(character)) {
            if (this.TK) {
               this.setting.setValue("");
               this.TK = false;
            }

            this.setting.setValue(this.setting.getValue() + character);
         }

         d.er(false);
      }

      super.keyTyped(character, value);
   }

   public static boolean isSelectAllShortcut(int value) {
      return value == 30 && GuiScreen.isCtrlKeyDown() && !GuiScreen.isShiftKeyDown() && !GuiScreen.isAltKeyDown();
   }

   @Override
   public boolean isCapturingInput() {
      return this.focused;
   }

   @Override
   public boolean isVisible() {
      return this.setting.isVisible();
   }

   @Override
   public Setting AU() {
      return this.setting;
   }
}
