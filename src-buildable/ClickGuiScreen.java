import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import lombok.Generated;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.util.ChatAllowedCharacters;
import org.lwjgl.input.d;
import org.lwjgl.input.e;

public class ClickGuiScreen extends GuiScreen {
   private static final ProfilerSection Qq = Profiler.av("ClickGUI");
   private static final float Qr = 4.0F;
   private final ShadowRenderer Qs = new ShadowRenderer(4.0F);
   private final ShadowRenderer Qt = new ShadowRenderer(4.0F);
   private static final long Qu = 150L;
   private static final long Qv = 320L;
   private Animation Qw = new Animation(320L, Easing.LINEAR);
   private boolean Qx = true;
   private final ClickGuiBlur Qy = new ClickGuiBlur();
   private final GameGrayscale Qz = new GameGrayscale();
   private final GameBlur QA = new GameBlur();
   private static final float QB = 0.15F;
   private static final float QC = 5.0F;
   private static final float QD = 6.0F;
   private static final float QE = 20.0F;
   private static final float QF = 200.0F;
   private static final float QG = 6.0F;
   private static final float QH = 5.0F;
   private static final long QI = 450L;
   private static final float QJ = 33.0F;
   private static final float QK = 140.0F;
   private static final int QL = -1073741824;
   private static final String QM = "   |   ";
   private final List<GuiComponent> QN = new ArrayList<>();
   private final List<GuiComponent> QO = new ArrayList<>();
   private final SmoothAnimation QP = new SmoothAnimation();
   private final SmoothAnimation QQ = new SmoothAnimation();
   private final SmoothAnimation QR = new SmoothAnimation();
   private final SmoothAnimation QS = new SmoothAnimation();
   private final SmoothAnimation QT = new SmoothAnimation();
   private long QU = System.currentTimeMillis();
   private CategoryPanel QV;
   private int QW;
   private int QX;
   private ClickGUI QY;
   private EffectsManager bg;
   private final ClickGuiLayer QZ = new ClickGuiLayer();
   private boolean Ra;
   private boolean Rb;
   private boolean Rc;
   private TooltipRequest Rd;
   private Overlay Re;
   private boolean Rf;
   private String Rg = "";
   private String Rh = "";
   private String Ri = "";
   private float Rj;
   private float Rk;
   private PageManager Rl;
   private SearchResult Rm;
   private long Rn;
   private boolean Ro;
   private long Rp = -1L;

   public void be() {
      if (this.QY == null) {
         this.QY = MoonClient.getInstance().getModuleManager().getByClass(ClickGUI.class);
      }

      if (this.Rc) {
         super.initGui();
      } else {
         this.Rc = true;
         this.Rp = -1L;
         ClickGuiState.RF = this.QY.kg().getValue();
         this.QZ.pt();
         this.Ra = false;
         this.Qx = this.QY.kN().getValue() == ClickGUI.ModernAnimation.BLUR;
         this.Qw = new Animation(this.Qx ? 320L : 150L, Easing.LINEAR);
         this.Qw.cw(0.0F);

         for (GuiComponent guiComponent : this.QN) {
            guiComponent.as(true);
         }

         this.Rf = false;
         if (this.Rl != null) {
            this.Rl.si();
         }

         this.Ri = "";
         this.bO("");
         super.initGui();
      }
   }

   public void init() {
      this.Qs.b(booleanValue -> this.zU());
      this.Qt.b(booleanValue2 -> this.d(new EffectRenderEvent(true)));
      float floatValue = 5.0F;
      float floatValue2 = 33.0F;

      for (ModuleCategory moduleCategory : ModuleCategory.values()) {
         CategoryPanel categoryPanel = new CategoryPanel(moduleCategory, floatValue, floatValue2, 140.0F, ClickGuiState.AA() - 100.0F);
         categoryPanel.init();
         this.QN.add(categoryPanel);
         this.QO.add(categoryPanel);
         floatValue += 145.0F;
         if (moduleCategory == ModuleCategory.SCRIPTS) {
            this.QV = categoryPanel;
         }
      }

      this.Rl = new PageManager(this.QN);
   }

   private void zU() {
      if (this.QY == null) {
         this.QY = MoonClient.getInstance().getModuleManager().getByClass(ClickGUI.class);
      }

      this.An();

      for (GuiComponent guiComponent : this.Ac()) {
         this.a(guiComponent, () -> guiComponent.t(this.QW, this.QX));
      }

      this.Aq();
   }

