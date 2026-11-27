import lombok.Generated;
import org.lwjgl.input.e;

public abstract class Panel extends GuiComponent {
   public static final float XF = 28.0F;
   public static final float XG = 4.0F;
   public static final float XH = 32.0F;
   protected static final float XI = 13.0F;
   private static final float XJ = 8.0F;
   protected static final int XK = -1073741824;
   private static final float XL = 550.0F;
   private static final float XM = 8.0F;
   private static final float XN = 23.0F;
   private static final long XO = 700L;
   private static final long XP = 450L;
   private static final long XQ = 600L;
   private final SmoothAnimation XR = new SmoothAnimation();
   private final SmoothAnimation XS = new SmoothAnimation();
   private final SmoothAnimation XT = new SmoothAnimation();
   private final SmoothAnimation XU = new SmoothAnimation();
   private final Animation XV = new Animation(200L, Easing.EASE_IN_OUT_CUBIC);
   private final ExpandAnimation XW = new ExpandAnimation();
   private int XX;
   private boolean XY;
   private boolean dragging;
   private float Ya;
   private float Yb;
   private float Yc;
   private float Yd;
   private long Ye;
   private long Yf;
   private boolean Yg;
   private boolean Yh;
   private float Yi;
   private float Yj;
   private float Yk;
   private float Yl;
   private int Ym = -1073741824;
   private int Yn = -1073741824;
   private long Yo;
   private float Yp = -1.0F;
   private boolean Yq;
   private boolean Yr;
   private final Tooltip Ys = new Tooltip(null) {
      @Override
      protected String Aw() {
         return Panel.this.CV();
      }

      @Override
      public boolean Ax() {
         return Panel.this.Yg;
      }
   };

   protected Panel(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      super(floatValue, floatValue2, floatValue3, floatValue4);
      this.XV.EH();
   }

   protected abstract String icon();

   protected abstract String title();

   protected abstract float BX();

   protected abstract void bL(float floatValue);

   protected abstract void y(int value, int value2);

   protected Panel.HeaderBadge BH() {
      return null;
   }

   protected boolean Cf() {
      return false;
   }

   protected String Cg() {
      return null;
   }

   protected String Ch() {
      return null;
   }

   protected String BC() {
      return null;
   }

   protected int CL() {
      return -870704614;
   }

   protected int CM() {
      return -12763843;
   }

   protected float CN() {
      return 0.25F;
   }

   protected int aM(int value) {
      return value;
   }

   protected int bY(float floatValue) {
      return GuiColors.a(419430399, 0.09411765F * floatValue);
   }

   protected void z(int value, int value2) {
   }

   protected void B(int value, int value2) {
   }

   protected void n(int value, int value2, int value3) {
   }

   protected void o(int value, int value2, int value3) {
   }

   protected void d(char character, int value) {
   }

   protected boolean BY() {
      return false;
   }

   @Override
   public void ao(boolean flag) {
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      task.a(RoundedRect.a(this.x(), this.y(), this.width(), this.height(), 13.0F, flag ? -872415232 : -1));
      task.render();
   }

   @Override
   public void AC() {
      if (this.DA() != this.x() || this.DB() != this.y() || this.DC() != this.width() || this.DD() != this.height()) {
         this.aH().pv().y(true);
         this.aH().pw().pJ();
         this.cf(this.x());
         this.cg(this.y());
         this.ch(this.width());
         this.ci(this.height());
      }

      super.AC();
   }

   @Override
   public void t(int value, int value2) {
      if (this.CR() >= 1.0F) {
         this.CX();
         this.bL(this.CU());
         this.z(this.Ym, this.Yn);
         StencilUtil.Ev();
      }

      super.t(value, value2);
   }

   @Override
   public void u(int value, int value2) {
      if (this.CR() >= 1.0F) {
         this.CX();
         this.bL(this.CU());
         this.B(this.Ym, this.Yn);
         StencilUtil.Ev();
      }

      this.CT();
      super.u(value, value2);
   }

