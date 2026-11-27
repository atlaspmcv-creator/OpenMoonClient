import java.util.EnumMap;
import java.util.Map;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;

public class EspBloomPass {
   private static final ProfilerSection profiler = Profiler.gpuSection("ESP glow bloom");
   private static final Minecraft minecraft = Minecraft.getMinecraft();
   private static final int maxMipLevels = 8;
   private static final int minFramebufferSize = 2;
   private static final float bloomBase = 1.0F;
   private static final float bloomStrengthScale = 60.0F;
   private final ESP esp;
   private final MoonFramebuffer compositeFramebuffer = new MoonFramebuffer(1, 1, false);
   private final MoonFramebuffer[] downFramebuffers = new MoonFramebuffer[9];
   private final MoonFramebuffer[] upFramebuffers = new MoonFramebuffer[9];
   private final Map<ShaderType, RenderTask> renderTasks = new EnumMap<>(ShaderType.class);

   public void render(MoonFramebuffer moonFramebuffer, MoonFramebuffer moonFramebuffer2) {
      try (RenderProfiler$Scope renderProfiler$Scope = profiler.scope()) {
         int value = minecraft.displayWidth;
         int value2 = minecraft.displayHeight;
         int value3 = this.getMipLevels(value, value2);
         float floatValue = this.esp.getGlowBloomSpread().getValue();
         float floatValue2 = 0.0F;

         for (int value4 = 0; value4 < value3; value4++) {
            floatValue2 += (float)Math.pow(floatValue, value4);
         }

         float floatValue3 = this.esp.getGlowBloomIntensity().getValue() * 60.0F / floatValue2;
         if (this.compositeFramebuffer.resize(value, value2)) {
            this.compositeFramebuffer.setFramebufferFilter(9729);
         }

         for (int value5 = 1; value5 <= value3; value5++) {
            this.downFramebuffers[value5] = ensureFramebuffer(this.downFramebuffers[value5], value >> value5, value2 >> value5);
            if (value5 < value3) {
               this.upFramebuffers[value5] = ensureFramebuffer(this.upFramebuffers[value5], value >> value5, value2 >> value5);
            }
         }

         GlStateManager.RH();
         GlStateManager.RG();
         GlStateManager.LH();
         GlStateManager.Rz();
         GlStateManager.enableTexture2D();

         for (int value6 = 1; value6 <= value3; value6++) {
            boolean flag = value6 == 1;
            MoonFramebuffer moonFramebuffer3 = flag ? moonFramebuffer2 : this.downFramebuffers[value6 - 1];
            this.runPass(ShaderType.BLOOM_DOWN, this.downFramebuffers[value6], bloomDispatcher -> {
               bloomDispatcher.getTextureUniform().setInt(TextureUnits.getTextureUnit0());
               bindTexture(TextureUnits.getTextureUnit0(), moonFramebuffer3.framebufferTexture);
               bloomDispatcher.getTexelSizeUniform().set2f(1.0F / moonFramebuffer3.framebufferWidth, 1.0F / moonFramebuffer3.framebufferHeight);
               bloomDispatcher.getPremultiplyUniform().setBoolean(flag);
            });
         }

         for (int value7 = value3 - 1; value7 >= 1; value7--) {
            MoonFramebuffer moonFramebuffer4 = value7 == value3 - 1 ? this.downFramebuffers[value3] : this.upFramebuffers[value7 + 1];
            MoonFramebuffer moonFramebuffer5 = this.downFramebuffers[value7];
            this.runPass(ShaderType.BLOOM_UP, this.upFramebuffers[value7], bloomDispatcher2 -> {
               bloomDispatcher2.getTextureUniform().setInt(TextureUnits.getTextureUnit0());
               bindTexture(TextureUnits.getTextureUnit0(), moonFramebuffer4.framebufferTexture);
               bloomDispatcher2.getBaseUniform().setInt(TextureUnits.getTextureUnit1());
               bindTexture(TextureUnits.getTextureUnit1(), moonFramebuffer5.framebufferTexture);
               bloomDispatcher2.getTexelSizeUniform().set2f(1.0F / moonFramebuffer4.framebufferWidth, 1.0F / moonFramebuffer4.framebufferHeight);
               bloomDispatcher2.getRadiusUniform().set1f(1.0F);
               bloomDispatcher2.getSpreadUniform().set1f(floatValue);
            });
         }

         MoonFramebuffer moonFramebuffer6 = value3 == 1 ? this.downFramebuffers[1] : this.upFramebuffers[1];
         boolean flag2 = this.esp.getGlowCutInside().getValue();
         this.runPass(ShaderType.BLOOM_COMPOSITE, this.compositeFramebuffer, bloomDispatcher3 -> {
            bloomDispatcher3.getTextureUniform().setInt(TextureUnits.getTextureUnit0());
            bindTexture(TextureUnits.getTextureUnit0(), moonFramebuffer6.framebufferTexture);
            bloomDispatcher3.getBaseUniform().setInt(TextureUnits.getTextureUnit1());
            bindTexture(TextureUnits.getTextureUnit1(), moonFramebuffer2.framebufferTexture);
            bloomDispatcher3.getStencilUniform().setInt(TextureUnits.getTextureUnit2());
            bindTexture(TextureUnits.getTextureUnit2(), moonFramebuffer.framebufferTexture);
            bloomDispatcher3.getDoStencilUniform().setBoolean(flag2);
            bloomDispatcher3.getTexelSizeUniform().set2f(1.0F / moonFramebuffer6.framebufferWidth, 1.0F / moonFramebuffer6.framebufferHeight);
            bloomDispatcher3.getRadiusUniform().set1f(1.0F);
            bloomDispatcher3.getIntensityUniform().set1f(floatValue3);
            bloomDispatcher3.getOpacityUniform().set1f(this.esp.getGlowBloomOpacity().getValue());
         });
         bindTexture(TextureUnits.getTextureUnit2(), 0);
         bindTexture(TextureUnits.getTextureUnit1(), 0);
         bindTexture(TextureUnits.getTextureUnit0(), 0);
         GlStateManager.setActiveTexture(33984);
         GlStateManager.LH();
      }
   }