   public void zV() {
      this.QO.clear();
      this.QO.addAll(this.QN);

      for (GuiComponent guiComponent : this.QN) {
         guiComponent.at(false);
      }

      if (this.Rl != null) {
         this.Rl.zV();
      }
   }

   public void c(Render2DEvent render2DEvent) {
      if (this.QY == null) {
         this.QY = MoonClient.getInstance().getModuleManager().getByClass(ClickGUI.class);
      }

      if (this.QY.kP().getValue() || this.QY.kO().getValue()) {
         this.Aq();
         float floatValue = this.Ao();
         if (this.QY.kP().getValue()) {
            this.QA.j(floatValue, this.QY.kQ().getValue());
         }

         if (this.QY.kO().getValue()) {
            this.Qz.bx(floatValue);
         }
      }

      if (!this.Qw.EB() || System.currentTimeMillis() - this.QU < 500L) {
         this.Am();
      }

      if (this.Rl != null && this.Rl.Bm()) {
         this.Am();
      }

      if (this.Aj() != this.Rj || this.Al() != this.Rk) {
         this.Rj = this.Aj();
         this.Rk = this.Al();
         this.Am();
      }

      this.An();

      for (GuiComponent guiComponent : this.Ac()) {
         this.a(guiComponent, guiComponent::AC);
      }

      this.Aq();
   }

   public void d(EffectRenderEvent effectRenderEvent) {
      if (this.Rb) {
         this.An();

         for (GuiComponent guiComponent : this.Ac()) {
            this.a(guiComponent, () -> guiComponent.ao(effectRenderEvent.cG()));
         }

         RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
         task.a(RoundedRect.a(this.Aj(), this.Al(), 200.0F, 20.0F, 6.0F, effectRenderEvent.cG() ? -872415232 : -1));
         task.a(RoundedRect.a(this.Ak(), this.Al(), 20.0F, 20.0F, 6.0F, effectRenderEvent.cG() ? -872415232 : -1));
         task.render();
         this.Aq();
      }
   }

   public void a(int value, int value2, float floatValue) {
      try (RenderProfiler$Scope renderProfiler$Scope = Qq.sr()) {
         this.QZ.b(() -> this.b(value, value2, floatValue));
      }
   }

   private void b(int value, int value2, float floatValue) {
      if (this.QY == null) {
         this.QY = MoonClient.getInstance().getModuleManager().getByClass(ClickGUI.class);
      }

      float floatValue2 = ClickGuiState.RF;
      value = (int)(value / floatValue2);
      value2 = (int)(value2 / floatValue2);
      int value3 = e.aRE();
      ClickGuiState.RE = !this.Qw.EB() || this.Rl.Bm();
      this.QW = value;
      this.QX = value2;
      GlStateManager.RH();
      boolean flag = this.Qx && (this.Ra || !this.Qw.EB()) && this.Qy.Ay();

      try {
         this.k(value, value2, value3);
      } finally {
         if (flag) {
            this.Qy.by(8.0F * (float)Math.sqrt(1.0F - this.Ap()));
         }
      }

      ClickGuiState.RH = !this.Ra && (this.Rf || this.Ae());
      boolean flag2 = this.Qx ? this.Qw.EB() || this.Qw.EE() <= 0.02F : this.Qw.EE() < 0.5;
      if (this.Ra && flag2) {
         this.mc.displayGuiScreen(null);
         if (this.mc.currentScreen == null) {
            this.mc.setIngameFocus();
         }
      }

      if (!this.Qw.EB()) {
         this.QU = System.currentTimeMillis();
      }

      this.Qw.a(0.0F, 1.0F, !this.Ra);
      if (this.Re != null) {
         this.Re.C(value, value2);
      }

      super.drawScreen(value, value2, floatValue);
   }

