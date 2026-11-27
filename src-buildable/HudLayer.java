import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.g;

public class HudLayer {
   private static final ProfilerSection wd = Profiler.av("HUD layer");
   private static final ProfilerSection we = Profiler.av("HUD layer redraw");
   private static final ProfilerSection wf = Profiler.av("HUD layer composite");
   private static final ProfilerSection wg = Profiler.av("HUD direct draw");
   private static final ProfilerCounter wh = Profiler.aw("HUD layer redraws");
   private static final Minecraft wi = Minecraft.getMinecraft();
   private static volatile boolean wj;
   private final EffectsSection wk;
   private final Framebuffer wl = new Framebuffer(1, 1, true);
   private long vW;
   private boolean wm = true;
   private int vz;
   private int vA;
   private long vB = System.currentTimeMillis();

   public HudLayer(EffectsSection effectsSection) {
      this.wk = effectsSection;
   }

   public static int pF() {
      int value = Minecraft.IC();
      return !wj && !ClickGuiLayer.ti() ? value : Math.min(value, RefreshRate.tb());
   }

   public boolean pG() {
      return this.wk.zC().getValue() && OpenGlHelper.isFramebufferEnabled();
   }

   public void pt() {
      this.wm = true;
   }

   public void render() {
      try (RenderProfiler$Scope renderProfiler$Scope = wd.sr()) {
         if (!this.pG()) {
            this.pH();
            return;
         }

         if (!g.aPJ()) {
            return;
         }

         if (this.wl.aH(wi.displayWidth, wi.displayHeight)) {
            this.wl.setFramebufferColor(0.0F, 0.0F, 0.0F, 0.0F);
            this.wl.setFramebufferFilter(9728);
            this.wm = true;
         }

         if (this.wl.framebufferWidth == wi.displayWidth && this.wl.framebufferHeight == wi.displayHeight) {
            if (System.currentTimeMillis() - this.vB >= 1000L) {
               this.vA = this.vz;
               this.vz = 0;
               this.vB = System.currentTimeMillis();
            }

            long longValue = System.nanoTime();
            long longValue2 = RefreshRate.tc();
            if (this.wm || longValue >= this.vW) {
               if (longValue - this.vW > longValue2) {
                  this.vW = longValue;
               }

               this.vW += longValue2;
               this.wm = false;
               this.vz++;
               this.pI();
            }

            this.oH();
            return;
         }

         this.pH();
      }
   }

   private void pH() {
      try (RenderProfiler$Scope renderProfiler$Scope = wg.sr()) {
         wi.getFramebuffer().bindFramebuffer(true);
         MoonClient.getInstance().getEventBus().publish(new HudRenderEvent());
      }
   }

   private void pI() {
      try (RenderProfiler$Scope renderProfiler$Scope = we.sr()) {
         wh.ss();
         Framebuffer framebuffer = wi.getFramebuffer();
         this.wl.bindFramebuffer(true);
         GlStateManager.depthMask(true);
         this.wl.Zi();
         wj = true;
         wi.c(this.wl);
         GlStateManager.bq(true);

         try {
            GlStateManager.RH();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            MoonClient.getInstance().getEventBus().publish(new HudRenderEvent());
         } finally {
            GlStateManager.bq(false);
            wi.c(framebuffer);
            wj = false;
            framebuffer.bindFramebuffer(true);
         }
      }
   }

   private void oH() {
      try (RenderProfiler$Scope renderProfiler$Scope = wf.sr()) {
         GlStateManager.disableDepth();
         GlStateManager.Rz();
         GlStateManager.disableLighting();
         GlStateManager.enableTexture2D();
         GlStateManager.RH();
         GlStateManager.tryBlendFuncSeparate(1, 771, 1, 771);
         FramebufferBlit.a(this.wl.framebufferTexture, 1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.bindTexture(0);
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GlStateManager.LH();
         GlStateManager.enableDepth();
      }
   }

   @Generated
   public int fps() {
      return this.vA;
   }
}
