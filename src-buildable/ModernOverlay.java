import lombok.Generated;

public class ModernOverlay implements Overlay {
   private static final float Xc = 10.0F;
   private static final float Xd = 12.0F;
   private final Animation Xe = new Animation(100L, Easing.LINEAR);
   private final ModernOverlayConfiguration Xf;
   private ClickGUI nO;
   private float x;
   private float y;
   private float yG;
   private float yH;

   @Override
   public void init() {
      this.nO = this.Xf.Cx().As();
      this.Xf.Cy().init();
      this.Xf.Cz().forEach(ModernOverlayButton::init);
   }

   @Override
   public void C(int value, int value2) {
      this.Ct();
      this.Xe.a(0.0F, 1.0F, true);
      float floatValue = ScaledResolutionManager.getScaledResolution().getScaledWidth();
      float floatValue2 = ScaledResolutionManager.getScaledResolution().getScaledHeight();
      float floatValue3 = this.Xe.EE();
      float floatValue4 = (this.x + 100.0F) / floatValue * (1.0F - floatValue3);
      float floatValue5 = (this.y + 125.0F) / floatValue2 * (1.0F - floatValue3);
      RenderTransform.f(floatValue4, floatValue5, 0.0F);
      RenderTransform.e(floatValue3, floatValue3, 1.0F);
      RenderTransform.X(floatValue3);
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.ROBOTO_MEDIUM);
      ModernOverlayContent modernOverlayContent = this.Xf.Cy();
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      RenderTask task2 = RenderTask.tf().b(ShaderType.OUTLINE_ROUNDED_RECTANGLE).tm();
      task.a(RoundedRect.a(-20000.0F, -20000.0F, 40000.0F, 40000.0F, 0.0F, Integer.MIN_VALUE));
      task.a(RoundedRect.a(this.x, this.y, this.yG, this.yH, 16.0F, -15658735));
      task2.a(RoundedOutline.a(this.x - 1.0F, this.y - 1.0F, this.yG + 2.0F, this.yH + 2.0F, 17.0F, 0.25F, -10790053));
      String text = this.Xf.title();
      String text2 = this.Xf.bV();
      float floatValue6 = this.x + 10.0F;
      float floatValue7 = this.y + 10.0F;
      float floatValue8 = this.x + 10.0F;
      float floatValue9 = this.y + 10.0F + font.M(12.0F);
      RenderTask task3 = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
      font.c(task3, "§l" + text, 12.0F, floatValue6, floatValue7, -1);
      font.c(task3, text2, 7.0F, floatValue8, floatValue9, -5592406);
      float floatValue10 = 0.0F;

      for (ModernOverlayButton modernOverlayButton : this.Xf.Cz()) {
         modernOverlayButton.bR(this.x + 200.0F - 10.0F - modernOverlayButton.yG - floatValue10);
         modernOverlayButton.bS(this.y + this.yH - 10.0F - modernOverlayButton.yH);
         modernOverlayButton.a(task, task3, this.nO);
         floatValue10 += modernOverlayButton.yG + 10.0F;
      }

      task.render();
      task2.render();
      task3.render();
      modernOverlayContent.bN(this.x + 100.0F - modernOverlayContent.yG / 2.0F);
      modernOverlayContent.bO(floatValue9 + font.M(7.0F) + 12.0F);
      modernOverlayContent.render(value, value2);
      RenderTransform.sI();
      RenderTransform.sL();
      RenderTransform.sJ();
   }

   @Override
   public void b(int value, int value2, int value3) {
      for (ModernOverlayButton modernOverlayButton : this.Xf.Cz()) {
         if (modernOverlayButton.q(value, value2)) {
            modernOverlayButton.CD().accept(null);
            return;
         }
      }

      this.Xf.Cy().mouseClicked(value, value2, value3);
   }

   @Override
   public void l(int value, int value2, int value3) {
      this.Xf.Cy().mouseReleased(value, value2, value3);
   }

   @Override
   public void a(char character, int value) {
      this.Xf.Cy().a(character, value);
   }

   private void Ct() {
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.ROBOTO_MEDIUM);
      float floatValue = Math.max(this.Xf.Cy().qN() + 20.0F, 200.0F);
      float floatValue2 = this.Xf.Cy().qO() + 36.0F + 20.0F + font.M(7.0F) + font.M(12.0F);
      this.yG = floatValue;
      this.yH = floatValue2;
      this.x = this.Xf.Cv().get() - floatValue / 2.0F;
      this.y = this.Xf.Cw().get() - floatValue2 / 2.0F;
   }

   @Generated
   public ModernOverlay(ModernOverlayConfiguration modernOverlayConfiguration) {
      this.Xf = modernOverlayConfiguration;
   }
}