   private void k(int value, int value2, int value3) {
      this.An();
      float floatValue = this.Ai();

      for (GuiComponent guiComponent : this.QN) {
         if (!guiComponent.DE()) {
            guiComponent.cb(floatValue);
            guiComponent.cc(33.0F);
         }

         floatValue += 145.0F;
      }

      this.Rl.i(ClickGuiState.Az(), ClickGuiState.AA(), 33.0F);
      GuiComponent guiComponent2 = this.s(value, value2);
      boolean flag = e.kU(0);
      if (flag && !this.Ro && this.Re == null) {
         boolean flag2 = a(value, value2, this.Aj(), this.Al(), 225.0F, 20.0F);
         GuiComponent guiComponent3 = flag2 ? null : guiComponent2;

         for (GuiComponent guiComponent4 : this.Ad()) {
            if (guiComponent4 instanceof Panel panel) {
               panel.aq(guiComponent4 == guiComponent3);
               panel.ar(guiComponent4 == guiComponent3 && panel.J(value, value2));
            }
         }
      }

      this.Ro = flag;

      for (GuiComponent guiComponent5 : this.Ad()) {
         guiComponent5.au(guiComponent5 == guiComponent2 && this.Re == null);
      }

      if (value3 != 0 && this.Re == null && guiComponent2 instanceof Panel panel2 && panel2.J(value, value2)) {
         panel2.aN(value3);
      }

      if (this.bg == null) {
         this.bg = MoonClient.getInstance().getEffectsManager();
      }

      long longValue = this.bg.pw().pN();
      if (longValue != this.Rp) {
         this.Rp = longValue;
         this.Qs.pJ();
         this.Qt.pJ();
      }

      this.zW();
      int value4 = value;
      int value5 = value2;

      for (GuiComponent guiComponent6 : this.Ac()) {
         boolean flag3 = this.a(guiComponent6);
         this.a(guiComponent6, () -> guiComponent6.v(flag3 ? value4 : -1073741824, flag3 ? value5 : -1073741824));
      }

      if (this.QY.kM().getValue()) {
         GlStateManager.disableDepth();
         this.Qs.pn();
         GlStateManager.enableDepth();
      }

      this.An();

      for (GuiComponent guiComponent7 : this.Ac()) {
         boolean flag4 = this.a(guiComponent7);
         this.a(guiComponent7, () -> guiComponent7.u(flag4 ? value4 : -1073741824, flag4 ? value5 : -1073741824));
      }

      this.Rl.Bo();
      this.p(value, value2);
      this.r(value, value2);
      if (this.Rd != null) {
         if (!this.Ra && this.Qw.EB()) {
            this.Rd.zO();
         }

         this.Rd = null;
      }

      this.Aq();
   }

   private void zW() {
      this.Aq();
      this.Rb = true;

      try {
         Framebuffer framebuffer = this.bg.pv().pq();
         if (this.bg.pr() && framebuffer.framebufferWidth == this.mc.displayWidth && framebuffer.framebufferHeight == this.mc.displayHeight) {
            this.Qy.a(framebuffer.framebufferTexture, () -> this.d(new EffectRenderEvent(false)));
         }

         if (this.bg.ps()) {
            ShadowRenderer shadowRenderer = this.bg.pw();
            this.Qt.y(shadowRenderer.radius());
            this.Qt.z(shadowRenderer.strength());
            GlStateManager.disableDepth();

            try {
               this.Qt.pn();
            } finally {
               GlStateManager.enableDepth();
            }
         }
      } finally {
         this.Rb = false;
      }

      GlStateManager.RH();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      this.An();
   }

   public void bf() {
      ClickGuiState.RH = false;
      this.Rf = false;
      this.Rc = false;
      d.er(false);
      Settings.zs().zk();
   }

   public void a(Overlay overlay) {
      this.Re = overlay;
      if (overlay != null) {
         for (GuiComponent guiComponent : this.Ad()) {
            if (guiComponent instanceof Panel panel) {
               panel.aq(false);
               panel.ar(false);
            }
         }

         overlay.init();
      }
   }

   public void zX() {
      this.an(false);
      this.Ah();
      if (this.Rl.Bt()) {
         this.Rl.Bl();
         this.bO(this.Rh);
      } else {
         this.Rl.b(null);
         this.Rg = this.Ri;
         this.Rm = null;
      }
   }

   private void a(SearchResult searchResult) {
      String text = searchResult.carryQuery() ? this.Rg.trim() : "";
      this.an(false);
      this.Rh = "";
      ClickGuiState.RI = "";
      this.Ah();
      this.Rl.b(searchResult);
      this.Rm = null;
      this.bO(text);
   }

