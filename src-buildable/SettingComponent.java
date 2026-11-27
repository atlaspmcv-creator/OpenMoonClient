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
   protected boolean Su;
   protected SettingTooltip TX;

   public SettingComponent(Expandable expandable, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      super(floatValue, floatValue2, floatValue3, floatValue4);
      this.setHeight(0.0F);
      this.TW = floatValue4;
      this.TU = expandable;
      this.TR.EH();
      this.TS.bK(1.0F);
   }

   protected void a(float floatValue, float floatValue2, int value, int value2) {
      if (this.TX != null) {
         Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.MATERIAL_ICONS);
         float floatValue3 = 8.25F;
         String text = "\ue887";
         RenderTask task = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
         float floatValue4 = font.a(text, floatValue3);
         float floatValue5 = font.b(text, floatValue3) - 6.0F;
         boolean flag = this.isInside(value, value2, floatValue, floatValue2, floatValue4, floatValue5);
         this.Su = flag;
         this.TS.d(flag ? 0.5F : 1.0F, 0.4F);
         font.c(task, text, floatValue3, floatValue, floatValue2, new Color(-3355444).cs(this.TS.Ey()).getRGB());
         task.render();
         if (flag) {
            this.getClickGui().kL().a(new TooltipRequest(this.TX, value, value2));
         }
      }
   }

   protected float b(int value, int value2, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      this.TT.d(this.isInside(value, value2, floatValue, floatValue2, floatValue3, floatValue4) ? 1.0F : 0.0F, 0.4F);
      return this.TT.Ey();
   }

   protected void a(RenderTask task, float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6) {
      task.a(RoundedRect.a(floatValue, floatValue2, floatValue3, floatValue4, 3.0F, GuiColors.d(939524096, GuiColors.a(this.getAccentColor(), 0.18F), floatValue5)));
      task.a(RoundedRect.a(floatValue, floatValue2, floatValue3, floatValue4, 3.0F, GuiColors.a(318767103, 0.07058824F * floatValue6)));
   }

   protected int a(int value, float floatValue, float floatValue2) {
      return GuiColors.d(value, -1, Math.max(floatValue, floatValue2));
   }

   protected int p(float floatValue, float floatValue2) {
      return GuiColors.d(GuiColors.d(-7566190, -1, floatValue2), GuiColors.aE(this.getAccentColor()), floatValue);
   }

   protected void b(RenderTask task, float floatValue, float floatValue2, float floatValue3, int value) {
      float floatValue4 = 5.0F;
      float floatValue5 = 3.25F;
      org.lwjgl.util.vector.k k = new org.lwjgl.util.vector.k(floatValue, floatValue2);
      org.lwjgl.util.vector.k k2 = this.a(k, new org.lwjgl.util.vector.k(floatValue, floatValue2 - floatValue5 / 2.0F), floatValue3);
      org.lwjgl.util.vector.k k3 = this.a(k, new org.lwjgl.util.vector.k(floatValue - floatValue4 / 2.0F, floatValue2 + floatValue5 / 2.0F), floatValue3);
      org.lwjgl.util.vector.k k4 = this.a(k, new org.lwjgl.util.vector.k(floatValue + floatValue4 / 2.0F, floatValue2 + floatValue5 / 2.0F), floatValue3);
      task.a(Triangle.create(k2.x, k2.y, k3.x, k3.y, k4.x, k4.y, value));
   }

   protected org.lwjgl.util.vector.k a(org.lwjgl.util.vector.k k, org.lwjgl.util.vector.k k2, float floatValue) {
      double doubleValue = Math.toRadians(floatValue);
      float floatValue2 = (float)Math.cos(doubleValue);
      float floatValue3 = (float)Math.sin(doubleValue);
      return new org.lwjgl.util.vector.k(
         k.x + (k2.x - k.x) * floatValue2 - (k2.y - k.y) * floatValue3, k.y + (k2.x - k.x) * floatValue3 + (k2.y - k.y) * floatValue2
      );
   }

   public void jy() {
      boolean flag = this.qL() && this.Bh();
      if (flag != this.TV) {
         this.TR.cw(this.TV ? 1.0F : 0.0F);
         this.TV = flag;
      }

      this.TR.a(0.0F, 1.0F, this.TV);
      this.setHeight(this.TW * this.TR.EE());
   }

   protected <T> T c(Object object) {
      try {
         return (T)object;
      } catch (ClassCastException classCastException) {
         return null;
      }
   }

   public float Bg() {
      return this.TR.EE();
   }

   public abstract boolean qL();

   public abstract Setting AU();

   protected boolean Bh() {
      return this.TU.isExpanded();
   }

   @Generated
   public float Bi() {
      return this.TW;
   }

   @Generated
   public boolean AT() {
      return this.Su;
   }

   @Generated
   public SettingComponent a(SettingTooltip settingTooltip) {
      this.TX = settingTooltip;
      return this;
   }

   @Generated
   public SettingTooltip Bj() {
      return this.TX;
   }
}
