import net.minecraft.util.MathHelper;

public class IntegerSettingWidget extends SettingComponent {
   private final IntegerSetting UG;
   private String UE;
   private boolean UF;
   private boolean dragging;

   public IntegerSettingWidget(Expandable expandable, IntegerSetting integerSetting, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      super(expandable, floatValue, floatValue2, floatValue3, floatValue4);
      this.UG = integerSetting;
   }

   @Override
   public void renderShadow(int value, int value2) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      float floatValue4 = (this.UG.getFloatValue() - this.UG.getMin()) / (this.UG.getMax() - this.UG.getMin());
      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      float floatValue5 = MathHelper.clamp_float(floatValue + (floatValue3 + 1.0F) * floatValue4 - 4.0F, floatValue - 0.5F, floatValue + floatValue3 - 7.5F);
      task.addDrawCommand(RoundedRect.of(floatValue5, floatValue2 + 9.5F, 8.0F, 8.0F, 3.0F, new Color(java.awt.Color.BLACK.getRGB()).withAlphaFloat(0.75F).getRGB()));
      task.render();
      super.renderShadow(value, value2);
   }

   @Override
   public void renderHighlight(int value, int value2) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      float floatValue4 = (this.UG.getFloatValue() - this.UG.getMin()) / (this.UG.getMax() - this.UG.getMin());
      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      float floatValue5 = MathHelper.clamp_float(floatValue + (floatValue3 + 1.0F) * floatValue4 - 4.0F, floatValue - 0.5F, floatValue + floatValue3 - 7.5F);
      task.addDrawCommand(RoundedRect.of(floatValue5, floatValue2 + 9.5F, 8.0F, 8.0F, 3.0F, this.getAccentColor()));
      task.render();
      super.renderHighlight(value, value2);
   }

   @Override
   public void render(int value, int value2) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      float floatValue4 = (this.UG.getFloatValue() - this.UG.getMin()) / (this.UG.getMax() - this.UG.getMin());
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      RenderTask task2 = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
      task.addDrawCommand(RoundedRect.of(floatValue - 0.5F, floatValue2 + 3.5F + font.M(7.0F), floatValue3 + 1.0F, 3.0F, 0.75F, 1342177280));
      task.addDrawCommand(RoundedRect.of(floatValue - 0.5F, floatValue2 + 3.5F + font.M(7.0F), (floatValue3 + 1.0F) * floatValue4, 3.0F, 0.75F, this.getAccentColor()));
      font.drawText(task2, this.UG.displayName(), 7.0F, floatValue, floatValue2, -1);
      String text = this.UF ? this.UE + "_" : this.UG.getValue().toString();
      float floatValue5 = font.getStringWidth(text, 7.0F);
      task.addDrawCommand(
         RoundedRect.of(floatValue + floatValue3 - floatValue5 - 3.0F, floatValue2 - 1.5F, floatValue5 + 6.0F, font.M(7.0F) + 3.0F, 2.5F, this.UF ? GuiColors.withAlpha(this.getAccentColor(), 0.35F) : 805306368)
      );
      this.renderTooltipIcon(floatValue + font.getStringWidth(this.UG.displayName(), 7.0F) + 4.0F, floatValue2 + 0.5F, value, value2);
      String text2 = this.UF ? this.UE + "_" : this.UG.getValue().toString();
      font.drawText(task2, text2, 7.0F, floatValue + floatValue3 - font.getStringWidth(text2, 7.0F), floatValue2, -1);
      task.render();
      task2.render();
      if (this.dragging) {
         float floatValue6 = (value - floatValue) * (this.UG.getMax() - this.UG.getMin()) / floatValue3 + this.UG.getMin();
         this.UG.setValueFromFloat(MathHelper.clamp_float(floatValue6, this.UG.getMin(), this.UG.getMax()));
      }

      super.render(value, value2);
   }

   @Override
   public void mouseClicked(int value, int value2, int value3) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      String text = this.UG.getValue().toString();
      float floatValue4 = font.getStringWidth(text, 7.0F);
      boolean flag = this.isInside(value, value2, floatValue + floatValue3 - floatValue4 - 3.0F, floatValue2 - 1.5F, floatValue4 + 6.0F, font.M(7.0F) + 3.0F);
      if (!flag && this.isInside(value, value2, floatValue - 2.0F, this.y(), floatValue3 + 4.0F, this.TW) && value3 == 0) {
         this.dragging = true;
      }

      if (flag && value3 == 0) {
         this.UE = this.UG.getValue().toString();
         this.UF = true;
      } else {
         this.commitInput();
         this.UF = false;
      }

      super.mouseClicked(value, value2, value3);
   }

   @Override
   public void mouseReleased(int value, int value2, int value3) {
      this.dragging = false;
      super.mouseReleased(value, value2, value3);
   }

   @Override
   public void keyTyped(char character, int value) {
      if (value == 28) {
         this.commitInput();
         this.UF = false;
      } else if (this.UF) {
         if (value == 14) {
            this.UE = this.UE.substring(0, Math.max(this.UE.length() - 1, 0));
         } else {
            this.UE = this.UE + character;
         }
      }

      super.keyTyped(character, value);
   }

   @Override
   public boolean isCapturingInput() {
      return this.UF;
   }

   @Override
   public boolean isVisible() {
      return this.UG.isVisible();
   }

   @Override
   public Setting AU() {
      return this.UG;
   }

   private void commitInput() {
      if (this.UF) {
         try {
            int value = Integer.parseInt(this.UE);
            this.UG.setValueFromFloat(value);
         } catch (NumberFormatException numberFormatException) {
            this.UF = false;
         }
      }
   }
}
