import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Framebuffer;

public final class BlurTransition {
   public static final long wx = 320L;
   private static final Minecraft wy = Minecraft.getMinecraft();
   private static final float wz = 0.15F;
   private static final float wA = 0.001F;
   private static final float wB = 0.999F;
   private static final int wC = 8;
   private static final int wD = 128;
   private static final int wE = 32;
   private static final float wF = 2.5F;
   private static final BlendState wG = new BlendState(true, 770, 771, 1, 771);
   private static final ProfilerSection wH = Profiler.av("Blur transition");
   private static final ProfilerSection wI = Profiler.av("Transition capture");
   private static final ProfilerSection wJ = Profiler.av("Transition composite");
   private static final ProfilerCounter wK = Profiler.aw("Transition captures");
   private static final ProfilerCounter wL = Profiler.aw("Transition cache hits");
   private static boolean wM;

   public static float A(float floatValue) {
      float floatValue2 = Math.clamp(floatValue, 0.0F, 1.0F);
      float floatValue3 = 1.0F - floatValue2;
      return 1.0F - floatValue3 * floatValue3 * floatValue3;
   }

   public static boolean pO() {
      return OpenGlHelper.isFramebufferEnabled() && !GlStateManager.Si();
   }

   public static boolean B(float floatValue) {
      return floatValue < 0.999F && pO();
   }

   public static void a(BlurTransition.a a2, float floatValue, float floatValue2, float floatValue3, float floatValue4, Consumer<Boolean> consumer, Runnable runnable) {
      a(a2.wN, -1L, a2.pP(), floatValue, floatValue2, floatValue3, floatValue4, consumer, runnable);
   }

   public static void a(BlurState blurState, long longValue, float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, Consumer<Boolean> consumer, Runnable runnable) {
      try (RenderProfiler$Scope renderProfiler$Scope = wH.sr()) {
         if (wM) {
            runnable.run();
            return;
         }

         if (floatValue <= 0.001F) {
            blurState.dispose();
            return;
         }

         if (!(floatValue >= 0.999F) && pO()) {
            ScaledResolution scaledResolution = new ScaledResolution(wy);
            int value = scaledResolution.getScaleFactor();
            EffectsManager effectsManager = MoonClient.getInstance().getEffectsManager();
            boolean flag = effectsManager != null && effectsManager.ps() && consumer != null;
            float floatValue6 = flag ? effectsManager.pu().zA().getValue() : 0.0F;
            int value2 = 128 + (flag ? (int)Math.ceil(SdfShadow.bm(floatValue6) * value) : 0);
            int value3 = Math.round((floatValue2 + floatValue4 / 2.0F) * value);
            int value4 = Math.round((floatValue3 + floatValue5 / 2.0F) * value);
            int value5 = D(Math.round(floatValue4 * value) + value2 * 2);
            int value6 = D(Math.round(floatValue5 * value) + value2 * 2);
            int value7 = Math.max(0, value3 - value5 / 2);
            int value8 = Math.max(0, value4 - value6 / 2);
            int value9 = Math.min(wy.displayWidth, value3 + value5 / 2);
            int value10 = Math.min(wy.displayHeight, value4 + value6 / 2);
            value5 = value9 - value7;
            value6 = value10 - value8;
            if (value5 > 1 && value6 > 1) {
               BlurRegion blurRegion = new BlurRegion(
                  (float)value7 / value, (float)value8 / value, (float)value9 / value, (float)value10 / value, value5, value6, value7, wy.displayHeight - value10
               );
               Framebuffer framebuffer = wy.getFramebuffer();
               if (blurState.isCached(longValue, blurRegion)) {
                  wL.ss();
                  a(framebuffer, blurState.blurTexture, blurState.lastRegion, blurState.progress, blurState.lastCenterX, blurState.lastCenterY);
                  return;
               }

               blurState.init();
               FramebufferUtils.resize(blurState.regionFramebuffer, value5, value6);
               blurState.regionFramebuffer.setViewport(blurRegion.offsetX(), blurRegion.offsetY(), wy.displayWidth, wy.displayHeight);
               wK.ss();
               wM = true;
               wy.c(blurState.regionFramebuffer);

               try (RenderProfiler$Scope renderProfiler$Scope2 = wI.sr()) {
                  blurState.regionFramebuffer.z(true);
                  GlStateManager.depthMask(true);
                  GlStateManager.clearDepth(1.0);
                  GlStateManager.clear(256);
                  FramebufferUtils.clear();
                  if (consumer != null && effectsManager != null) {
                     BlurState.BlurRegionKey blurRegionKey = flag ? new BlurState.BlurRegionKey(value5, value6, floatValue2 * value - value7, floatValue3 * value - value8, floatValue4, floatValue5, floatValue6, effectsManager.pw().strength()) : null;
                     a(effectsManager, blurState, blurRegion, blurRegionKey, consumer);
                  }

                  blurState.regionFramebuffer.z(true);
                  GlStateManager.a(wG);

                  try {
                     runnable.run();
                  } finally {
                     GlStateManager.Sj();
                  }
               } finally {
                  wy.c(framebuffer);
                  wM = false;
               }

               float floatValue7 = 1.0F - floatValue;
               blurState.blurTexture = blurState.kawaseBlur.a(blurState.regionFramebuffer.framebufferTexture, blurRegion.width(), blurRegion.height(), 8.0F * (float)Math.sqrt(floatValue7), 2.5F);
               blurState.lastFrame = longValue;
               blurState.lastRegion = blurRegion;
               blurState.progress = floatValue;
               blurState.lastCenterX = floatValue2 + floatValue4 / 2.0F;
               blurState.lastCenterY = floatValue3 + floatValue5 / 2.0F;
               a(framebuffer, blurState.blurTexture, blurRegion, floatValue, blurState.lastCenterX, blurState.lastCenterY);
               return;
            }

            return;
         }

         blurState.dispose();
         runnable.run();
      }
   }

