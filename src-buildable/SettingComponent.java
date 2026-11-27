import lombok.Generated;

public abstract class SettingComponent extends ClickGuiElement {
   protected static final float TO = 8.0F;
   public static final float TP = 4.5F;
   protected static final int TQ = 939524096;
   private final Animation TR = new Animation(150L, Easing.EASE_IN_SINE_OUT);
   private final SmoothAnimation TS = new SmoothAnimation();
   private final SmoothAnimation TT = new SmoothAnimation();
   private final Expandable TU;
   private boolean TV;
   protected float TW;
   protected boolean hovered;
   protected SettingTooltip TX;

   public SettingComponent(Expandable expandable, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      super(floatValue, floatValue2, floatValue3, floatValue4);
      this.setHeight(0.0F);
      this.TW = floatValue4;
      this.TU = expandable;
      this.TR.EH();
      this.TS.setValue(1.0F);
   }

   protected void renderTooltipIcon(float floatValue, float floatValue2, int value, int value2) {
      if (this.TX != null) {
         Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.MATERIAL_ICONS);
         float floatValue3 = 8.25F;
         String text = "\ue887";
         RenderTask task = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
         float floatValue4 = font.getStringWidth(text, floatValue3);
         float floatValue5 = font.getStringHeight(text, floatValue3) - 6.0F;
         boolean flag = this.isInside(value, value2, floatValue, floatValue2, floatValue4, floatValue5);
         this.hovered = flag;
         this.TS.update(flag ? 0.5F : 1.0F, 0.4F);
         font.drawText(task, text, floatValue3, floatValue, floatValue2, new Color(-3355444).withAlphaFloat(this.TS.getValue()).getRGB());
         task.render();
         if (flag) {
            this.getClickGui().getClickGuiScreen().setTooltipRequest(new TooltipRequest(this.TX, value, value2));
         }
      }
   }

   protected float animateHover(int value, int value2, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      this.TT.update(this.isInside(value, value2, floatValue, floatValue2, floatValue3, floatValue4) ? 1.0F : 0.0F, 0.4F);
      return this.TT.getValue();
   }

   protected void renderSelectionBackground(RenderTask task, float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6) {
      task.addDrawCommand(RoundedRect.of(floatValue, floatValue2, floatValue3, floatValue4, 3.0F, GuiColors.lerpColor(939524096, GuiColors.withAlpha(this.getAccentColor(), 0.18F), floatValue5)));
      task.addDrawCommand(RoundedRect.of(floatValue, floatValue2, floatValue3, floatValue4, 3.0F, GuiColors.withAlpha(318767103, 0.07058824F * floatValue6)));
   }

   protected int getHighlightColor(int value, float floatValue, float floatValue2) {
      return GuiColors.lerpColor(value, -1, Math.max(floatValue, floatValue2));
   }

   protected int getAccentBlendColor(float floatValue, float floatValue2) {
      return GuiColors.lerpColor(GuiColors.lerpColor(-7566190, -1, floatValue2), GuiColors.lighten(this.getAccentColor()), floatValue);
   }

   protected void renderTriangle(RenderTask task, float floatValue, float floatValue2, float floatValue3, int value) {
      float floatValue4 = 5.0F;
      float floatValue5 = 3.25F;
      org.lwjgl.util.vector.k k = new org.lwjgl.util.vector.k(floatValue, floatValue2);
      org.lwjgl.util.vector.k k2 = this.rotatePoint(k, new org.lwjgl.util.vector.k(floatValue, floatValue2 - floatValue5 / 2.0F), floatValue3);
      org.lwjgl.util.vector.k k3 = this.rotatePoint(k, new org.lwjgl.util.vector.k(floatValue - floatValue4 / 2.0F, floatValue2 + floatValue5 / 2.0F), floatValue3);
      org.lwjgl.util.vector.k k4 = this.rotatePoint(k, new org.lwjgl.util.vector.k(floatValue + floatValue4 / 2.0F, floatValue2 + floatValue5 / 2.0F), floatValue3);
      task.addDrawCommand(Triangle.create(k2.x, k2.y, k3.x, k3.y, k4.x, k4.y, value));
   }

   protected org.lwjgl.util.vector.k rotatePoint(org.lwjgl.util.vector.k k, org.lwjgl.util.vector.k k2, float floatValue) {
      double doubleValue = Math.toRadians(floatValue);
      float floatValue2 = (float)Math.cos(doubleValue);
      float floatValue3 = (float)Math.sin(doubleValue);
      return new org.lwjgl.util.vector.k(
         k.x + (k2.x - k.x) * floatValue2 - (k2.y - k.y) * floatValue3, k.y + (k2.x - k.x) * floatValue3 + (k2.y - k.y) * floatValue2
      );
   }

   public void updateHeight() {
      boolean flag = this.isVisible() && this.isExpanded();
      if (flag != this.TV) {
         this.TR.setValue(this.TV ? 1.0F : 0.0F);
         this.TV = flag;
      }

      this.TR.animateTo(0.0F, 1.0F, this.TV);
      this.setHeight(this.TW * this.TR.EE());
   }

   protected <T> T castOrNull(Object object) {
      try {
         return (T)object;
      } catch (ClassCastException classCastException) {
         return null;
      }
   }

   public float getExpandProgress() {
      return this.TR.EE();
   }

   public abstract boolean isVisible();

   public abstract Setting AU();

   protected boolean isExpanded() {
      return this.TU.isExpanded();
   }

   @Generated
   public float getPreferredHeight() {
      return this.TW;
   }

   @Generated
   public boolean AT() {
      return this.hovered;
   }

   @Generated
   public SettingComponent setTooltip(SettingTooltip settingTooltip) {
      this.TX = settingTooltip;
      return this;
   }

   @Generated
   public SettingTooltip getTooltip() {
      return this.TX;
   }
}
