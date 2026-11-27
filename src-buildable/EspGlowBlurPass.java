import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;

public class EspGlowBlurPass {
   private static final ProfilerSection profilerSection = Profiler.gpuSection("ESP glow blur");
   private static final Minecraft minecraft = Minecraft.getMinecraft();
   private static final int[] mipDivisors = new int[]{1, 2, 4, 8, 16, 32, 64, 128, 256, 512, 1024, 2084, 4096};
   private final ESP esp;
   private final MoonFramebuffer baseFramebuffer = new MoonFramebuffer(1, 1, false);
   private final MoonFramebuffer halfFramebuffer = new MoonFramebuffer(1, 1, false);
   private final MoonFramebuffer[] mipFramebuffers = new MoonFramebuffer[6];
   private int cachedWidth;
   private int cachedHeight;
   private RenderTask downsampleTask;
   private RenderTask upsampleTask;

   public void render(MoonFramebuffer moonFramebuffer, MoonFramebuffer moonFramebuffer2) {
      try (RenderProfiler$Scope renderProfiler$Scope = profilerSection.scope()) {
         int value = this.getEsp().getGlowIterations().getValue();
         float floatValue = this.getEsp().getGlowRadius().getValue();
         int value2 = minecraft.displayWidth;
         int value3 = minecraft.displayHeight;
         if (this.cachedWidth != value2 || this.cachedHeight != value3 || this.downsampleTask == null || this.upsampleTask == null) {
            this.cachedWidth = value2;
            this.cachedHeight = value3;
            if (this.downsampleTask != null) {
               this.downsampleTask.getState().release();
            }

            if (this.upsampleTask != null) {
               this.upsampleTask.getState().release();
            }

            this.downsampleTask = RenderTask.builder().shader(ShaderType.GLOW_DOWN).pipelineOption().vertexBuffer().build();
            this.upsampleTask = RenderTask.builder().shader(ShaderType.GLOW_UP).pipelineOption().vertexBuffer().build();
         }

         if (this.baseFramebuffer.resize(minecraft.displayWidth, minecraft.displayHeight)) {
            this.baseFramebuffer.setFramebufferFilter(9729);
         }

         if (this.halfFramebuffer.resize(minecraft.displayWidth / 2, minecraft.displayHeight / 2)) {
            this.halfFramebuffer.setFramebufferFilter(9729);
         }

         for (int value4 = 0; value4 < this.mipFramebuffers.length; value4++) {
            int value5 = mipDivisors[value4];
            MoonFramebuffer moonFramebuffer3 = this.mipFramebuffers[value4];
            if (moonFramebuffer3.resize(minecraft.displayWidth / value5, minecraft.displayHeight / value5)) {
               moonFramebuffer3.setFramebufferFilter(9729);
               moonFramebuffer3.setFramebufferWrap(33648);
            }
         }

         GlStateManager.tryBlendFuncSeparate(1, 0, 1, 0);
         this.renderDownsample(moonFramebuffer2, this.halfFramebuffer, floatValue);

         for (int value6 = value; value6 > 0; value6--) {
            this.renderUpsample(moonFramebuffer, value6 == value ? this.halfFramebuffer.framebufferTexture : this.mipFramebuffers[value6].framebufferTexture, value6 == 1 ? this.baseFramebuffer : this.mipFramebuffers[value6 - 1], floatValue);
         }
      }
   }

   private void renderDownsample(MoonFramebuffer moonFramebuffer, MoonFramebuffer moonFramebuffer2, float floatValue) {
      KawasePass.create(ShaderType.GLOW_DOWN).withTask(this.downsampleTask).withTexture(moonFramebuffer.framebufferTexture).withMoonFramebuffer(moonFramebuffer2).withOffset(floatValue).render();
   }

   private void renderUpsample(MoonFramebuffer moonFramebuffer, int value, MoonFramebuffer moonFramebuffer2, float floatValue) {
      boolean flag = moonFramebuffer2 == this.baseFramebuffer;
      KawasePass.create(ShaderType.GLOW_UP)
         .withTask(this.upsampleTask)
         .withTexture(value)
         .withMoonFramebuffer(moonFramebuffer2)
         .withOffset(floatValue)
         .withAlpha(flag ? this.getEsp().getGlowAlpha().getValue() : 1.0F)
         .withStencil(moonFramebuffer.framebufferTexture, flag && this.getEsp().getGlowCutInside().getValue())
         .render();
   }

   @Generated
   public ESP getEsp() {
      return this.esp;
   }

   @Generated
   public MoonFramebuffer getBaseFramebuffer() {
      return this.baseFramebuffer;
   }

   @Generated
   public MoonFramebuffer getHalfFramebuffer() {
      return this.halfFramebuffer;
   }

   @Generated
   public MoonFramebuffer[] getMipFramebuffers() {
      return this.mipFramebuffers;
   }

   @Generated
   public int getCachedWidth() {
      return this.cachedWidth;
   }

   @Generated
   public int getCachedHeight() {
      return this.cachedHeight;
   }

   @Generated
   public RenderTask getDownsampleTask() {
      return this.downsampleTask;
   }

   @Generated
   public RenderTask getUpsampleTask() {
      return this.upsampleTask;
   }

   @Generated
   public EspGlowBlurPass(ESP eSP) {
      for (int value = 0; value < this.mipFramebuffers.length; value++) {
         this.mipFramebuffers[value] = new MoonFramebuffer(1, 1, false);
      }

      this.esp = eSP;
   }
}
