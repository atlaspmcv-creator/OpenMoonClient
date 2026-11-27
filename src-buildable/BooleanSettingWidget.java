public class BooleanSettingWidget extends SettingComponent {
   private final Animation SC = new Animation(200L, Easing.EASE_IN_OUT_CUBIC);
   private final BooleanSetting SD;
   private boolean Ss;

   public BooleanSettingWidget(Expandable expandable, BooleanSetting booleanSetting, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      super(expandable, floatValue, floatValue2, floatValue3, floatValue4);
      this.SD = booleanSetting;
      this.SC.a(0.0F, 0.0F, true);
      this.SC.EH();
   }

   @Override
   public void renderShadow(int value, int value2) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      float floatValue4 = this.SC.EE();
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      float floatValue5 = 7.5F * floatValue4;
      task.a(RoundedRect.a(floatValue + floatValue3 - 20.0F + floatValue5, floatValue2 + 2.0F, 10.5F, 10.5F, 4.0F, new Color(java.awt.Color.BLACK.getRGB()).cs(floatValue4 * 0.9F).getRGB()));
      task.render();
      super.renderShadow(value, value2);
   }

   @Override
   public void renderHighlight(int value, int value2) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      float floatValue4 = this.SC.EE();
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      float floatValue5 = 7.5F * floatValue4;
      task.a(RoundedRect.a(floatValue + floatValue3 - 20.0F + floatValue5, floatValue2 + 2.0F, 10.5F, 10.5F, 4.0F, -1));
      task.render();
      super.renderHighlight(value, value2);
   }

   @Override
   public void render(int value, int value2) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      float floatValue4 = this.TW - 4.5F;
      float floatValue5 = this.SC.EE();
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      RenderTask task2 = RenderTask.tf().b(ShaderType.OUTLINE_ROUNDED_RECTANGLE).tm();
      RenderTask task3 = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
      task.a(RoundedRect.a(floatValue + floatValue3 - 22.0F, floatValue2, 22.0F, 14.5F, 6.0F, 1073741824));
      task2.a(RoundedOutline.a(floatValue + floatValue3 - 22.5F, floatValue2 - 0.5F, 23.0F, 15.5F, 6.5F, 0.25F, new Color(-11382190).cs(1.0F - floatValue5).getRGB()));
      task.a(RoundedRect.a(floatValue + floatValue3 - 22.0F, floatValue2, 22.0F, 14.5F, 6.0F, new Color(this.getAccentColor()).cs(floatValue5).getRGB()));
      font.c(task3, this.SD.displayName(), 7.0F, floatValue, floatValue2 + floatValue4 / 2.0F - font.b(this.SD.displayName(), 7.0F) / 2.0F + 0.5F, -1);
      this.a(floatValue + floatValue3 - 33.0F, floatValue2 + 4.0F, value, value2);
      task.render();
      task2.render();
      task3.render();
      if (this.Ss != this.SD.getValue()) {
         this.SC.cw(this.SD.getValue() ? 1.0F : 0.0F);
         this.Ss = this.SD.getValue();
      }

      this.SC.a(0.0F, 1.0F, this.Ss);
      super.render(value, value2);
   }

   @Override
   public void mouseClicked(int value, int value2, int value3) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      if (this.isInside(value, value2, this.x(), this.y(), this.width(), this.TW) && value3 == 0) {
         this.SD.setValue(!this.SD.getValue());
      }

      super.mouseClicked(value, value2, value3);
   }

   @Override
   public void mouseReleased(int value, int value2, int value3) {
      super.mouseReleased(value, value2, value3);
   }

   @Override
   public boolean qL() {
      return this.SD.isVisible();
   }

   @Override
   public Setting AU() {
      return this.SD;
   }
}
