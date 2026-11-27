import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.lwjgl.input.e;
import org.lwjgl.opengl.GL11;

public class ColorSettingWidget extends SettingComponent {
   private static final float SI = 17.0F;
   private static final float SJ = 22.0F;
   private static final float SK = 20.5F;
   private static final float SL = 5.0F;
   private static final float SM = 25.5F;
   private static final float SN = 58.0F;
   private static final float SO = 89.0F;
   private static final float SP = 6.0F;
   private static final float SQ = 100.5F;
   private static final float SR = 14.0F;
   private static final float SS = 99.0F;
   private static final float ST = 103.0F;
   private static final float SU = 10.0F;
   private static final float SV = 9.0F;
   private static final long SW = 1200L;
   private static final String SX = "\ue14d";
   private static final String SY = "\ue14f";
   private static final String SZ = "\ue5ca";
   private static final float defaultAlpha = 1.0F;
   private static DynamicTexture texture;
   private final ColorSetting setting;
   private final Animation expandAnimation = new Animation(150L, Easing.EASE_IN_OUT_CUBIC);
   private final SmoothAnimation copyAnimation = new SmoothAnimation();
   private final SmoothAnimation pasteAnimation = new SmoothAnimation();
   private boolean expanded;
   private boolean draggingSaturation;
   private boolean draggingHue;
   private float brightness;
   private float saturation;
   private int lastColor;
   private float hue;
   private long lastCopyTime;

   public ColorSettingWidget(Expandable expandable, ColorSetting colorSetting, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      super(expandable, floatValue, floatValue2, floatValue3, floatValue4);
      this.setting = colorSetting;
      this.expandAnimation.EH();
      this.updateColorValues();
   }

   @Override
   public void renderShadow(int value, int value2) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      StencilUniforms stencilUniforms = StencilUniforms.of(floatValue - 1.0F, floatValue2, floatValue3 + 2.0F, this.height() - 4.5F);
      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      task.addDrawCommand(RoundedRect.of(this.getSwatchX(floatValue, floatValue3) - 0.5F, this.getSwatchY(floatValue2) - 0.5F, 11.0F, 11.0F, 3.5F, -1442840576));
      if (this.expandAnimation.EE() > 0.0F) {
         float floatValue4 = 11.0F;
         this.drawDot(task, this.getSaturationX(floatValue, floatValue3), this.getSaturationY(floatValue2), floatValue4, -872415232);
         this.drawDot(task, this.getHueX(floatValue, floatValue3), this.getHueY(floatValue2), floatValue4, -872415232);
      }