   @Override
   public void v(int value, int value2) {
      if (this.dragging) {
         float floatValue = value - this.Ya;
         float floatValue2 = value2 - this.Yb;
         if (!this.DE() && (Math.abs(floatValue - this.Yc) > 2.0F || Math.abs(floatValue2 - this.Yd) > 2.0F)) {
            this.at(true);
         }

         if (this.DE()) {
            this.cb(floatValue);
            this.cc(floatValue2);
         }
      }

      this.CW();
      float floatValue3 = this.BX();
      float floatValue4 = this.CR();
      boolean flag = !this.XY && floatValue3 > floatValue4 + 0.5F;
      float floatValue5 = Math.max(0.0F, floatValue3 - floatValue4);
      this.XX = flag ? (int)Math.max(0.0F, Math.min(this.XX, floatValue5)) : 0;
      this.XR.d(this.XX, 0.4F);
      if (this.XR.Ey() > this.XX) {
         this.XR.bK(Math.max(0.0F, Math.min(this.XR.Ey(), floatValue5)));
      }

      boolean flag2 = this.J(value, value2);
      boolean flag3 = this.Yq && this.Yr;
      boolean flag4 = flag2 ? !e.kU(0) || flag3 : flag3;
      this.Ym = flag4 ? value : -1073741824;
      this.Yn = flag4 ? value2 : -1073741824;
      this.K(value, value2);
      if (this.CR() >= 1.0F) {
         this.CX();
         this.bL(this.CU());
         this.y(this.Ym, this.Yn);
         StencilUtil.Ev();
      }

      long longValue = System.currentTimeMillis() - this.Yo;
      float floatValue6 = longValue < 600L ? 1.0F - (float)longValue / 600.0F * ((float)longValue / 600.0F) : 0.0F;
      int value3 = this.dragging ? GuiColors.a(-1, 0.35F) : this.CM();
      if (floatValue6 > 0.0F) {
         value3 = GuiColors.d(value3, this.bk() | 0xFF000000, floatValue6);
      }

      RenderTask task = RenderTask.tf().b(ShaderType.OUTLINE_ROUNDED_RECTANGLE).tm();
      task.a(RoundedOutline.a(this.x() - 0.5F, this.y() - 0.5F, this.width() + 1.0F, this.height() + 1.0F, 13.0F, this.CN() + 0.5F * floatValue6, value3));
      task.render();
      this.XS.d(flag ? (flag2 ? 1.0F : 0.45F) : 0.0F, 0.3F);
      if (this.XS.Ey() > 0.01F && floatValue5 > 0.0F) {
         float floatValue7 = this.y() + 32.0F + 1.0F;
         float floatValue8 = floatValue4 - 1.0F - 8.0F;
         if (floatValue8 > 10.0F) {
            float floatValue9 = Math.min(floatValue8, Math.max(14.0F, floatValue8 * (floatValue4 / floatValue3)));
            float floatValue10 = Math.max(0.0F, Math.min(1.0F, this.XR.Ey() / floatValue5));
            float floatValue11 = floatValue7 + (floatValue8 - floatValue9) * floatValue10;
            RenderTask task2 = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
            task2.a(RoundedRect.a(this.x() + this.width() - 4.0F, floatValue11, 2.0F, floatValue9, 1.0F, GuiColors.a(-1, 0.35F * this.XS.Ey())));
            this.CX();
            task2.render();
            StencilUtil.Ev();
         }
      }

      this.XV.a(0.0F, 1.0F, this.XY);
      super.v(value, value2);
   }