   private static void a(EffectsManager effectsManager, BlurState blurState, BlurRegion blurRegion, BlurState.BlurRegionKey blurRegionKey, Consumer<Boolean> consumer) {
      GlStateManager.disableDepth();
      GlStateManager.Rz();
      if (effectsManager.pr()) {
         GlStateManager.RH();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 771);
         consumer.accept(false);
         blurState.regionFramebuffer.z(true);
         GlStateManager.RH();
         GlStateManager.enableTexture2D();
         GlStateManager.tryBlendFuncSeparate(772, 0, 0, 1);
         ScaledResolution scaledResolution = new ScaledResolution(wy);
         float floatValue = (float)scaledResolution.getScaledWidth_double();
         float floatValue2 = (float)scaledResolution.getScaledHeight_double();
         FramebufferBlit.a(
            effectsManager.pv().pq().framebufferTexture,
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
            blurState.shadowFramebuffer.setViewport(blurRegion.offsetX(), blurRegion.offsetY(), wy.displayWidth, wy.displayHeight);
            SdfShadow.a(blurState.shadowFramebuffer, blurRegionKey.radius(), blurRegionKey.strength(), () -> consumer.accept(true));
            blurState.shadowKey = blurRegionKey;
         }

         blurState.regionFramebuffer.z(true);
         SdfShadow.xO();
         FramebufferBlit.a(blurState.shadowFramebuffer.framebufferTexture, blurRegion.left(), blurRegion.top(), blurRegion.right(), blurRegion.bottom(), 1.0F, 1.0F, 1.0F, 1.0F);
      }

      GlStateManager.bindTexture(0);
      GlStateManager.LH();
      GlStateManager.enableDepth();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
   }

   private static void a(Framebuffer framebuffer, int value, BlurRegion blurRegion, float floatValue, float floatValue2, float floatValue3) {
      try (RenderProfiler$Scope renderProfiler$Scope = wJ.sr()) {
         float floatValue4 = 1.0F - floatValue;
         float floatValue5 = Math.min(1.0F, floatValue * 1.5F);
         float floatValue6 = 1.0F + 0.15F * floatValue4;
         framebuffer.bindFramebuffer(true);
         GlStateManager.RH();
         GlStateManager.enableTexture2D();
         GlStateManager.Rz();
         GlStateManager.disableDepth();
         GlStateManager.tryBlendFuncSeparate(1, 771, 1, 771);
         FramebufferBlit.a(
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
      private final BlurState wN = new BlurState();
      private float wO;
      private long wP = -1L;
      private boolean oC;
      private boolean wQ;

      public float A(boolean flag) {
         long longValue = System.currentTimeMillis();
         if (this.wP < 0L) {
            this.wP = longValue;
         }

         float floatValue = (float)(longValue - this.wP) / 320.0F;
         this.wP = longValue;
         this.wO = flag ? Math.min(1.0F, this.wO + floatValue) : Math.max(0.0F, this.wO - floatValue);
         boolean flag2 = BlurTransition.B(this.pP());
         this.wQ = flag2 != this.oC;
         this.oC = flag2;
         return this.pP();
      }

      public float pP() {
         return BlurTransition.A(this.wO);
      }

      public boolean pQ() {
         return this.oC;
      }

      public boolean pR() {
         return this.wQ;
      }
   }
}