   protected void b(int value, int value2, int value3) throws IOException {
      if (this.Re != null) {
         this.Re.b(value, value2, value3);
      } else {
         if (this.QY == null) {
            this.QY = MoonClient.getInstance().getModuleManager().getByClass(ClickGUI.class);
         }

         float floatValue = ClickGuiState.RF;
         value = (int)(value / floatValue);
         value2 = (int)(value2 / floatValue);
         boolean flag = a(value, value2, this.Aj(), this.Al(), 200.0F, 20.0F);
         if (value3 == 0 && a(value, value2, this.Ak(), this.Al(), 20.0F, 20.0F)) {
            this.zX();
         } else if (flag && value3 == 0 && this.Rm != null && this.q(value, value2)) {
            this.a(this.Rm);
         } else {
            if (flag && value3 == 0) {
               if (!this.Rg.isEmpty() && a(value, value2, this.Aj() + 200.0F - 20.0F, this.Al(), 20.0F, 20.0F)) {
                  this.bO("");
               }

               this.an(true);
            } else if (this.Rf) {
               this.an(false);
            }

            List list = this.Ab();
            GuiComponent guiComponent = flag ? null : this.s(value, value2);
            if (guiComponent != null) {
               list.remove(guiComponent);
               list.add(guiComponent);
            }

            if (value3 == 0) {
               for (GuiComponent guiComponent2 : this.Ad()) {
                  if (guiComponent2 instanceof Panel panel) {
                     panel.aq(guiComponent2 == guiComponent);
                  }
               }
            }

            if (guiComponent instanceof Page page) {
               this.Rl.a(page);
            }

            for (GuiComponent guiComponent3 : new ArrayList<GuiComponent>(list)) {
               if (guiComponent3 == guiComponent) {
                  guiComponent3.b(value, value2, value3);
               } else {
                  guiComponent3.b(-1073741824, -1073741824, value3);
               }
            }

            super.mouseClicked(value, value2, value3);
         }
      }
   }

   protected void l(int value, int value2, int value3) {
      if (this.Re != null) {
         this.Re.l(value, value2, value3);
      } else {
         if (this.QY == null) {
            this.QY = MoonClient.getInstance().getModuleManager().getByClass(ClickGUI.class);
         }

         float floatValue = ClickGuiState.RF;
         value = (int)(value / floatValue);
         value2 = (int)(value2 / floatValue);

         for (GuiComponent guiComponent : this.Ab()) {
            guiComponent.l(value, value2, value3);
         }

         if (value3 == 0) {
            for (GuiComponent guiComponent2 : this.Ad()) {
               if (guiComponent2 instanceof Panel panel) {
                  panel.aq(false);
               }
            }
         }

         super.mouseReleased(value, value2, value3);
      }
   }

   protected void a(char character, int value) throws IOException {
      if (this.Re != null) {
         if (value == 1) {
            this.a((Overlay)null);
         } else {
            this.Re.a(character, value);
         }
      } else {
         boolean flag = this.Ae();
         if (value == 51 && GuiScreen.isCtrlKeyDown() && !flag) {
            this.zX();
         } else if (this.Rf) {
            this.b(character, value);
         } else if (this.Rl.Bt()) {
            this.a(character, value, flag);
         } else if (value == 1) {
            if (flag) {
               this.Ah();
            } else if (!this.Rg.isEmpty()) {
               this.bO("");
            } else {
               if (!this.Ra) {
                  this.Qw.cw(1.0F);
                  this.Ra = true;
               }
            }
         } else if (!flag && value == 33 && GuiScreen.isCtrlKeyDown()) {
            this.an(true);
         } else {
            for (GuiComponent guiComponent : this.QO) {
               guiComponent.a(character, value);
            }

            if (!flag) {
               super.keyTyped(character, value);
            }
         }
      }
   }

   public boolean zY() {
      return false;
   }

   private void a(char character, int value, boolean flag) {
      if (value == 1) {
         if (flag && this.Rl.Br().BG()) {
            this.Rl.Br().a(character, value);
         } else if (flag) {
            this.Ah();
         } else if (!this.Rg.isEmpty()) {
            this.bO("");
         } else {
            this.zX();
         }
      } else if (!flag && GuiScreen.isCtrlKeyDown() && value == 33) {
         this.an(true);
      } else if (!flag && GuiScreen.isCtrlKeyDown() && value == 49) {
         this.Rl.a(this.Rl.Br());
         this.Rl.Br().ap(false);
         this.Rl.Br().BF();
      } else {
         Page page = this.Rl.Bv();
         if (flag || page == null || !page.aG(value)) {
            for (Page page2 : this.Rl.Bq()) {
               page2.a(character, value);
            }
         }
      }
   }