   @Override
   public void b(int value, int value2, int value3) {
      boolean flag = this.a(value, value2, this.x(), this.y(), this.width(), 28.0F);
      if (flag) {
         Panel.HeaderBadge headerBadge = this.BH();
         boolean flag2 = headerBadge != null && headerBadge.interactive() && this.a(value, value2, this.Yi, this.Yj, this.Yk, this.Yl);
         if (value3 == 0 && flag2 && this.Cf()) {
            this.Yf = 0L;
         } else if (value3 == 0) {
            this.dragging = true;
            this.Ya = value - this.x();
            this.Yb = value2 - this.y();
            this.Yc = this.x();
            this.Yd = this.y();
         } else if (value3 == 1) {
            this.ap(!this.XY);
         }
      }

      boolean flag3 = !this.XY && this.a(value, value2, this.x(), this.y() + 32.0F, this.width(), this.CR());
      if (value3 == 0) {
         this.Yr = flag3;
      }

      this.n(flag3 ? value : -1073741824, flag3 ? value2 : -1073741824, value3);
      super.b(value, value2, value3);
   }

   @Override
   public void l(int value, int value2, int value3) {
      this.dragging = false;
      this.o(value, value2, value3);
      super.l(value, value2, value3);
   }

   @Override
   public void a(char character, int value) {
      this.d(character, value);
      super.a(character, value);
   }

   @Override
   public boolean AD() {
      return this.BY();
   }

   public void ap(boolean flag) {
      if (this.XY != flag) {
         this.XY = flag;
         this.XV.cw(flag ? 0.0F : 1.0F);
         if (this.XW.sZ() <= 0.01F) {
            this.XV.cx(flag ? 1.0F : 0.0F);
            this.XV.EH();
         }
      }
   }

   public void aN(int value) {
      if (value != 0 && !this.XY && !(this.BX() <= this.CR() + 0.5F)) {
         this.XX += value > 0 ? -23 : 23;
      }
   }

   public void CO() {
      this.XX = 0;
      this.XR.bK(0.0F);
   }

   protected void r(float floatValue, float floatValue2) {
      float floatValue3 = this.CR();
      if (floatValue < this.XX) {
         this.XX = (int)Math.max(0.0F, floatValue);
      } else if (floatValue2 > this.XX + floatValue3) {
         this.XX = (int)Math.ceil(floatValue2 - floatValue3);
      }
   }

   protected void bZ(float floatValue) {
      this.XX = (int)Math.max(0.0F, this.XX + floatValue);
      this.XR.bK(Math.max(0.0F, this.XR.Ey() + floatValue));
   }

   public void CP() {
      this.Yo = System.currentTimeMillis();
   }

   public void CQ() {
      this.dragging = false;
   }

   public boolean J(int value, int value2) {
      return this.DF() && !this.XY && this.a(value, value2, this.x(), this.y() + 32.0F, this.width(), this.CR());
   }

   public float CR() {
      return Math.max(0.0F, this.height() - 32.0F);
   }

   public float CS() {
      return 28.0F + Math.min(522.0F, this.BX() + 4.0F) * (1.0F - this.XV.EE());
   }

   public void CT() {
      if (this.Yp > 0.0F) {
         this.ce(Math.max(28.0F, Math.min(this.Yp, this.CS())));
      } else {
         float floatValue = Math.max(ClickGuiState.AA() - this.y() - 8.0F, 150.0F);
         float floatValue2 = Math.min(floatValue, Math.min(550.0F, this.BX() + 28.0F + 4.0F));
         float floatValue3 = Math.max(0.0F, floatValue2 - 28.0F);
         this.ce(28.0F + floatValue3 * (1.0F - this.XV.EE()));
      }
   }

   protected float CU() {
      return this.y() + 32.0F - this.XR.Ey();
   }

   protected int bk() {
      return Settings.zm().zL().getValue();
   }

   protected void a(Tooltip tooltip, int value, int value2) {
      ClickGUI clickGUI = MoonClient.getInstance().getModuleManager().getByClass(ClickGUI.class);
      if (clickGUI.kL() != null) {
         clickGUI.kL().a(new TooltipRequest(tooltip, value, value2));
      }
   }

   protected void a(String text, final String text2, int value, int value2) {
      this.a(new Tooltip(text) {
         @Override
         protected String Aw() {
            return text2;
         }

         @Override
         public boolean Ax() {
            return true;
         }
      }, value, value2);
   }

