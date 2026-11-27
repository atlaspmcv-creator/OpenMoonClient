import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;

public final class EffectBackdrop {
   private static final Minecraft minecraft = Minecraft.getMinecraft();
   private static final ProfilerSection profilerSection = Profiler.gpuSection("Effect backdrop");
   private final Framebuffer blurFramebuffer = new Framebuffer(1, 1, false);
   private final Framebuffer shadowFramebuffer = new Framebuffer(1, 1, false);
   private long blurFrame = Long.MIN_VALUE;
   private long shadowFrame = Long.MIN_VALUE;
   private float shadowRadius;
   private float shadowStrength;

   public void renderBackdrop(long longValue, Runnable runnable) {
      try (RenderProfiler$Scope renderProfiler$Scope = profilerSection.scope()) {
         EffectsManager effectsManager = MoonClient.getInstance().getEffectsManager();
         Framebuffer framebuffer = minecraft.getFramebuffer();
         if (resizeIfNeeded(this.blurFramebuffer)) {
            this.blurFrame = Long.MIN_VALUE;
         }

         if (resizeIfNeeded(this.shadowFramebuffer)) {
            this.shadowFrame = Long.MIN_VALUE;
         }

         GlStateManager.disableDepth();
         if (effectsManager.isBlurEnabled()) {
            this.renderBlurBackdrop(effectsManager, framebuffer, longValue, runnable);
         }

         if (effectsManager.isShadowEnabled()) {
            this.renderShadowBackdrop(effectsManager.getShadowRenderer(), framebuffer, longValue, runnable);
         }

         framebuffer.bindFramebuffer(true);
         GlStateManager.bindTexture(0);
         GlStateManager.LH();
         GlStateManager.RH();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      }
   }

   private void renderBlurBackdrop(EffectsManager effectsManager, Framebuffer framebuffer, long longValue, Runnable runnable) {
      if (this.blurFrame != longValue) {
         this.blurFramebuffer.bindFramebuffer(true);
         FramebufferUtils.clear();
         GlStateManager.RH();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 771);
         runnable.run();
         this.blurFrame = longValue;
      }

      framebuffer.bindFramebuffer(true);
      GlStateManager.RH();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 771);
      KawaseBlur.compositeMasked(effectsManager.getBlurRenderer().getOutputFramebuffer().framebufferTexture, this.blurFramebuffer.framebufferTexture);
   }

   private void renderShadowBackdrop(ShadowRenderer shadowRenderer, Framebuffer framebuffer, long longValue, Runnable runnable) {
      if (this.shadowFrame != longValue || this.shadowRadius != shadowRenderer.radius() || this.shadowStrength != shadowRenderer.strength()) {
         SdfShadow.render(this.shadowFramebuffer, shadowRenderer.radius(), shadowRenderer.strength(), runnable);
         this.shadowFrame = longValue;
         this.shadowRadius = shadowRenderer.radius();
         this.shadowStrength = shadowRenderer.strength();
      }

      framebuffer.bindFramebuffer(true);
      SdfShadow.restoreBlendState();
      FramebufferBlit.blitToScreen(this.shadowFramebuffer.framebufferTexture, 1.0F, 1.0F, 1.0F, 1.0F);
   }

   private static boolean resizeIfNeeded(Framebuffer framebuffer) {
      if (framebuffer.framebufferWidth == minecraft.displayWidth && framebuffer.framebufferHeight == minecraft.displayHeight) {
         return false;
      }

      FramebufferUtils.resize(framebuffer, minecraft.displayWidth, minecraft.displayHeight);
      return true;
   }
}