   private void b(char character, int value) {
      switch (value) {
         case 1:
            if (this.Rg.isEmpty()) {
               this.an(false);
            } else {
               this.bO("");
            }
            break;
         case 14:
            if (GuiScreen.isCtrlKeyDown()) {
               this.bO("");
            } else if (!this.Rg.isEmpty()) {
               this.bO(this.Rg.substring(0, this.Rg.length() - 1));
            }
            break;
         case 28:
         case 156:
            if (this.Rm != null && !this.Ag()) {
               this.a(this.Rm);
            } else {
               this.an(false);
            }
            break;
         default:
            if (GuiScreen.isCtrlKeyDown() && value == 30) {
               this.bO("");
            } else if (ChatAllowedCharacters.isAllowedCharacter(character) && this.Rg.length() < 32) {
               this.bO(this.Rg + character);
            }
      }
   }

   private void an(boolean flag) {
      this.Rf = flag;
      d.er(flag);
   }

   private void bO(String text) {
      this.Rg = text;
      String text2 = text.trim().toLowerCase(Locale.ROOT);
      if (this.Rl != null && this.Rl.Bt()) {
         this.Ri = text;
         this.Rl.bQ(text2);
         this.Rm = null;
      } else {
         this.Rh = text;
         ClickGuiState.RI = text2;
         this.Rm = this.Rl != null && text2.length() >= 3 ? this.Rl.bR(text2) : null;

         for (GuiComponent guiComponent : this.QN) {
            if (guiComponent instanceof CategoryPanel categoryPanel) {
               categoryPanel.bQ(text2);
            }
         }
      }
   }

   private void p(int value, int value2) {
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      Font font2 = MoonClient.getInstance().getMsdfFonts().a(FontType.MATERIAL_ICONS);
      int value3 = Settings.zm().zL().getValue();
      float floatValue = this.Aj();
      float floatValue2 = this.Al();
      boolean flag = this.Af();
      boolean flag2 = this.Rl.Bt();
      boolean flag3 = this.Re == null && a(value, value2, floatValue, floatValue2, 200.0F, 20.0F);
      this.QQ.d(flag3 ? 1.0F : 0.0F, 0.35F);
      this.QP.d(!this.Rf && !flag ? 0.0F : 1.0F, 0.35F);
      float floatValue3 = this.QP.Ey();
      float floatValue4 = floatValue2 + 10.0F;
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      RenderTask task2 = RenderTask.tf().b(ShaderType.OUTLINE_ROUNDED_RECTANGLE).tm();
      RenderTask task3 = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
      RenderTask task4 = RenderTask.tf().b(ShaderType.MSDF).b(font2).tm();
      task.a(RoundedRect.a(floatValue, floatValue2, 200.0F, 20.0F, 6.0F, -182707172));
      task.a(RoundedRect.a(floatValue, floatValue2, 200.0F, 20.0F, 6.0F, GuiColors.a(-1, 0.05F * Math.max(this.QQ.Ey(), floatValue3))));
      task2.a(RoundedOutline.a(floatValue - 0.5F, floatValue2 - 0.5F, 201.0F, 21.0F, 6.0F, 0.25F + 0.25F * floatValue3, GuiColors.d(-12763843, value3, floatValue3)));
      float floatValue5 = 9.5F;
      float floatValue6 = 7.5F;
      float floatValue7 = 7.0F;
      String text = flag ? "\ue312" : "\ue8b6";
      b(font2, task4, text, floatValue5, floatValue + floatValue7, floatValue4, GuiColors.d(-7566190, -1, floatValue3));
      float floatValue8 = floatValue + floatValue7 + font2.a(text, floatValue5) + 4.0F;
      float floatValue9 = 200.0F - (floatValue8 - floatValue) - 20.0F - 2.0F;
      if (this.Rm != null && !flag && !this.Rg.isEmpty()) {
         floatValue9 -= this.zZ() + 4.0F;
      }

      boolean flag4 = this.Rf && System.currentTimeMillis() / 500L % 2L == 0L;
      if (flag) {
         String text2 = "Press a key   |   Del: unbind   |   Esc: cancel";
         a(font, task3, text2, floatValue6, floatValue8, floatValue4, -1);
      } else if (this.Rg.isEmpty()) {
         String text3 = this.Rf ? "Type to search..." : (flag2 ? "Search client settings" : "Search modules");
         a(font, task3, text3, floatValue6, floatValue8, floatValue4, -7566190);
         if (flag4) {
            a(font, task3, "|", floatValue6, floatValue8 - 1.5F, floatValue4, -1);
         }

         if (!this.Rf) {
            String text4 = "Ctrl+F";
            float floatValue10 = 6.0F;
            float floatValue11 = font.a(text4, floatValue10);
            float floatValue12 = 12.0F;
            float floatValue13 = floatValue11 + 7.0F;
            float floatValue14 = floatValue + 200.0F - (20.0F - floatValue12) / 2.0F - floatValue13;
            task.a(RoundedRect.a(floatValue14, floatValue4 - floatValue12 / 2.0F, floatValue13, floatValue12, 3.0F, 486539263));
            a(font, task3, text4, floatValue10, floatValue14 + 3.5F, floatValue4, -6052957);
         }
      } else {
         String text5 = font.a(this.Rg, (int)floatValue9, floatValue6, true);
         a(font, task3, text5, floatValue6, floatValue8, floatValue4, -1);
         if (flag4) {
            a(font, task3, "|", floatValue6, floatValue8 + font.a(text5, floatValue6) + 0.5F, floatValue4, -1);
         }

         String text6 = "\ue5cd";
         boolean flag5 = flag3 && a(value, value2, floatValue + 200.0F - 20.0F, floatValue2, 20.0F, 20.0F);
         b(font2, task4, text6, floatValue5, floatValue + 200.0F - floatValue7 - font2.a(text6, floatValue5), floatValue4, flag5 ? -1 : -7566190);
         if (this.Rm != null) {
            this.a(task, task3, task4, value, value2, value3, flag3);
         }
      }

      task.render();
      task2.render();
      task4.render();
      task3.render();
   }

