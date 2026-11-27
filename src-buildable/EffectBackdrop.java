import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;

public final class EffectBackdrop {
   private static final Minecraft vE = Minecraft.getMinecraft();
   private static final ProfilerSection vF = Profiler.av("Effect backdrop");
   private final Framebuffer vG = new Framebuffer(1, 1, false);
   private final Framebuffer vH = new Framebuffer(1, 1, false);
   private long vI = Long.MIN_VALUE;
   private long vJ = Long.MIN_VALUE;
   private float vK;
   private float vL;

   public void a(long longValue, Runnable runnable) {
      try (RenderProfiler$Scope renderProfiler$Scope = vF.sr()) {
         EffectsManager effectsManager = MoonClient.getInstance().getEffectsManager();
         Framebuffer framebuffer = vE.getFramebuffer();
         if (a(this.vG)) {
            this.vI = Long.MIN_VALUE;
         }

         if (a(this.vH)) {
            this.vJ = Long.MIN_VALUE;
         }

         GlStateManager.disableDepth();
         if (effectsManager.pr()) {
            this.a(effectsManager, framebuffer, longValue, runnable);
         }

         if (effectsManager.ps()) {
            this.a(effectsManager.pw(), framebuffer, longValue, runnable);
         }

         framebuffer.bindFramebuffer(true);
         GlStateManager.bindTexture(0);
         GlStateManager.LH();
         GlStateManager.RH();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      }
   }

   private void a(EffectsManager effectsManager, Framebuffer framebuffer, long longValue, Runnable runnable) {
      if (this.vI != longValue) {
         this.vG.bindFramebuffer(true);
         FramebufferUtils.clear();
         GlStateManager.RH();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 771);
         runnable.run();
         this.vI = longValue;
      }

      framebuffer.bindFramebuffer(true);
      GlStateManager.RH();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 771);
      KawaseBlur.k(effectsManager.pv().pq().framebufferTexture, this.vG.framebufferTexture);
   }

   private void a(ShadowRenderer shadowRenderer, Framebuffer framebuffer, long longValue, Runnable runnable) {
      if (this.vJ != longValue || this.vK != shadowRenderer.radius() || this.vL != shadowRenderer.strength()) {
         SdfShadow.a(this.vH, shadowRenderer.radius(), shadowRenderer.strength(), runnable);
         this.vJ = longValue;
         this.vK = shadowRenderer.radius();
         this.vL = shadowRenderer.strength();
      }

      framebuffer.bindFramebuffer(true);
      SdfShadow.xO();
      FramebufferBlit.a(this.vH.framebufferTexture, 1.0F, 1.0F, 1.0F, 1.0F);
   }

   private static boolean a(Framebuffer framebuffer) {
      if (framebuffer.framebufferWidth == vE.displayWidth && framebuffer.framebufferHeight == vE.displayHeight) {
         return false;
      }

      FramebufferUtils.resize(framebuffer, vE.displayWidth, vE.displayHeight);
      return true;
   }
}
