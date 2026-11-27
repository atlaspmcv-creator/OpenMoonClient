import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;

public final class SdfShadow {
   private static final float Ks = 0.5F;
   private static final float Kt = 3.0F;
   private static final BlendState Ku = new BlendState(true, 1, 1, 1, 1);
   private static final BlendState Kv = new BlendState(true, 0, 771, 0, 771);
   private static final ProfilerSection Kw = Profiler.av("SDF shadow");
   private static final ProfilerSection Kx = Profiler.av("SDF accumulate");
   private static final ProfilerSection Ky = Profiler.av("SDF cutout");
   private static final ProfilerCounter Kz = Profiler.aw("SDF shadow redraws");
   private static SdfShadow.Pass KA = SdfShadow.Pass.NONE;
   private static float wu;
   private static float strength = 1.0F;
   private static int KB;

   public static float xM() {
      return bl(wu);
   }

   public static float xN() {
      return bm(wu);
   }

   public static float strength() {
      return strength;
   }

   public static float bl(float floatValue) {
      return Math.max(floatValue * 0.5F, 0.001F);
   }

   public static float bm(float floatValue) {
      return bl(floatValue) * 3.0F;
   }

   public static ShaderDispatcher e(ShaderDispatcher shaderDispatcher) {
      if (KB > 0) {
         return shaderDispatcher;
      }

      return switch (KA) {
         case NONE -> shaderDispatcher;
         case ACCUMULATE -> shaderDispatcher.getFallbackDispatcher();
         case CUTOUT -> shaderDispatcher.hasCustomSetup() ? shaderDispatcher : null;
      };
   }

   public static void a(Framebuffer framebuffer, float floatValue, float floatValue2, Runnable runnable) {
      try (RenderProfiler$Scope renderProfiler$Scope = Kw.sr()) {
         Kz.ss();
         b(framebuffer, floatValue, floatValue2, runnable);
      }
   }

   private static void b(Framebuffer framebuffer, float floatValue, float floatValue2, Runnable runnable) {
      framebuffer.bindFramebuffer(true);
      FramebufferUtils.clear();
      GlStateManager.LH();
      GlStateManager.Rz();
      BlendState blendState = GlStateManager.Sk();
      wu = floatValue;
      strength = floatValue2;

      try {
         a(SdfShadow.Pass.ACCUMULATE, Ku, Kx, runnable);
         a(SdfShadow.Pass.CUTOUT, Kv, Ky, runnable);
      } finally {
         KA = SdfShadow.Pass.NONE;
         GlStateManager.b(blendState);
         GlStateManager.LH();
      }
   }

   public static void a(Runnable runnable) {
      KB++;

      try {
         runnable.run();
      } finally {
         KB--;
      }
   }

   public static void xO() {
      GlStateManager.RH();
      GlStateManager.enableTexture2D();
      GlStateManager.Rz();
      GlStateManager.tryBlendFuncSeparate(1, 771, 1, 771);
   }

   private static void a(SdfShadow.Pass pass, BlendState blendState, ProfilerSection profilerSection, Runnable runnable) {
      KA = pass;
      GlStateManager.a(blendState);

      try (RenderProfiler$Scope renderProfiler$Scope = profilerSection.sr()) {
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