      task.addUniformBinder(stencilUniforms);
      task.render();
      super.renderShadow(value, value2);
   }

   @Override
   public void renderHighlight(int value, int value2) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      StencilUniforms stencilUniforms = StencilUniforms.of(floatValue - 1.0F, floatValue2, floatValue3 + 2.0F, this.height() - 4.5F);
      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      RenderTask task2 = RenderTask.builder().shader(ShaderType.OUTLINE_ROUNDED_RECTANGLE).build();
      float floatValue4 = this.getSwatchX(floatValue, floatValue3);
      float floatValue5 = this.getSwatchY(floatValue2);
      task.addDrawCommand(RoundedRect.of(floatValue4, floatValue5, 10.0F, 10.0F, 3.0F, this.setting.getValue() | 0xFF000000));
      task2.addDrawCommand(RoundedOutline.create(floatValue4 - 0.25F, floatValue5 - 0.25F, 10.5F, 10.5F, 3.25F, 0.5F, 1090519039));
      if (this.expandAnimation.EE() > 0.0F) {
         this.drawCircle(task, this.getSaturationX(floatValue, floatValue3), this.getSaturationY(floatValue2), this.setting.getValue() | 0xFF000000);
         this.drawCircle(task, this.getHueX(floatValue, floatValue3), this.getHueY(floatValue2), java.awt.Color.HSBtoRGB(this.hue, 1.0F, 1.0F));
      }

      task.addUniformBinder(stencilUniforms);
      task2.addUniformBinder(stencilUniforms);
      task.render();
      task2.render();
      this.TW = 22.0F + 103.0F * this.expandAnimation.EE();
      super.renderHighlight(value, value2);
   }

   @Override
   public void render(int value, int value2) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      RenderTask task2 = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
      if (this.lastColor != this.setting.getValue()) {
         this.updateColorValues();
      }

      float floatValue4 = this.expandAnimation.EE();
      float floatValue5 = this.animateHover(value, value2, floatValue - 0.5F, floatValue2, floatValue3 + 1.0F, 17.0F);
      this.renderSelectionBackground(task, floatValue - 0.5F, floatValue2, floatValue3 + 1.0F, 17.0F, floatValue4, floatValue5);
      font.drawText(task2, this.setting.displayName(), 7.0F, floatValue + 7.0F, floatValue2 + 8.5F - font.getStringHeight(this.setting.displayName(), 7.0F) / 2.0F + 0.5F, this.getHighlightColor(-1644826, floatValue4, floatValue5));
      String text = "#" + this.getHexColor();
      float floatValue6 = font.getStringWidth(text, 6.5F);
      float floatValue7 = this.getSwatchX(floatValue, floatValue3) - 4.5F - floatValue6;
      font.drawText(task2, text, 6.5F, floatValue7, floatValue2 + 8.5F - font.getStringHeight(text, 6.5F) / 2.0F + 0.5F, GuiColors.lerpColor(-7566190, -4934472, Math.max(floatValue4, floatValue5)));
      task.render();
      task2.render();
      this.renderTooltipIcon(floatValue7 - 12.0F, floatValue2 + 5.5F, value, value2);
      this.expandAnimation.animateTo(0.0F, 1.0F, this.expanded);
      if (this.expanded || this.expandAnimation.EE() > 0.0F) {
         this.drawPopup(value, value2);
      }

      super.render(value, value2);
   }

   private void drawPopup(int value, int value2) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      float floatValue4 = floatValue + 5.0F;
      float floatValue5 = floatValue3 - 10.0F;
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      Font font2 = MoonClient.getInstance().getMsdfFonts().getFont(FontType.MATERIAL_ICONS);
      StencilUniforms stencilUniforms = StencilUniforms.of(floatValue - 1.0F, floatValue2, floatValue3 + 2.0F, this.TW);
      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      RenderTask task2 = RenderTask.builder().shader(ShaderType.TEXTURE_ROUND).build();
      RenderTask task3 = RenderTask.builder().shader(ShaderType.RECTANGLE).build();
      RenderTask task4 = RenderTask.builder().shader(ShaderType.OUTLINE_ROUNDED_RECTANGLE).build();
      RenderTask task5 = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
      RenderTask task6 = RenderTask.builder().shader(ShaderType.MSDF).font(font2).build();
      if (!e.kU(0)) {
         this.draggingSaturation = false;
         this.draggingHue = false;
      }

      if (this.draggingSaturation) {
         this.saturation = clamp01((value - floatValue4) / floatValue5);
         this.brightness = 1.0F - clamp01((value2 - (floatValue2 + 25.5F)) / 58.0F);
         this.applyColorValues();
      } else if (this.draggingHue) {
         float floatValue6 = floatValue4 + 3.0F;
         this.hue = clamp01((value - floatValue6) / (floatValue5 - 6.0F));
         this.applyColorValues();
      }

      task.addDrawCommand(RoundedRect.of(floatValue - 0.5F, floatValue2 + 20.5F, floatValue3 + 1.0F, 99.0F * this.expandAnimation.EE(), 3.0F, 1342177280));
      float floatValue7 = floatValue2 + 25.5F;
      float floatValue8 = 0.5F / floatValue5;
      float floatValue9 = 0.00862069F;
      task2.addDrawCommand(RoundedTextureRect.create(floatValue4 - 1.0F, floatValue7 - 1.0F, floatValue4 + floatValue5 + 1.0F, floatValue7 + 58.0F + 1.0F, 0.25F - floatValue8, 0.25F - floatValue9, 0.75F + floatValue8, 0.75F + floatValue9, 3.0F, -1));
      float floatValue10 = floatValue2 + 89.0F;
      float floatValue11 = 3.0F;
      float floatValue12 = floatValue5 - 6.0F;
      this.drawDot(task, floatValue4 + floatValue11, floatValue10 + floatValue11, 5.0F, java.awt.Color.HSBtoRGB(0.0F, 1.0F, 1.0F));
      this.drawDot(task, floatValue4 + floatValue5 - floatValue11, floatValue10 + floatValue11, 5.0F, java.awt.Color.HSBtoRGB(0.0F, 1.0F, 1.0F));
      byte byteValue = 100;

      for (int value3 = 0; value3 < byteValue; value3++) {
         task3.addDrawCommand(Rect.create(floatValue4 + floatValue11 + value3 * floatValue12 / byteValue, floatValue10, floatValue12 / byteValue + 0.25F, 6.0F, java.awt.Color.HSBtoRGB((float)value3 / byteValue, 1.0F, 1.0F)));
      }

      float floatValue13 = floatValue2 + 100.5F;
      float floatValue14 = 14.0F;
      float floatValue15 = floatValue4 + floatValue5 - floatValue14;
      float floatValue16 = floatValue15 - 2.0F - floatValue14;
      float floatValue17 = floatValue16 - 3.0F - floatValue4;
      task.addDrawCommand(RoundedRect.of(floatValue4, floatValue13, floatValue17, 14.0F, 3.0F, 939524096));
      task4.addDrawCommand(RoundedOutline.create(floatValue4, floatValue13, floatValue17, 14.0F, 3.0F, 0.25F, 419430399));
      float floatValue18 = floatValue13 + 7.0F - font.getStringHeight("#", 6.5F) / 2.0F + 0.5F;
      font.drawText(task5, "#", 6.5F, floatValue4 + 5.0F, floatValue18, -7566190);
      font.drawText(task5, this.getHexColor(), 6.5F, floatValue4 + 5.0F + font.getStringWidth("#", 6.5F) + 1.5F, floatValue18, -1644826);
      boolean flag = System.currentTimeMillis() - this.lastCopyTime < 1200L;
      this.drawIconButton(task, font2, task6, flag ? "\ue5ca" : "\ue14d", floatValue16, floatValue13, floatValue14, this.copyAnimation, value, value2, flag);
      this.drawIconButton(task, font2, task6, "\ue14f", floatValue15, floatValue13, floatValue14, this.pasteAnimation, value, value2, false);
      task.addUniformBinder(stencilUniforms);
      task2.addUniformBinder(stencilUniforms);
      task3.addUniformBinder(stencilUniforms);
      task4.addUniformBinder(stencilUniforms);
      task5.addUniformBinder(stencilUniforms);
      task6.addUniformBinder(stencilUniforms);
      task.render();
      this.AX();
      task2.render();
      task3.render();
      task4.render();
      task5.render();
      task6.render();
   }

   private void drawIconButton(
      RenderTask task, Font font, RenderTask task2, String text, float floatValue, float floatValue2, float floatValue3, SmoothAnimation smoothAnimation, int value, int value2, boolean flag
   ) {
      smoothAnimation.update(this.isInside(value, value2, floatValue, floatValue2, floatValue3, floatValue3) ? 1.0F : 0.0F, 0.4F);
      float floatValue4 = smoothAnimation.getValue();
      task.addDrawCommand(RoundedRect.of(floatValue, floatValue2, floatValue3, floatValue3, 3.0F, GuiColors.lerpColor(939524096, GuiColors.withAlpha(this.getAccentColor(), 0.3F), floatValue4)));
      float floatValue5 = 7.5F;
      int value3 = flag ? GuiColors.lighten(this.getAccentColor()) : GuiColors.lerpColor(-6052957, -1, floatValue4);
      font.drawText(task2, text, floatValue5, floatValue + floatValue3 / 2.0F - font.getStringWidth(text, floatValue5) / 2.0F, floatValue2 + floatValue3 / 2.0F - 2.5F, value3);
   }

   private void drawCircle(RenderTask task, float floatValue, float floatValue2, int value) {
      this.drawDot(task, floatValue, floatValue2, 9.0F, -1);
      this.drawDot(task, floatValue, floatValue2, 6.0F, value);
   }

   private void drawDot(RenderTask task, float floatValue, float floatValue2, float floatValue3, int value) {
      float floatValue4 = floatValue3 + 2.0F;
      task.addDrawCommand(RoundedRect.of(floatValue - floatValue4 / 2.0F, floatValue2 - floatValue4 / 2.0F, floatValue4, floatValue4, floatValue3 / 2.0F, value));
   }

   private void AX() {
      if (texture == null) {
         texture = new DynamicTexture(2, 2);
      }

      int[] valueArray = texture.getTextureData();
      valueArray[0] = -1;
      valueArray[1] = java.awt.Color.HSBtoRGB(this.hue, 1.0F, 1.0F);
      valueArray[2] = -16777216;
      valueArray[3] = -16777216;
      texture.updateDynamicTexture();
      GlStateManager.bindTexture(texture.getGlTextureId());
      GL11.glTexParameteri(3553, 10241, 9729);
      GL11.glTexParameteri(3553, 10240, 9729);
      GL11.glTexParameteri(3553, 10242, 33071);
      GL11.glTexParameteri(3553, 10243, 33071);
      GlStateManager.RH();
   }

   @Override
   public void mouseClicked(int value, int value2, int value3) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      float floatValue4 = floatValue + 5.0F;
      float floatValue5 = floatValue3 - 10.0F;
      if (this.isInside(value, value2, floatValue - 0.5F, floatValue2, floatValue3 + 1.0F, 17.0F)) {
         this.expandAnimation.setValue(this.expanded ? 1.0F : 0.0F);
         this.expanded = !this.expanded;
         super.mouseClicked(value, value2, value3);
      } else {
         if (this.expanded && value3 == 0) {
            float floatValue6 = floatValue2 + 100.5F;
            float floatValue7 = floatValue4 + floatValue5 - 14.0F;
            float floatValue8 = floatValue7 - 2.0F - 14.0F;
            if (this.isInside(value, value2, floatValue4, floatValue2 + 25.5F, floatValue5, 58.0F)) {
               this.draggingSaturation = true;
            } else if (this.isInside(value, value2, floatValue4, floatValue2 + 89.0F - 3.0F, floatValue5, 12.0F)) {
               this.draggingHue = true;
            } else if (this.isInside(value, value2, floatValue8, floatValue6, 14.0F, 14.0F)) {
               GuiScreen.cR("#" + this.getHexColor());
               this.lastCopyTime = System.currentTimeMillis();
            } else if (this.isInside(value, value2, floatValue7, floatValue6, 14.0F, 14.0F)) {
               this.pasteColor();
            }
         }

         super.mouseClicked(value, value2, value3);
      }
   }

   @Override
   public void mouseReleased(int value, int value2, int value3) {
      this.draggingSaturation = false;
      this.draggingHue = false;
      super.mouseReleased(value, value2, value3);
   }

   public boolean AF() {
      return this.expanded;
   }

   public void AY() {
      this.expanded = false;
      this.draggingSaturation = false;
      this.draggingHue = false;
      this.expandAnimation.setValue(0.0F);
      this.expandAnimation.EH();
      this.TW = 22.0F;
   }

   public void AZ() {
      if (this.expanded) {
         this.expandAnimation.setValue(1.0F);
         this.expanded = false;
      }
   }

   @Override
   public boolean isVisible() {
      return this.setting.isVisible();
   }

   @Override
   public Setting AU() {
      return this.setting;
   }

   private void pasteColor() {
      try {
         String text = GuiScreen.getClipboardString().trim();
         if (text.startsWith("#")) {
            text = text.substring(1);
         }

         if (text.length() == 6) {
            this.setting.setValue(0xFF000000 | Integer.parseInt(text, 16));
         } else if (text.length() == 8) {
            this.setting.setValue((int)Long.parseLong(text, 16));
         }
      } catch (Exception exception) {
      }
   }

   private void updateColorValues() {
      java.awt.Color color = new java.awt.Color(this.setting.getValue());
      float[] floatValueArray = java.awt.Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);
      this.hue = floatValueArray[0];
      this.saturation = floatValueArray[1];
      this.brightness = floatValueArray[2];
      this.lastColor = this.setting.getValue();
   }

   private void applyColorValues() {
      int value = this.setting.getValue() & 0xFF000000;
      if (value == 0) {
         value = -16777216;
      }

      this.setting.setValue(value | java.awt.Color.HSBtoRGB(this.hue, this.saturation, this.brightness) & 16777215);
      this.lastColor = this.setting.getValue();
   }

   private String getHexColor() {
      int value = this.setting.getValue();
      String text = String.format("%06X", value & 16777215);
      int value2 = value >>> 24;
      return value2 == 255 ? text : String.format("%02X", value2) + text;
   }

   private float getSwatchX(float floatValue, float floatValue2) {
      return floatValue + floatValue2 - 3.0F - 10.0F;
   }

   private float getSwatchY(float floatValue) {
      return floatValue + 8.5F - 5.0F;
   }

   private float getSaturationX(float floatValue, float floatValue2) {
      return floatValue + 5.0F + this.saturation * (floatValue2 - 10.0F);
   }

   private float getSaturationY(float floatValue) {
      return floatValue + 25.5F + (1.0F - this.brightness) * 58.0F;
   }

   private float getHueX(float floatValue, float floatValue2) {
      float floatValue3 = floatValue2 - 10.0F;
      return floatValue + 5.0F + 3.0F + this.hue * (floatValue3 - 6.0F);
   }

   private float getHueY(float floatValue) {
      return floatValue + 89.0F + 3.0F;
   }

   private static float clamp01(float floatValue) {
      return Math.max(0.0F, Math.min(1.0F, floatValue));
   }
}
