import lombok.Generated;

public class ModernOverlay implements Overlay {
   private static final float horizontalPadding = 10.0F;
   private static final float verticalPadding = 12.0F;
   private final Animation openAnimation = new Animation(100L, Easing.LINEAR);
   private final ModernOverlayConfiguration configuration;
   private ClickGUI clickGui;
   private float x;
   private float y;
   private float width;
   private float height;

   @Override
   public void init() {
      this.clickGui = this.configuration.clickGuiScreen().getClickGuiModule();
      this.configuration.content().init();
      this.configuration.buttons().forEach(ModernOverlayButton::init);
   }

   @Override
   public void C(int value, int value2) {
      this.updateLayout();
      this.openAnimation.animateTo(0.0F, 1.0F, true);
      float floatValue = ScaledResolutionManager.getScaledResolution().getScaledWidth();
      float floatValue2 = ScaledResolutionManager.getScaledResolution().getScaledHeight();
      float floatValue3 = this.openAnimation.EE();
      float floatValue4 = (this.x + 100.0F) / floatValue * (1.0F - floatValue3);
      float floatValue5 = (this.y + 125.0F) / floatValue2 * (1.0F - floatValue3);
      RenderTransform.setTranslate(floatValue4, floatValue5, 0.0F);
      RenderTransform.setScale(floatValue3, floatValue3, 1.0F);
      RenderTransform.X(floatValue3);
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.ROBOTO_MEDIUM);
      ModernOverlayContent modernOverlayContent = this.configuration.content();
      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      RenderTask task2 = RenderTask.builder().shader(ShaderType.OUTLINE_ROUNDED_RECTANGLE).build();
      task.addDrawCommand(RoundedRect.of(-20000.0F, -20000.0F, 40000.0F, 40000.0F, 0.0F, Integer.MIN_VALUE));
      task.addDrawCommand(RoundedRect.of(this.x, this.y, this.width, this.height, 16.0F, -15658735));
      task2.addDrawCommand(RoundedOutline.create(this.x - 1.0F, this.y - 1.0F, this.width + 2.0F, this.height + 2.0F, 17.0F, 0.25F, -10790053));
      String text = this.configuration.title();
      String text2 = this.configuration.description();
      float floatValue6 = this.x + 10.0F;
      float floatValue7 = this.y + 10.0F;
      float floatValue8 = this.x + 10.0F;
      float floatValue9 = this.y + 10.0F + font.M(12.0F);
      RenderTask task3 = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
      font.drawText(task3, "§l" + text, 12.0F, floatValue6, floatValue7, -1);
      font.drawText(task3, text2, 7.0F, floatValue8, floatValue9, -5592406);
      float floatValue10 = 0.0F;

      for (ModernOverlayButton modernOverlayButton : this.configuration.buttons()) {
         modernOverlayButton.x(this.x + 200.0F - 10.0F - modernOverlayButton.width - floatValue10);
         modernOverlayButton.y(this.y + this.height - 10.0F - modernOverlayButton.height);
         modernOverlayButton.render(task, task3, this.clickGui);
         floatValue10 += modernOverlayButton.width + 10.0F;
      }

      task.render();
      task2.render();
      task3.render();
      modernOverlayContent.setX(this.x + 100.0F - modernOverlayContent.width / 2.0F);
      modernOverlayContent.setY(floatValue9 + font.M(7.0F) + 12.0F);
      modernOverlayContent.render(value, value2);
      RenderTransform.resetScale();
      RenderTransform.resetAlpha();
      RenderTransform.resetTranslate();
   }

   @Override
   public void mouseClicked(int value, int value2, int value3) {
      for (ModernOverlayButton modernOverlayButton : this.configuration.buttons()) {
         if (modernOverlayButton.isHovered(value, value2)) {
            modernOverlayButton.CD().accept(null);
            return;
         }
      }

      this.configuration.content().mouseClicked(value, value2, value3);
   }

   @Override
   public void mouseReleased(int value, int value2, int value3) {
      this.configuration.content().mouseReleased(value, value2, value3);
   }

   @Override
   public void keyTyped(char character, int value) {
      this.configuration.content().charTyped(character, value);
   }

   private void updateLayout() {
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.ROBOTO_MEDIUM);
      float floatValue = Math.max(this.configuration.content().getWidth() + 20.0F, 200.0F);
      float floatValue2 = this.configuration.content().getHeight() + 36.0F + 20.0F + font.M(7.0F) + font.M(12.0F);
      this.width = floatValue;
      this.height = floatValue2;
      this.x = this.configuration.x().get() - floatValue / 2.0F;
      this.y = this.configuration.y().get() - floatValue2 / 2.0F;
   }

   @Generated
   public ModernOverlay(ModernOverlayConfiguration modernOverlayConfiguration) {
      this.configuration = modernOverlayConfiguration;
   }
}
