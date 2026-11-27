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
   private static final float Ta = 1.0F;
   private static DynamicTexture Tb;
   private final ColorSetting Tc;
   private final Animation Td = new Animation(150L, Easing.EASE_IN_OUT_CUBIC);
   private final SmoothAnimation Te = new SmoothAnimation();
   private final SmoothAnimation Tf = new SmoothAnimation();
   private boolean St;
   private boolean Tg;
   private boolean Th;
   private float Ti;
   private float saturation;
   private int Tj;
   private float Tk;
   private long Tl;

   public ColorSettingWidget(Expandable expandable, ColorSetting colorSetting, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      super(expandable, floatValue, floatValue2, floatValue3, floatValue4);
      this.Tc = colorSetting;
      this.Td.EH();
      this.Bb();
   }

   @Override
   public void renderShadow(int value, int value2) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      StencilUniforms stencilUniforms = StencilUniforms.d(floatValue - 1.0F, floatValue2, floatValue3 + 2.0F, this.height() - 4.5F);
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      task.a(RoundedRect.a(this.l(floatValue, floatValue3) - 0.5F, this.bE(floatValue2) - 0.5F, 11.0F, 11.0F, 3.5F, -1442840576));
      if (this.Td.EE() > 0.0F) {
         float floatValue4 = 11.0F;
         this.a(task, this.m(floatValue, floatValue3), this.bF(floatValue2), floatValue4, -872415232);
         this.a(task, this.n(floatValue, floatValue3), this.bG(floatValue2), floatValue4, -872415232);
      }

      task.a(stencilUniforms);
      task.render();
      super.renderShadow(value, value2);
   }

   @Override
   public void renderHighlight(int value, int value2) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      StencilUniforms stencilUniforms = StencilUniforms.d(floatValue - 1.0F, floatValue2, floatValue3 + 2.0F, this.height() - 4.5F);
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      RenderTask task2 = RenderTask.tf().b(ShaderType.OUTLINE_ROUNDED_RECTANGLE).tm();
      float floatValue4 = this.l(floatValue, floatValue3);
      float floatValue5 = this.bE(floatValue2);
      task.a(RoundedRect.a(floatValue4, floatValue5, 10.0F, 10.0F, 3.0F, this.Tc.getValue() | 0xFF000000));
      task2.a(RoundedOutline.a(floatValue4 - 0.25F, floatValue5 - 0.25F, 10.5F, 10.5F, 3.25F, 0.5F, 1090519039));
      if (this.Td.EE() > 0.0F) {
         this.a(task, this.m(floatValue, floatValue3), this.bF(floatValue2), this.Tc.getValue() | 0xFF000000);
         this.a(task, this.n(floatValue, floatValue3), this.bG(floatValue2), java.awt.Color.HSBtoRGB(this.Tk, 1.0F, 1.0F));
      }

      task.a(stencilUniforms);
      task2.a(stencilUniforms);
      task.render();
      task2.render();
      this.TW = 22.0F + 103.0F * this.Td.EE();
      super.renderHighlight(value, value2);
   }

   @Override
   public void render(int value, int value2) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      RenderTask task2 = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
      if (this.Tj != this.Tc.getValue()) {
         this.Bb();
      }

      float floatValue4 = this.Td.EE();
      float floatValue5 = this.b(value, value2, floatValue - 0.5F, floatValue2, floatValue3 + 1.0F, 17.0F);
      this.a(task, floatValue - 0.5F, floatValue2, floatValue3 + 1.0F, 17.0F, floatValue4, floatValue5);
      font.c(task2, this.Tc.displayName(), 7.0F, floatValue + 7.0F, floatValue2 + 8.5F - font.b(this.Tc.displayName(), 7.0F) / 2.0F + 0.5F, this.a(-1644826, floatValue4, floatValue5));
      String text = "#" + this.Bd();
      float floatValue6 = font.a(text, 6.5F);
      float floatValue7 = this.l(floatValue, floatValue3) - 4.5F - floatValue6;
      font.c(task2, text, 6.5F, floatValue7, floatValue2 + 8.5F - font.b(text, 6.5F) / 2.0F + 0.5F, GuiColors.d(-7566190, -4934472, Math.max(floatValue4, floatValue5)));
      task.render();
      task2.render();
      this.a(floatValue7 - 12.0F, floatValue2 + 5.5F, value, value2);
      this.Td.a(0.0F, 1.0F, this.St);
      if (this.St || this.Td.EE() > 0.0F) {
         this.w(value, value2);
      }

      super.render(value, value2);
   }

   private void w(int value, int value2) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      float floatValue4 = floatValue + 5.0F;
      float floatValue5 = floatValue3 - 10.0F;
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      Font font2 = MoonClient.getInstance().getMsdfFonts().a(FontType.MATERIAL_ICONS);
      StencilUniforms stencilUniforms = StencilUniforms.d(floatValue - 1.0F, floatValue2, floatValue3 + 2.0F, this.TW);
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      RenderTask task2 = RenderTask.tf().b(ShaderType.TEXTURE_ROUND).tm();
      RenderTask task3 = RenderTask.tf().b(ShaderType.RECTANGLE).tm();
      RenderTask task4 = RenderTask.tf().b(ShaderType.OUTLINE_ROUNDED_RECTANGLE).tm();
      RenderTask task5 = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
      RenderTask task6 = RenderTask.tf().b(ShaderType.MSDF).b(font2).tm();
      if (!e.kU(0)) {
         this.Tg = false;
         this.Th = false;
      }

      if (this.Tg) {
         this.saturation = bH((value - floatValue4) / floatValue5);
         this.Ti = 1.0F - bH((value2 - (floatValue2 + 25.5F)) / 58.0F);
         this.Bc();
      } else if (this.Th) {
         float floatValue6 = floatValue4 + 3.0F;
         this.Tk = bH((value - floatValue6) / (floatValue5 - 6.0F));
         this.Bc();
      }

      task.a(RoundedRect.a(floatValue - 0.5F, floatValue2 + 20.5F, floatValue3 + 1.0F, 99.0F * this.Td.EE(), 3.0F, 1342177280));
      float floatValue7 = floatValue2 + 25.5F;
      float floatValue8 = 0.5F / floatValue5;
      float floatValue9 = 0.00862069F;
      task2.a(RoundedTextureRect.create(floatValue4 - 1.0F, floatValue7 - 1.0F, floatValue4 + floatValue5 + 1.0F, floatValue7 + 58.0F + 1.0F, 0.25F - floatValue8, 0.25F - floatValue9, 0.75F + floatValue8, 0.75F + floatValue9, 3.0F, -1));
      float floatValue10 = floatValue2 + 89.0F;
      float floatValue11 = 3.0F;
      float floatValue12 = floatValue5 - 6.0F;
      this.a(task, floatValue4 + floatValue11, floatValue10 + floatValue11, 5.0F, java.awt.Color.HSBtoRGB(0.0F, 1.0F, 1.0F));
      this.a(task, floatValue4 + floatValue5 - floatValue11, floatValue10 + floatValue11, 5.0F, java.awt.Color.HSBtoRGB(0.0F, 1.0F, 1.0F));
      byte byteValue = 100;

      for (int value3 = 0; value3 < byteValue; value3++) {
         task3.a(Rect.b(floatValue4 + floatValue11 + value3 * floatValue12 / byteValue, floatValue10, floatValue12 / byteValue + 0.25F, 6.0F, java.awt.Color.HSBtoRGB((float)value3 / byteValue, 1.0F, 1.0F)));
      }

      float floatValue13 = floatValue2 + 100.5F;
      float floatValue14 = 14.0F;
      float floatValue15 = floatValue4 + floatValue5 - floatValue14;
      float floatValue16 = floatValue15 - 2.0F - floatValue14;
      float floatValue17 = floatValue16 - 3.0F - floatValue4;
      task.a(RoundedRect.a(floatValue4, floatValue13, floatValue17, 14.0F, 3.0F, 939524096));
      task4.a(RoundedOutline.a(floatValue4, floatValue13, floatValue17, 14.0F, 3.0F, 0.25F, 419430399));
      float floatValue18 = floatValue13 + 7.0F - font.b("#", 6.5F) / 2.0F + 0.5F;
      font.c(task5, "#", 6.5F, floatValue4 + 5.0F, floatValue18, -7566190);
      font.c(task5, this.Bd(), 6.5F, floatValue4 + 5.0F + font.a("#", 6.5F) + 1.5F, floatValue18, -1644826);
      boolean flag = System.currentTimeMillis() - this.Tl < 1200L;
      this.a(task, font2, task6, flag ? "\ue5ca" : "\ue14d", floatValue16, floatValue13, floatValue14, this.Te, value, value2, flag);
      this.a(task, font2, task6, "\ue14f", floatValue15, floatValue13, floatValue14, this.Tf, value, value2, false);
      task.a(stencilUniforms);
      task2.a(stencilUniforms);
      task3.a(stencilUniforms);
      task4.a(stencilUniforms);
      task5.a(stencilUniforms);
      task6.a(stencilUniforms);
      task.render();
      this.AX();
      task2.render();
      task3.render();
      task4.render();
      task5.render();
      task6.render();
   }

   private void a(
      RenderTask task, Font font, RenderTask task2, String text, float floatValue, float floatValue2, float floatValue3, SmoothAnimation smoothAnimation, int value, int value2, boolean flag
   ) {
      smoothAnimation.d(this.isInside(value, value2, floatValue, floatValue2, floatValue3, floatValue3) ? 1.0F : 0.0F, 0.4F);
      float floatValue4 = smoothAnimation.Ey();
      task.a(RoundedRect.a(floatValue, floatValue2, floatValue3, floatValue3, 3.0F, GuiColors.d(939524096, GuiColors.a(this.getAccentColor(), 0.3F), floatValue4)));
      float floatValue5 = 7.5F;
      int value3 = flag ? GuiColors.aE(this.getAccentColor()) : GuiColors.d(-6052957, -1, floatValue4);
      font.c(task2, text, floatValue5, floatValue + floatValue3 / 2.0F - font.a(text, floatValue5) / 2.0F, floatValue2 + floatValue3 / 2.0F - 2.5F, value3);
   }

   private void a(RenderTask task, float floatValue, float floatValue2, int value) {
      this.a(task, floatValue, floatValue2, 9.0F, -1);
      this.a(task, floatValue, floatValue2, 6.0F, value);
   }

   private void a(RenderTask task, float floatValue, float floatValue2, float floatValue3, int value) {
      float floatValue4 = floatValue3 + 2.0F;
      task.a(RoundedRect.a(floatValue - floatValue4 / 2.0F, floatValue2 - floatValue4 / 2.0F, floatValue4, floatValue4, floatValue3 / 2.0F, value));
   }

   private void AX() {
      if (Tb == null) {
         Tb = new DynamicTexture(2, 2);
      }

      int[] valueArray = Tb.getTextureData();
      valueArray[0] = -1;
      valueArray[1] = java.awt.Color.HSBtoRGB(this.Tk, 1.0F, 1.0F);
      valueArray[2] = -16777216;
      valueArray[3] = -16777216;
      Tb.updateDynamicTexture();
      GlStateManager.bindTexture(Tb.getGlTextureId());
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
         this.Td.cw(this.St ? 1.0F : 0.0F);
         this.St = !this.St;
         super.mouseClicked(value, value2, value3);
      } else {
         if (this.St && value3 == 0) {
            float floatValue6 = floatValue2 + 100.5F;
            float floatValue7 = floatValue4 + floatValue5 - 14.0F;
            float floatValue8 = floatValue7 - 2.0F - 14.0F;
            if (this.isInside(value, value2, floatValue4, floatValue2 + 25.5F, floatValue5, 58.0F)) {
               this.Tg = true;
            } else if (this.isInside(value, value2, floatValue4, floatValue2 + 89.0F - 3.0F, floatValue5, 12.0F)) {
               this.Th = true;
            } else if (this.isInside(value, value2, floatValue8, floatValue6, 14.0F, 14.0F)) {
               GuiScreen.cR("#" + this.Bd());
               this.Tl = System.currentTimeMillis();
            } else if (this.isInside(value, value2, floatValue7, floatValue6, 14.0F, 14.0F)) {
               this.Ba();
            }
         }

         super.mouseClicked(value, value2, value3);
      }
   }

   @Override
   public void mouseReleased(int value, int value2, int value3) {
      this.Tg = false;
      this.Th = false;
      super.mouseReleased(value, value2, value3);
   }

   public boolean AF() {
      return this.St;
   }

   public void AY() {
      this.St = false;
      this.Tg = false;
      this.Th = false;
      this.Td.cw(0.0F);
      this.Td.EH();
      this.TW = 22.0F;
   }

   public void AZ() {
      if (this.St) {
         this.Td.cw(1.0F);
         this.St = false;
      }
   }

   @Override
   public boolean qL() {
      return this.Tc.isVisible();
   }

   @Override
   public Setting AU() {
      return this.Tc;
   }

   private void Ba() {
      try {
         String text = GuiScreen.getClipboardString().trim();
         if (text.startsWith("#")) {
            text = text.substring(1);
         }

         if (text.length() == 6) {
            this.Tc.setValue(0xFF000000 | Integer.parseInt(text, 16));
         } else if (text.length() == 8) {
            this.Tc.setValue((int)Long.parseLong(text, 16));
         }
      } catch (Exception exception) {
      }
   }

   private void Bb() {
      java.awt.Color color = new java.awt.Color(this.Tc.getValue());
      float[] floatValueArray = java.awt.Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);
      this.Tk = floatValueArray[0];
      this.saturation = floatValueArray[1];
      this.Ti = floatValueArray[2];
      this.Tj = this.Tc.getValue();
   }

   private void Bc() {
      int value = this.Tc.getValue() & 0xFF000000;
      if (value == 0) {
         value = -16777216;
      }

      this.Tc.setValue(value | java.awt.Color.HSBtoRGB(this.Tk, this.saturation, this.Ti) & 16777215);
      this.Tj = this.Tc.getValue();
   }

   private String Bd() {
      int value = this.Tc.getValue();
      String text = String.format("%06X", value & 16777215);
      int value2 = value >>> 24;
      return value2 == 255 ? text : String.format("%02X", value2) + text;
   }

   private float l(float floatValue, float floatValue2) {
      return floatValue + floatValue2 - 3.0F - 10.0F;
   }

   private float bE(float floatValue) {
      return floatValue + 8.5F - 5.0F;
   }

   private float m(float floatValue, float floatValue2) {
      return floatValue + 5.0F + this.saturation * (floatValue2 - 10.0F);
   }

   private float bF(float floatValue) {
      return floatValue + 25.5F + (1.0F - this.Ti) * 58.0F;
   }

   private float n(float floatValue, float floatValue2) {
      float floatValue3 = floatValue2 - 10.0F;
      return floatValue + 5.0F + 3.0F + this.Tk * (floatValue3 - 6.0F);
   }

   private float bG(float floatValue) {
      return floatValue + 89.0F + 3.0F;
   }

   private static float bH(float floatValue) {
      return Math.max(0.0F, Math.min(1.0F, floatValue));
   }
}
