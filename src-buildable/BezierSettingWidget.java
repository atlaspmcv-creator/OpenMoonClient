import java.util.List;

public class BezierSettingWidget extends SettingComponent {
   private final SmoothAnimation animation = new SmoothAnimation();
   private static final float SA = 21.0F;
   private final BezierSetting SB;

   public BezierSettingWidget(Expandable expandable, BezierSetting bezierSetting, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      super(expandable, floatValue, floatValue2, floatValue3, floatValue4);
      this.SB = bezierSetting;
   }

   @Override
   public void render(int value, int value2) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      RenderTask task2 = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
      task.addDrawCommand(RoundedRect.of(floatValue, floatValue2, floatValue3, 21.0F, 6.0F, this.getAccentColor()));
      task.addDrawCommand(RoundedRect.of(floatValue, floatValue2, floatValue3, 21.0F, 6.0F, new Color(this.getAccentColor()).darkerCopy().withAlphaFloat(this.animation.getValue()).getRGB()));
      font.drawText(
         task2,
         "Show " + this.SB.displayName(),
         7.5F,
         floatValue + floatValue3 / 2.0F - font.getStringWidth("Show " + this.SB.displayName(), 7.5F) / 2.0F,
         floatValue2 + 10.5F - font.M(7.5F) / 2.0F + 0.5F,
         -1
      );
      task.render();
      task2.render();
      this.animation.update(this.isInside(value, value2, floatValue, floatValue2, floatValue3, 21.0F) ? 1.0F : 0.0F, 0.3F);
      this.TW = 25.5F;
      super.render(value, value2);
   }

   @Override
   public void mouseClicked(int value, int value2, int value3) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      if (this.isInside(value, value2, floatValue, floatValue2, floatValue3, 21.0F) && value3 == 0) {
         this.getClickGui()
            .getClickGuiScreen()
            .setOverlay(
               new ModernOverlay(
                  ModernOverlayConfiguration.builder()
                     .setTitle("Curve Editor")
                     .setDescription("Click and drag the points to edit the curve")
                     .setX(() -> (this.x() + this.width() / 2.0F) * ClickGuiState.RF)
                     .setY(() -> (this.y() + this.height()) * ClickGuiState.RF)
                     .setClickGuiScreen(this.getClickGui().getClickGuiScreen())
                     .setContent(new BezierOverlayContent(this.SB))
                     .setButtons(List.of(ModernOverlayButton.closeButton))
                     .CA()
               )
            );
      }

      super.mouseClicked(value, value2, value3);
   }

   @Override
   public boolean isVisible() {
      return this.SB.isVisible();
   }

   @Override
   public Setting AU() {
      return this.SB;
   }
}