   private void K(int value, int value2) {
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_SEMI_BOLD);
      Font font2 = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      Font font3 = MoonClient.getInstance().getMsdfFonts().a(FontType.MATERIAL_ICONS);
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      RenderTask task2 = RenderTask.tf().b(ShaderType.RECTANGLE).tm();
      RenderTask task3 = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
      RenderTask task4 = RenderTask.tf().b(ShaderType.MSDF).b(font2).tm();
      RenderTask task5 = RenderTask.tf().b(ShaderType.MSDF).b(font3).tm();
      boolean flag = this.DF() && this.a(value, value2, this.x(), this.y(), this.width(), 28.0F);
      this.XT.d(!flag && !this.dragging ? 0.0F : 1.0F, 0.35F);
      float floatValue = 1.0F - this.XV.EE();
      task.a(RoundedRect.a(this.x(), this.y(), this.width(), this.height(), 13.0F, this.CL()));
      RoundedRect roundedRect = RoundedRect.a(this.x(), this.y(), this.width(), 28.0F, 13.0F, GuiColors.a(-1, 0.04F * this.XT.Ey()));
      if (floatValue > 0.05F) {
         roundedRect.W(false);
         roundedRect.X(false);
      }

      task.a(roundedRect);
      int value3 = GuiColors.d(-570425345, -1, this.XT.Ey());
      float floatValue2 = this.y() + 14.0F;
      String text = this.icon();
      font3.c(task5, text, 12.0F, this.x() + 10.0F, TextUtil.a(font3, text, 12.0F, floatValue2), this.aM(value3));
      font.c(task3, this.title(), 12.0F, this.x() + 10.0F + font3.a(text, 12.0F) + 6.0F, TextUtil.a(font, 12.0F, floatValue2), value3);
      Panel.HeaderBadge headerBadge = this.BH();
      this.Yh = false;
      if (headerBadge != null) {
         float floatValue3 = 6.5F;
         float floatValue4 = headerBadge.icon() == null ? 0.0F : font3.a(headerBadge.icon(), 7.5F) + 2.0F;
         this.Yl = 12.0F;
         this.Yk = floatValue4 + font2.a(headerBadge.text(), floatValue3) + 8.0F;
         this.Yi = this.x() + this.width() - 9.0F - this.Yk;
         this.Yj = floatValue2 - this.Yl / 2.0F;
         this.Yh = headerBadge.interactive() && flag && !this.dragging && this.a(value, value2, this.Yi, this.Yj, this.Yk, this.Yl);
         this.XU.d(this.Yh ? 1.0F : 0.0F, 0.35F);
         float floatValue5 = headerBadge.interactive() ? this.XU.Ey() : 0.0F;
         task.a(RoundedRect.a(this.Yi, this.Yj, this.Yk, this.Yl, 4.0F, GuiColors.d(headerBadge.background(), GuiColors.d(headerBadge.background(), -1, 0.12F), floatValue5)));
         int value4 = GuiColors.d(headerBadge.foreground(), -1, floatValue5);
         if (headerBadge.icon() != null) {
            font3.c(task5, headerBadge.icon(), 7.5F, this.Yi + 4.0F, TextUtil.a(font3, headerBadge.icon(), 7.5F, floatValue2), value4);
         }

         font2.c(task4, headerBadge.text(), floatValue3, this.Yi + 4.0F + floatValue4, TextUtil.a(font2, floatValue3, floatValue2), value4);
      }

      if (floatValue > 0.01F) {
         task2.a(Rect.b(this.x() + 8.0F, this.y() + 28.0F - 0.5F, this.width() - 16.0F, 0.5F, this.bY(floatValue)));
      }

      task.render();
      task2.render();
      task5.render();
      task3.render();
      task4.render();
      long longValue = System.currentTimeMillis();
      if (this.Yh) {
         if (this.Yf == 0L) {
            this.Yf = longValue;
         }
      } else {
         this.Yf = 0L;
      }

      if (!flag || this.dragging || this.Yh) {
         this.Ye = 0L;
      } else if (this.Ye == 0L) {
         this.Ye = longValue;
      }

