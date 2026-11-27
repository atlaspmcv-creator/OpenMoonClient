import lombok.Generated;

public class Button {
   public static final float YK = 7.0F;
   public static final float YL = 9.0F;
   private static final float YM = 4.0F;
   private static final float YN = 8.0F;
   private final SmoothAnimation YO = new SmoothAnimation();
   private float x;
   private float y;
   private float width;
   private float height;
   private String YP;
   private String icon;
   private Button.Style YQ;
   private boolean enabled = true;

   public Button(String text, String text2, Button.Style style) {
      this.YP = text;
      this.icon = text2;
      this.YQ = style;
   }

   public Button setBounds(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      this.x = floatValue;
      this.y = floatValue2;
      this.width = floatValue3;
      this.height = floatValue4;
      return this;
   }

   public float DG() {
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      Font font2 = MoonClient.getInstance().getMsdfFonts().getFont(FontType.MATERIAL_ICONS);
      boolean flag = this.YP != null && !this.YP.isEmpty();
      boolean flag2 = this.icon != null && !this.icon.isEmpty();
      if (!flag) {
         return this.height;
      }

      float floatValue = font.getStringWidth(this.YP, 7.0F);
      if (flag2) {
         floatValue += font2.getStringWidth(this.icon, 9.0F) + 4.0F;
      }

      return floatValue + 16.0F;
   }

   public void render(int value, int value2, int value3) {
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      Font font2 = MoonClient.getInstance().getMsdfFonts().getFont(FontType.MATERIAL_ICONS);
      this.YO.update(this.enabled && this.L(value, value2) ? 1.0F : 0.0F, 0.35F);
      float floatValue = this.YO.getValue();
      int value4;
      int value5;
      switch (this.YQ) {
         case PRIMARY:
            value4 = GuiColors.lerpColor(value3 | 0xFF000000, -1, 0.12F * floatValue);
            value5 = -1;
            break;
         case SECONDARY:
         default:
            value4 = GuiColors.lerpColor(486539263, 754974719, floatValue);
            value5 = GuiColors.lerpColor(-6052957, -1, floatValue);
            break;
         case GHOST:
            value4 = GuiColors.withAlpha(-1, 0.07F * floatValue);
            value5 = GuiColors.lerpColor(-6052957, -1, floatValue);
            break;
         case DANGER:
            value4 = GuiColors.withAlpha(-1750963, 0.22F + 0.18F * floatValue);
            value5 = GuiColors.lerpColor(-27246, -1, floatValue);
      }

      if (!this.enabled) {
         value4 = GuiColors.withAlpha(value4, (value4 >>> 24) / 255.0F * 0.5F);
         value5 = -9539986;
      }

      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      RenderTask task2 = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
      RenderTask task3 = RenderTask.builder().shader(ShaderType.MSDF).font(font2).build();
      task.addDrawCommand(RoundedRect.of(this.x, this.y, this.width, this.height, 5.0F, value4));
      boolean flag = this.YP != null && !this.YP.isEmpty();
      boolean flag2 = this.icon != null && !this.icon.isEmpty();
      float floatValue2 = flag2 ? font2.getStringWidth(this.icon, 9.0F) : 0.0F;
      float floatValue3 = flag ? font.getStringWidth(this.YP, 7.0F) : 0.0F;
      float floatValue4 = floatValue2 + floatValue3 + (flag2 && flag ? 4.0F : 0.0F);
      float floatValue5 = this.x + this.width / 2.0F - floatValue4 / 2.0F;
      float floatValue6 = this.y + this.height / 2.0F;
      if (flag2) {
         font2.drawText(task3, this.icon, 9.0F, floatValue5, TextUtil.centerYForText(font2, this.icon, 9.0F, floatValue6), value5);
      }

      if (flag) {
         font.drawText(task2, this.YP, 7.0F, floatValue5 + floatValue2 + (flag2 ? 4.0F : 0.0F), TextUtil.centerY(font, 7.0F, floatValue6), value5);
      }

      task.render();
      task3.render();
      task2.render();
   }

   public boolean L(int value, int value2) {
      return value >= this.x && value <= this.x + this.width && value2 >= this.y && value2 <= this.y + this.height;
   }

   public boolean isClicked(int value, int value2, int value3) {
      return this.enabled && value3 == 0 && this.L(value, value2);
   }

   @Generated
   public SmoothAnimation AL() {
      return this.YO;
   }

   @Generated
   public float x() {
      return this.x;
   }

   @Generated
   public float y() {
      return this.y;
   }

   @Generated
   public float width() {
      return this.width;
   }

   @Generated
   public float height() {
      return this.height;
   }

   @Generated
   public String DH() {
      return this.YP;
   }

   @Generated
   public String icon() {
      return this.icon;
   }

   @Generated
   public Button.Style DI() {
      return this.YQ;
   }

   @Generated
   public boolean isEnabled() {
      return this.enabled;
   }

   @Generated
   public Button setX(float floatValue) {
      this.x = floatValue;
      return this;
   }

   @Generated
   public Button setY(float floatValue) {
      this.y = floatValue;
      return this;
   }

   @Generated
   public Button setWidth(float floatValue) {
      this.width = floatValue;
      return this;
   }

   @Generated
   public Button setHeight(float floatValue) {
      this.height = floatValue;
      return this;
   }

   @Generated
   public Button setText(String text) {
      this.YP = text;
      return this;
   }

   @Generated
   public Button setIcon(String text) {
      this.icon = text;
      return this;
   }

   @Generated
   public Button setStyle(Button.Style style) {
      this.YQ = style;
      return this;
   }

   @Generated
   public Button setEnabled(boolean flag) {
      this.enabled = flag;
      return this;
   }

   public enum Style {
      PRIMARY,
      SECONDARY,
      GHOST,
      DANGER;
   }
}