   private void a(RenderTask task, RenderTask task2, RenderTask task3, int value, int value2, int value3, boolean flag) {
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      Font font2 = MoonClient.getInstance().getMsdfFonts().a(FontType.MATERIAL_ICONS);
      boolean flag2 = flag && this.q(value, value2);
      this.QT.d(flag2 ? 1.0F : 0.0F, 0.35F);
      float floatValue = this.Aa();
      float floatValue2 = this.zZ();
      float floatValue3 = 13.0F;
      float floatValue4 = this.Al() + 10.0F;
      task.a(RoundedRect.a(floatValue, floatValue4 - floatValue3 / 2.0F, floatValue2, floatValue3, 4.0F, GuiColors.a(value3, 0.25F + 0.2F * this.QT.Ey())));
      String text = this.Rm.icon();
      b(font2, task3, text, 7.5F, floatValue + 4.0F, floatValue4, -1);
      float floatValue5 = floatValue + 4.0F + font2.a(text, 7.5F) + 3.0F;
      a(font, task2, this.Rm.title(), 6.5F, floatValue5, floatValue4, -1);
      String text2 = "\ue5cc";
      b(font2, task3, text2, 7.5F, floatValue5 + font.a(this.Rm.title(), 6.5F) + 1.0F, floatValue4, -4934472);
      if (flag2) {
         this.a(new TooltipRequest(new Tooltip("Open " + this.Rm.title() + " in client settings") {
            @Override
            protected String Aw() {
               return ClickGuiScreen.this.Ag() ? null : "Enter";
            }

            @Override
            public boolean Ax() {
               return true;
            }
         }, value, value2));
      }
   }

   private float zZ() {
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      Font font2 = MoonClient.getInstance().getMsdfFonts().a(FontType.MATERIAL_ICONS);
      return 4.0F + font2.a(this.Rm.icon(), 7.5F) + 3.0F + font.a(this.Rm.title(), 6.5F) + 1.0F + font2.a("\ue5cc", 7.5F) + 3.0F;
   }

   private float Aa() {
      return this.Aj() + 200.0F - 20.0F - this.zZ();
   }

   private boolean q(int value, int value2) {
      return this.Rm != null && !this.Rg.isEmpty() && !this.Af() && a(value, value2, this.Aa(), this.Al() + 2.0F, this.zZ(), 16.0F);
   }

