import java.util.List;

public class BezierSettingWidget extends SettingComponent {
   private final SmoothAnimation Sz = new SmoothAnimation();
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
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      RenderTask task2 = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
      task.a(RoundedRect.a(floatValue, floatValue2, floatValue3, 21.0F, 6.0F, this.getAccentColor()));
      task.a(RoundedRect.a(floatValue, floatValue2, floatValue3, 21.0F, 6.0F, new Color(this.getAccentColor()).Eb().cs(this.Sz.Ey()).getRGB()));
      font.c(
         task2,
         "Show " + this.SB.displayName(),
         7.5F,
         floatValue + floatValue3 / 2.0F - font.a("Show " + this.SB.displayName(), 7.5F) / 2.0F,
         floatValue2 + 10.5F - font.M(7.5F) / 2.0F + 0.5F,
         -1
      );
      task.render();
      task2.render();
      this.Sz.d(this.isInside(value, value2, floatValue, floatValue2, floatValue3, 21.0F) ? 1.0F : 0.0F, 0.3F);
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
            .kL()
            .a(
               new ModernOverlay(
                  ModernOverlayConfiguration.Cu()
                     .bV("Curve Editor")
                     .bW("Click and drag the points to edit the curve")
                     .q(() -> (this.x() + this.width() / 2.0F) * ClickGuiState.RF)
                     .r(() -> (this.y() + this.height()) * ClickGuiState.RF)
                     .b(this.getClickGui().kL())
                     .a(new BezierOverlayContent(this.SB))
                     .j(List.of(ModernOverlayButton.Xn))
                     .CA()
               )
            );
      }

      super.mouseClicked(value, value2, value3);
   }

   @Override
   public boolean qL() {
      return this.SB.isVisible();
   }

   @Override
   public Setting AU() {
      return this.SB;
   }
}
