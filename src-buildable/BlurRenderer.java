import lombok.Generated;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.g;

public class BlurRenderer extends RenderLayer {
   private static final ProfilerSection blurSection = Profiler.gpuSection("Blur");
   private static final ProfilerSection depthCopySection = Profiler.gpuSection("Blur depth copy");
   private static final ProfilerSection maskSection = Profiler.gpuSection("Blur mask");
   private static final ProfilerSection fogBlurSection = Profiler.gpuSection("Fog blur");
   private static final ProfilerSection espSection = Profiler.gpuSection("ESP");
   private static final ProfilerSection compositeSection = Profiler.gpuSection("Blur composite");
   private static final ProfilerCounter redrawCounter = Profiler.counter("Blur redraws");
   private final Framebuffer maskFramebuffer = new Framebuffer(1, 1, false);
   private final KawaseBlur kawaseBlur = new KawaseBlur(1, 33648);
   private int radius;
   private int iterations;
   private final FrameLimiter frameLimiter = new FrameLimiter();
   private final Thread effectThread;
   private boolean pendingRedraw;
   private final Framebuffer outputFramebuffer = new Framebuffer(1, 1, false);
   private final MoonFramebuffer depthFramebuffer = new MoonFramebuffer(1, 1, false);
   private int framesThisSecond;
   private int fps;
   private long lastFpsUpdate = System.currentTimeMillis();
   private ESP esp;
   private EffectsManager effectsManager;

   public BlurRenderer(int value, int value2) {
      this.radius = value;
      this.iterations = value2;
      this.effectThread = new Thread(() -> {
         while (true) {
            this.pendingRedraw = true;
            this.frameLimiter.C(this.getTargetFps());
         }
      }, "Moon Effect Ticking");
      this.effectThread.start();
   }

   @Override
   public void prepareLayer() {
      try (RenderProfiler$Scope renderProfiler$Scope = depthCopySection.scope()) {
         this.copyDepth();
      }

      super.prepareLayer();
   }

   private void copyDepth() {
      if (this.depthFramebuffer.resize(mc.displayWidth, mc.displayHeight)) {
         this.depthFramebuffer.bindFramebufferTexture();
         GlStateManager.glTexParameteri(3553, 10240, 9728);
         GlStateManager.glTexParameteri(3553, 10241, 9728);
      }

      GlStateManager.RH();
      GlStateManager.LH();
      GlStateManager.enableTexture2D();
      this.depthFramebuffer.bindFramebuffer(true);
      this.depthFramebuffer.clear();
      FramebufferBlit.blitToScreen(mc.getFramebuffer().depthBufferTexture, 1.0F, 1.0F, 1.0F, 1.0F);
   }

   @Override
   public void renderLayer() {
      try (RenderProfiler$Scope renderProfiler$Scope = blurSection.scope()) {
         this.render();
      }
   }

   private void render() {
      if (this.esp == null) {
         this.esp = MoonClient.getInstance().getModuleManager().getByClass(ESP.class);
      }

      if (g.aPJ()) {
         if (this.outputFramebuffer.aH(mc.displayWidth, mc.displayHeight)) {
            this.outputFramebuffer.setFramebufferColor(0.0F, 0.0F, 0.0F, 0.0F);
         }

         if (System.currentTimeMillis() - this.lastFpsUpdate >= 1000L) {
            this.fps = this.framesThisSecond;
            this.framesThisSecond = 0;
            this.lastFpsUpdate = System.currentTimeMillis();
         }

         if (this.pendingRedraw) {
            this.framesThisSecond++;
            redrawCounter.increment();
            this.outputFramebuffer.framebufferClear();
            if (this.maskFramebuffer.aH(mc.displayWidth, mc.displayHeight)) {
               this.maskFramebuffer.setFramebufferColor(0.0F, 0.0F, 0.0F, 0.0F);
            }

            try (RenderProfiler$Scope renderProfiler$Scope = maskSection.scope()) {
               this.maskFramebuffer.bindFramebuffer(false);
               this.maskFramebuffer.Zi();
               EffectRenderEvent effectRenderEvent = new EffectRenderEvent(false);
               MoonClient.getInstance().getEventBus().publish(effectRenderEvent);
               if (mc.currentScreen instanceof ClickGuiScreen clickGuiScreen) {
                  clickGuiScreen.onEffectRender(effectRenderEvent);
               }
            }

            this.kawaseBlur.render(mc.getFramebuffer().framebufferTexture, mc.displayWidth, mc.displayHeight, this.outputFramebuffer, this.radius, this.iterations);
            this.pendingRedraw = false;
         }

         GlStateManager.RH();
         GlStateManager.LH();
         GlStateManager.enableTexture2D();
         GlStateManager.alphaFunc(516, 0.0F);
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         if (this.effectsManager == null) {
            this.effectsManager = MoonClient.getInstance().getEffectsManager();
         }

         mc.getFramebuffer().bindFramebuffer(true);
         if (this.effectsManager.getEffectsSection().getFogBlur().getValue()) {
            this.renderFogBlur();
         }

         try (RenderProfiler$Scope renderProfiler$Scope2 = espSection.scope()) {
            MoonClient.getInstance().getEventBus().publish(new PostBlurRenderEvent());
         }

         try (RenderProfiler$Scope renderProfiler$Scope3 = compositeSection.scope()) {
            GlStateManager.RH();
            KawaseBlur.compositeMasked(this.outputFramebuffer.framebufferTexture, this.maskFramebuffer.framebufferTexture);
         }
      }
   }

   private void renderFogBlur() {
      try (RenderProfiler$Scope renderProfiler$Scope = fogBlurSection.scope()) {
         RenderTask task = RenderTask.builder().shader(ShaderType.KAWASE_FOG).build();
         if (task.getDispatcher() instanceof KawaseFogDispatcher kawaseFogDispatcher) {
            kawaseFogDispatcher.getShaderProgram().use();
            kawaseFogDispatcher.getDistanceUniform().set1f(this.effectsManager.getEffectsSection().getFogBlurDistance().getValue());
            kawaseFogDispatcher.getDepthUniform().setInt(TextureUnits.getTextureUnit2());
            GlStateManager.setActiveTexture(TextureUnits.getGlTextureUnit2());
            GlStateManager.bindTexture(this.depthFramebuffer.framebufferTexture);
            kawaseFogDispatcher.getBlurUniform().setInt(TextureUnits.getTextureUnit1());
            GlStateManager.setActiveTexture(TextureUnits.getGlTextureUnit1());
            GlStateManager.bindTexture(this.outputFramebuffer.framebufferTexture);
         }

         GlStateManager.setActiveTexture(33984);
         task.render();
      }
   }

   private int getTargetFps() {
      return this.radius >= 3 && this.iterations > 3 ? 45 : 60;
   }

   @Generated
   public BlurRenderer A(int value) {
      this.radius = value;
      return this;
   }

   @Generated
   public BlurRenderer B(int value) {
      this.iterations = value;
      return this;
   }

   @Generated
   public BlurRenderer y(boolean flag) {
      this.pendingRedraw = flag;
      return this;
   }

   @Generated
   public Framebuffer getOutputFramebuffer() {
      return this.outputFramebuffer;
   }

   @Generated
   public int fps() {
      return this.fps;
   }
}