   private void r(int value, int value2) {
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.MATERIAL_ICONS);
      int value3 = Settings.zm().zL().getValue();
      float floatValue = this.Ak();
      float floatValue2 = this.Al();
      boolean flag = this.Re == null && a(value, value2, floatValue, floatValue2, 20.0F, 20.0F);
      this.QR.d(flag ? 1.0F : 0.0F, 0.35F);
      this.QS.d(this.Rl.Bt() ? 1.0F : 0.0F, 0.3F);
      float floatValue3 = this.QS.Ey();
      float floatValue4 = Math.max(this.QR.Ey(), floatValue3);
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      RenderTask task2 = RenderTask.tf().b(ShaderType.OUTLINE_ROUNDED_RECTANGLE).tm();
      RenderTask task3 = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
      task.a(RoundedRect.a(floatValue, floatValue2, 20.0F, 20.0F, 6.0F, -182707172));
      task.a(RoundedRect.a(floatValue, floatValue2, 20.0F, 20.0F, 6.0F, GuiColors.d(GuiColors.a(-1, 0.05F * this.QR.Ey()), GuiColors.a(value3, 0.25F), floatValue3)));
      task2.a(RoundedOutline.a(floatValue - 0.5F, floatValue2 - 0.5F, 21.0F, 21.0F, 6.0F, 0.25F + 0.25F * floatValue3, GuiColors.d(-12763843, value3, floatValue3)));
      float floatValue5 = 10.5F;
      int value4 = GuiColors.d(-4934472, -1, floatValue4);
      String text = "\ue8b8";
      String text2 = "\ue5c3";
      if (floatValue3 < 0.99F) {
         b(font, task3, text, floatValue5, floatValue + 10.0F - font.a(text, floatValue5) / 2.0F, floatValue2 + 10.0F, GuiColors.a(value4, 1.0F - floatValue3));
      }

      if (floatValue3 > 0.01F) {
         b(font, task3, text2, floatValue5, floatValue + 10.0F - font.a(text2, floatValue5) / 2.0F, floatValue2 + 10.0F, GuiColors.a(value4, floatValue3));
      }

      task.render();
      task2.render();
      task3.render();
      long longValue = System.currentTimeMillis();
      if (flag) {
         if (this.Rn == 0L) {
            this.Rn = longValue;
         }
      } else {
         this.Rn = 0L;
      }

