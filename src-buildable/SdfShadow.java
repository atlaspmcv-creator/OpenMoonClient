import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;

public final class SdfShadow {
   private static final float radiusScale = 0.5F;
   private static final float spreadMultiplier = 3.0F;
   private static final BlendState accumulateBlend = new BlendState(true, 1, 1, 1, 1);
   private static final BlendState cutoutBlend = new BlendState(true, 0, 771, 0, 771);
   private static final ProfilerSection shadowProfiler = Profiler.gpuSection("SDF shadow");
   private static final ProfilerSection accumulateProfiler = Profiler.gpuSection("SDF accumulate");
   private static final ProfilerSection cutoutProfiler = Profiler.gpuSection("SDF cutout");
   private static final ProfilerCounter redrawCounter = Profiler.counter("SDF shadow redraws");
   private static SdfShadow.Pass KA = SdfShadow.Pass.NONE;
   private static float radius;
   private static float strength = 1.0F;
   private static int KB;

   public static float getRadius() {
      return computeRadius(radius);
   }

   public static float getSpread() {
      return computeSpread(radius);
   }

   public static float strength() {
      return strength;
   }

   public static float computeRadius(float floatValue) {
      return Math.max(floatValue * 0.5F, 0.001F);
   }

   public static float computeSpread(float floatValue) {
      return computeRadius(floatValue) * 3.0F;
   }

   public static ShaderDispatcher resolveDispatcher(ShaderDispatcher shaderDispatcher) {
      if (KB > 0) {
         return shaderDispatcher;
      }

      return switch (KA) {
         case NONE -> shaderDispatcher;
         case ACCUMULATE -> shaderDispatcher.getFallbackDispatcher();
         case CUTOUT -> shaderDispatcher.hasCustomSetup() ? shaderDispatcher : null;
      };
   }

   public static void render(Framebuffer framebuffer, float floatValue, float floatValue2, Runnable runnable) {
      try (RenderProfiler$Scope renderProfiler$Scope = shadowProfiler.scope()) {
         redrawCounter.increment();
         renderInternal(framebuffer, floatValue, floatValue2, runnable);
      }
   }

   private static void renderInternal(Framebuffer framebuffer, float floatValue, float floatValue2, Runnable runnable) {
      framebuffer.bindFramebuffer(true);
      FramebufferUtils.clear();
      GlStateManager.LH();
      GlStateManager.Rz();
      BlendState blendState = GlStateManager.Sk();
      radius = floatValue;
      strength = floatValue2;

      try {
         renderPass(SdfShadow.Pass.ACCUMULATE, accumulateBlend, accumulateProfiler, runnable);
         renderPass(SdfShadow.Pass.CUTOUT, cutoutBlend, cutoutProfiler, runnable);
      } finally {
         KA = SdfShadow.Pass.NONE;
         GlStateManager.b(blendState);
         GlStateManager.LH();
      }
   }

   public static void runGuarded(Runnable runnable) {
      KB++;

      try {
         runnable.run();
      } finally {
         KB--;
      }
   }

   public static void restoreBlendState() {
      GlStateManager.RH();
      GlStateManager.enableTexture2D();
      GlStateManager.Rz();
      GlStateManager.tryBlendFuncSeparate(1, 771, 1, 771);
   }

   private static void renderPass(SdfShadow.Pass pass, BlendState blendState, ProfilerSection profilerSection, Runnable runnable) {
      KA = pass;
      GlStateManager.a(blendState);

      try (RenderProfiler$Scope renderProfiler$Scope = profilerSection.scope()) {
         runnable.run();
      } finally {
         GlStateManager.Sj();
      }
   }

   private enum Pass {
      NONE,
      ACCUMULATE,
      CUTOUT;
   }
}
