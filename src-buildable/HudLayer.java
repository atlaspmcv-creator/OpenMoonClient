import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.g;

public class HudLayer {
   private static final ProfilerSection layerProfiler = Profiler.gpuSection("HUD layer");
   private static final ProfilerSection redrawProfiler = Profiler.gpuSection("HUD layer redraw");
   private static final ProfilerSection compositeProfiler = Profiler.gpuSection("HUD layer composite");
   private static final ProfilerSection directProfiler = Profiler.gpuSection("HUD direct draw");
   private static final ProfilerCounter redrawCounter = Profiler.counter("HUD layer redraws");
   private static final Minecraft mc = Minecraft.getMinecraft();
   private static volatile boolean wj;
   private final EffectsSection effectsSection;
   private final Framebuffer framebuffer = new Framebuffer(1, 1, true);
   private long nextFrameNanos;
   private boolean redrawRequested = true;
   private int redrawsThisSecond;
   private int currentFps;
   private long lastFpsReset = System.currentTimeMillis();

   public HudLayer(EffectsSection effectsSection) {
      this.effectsSection = effectsSection;
   }

   public static int getTargetFps() {
      int value = Minecraft.IC();
      return !wj && !ClickGuiLayer.isRendering() ? value : Math.min(value, RefreshRate.getCachedRefreshRate());
   }

   public boolean isEnabled() {
      return this.effectsSection.getHudLayer().getValue() && OpenGlHelper.isFramebufferEnabled();
   }

   public void invalidate() {
      this.redrawRequested = true;
   }

   public void render() {
      try (RenderProfiler$Scope renderProfiler$Scope = layerProfiler.scope()) {
         if (!this.isEnabled()) {
            this.renderDirect();
            return;
         }

         if (!g.aPJ()) {
            return;
         }

         if (this.framebuffer.aH(mc.displayWidth, mc.displayHeight)) {
            this.framebuffer.setFramebufferColor(0.0F, 0.0F, 0.0F, 0.0F);
            this.framebuffer.setFramebufferFilter(9728);
            this.redrawRequested = true;
         }

         if (this.framebuffer.framebufferWidth == mc.displayWidth && this.framebuffer.framebufferHeight == mc.displayHeight) {
            if (System.currentTimeMillis() - this.lastFpsReset >= 1000L) {
               this.currentFps = this.redrawsThisSecond;
               this.redrawsThisSecond = 0;
               this.lastFpsReset = System.currentTimeMillis();
            }

            long longValue = System.nanoTime();
            long longValue2 = RefreshRate.getFrameTimeNanos();
            if (this.redrawRequested || longValue >= this.nextFrameNanos) {
               if (longValue - this.nextFrameNanos > longValue2) {
                  this.nextFrameNanos = longValue;
               }

               this.nextFrameNanos += longValue2;
               this.redrawRequested = false;
               this.redrawsThisSecond++;
               this.renderIntoFramebuffer();
            }

            this.composite();
            return;
         }

         this.renderDirect();
      }
   }

   private void renderDirect() {
      try (RenderProfiler$Scope renderProfiler$Scope = directProfiler.scope()) {
         mc.getFramebuffer().bindFramebuffer(true);
         MoonClient.getInstance().getEventBus().publish(new HudRenderEvent());
      }
   }

   private void renderIntoFramebuffer() {
      try (RenderProfiler$Scope renderProfiler$Scope = redrawProfiler.scope()) {
         redrawCounter.increment();
         Framebuffer framebuffer = mc.getFramebuffer();
         this.framebuffer.bindFramebuffer(true);
         GlStateManager.depthMask(true);
         this.framebuffer.Zi();
         wj = true;
         mc.c(this.framebuffer);
         GlStateManager.bq(true);

         try {
            GlStateManager.RH();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            MoonClient.getInstance().getEventBus().publish(new HudRenderEvent());
         } finally {
            GlStateManager.bq(false);
            mc.c(framebuffer);
            wj = false;
            framebuffer.bindFramebuffer(true);
         }
      }
   }

   private void composite() {
      try (RenderProfiler$Scope renderProfiler$Scope = compositeProfiler.scope()) {
         GlStateManager.disableDepth();
         GlStateManager.Rz();
         GlStateManager.disableLighting();
         GlStateManager.enableTexture2D();
         GlStateManager.RH();
         GlStateManager.tryBlendFuncSeparate(1, 771, 1, 771);
         FramebufferBlit.blitToScreen(this.framebuffer.framebufferTexture, 1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.bindTexture(0);
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GlStateManager.LH();
         GlStateManager.enableDepth();
      }
   }

   @Generated
   public int fps() {
      return this.currentFps;
   }
}