      this.Yg = this.Ye != 0L && longValue - this.Ye > 700L;
      if (this.Yf != 0L && longValue - this.Yf > 450L && this.Cg() != null) {
         this.a(this.Cg(), this.Ch(), value, value2);
      } else if (this.Yg) {
         String text2 = this.BC();
         if (text2 == null) {
            this.a(this.Ys, value, value2);
         } else {
            this.a(text2, this.CV(), value, value2);
         }
      }
   }

   private String CV() {
      return "Drag to move   |   Right-click to " + (this.XY ? "expand" : "collapse");
   }

   private void CW() {
      float floatValue = ClickGuiState.Az();
      float floatValue2 = ClickGuiState.AA();
      this.cb(Math.max(-this.width() + 40.0F, Math.min(this.x(), floatValue - 40.0F)));
      this.cc(Math.max(0.0F, Math.min(this.y(), floatValue2 - 28.0F)));
   }

   private void CX() {
      float floatValue = RenderTransform.sZ();
      RenderTransform.X(1.0F);
      StencilUtil.aB(false);
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      RoundedRect roundedRect = RoundedRect.a(this.x() + 0.5F, this.y() + 32.0F, this.width() - 1.0F, this.height() - 32.0F - 0.5F, 13.0F, -1);
      roundedRect.U(false);
      roundedRect.V(false);
      roundedRect.Y(false);
      task.a(roundedRect);
      SdfShadow.a(task::render);
      StencilUtil.aC(true);
      RenderTransform.X(floatValue);
   }

   @Generated
   public SmoothAnimation CY() {
      return this.XR;
   }

   @Generated
   public SmoothAnimation CZ() {
      return this.XS;
   }

   @Generated
   public SmoothAnimation Da() {
      return this.XT;
   }

   @Generated
   public SmoothAnimation Db() {
      return this.XU;
   }

   @Generated
   public Animation Dc() {
      return this.XV;
   }

   @Generated
   public ExpandAnimation Dd() {
      return this.XW;
   }

   @Generated
   public int De() {
      return this.XX;
   }

   @Generated
   public boolean Df() {
      return this.XY;
   }

   @Generated
   public boolean pi() {
      return this.dragging;
   }

   @Generated
   public float Dg() {
      return this.Ya;
   }

   @Generated
   public float Dh() {
      return this.Yb;
   }

   @Generated
   public float Di() {
      return this.Yc;
   }

   @Generated
   public float Dj() {
      return this.Yd;
   }

   @Generated
   public long Dk() {
      return this.Ye;
   }

   @Generated
   public long Dl() {
      return this.Yf;
   }

   @Generated
   public boolean Dm() {
      return this.Yg;
   }

   @Generated
   public boolean Dn() {
      return this.Yh;
   }

   @Generated
   public float Do() {
      return this.Yi;
   }

   @Generated
   public float Dp() {
      return this.Yj;
   }

   @Generated
   public float Dq() {
      return this.Yk;
   }

   @Generated
   public float Dr() {
      return this.Yl;
   }

   @Generated
   public int Ds() {
      return this.Ym;
   }

   @Generated
   public int Dt() {
      return this.Yn;
   }

   @Generated
   public long Du() {
      return this.Yo;
   }

   @Generated
   public float Dv() {
      return this.Yp;
   }

   @Generated
   public boolean Dw() {
      return this.Yq;
   }

   @Generated
   public boolean Dx() {
      return this.Yr;
   }

   @Generated
   public Tooltip Dy() {
      return this.Ys;
   }

   @Generated
   public Panel ca(float floatValue) {
      this.Yp = floatValue;
      return this;
   }

   @Generated
   public Panel aq(boolean flag) {
      this.Yq = flag;
      return this;
   }

   @Generated
   public Panel ar(boolean flag) {
      this.Yr = flag;
      return this;
   }

   public record HeaderBadge(String icon, String text, int background, int foreground, boolean interactive) {
   }
}