   private int getMipLevels(int value, int value2) {
      int value3 = Math.clamp(this.esp.getGlowBloomLevels().getValue().intValue(), 1, 8);

      while (value3 > 1 && Math.min(value, value2) >> value3 < 2) {
         value3--;
      }

      return value3;
   }

   private void runPass(ShaderType shaderType, MoonFramebuffer moonFramebuffer, EspBloomPass.PassConfigurator passConfigurator) {
      RenderTask task = this.renderTasks.computeIfAbsent(shaderType, shaderType2 -> RenderTask.builder().shader(shaderType2).pipelineOption().build());
      task.getState().getVertexWriter().setOffset(0);
      if (task.getDispatcher() instanceof BloomDispatcher bloomDispatcher) {
         bloomDispatcher.getShaderProgram().use();
         moonFramebuffer.bindFramebuffer(true);
         FramebufferUtils.clear();
         passConfigurator.define(bloomDispatcher);
      }

      task.render();
   }

   private static MoonFramebuffer ensureFramebuffer(MoonFramebuffer moonFramebuffer, int value, int value2) {
      if (moonFramebuffer == null) {
         moonFramebuffer = new MoonFramebuffer(1, 1, false, 34842);
      }

      if (moonFramebuffer.resize(Math.max(2, value), Math.max(2, value2))) {
         moonFramebuffer.setFramebufferFilter(9729);
      }

      return moonFramebuffer;
   }

   private static void bindTexture(int value, int value2) {
      GlStateManager.setActiveTexture(33984 + value);
      GlStateManager.bindTexture(value2);
   }

   @Generated
   public ESP getEsp() {
      return this.esp;
   }

   @Generated
   public MoonFramebuffer getCompositeFramebuffer() {
      return this.compositeFramebuffer;
   }

   @Generated
   public MoonFramebuffer[] getDownFramebuffers() {
      return this.downFramebuffers;
   }

   @Generated
   public MoonFramebuffer[] getUpFramebuffers() {
      return this.upFramebuffers;
   }

   @Generated
   public Map<ShaderType, RenderTask> getRenderTasks() {
      return this.renderTasks;
   }

   @Generated
   public EspBloomPass(ESP eSP) {
      this.esp = eSP;
   }

   @FunctionalInterface
   private interface PassConfigurator {
      void define(BloomDispatcher bloomDispatcher);
   }
}
