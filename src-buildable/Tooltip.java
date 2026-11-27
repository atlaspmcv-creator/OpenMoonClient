import lombok.Generated;

public abstract class Tooltip {
   private static final float YD = 7.25F;
   private static final float YE = 6.0F;
   private static final float YF = 4.0F;
   private final String YG;
   private ClickGUI QY;

   public void C(int value, int value2) {
      if (this.QY == null) {
         this.QY = MoonClient.getInstance().getModuleManager().getByClass(ClickGUI.class);
      }

      if (this.Ax()) {
         a(this.YG, this.Aw(), value, value2, ClickGuiState.Az());
      }
   }

   public static void a(String text, String text2, int value, int value2, float floatValue) {
      boolean flag = text != null && !text.isEmpty();
      boolean flag2 = text2 != null && !text2.isEmpty();
      if (flag || flag2) {
         Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
         float floatValue2 = 4.0F;
         float floatValue3 = 4.0F;
         float floatValue4 = flag ? font.a(text, 7.25F) : 0.0F;
         float floatValue5 = flag ? TextUtil.a(font, 7.25F) : 0.0F;
         float floatValue6 = flag2 ? font.a(text2, 6.0F) : 0.0F;
         float floatValue7 = flag2 ? TextUtil.a(font, 6.0F) : 0.0F;
         float floatValue8 = floatValue5 + floatValue7 + (flag && flag2 ? 4.0F : 0.0F);
         float floatValue9 = Math.max(floatValue4, floatValue6) + floatValue2 * 2.0F;
         float floatValue10 = floatValue8 + floatValue3 * 2.0F;
         float floatValue11 = 8.0F;
         RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
         RenderTask task2 = RenderTask.tf().b(ShaderType.OUTLINE_ROUNDED_RECTANGLE).tm();
         RenderTask task3 = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
         boolean flag3 = value + floatValue11 + floatValue9 > floatValue;
         float floatValue12 = flag3 ? value - floatValue11 - floatValue9 : value + floatValue11;
         float floatValue13 = value2 - 2.0F;
         task.a(RoundedRect.a(floatValue12, floatValue13, floatValue9, floatValue10, 4.0F, -534370778));
         task2.a(RoundedOutline.a(floatValue12 - 0.5F, floatValue13 - 0.5F, floatValue9 + 1.0F, floatValue10 + 1.0F, 4.0F, 0.25F, -12763843));
         float floatValue14 = floatValue13 + floatValue3;
         if (flag) {
            font.c(task3, text, 7.25F, floatValue12 + floatValue2, TextUtil.a(font, 7.25F, floatValue14 + floatValue5 / 2.0F), -1);
            floatValue14 += floatValue5 + 4.0F;
         }

         if (flag2) {
            font.c(task3, text2, 6.0F, floatValue12 + floatValue2, TextUtil.a(font, 6.0F, floatValue14 + floatValue7 / 2.0F), -6052957);
         }

         task.render();
         task2.render();
         task3.render();
      }
   }

   protected String Aw() {
      return null;
   }

   public abstract boolean Ax();

   @Generated
   public Tooltip(String text) {
      this.YG = text;
   }
}
