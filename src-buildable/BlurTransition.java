import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Framebuffer;

public final class BlurTransition {
   public static final long durationMs = 320L;
   private static final Minecraft minecraft = Minecraft.getMinecraft();
   private static final float maxScale = 0.15F;
   private static final float minProgress = 0.001F;
   private static final float maxProgress = 0.999F;
   private static final int blurRadius = 8;
   private static final int basePadding = 128;
   private static final int paddingAlignment = 32;
   private static final float blurOffset = 2.5F;
   private static final BlendState blendState = new BlendState(true, 770, 771, 1, 771);
   private static final ProfilerSection profiler = Profiler.gpuSection("Blur transition");
   private static final ProfilerSection captureProfiler = Profiler.gpuSection("Transition capture");
   private static final ProfilerSection compositeProfiler = Profiler.gpuSection("Transition composite");
   private static final ProfilerCounter captureCounter = Profiler.counter("Transition captures");
   private static final ProfilerCounter cacheHitCounter = Profiler.counter("Transition cache hits");
   private static boolean capturing;

   public static float A(float floatValue) {
      float floatValue2 = Math.clamp(floatValue, 0.0F, 1.0F);
      float floatValue3 = 1.0F - floatValue2;
      return 1.0F - floatValue3 * floatValue3 * floatValue3;
   }

   public static boolean isSupported() {
      return OpenGlHelper.isFramebufferEnabled() && !GlStateManager.Si();
   }

   public static boolean B(float floatValue) {
      return floatValue < 0.999F && isSupported();
   }

   public static void render(BlurTransition.a a2, float floatValue, float floatValue2, float floatValue3, float floatValue4, Consumer<Boolean> consumer, Runnable runnable) {
      renderTransition(a2.state, -1L, a2.getProgress(), floatValue, floatValue2, floatValue3, floatValue4, consumer, runnable);
   }

   public static void renderTransition(BlurState blurState, long longValue, float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, Consumer<Boolean> consumer, Runnable runnable) {
      try (RenderProfiler$Scope renderProfiler$Scope = profiler.scope()) {
         if (capturing) {
            runnable.run();
            return;
         }

         if (floatValue <= 0.001F) {
            blurState.dispose();
            return;
         }

         if (!(floatValue >= 0.999F) && isSupported()) {
            ScaledResolution scaledResolution = new ScaledResolution(minecraft);
            int value = scaledResolution.getScaleFactor();
            EffectsManager effectsManager = MoonClient.getInstance().getEffectsManager();
            boolean flag = effectsManager != null && effectsManager.isShadowEnabled() && consumer != null;
            float floatValue6 = flag ? effectsManager.getEffectsSection().getShadowRadius().getValue() : 0.0F;
            int value2 = 128 + (flag ? (int)Math.ceil(SdfShadow.computeSpread(floatValue6) * value) : 0);
            int value3 = Math.round((floatValue2 + floatValue4 / 2.0F) * value);
            int value4 = Math.round((floatValue3 + floatValue5 / 2.0F) * value);
            int value5 = D(Math.round(floatValue4 * value) + value2 * 2);
            int value6 = D(Math.round(floatValue5 * value) + value2 * 2);
            int value7 = Math.max(0, value3 - value5 / 2);
            int value8 = Math.max(0, value4 - value6 / 2);
            int value9 = Math.min(minecraft.displayWidth, value3 + value5 / 2);
            int value10 = Math.min(minecraft.displayHeight, value4 + value6 / 2);
            value5 = value9 - value7;
            value6 = value10 - value8;
            if (value5 > 1 && value6 > 1) {
               BlurRegion blurRegion = new BlurRegion(
                  (float)value7 / value, (float)value8 / value, (float)value9 / value, (float)value10 / value, value5, value6, value7, minecraft.displayHeight - value10
               );
               Framebuffer framebuffer = minecraft.getFramebuffer();
               if (blurState.isCached(longValue, blurRegion)) {
                  cacheHitCounter.increment();
                  composite(framebuffer, blurState.blurTexture, blurState.lastRegion, blurState.progress, blurState.lastCenterX, blurState.lastCenterY);
                  return;
               }

               blurState.init();
               FramebufferUtils.resize(blurState.regionFramebuffer, value5, value6);
               blurState.regionFramebuffer.setViewport(blurRegion.offsetX(), blurRegion.offsetY(), minecraft.displayWidth, minecraft.displayHeight);
               captureCounter.increment();
               capturing = true;
               minecraft.c(blurState.regionFramebuffer);

               try (RenderProfiler$Scope renderProfiler$Scope2 = captureProfiler.scope()) {
                  blurState.regionFramebuffer.z(true);
                  GlStateManager.depthMask(true);
                  GlStateManager.clearDepth(1.0);
                  GlStateManager.clear(256);
                  FramebufferUtils.clear();
                  if (consumer != null && effectsManager != null) {
                     BlurState.BlurRegionKey blurRegionKey = flag ? new BlurState.BlurRegionKey(value5, value6, floatValue2 * value - value7, floatValue3 * value - value8, floatValue4, floatValue5, floatValue6, effectsManager.getShadowRenderer().strength()) : null;
                     renderEffects(effectsManager, blurState, blurRegion, blurRegionKey, consumer);
                  }

                  blurState.regionFramebuffer.z(true);
                  GlStateManager.a(blendState);

                  try {
                     runnable.run();
                  } finally {
                     GlStateManager.Sj();
                  }
               } finally {
                  minecraft.c(framebuffer);
                  capturing = false;
               }

               float floatValue7 = 1.0F - floatValue;
               blurState.blurTexture = blurState.kawaseBlur.renderPyramid(blurState.regionFramebuffer.framebufferTexture, blurRegion.width(), blurRegion.height(), 8.0F * (float)Math.sqrt(floatValue7), 2.5F);
               blurState.lastFrame = longValue;
               blurState.lastRegion = blurRegion;
               blurState.progress = floatValue;
               blurState.lastCenterX = floatValue2 + floatValue4 / 2.0F;
               blurState.lastCenterY = floatValue3 + floatValue5 / 2.0F;
               composite(framebuffer, blurState.blurTexture, blurRegion, floatValue, blurState.lastCenterX, blurState.lastCenterY);
               return;
            }

            return;
         }

         blurState.dispose();
         runnable.run();
      }
   }