      if (flag && longValue - this.Rn >= 450L) {
         final boolean flag2 = this.Rl.Bt();
         this.a(new TooltipRequest(new Tooltip(flag2 ? "Back to modules" : "Client settings") {
            @Override
            protected String Aw() {
               return flag2 ? "Esc   |   Ctrl+," : "Theme, effects, configs and scripts   |   Ctrl+,";
            }

            @Override
            public boolean Ax() {
               return true;
            }
         }, value, value2));
      }
   }

   private static void a(Font font, RenderTask task, String text, float floatValue, float floatValue2, float floatValue3, int value) {
      font.c(task, text, floatValue, floatValue2, TextUtil.a(font, floatValue, floatValue3), value);
   }

   private static void b(Font font, RenderTask task, String text, float floatValue, float floatValue2, float floatValue3, int value) {
      font.c(task, text, floatValue, floatValue2, TextUtil.a(font, text, floatValue, floatValue3), value);
   }

   private void a(GuiComponent guiComponent, Runnable runnable) {
      if (guiComponent instanceof Panel panel) {
         float floatValue = RenderTransform.sZ();
         float floatValue2 = panel.Dd().Bw();
         float floatValue3 = guiComponent.y();
         RenderTransform.X(floatValue * panel.Dd().sZ());
         if (floatValue2 != 0.0F) {
            guiComponent.cc(floatValue3 + floatValue2);
         }

         runnable.run();
         if (floatValue2 != 0.0F) {
            guiComponent.cc(floatValue3);
         }

         RenderTransform.X(floatValue);
      } else {
         runnable.run();
      }
   }

   private List<? extends GuiComponent> Ab() {
      return this.Rl.Bt() ? this.Rl.Bq() : this.QO;
   }

   private List<GuiComponent> Ac() {
      ArrayList list = new ArrayList();

      for (GuiComponent guiComponent : this.QO) {
         if (b(guiComponent) > 0.01F) {
            list.add(guiComponent);
         }
      }

      if (this.Rl != null) {
         for (GuiComponent guiComponent2 : this.Rl.Bq()) {
            if (b(guiComponent2) > 0.01F) {
               list.add(guiComponent2);
            }
         }
      }

      return list;
   }

   private List<GuiComponent> Ad() {
      ArrayList list = new ArrayList<>(this.QN);
      list.addAll(this.Rl.Bp());
      return list;
   }

   private boolean a(GuiComponent guiComponent) {
      return !this.Ab().contains(guiComponent) ? false : !(guiComponent instanceof Panel panel && (!panel.Dd().Bx() || !(panel.Dd().By() > 0.5F)));
   }

   private static float b(GuiComponent guiComponent) {
      return guiComponent instanceof Panel panel ? panel.Dd().sZ() : 1.0F;
   }

   private GuiComponent s(int value, int value2) {
      List list = this.Ab();

      for (int value3 = list.size() - 1; value3 >= 0; value3--) {
         GuiComponent guiComponent = (GuiComponent)list.get(value3);
         if (this.a(guiComponent) && guiComponent.a(value, value2)) {
            return guiComponent;
         }
      }

      return null;
   }

   private boolean Ae() {
      for (GuiComponent guiComponent : this.Ab()) {
         if (guiComponent.AD()) {
            return true;
         }
      }

      return false;
   }

   private boolean Af() {
      for (GuiComponent guiComponent : this.QN) {
         if (guiComponent instanceof CategoryPanel categoryPanel && categoryPanel.AR()) {
            return true;
         }
      }

      return false;
   }

   private boolean Ag() {
      for (GuiComponent guiComponent : this.QN) {
         if (guiComponent instanceof CategoryPanel categoryPanel && !categoryPanel.CJ()) {
            return true;
         }
      }

      return false;
   }

   private void Ah() {
      for (GuiComponent guiComponent : this.Ab()) {
         guiComponent.b(-1073741824, -1073741824, 0);
         guiComponent.l(-1073741824, -1073741824, 0);
      }

      for (GuiComponent guiComponent2 : this.Ad()) {
         if (guiComponent2 instanceof Panel panel) {
            panel.CQ();
            panel.aq(false);
         }
      }

      if (this.Rl.Bt()) {
         this.Rl.Bn();
      }
   }

   private float Ai() {
      return 5.0F;
   }

   private float Aj() {
      return Math.max(5.0F, ClickGuiState.Az() / 2.0F - 112.5F);
   }

   private float Ak() {
      return this.Aj() + 200.0F + 5.0F;
   }

   private float Al() {
      return 6.0F;
   }

   private void Am() {
      if (this.bg == null) {
         this.bg = MoonClient.getInstance().getEffectsManager();
      }

      this.bg.pv().y(true);
      this.bg.pw().pJ();
   }

   private void An() {
      if (!this.Qx) {
         float floatValue = this.Qw.EE();
         float floatValue2 = 1.0F - floatValue;
         float floatValue3 = floatValue2 / 2.0F;
         float floatValue4 = floatValue2 / 2.0F;
         RenderTransform.e(floatValue * ClickGuiState.RF, floatValue * ClickGuiState.RF, 1.0F);
         RenderTransform.f(floatValue3, floatValue4, 0.0F);
         RenderTransform.X(floatValue);
      } else {
         float floatValue5 = this.Ap();
         float floatValue6 = 1.0F + 0.15F * (1.0F - floatValue5);
         float floatValue7 = (1.0F - floatValue6) / (2.0F * floatValue6 * ClickGuiState.RF);
         RenderTransform.e(floatValue6 * ClickGuiState.RF, floatValue6 * ClickGuiState.RF, 1.0F);
         RenderTransform.f(floatValue7, floatValue7, 0.0F);
         RenderTransform.X(Math.min(1.0F, floatValue5 * 1.5F));
      }
   }

   private float Ao() {
      return this.Qx ? this.Ap() : Math.max(0.0F, Math.min(1.0F, this.Qw.EE()));
   }

   private float Ap() {
      float floatValue = Math.max(0.0F, Math.min(1.0F, this.Qw.EE()));
      return 1.0F - (1.0F - floatValue) * (1.0F - floatValue) * (1.0F - floatValue);
   }

   private void Aq() {
      RenderTransform.sL();
      RenderTransform.sI();
      RenderTransform.sJ();
   }

   private static boolean a(int value, int value2, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      return value >= floatValue && value <= floatValue + floatValue3 && value2 >= floatValue2 && value2 <= floatValue2 + floatValue4;
   }

   @Generated
   public ShadowRenderer bl() {
      return this.Qs;
   }

   @Generated
   public CategoryPanel Ar() {
      return this.QV;
   }

   @Generated
   public ClickGUI As() {
      return this.QY;
   }

   @Generated
   public ClickGuiScreen a(TooltipRequest tooltipRequest) {
      this.Rd = tooltipRequest;
      return this;
   }

   @Generated
   public Overlay At() {
      return this.Re;
   }

   @Generated
   public PageManager Au() {
      return this.Rl;
   }
}