   private static void renderEffects(EffectsManager effectsManager, BlurState blurState, BlurRegion blurRegion, BlurState.BlurRegionKey blurRegionKey, Consumer<Boolean> consumer) {
      GlStateManager.disableDepth();
      GlStateManager.Rz();
      if (effectsManager.isBlurEnabled()) {
         GlStateManager.RH();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 771);
         consumer.accept(false);
         blurState.regionFramebuffer.z(true);
         GlStateManager.RH();
         GlStateManager.enableTexture2D();
         GlStateManager.tryBlendFuncSeparate(772, 0, 0, 1);
         ScaledResolution scaledResolution = new ScaledResolution(minecraft);
         float floatValue = (float)scaledResolution.getScaledWidth_double();
         float floatValue2 = (float)scaledResolution.getScaledHeight_double();
         FramebufferBlit.blit(
            effectsManager.getBlurRenderer().getOutputFramebuffer().framebufferTexture,
            blurRegion.left(),
            blurRegion.top(),
            blurRegion.right(),
            blurRegion.bottom(),
            blurRegion.left() / floatValue,
            1.0F - blurRegion.bottom() / floatValue2,
            blurRegion.right() / floatValue,
            1.0F - blurRegion.top() / floatValue2,
            1.0F,
            1.0F,
            1.0F,
            1.0F
         );
      }

      if (blurRegionKey != null) {
         if (!blurRegionKey.equals(blurState.shadowKey)) {
            FramebufferUtils.resize(blurState.shadowFramebuffer, blurRegion.width(), blurRegion.height());
            blurState.shadowFramebuffer.setViewport(blurRegion.offsetX(), blurRegion.offsetY(), minecraft.displayWidth, minecraft.displayHeight);
            SdfShadow.render(blurState.shadowFramebuffer, blurRegionKey.radius(), blurRegionKey.strength(), () -> consumer.accept(true));
            blurState.shadowKey = blurRegionKey;
         }

         blurState.regionFramebuffer.z(true);
         SdfShadow.restoreBlendState();
         FramebufferBlit.blitRegion(blurState.shadowFramebuffer.framebufferTexture, blurRegion.left(), blurRegion.top(), blurRegion.right(), blurRegion.bottom(), 1.0F, 1.0F, 1.0F, 1.0F);
      }

      GlStateManager.bindTexture(0);
      GlStateManager.LH();
      GlStateManager.enableDepth();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
   }

   private static void composite(Framebuffer framebuffer, int value, BlurRegion blurRegion, float floatValue, float floatValue2, float floatValue3) {
      try (RenderProfiler$Scope renderProfiler$Scope = compositeProfiler.scope()) {
         float floatValue4 = 1.0F - floatValue;
         float floatValue5 = Math.min(1.0F, floatValue * 1.5F);
         float floatValue6 = 1.0F + 0.15F * floatValue4;
         framebuffer.bindFramebuffer(true);
         GlStateManager.RH();
         GlStateManager.enableTexture2D();
         GlStateManager.Rz();
         GlStateManager.disableDepth();
         GlStateManager.tryBlendFuncSeparate(1, 771, 1, 771);
         FramebufferBlit.blitRegion(
            value,
            floatValue2 + (blurRegion.left() - floatValue2) * floatValue6,
            floatValue3 + (blurRegion.top() - floatValue3) * floatValue6,
            floatValue2 + (blurRegion.right() - floatValue2) * floatValue6,
            floatValue3 + (blurRegion.bottom() - floatValue3) * floatValue6,
            floatValue5,
            floatValue5,
            floatValue5,
            floatValue5
         );
         GlStateManager.bindTexture(0);
         GlStateManager.enableDepth();
         GlStateManager.LH();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      }
   }

   private static int D(int value) {
      return (value + 32 - 1) / 32 * 32;
   }

   public static final class a {
      private final BlurState state = new BlurState();
      private float progress;
      private long lastUpdate = -1L;
      private boolean active;
      private boolean changed;

      public float A(boolean flag) {
         long longValue = System.currentTimeMillis();
         if (this.lastUpdate < 0L) {
            this.lastUpdate = longValue;
         }

         float floatValue = (float)(longValue - this.lastUpdate) / 320.0F;
         this.lastUpdate = longValue;
         this.progress = flag ? Math.min(1.0F, this.progress + floatValue) : Math.max(0.0F, this.progress - floatValue);
         boolean flag2 = BlurTransition.B(this.getProgress());
         this.changed = flag2 != this.active;
         this.active = flag2;
         return this.getProgress();
      }

      public float getProgress() {
         return BlurTransition.A(this.progress);
      }

      public boolean isActive() {
         return this.active;
      }

      public boolean hasChanged() {
         return this.changed;
      }
   }
}
