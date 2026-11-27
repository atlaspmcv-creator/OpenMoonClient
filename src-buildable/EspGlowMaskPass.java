import java.nio.FloatBuffer;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL13;

public class EspGlowMaskPass {
   private static final Minecraft minecraft = Minecraft.getMinecraft();
   private final ESP esp;
   private final MoonFramebuffer outputFramebuffer = new MoonFramebuffer(1, 1, false);
   private MoonFramebuffer pingFramebuffer = new MoonFramebuffer(1, 1, false, 33324);
   private MoonFramebuffer pongFramebuffer = new MoonFramebuffer(1, 1, false, 33324);
   private RenderTask jumpFloodTask;
   private RenderTask entityOutlineTask;
   private RenderTask jumpFloodBaseTask;

   public void render(MoonFramebuffer moonFramebuffer, FloatBuffer floatBuffer) {
      if (this.jumpFloodBaseTask == null) {
         this.entityOutlineTask = RenderTask.builder().shader(ShaderType.ENTITY_OUTLINE).pipelineOption().vertexBuffer().build();
         this.jumpFloodTask = RenderTask.builder().shader(ShaderType.JUMP_FLOOD_OUTLINE).pipelineOption().vertexBuffer().build();
         this.jumpFloodBaseTask = RenderTask.builder().shader(ShaderType.JUMP_FLOOD_OUTLINE_BASE).pipelineOption().vertexBuffer().build();
      }

      if (this.pingFramebuffer.resize(minecraft.displayWidth, minecraft.displayHeight)) {
         this.pingFramebuffer.setFramebufferFilter(9728);
      }

      if (this.pongFramebuffer.resize(minecraft.displayWidth, minecraft.displayHeight)) {
         this.pongFramebuffer.setFramebufferFilter(9728);
      }

      if (this.outputFramebuffer.resize(minecraft.displayWidth, minecraft.displayHeight)) {
         this.outputFramebuffer.setFramebufferFilter(9728);
      }

      int value = this.esp.getGlowOutlineIntensity().getValue();
      if (value <= 0) {
         this.outputFramebuffer.bindFramebuffer(false);
         this.outputFramebuffer.clear();
      } else {
         GlStateManager.RH();
         GlStateManager.RG();
         GlStateManager.LH();
         GlStateManager.Rz();
         this.renderJumpFloodBase(moonFramebuffer);
         this.renderOutline(moonFramebuffer, floatBuffer);
         GlStateManager.LH();
         GlStateManager.RH();
      }
   }

   public void renderJumpFloodBase(MoonFramebuffer moonFramebuffer) {
      GlStateManager.enableTexture2D();
      GL13.glActiveTexture(33984);
      moonFramebuffer.bindFramebufferTexture();
      this.pingFramebuffer.bindFramebuffer(false);
      this.pingFramebuffer.clear();
      if (this.jumpFloodBaseTask.getDispatcher() instanceof JumpFloodOutlineBaseDispatcher jumpFloodOutlineBaseDispatcher) {
         jumpFloodOutlineBaseDispatcher.getShaderProgram().use();
         jumpFloodOutlineBaseDispatcher.getTextureUniform().setInt(0);
      }

      this.jumpFloodBaseTask.render();
   }

   public void renderOutline(MoonFramebuffer moonFramebuffer, FloatBuffer floatBuffer) {
      int value = this.esp.getGlowOutlineIntensity().getValue();

      for (int value2 = Integer.highestOneBit(value); value2 > 0; value2 >>= 1) {
         this.pongFramebuffer.bindFramebuffer(false);
         if (this.jumpFloodTask.getDispatcher() instanceof JumpFloodOutlineDispatcher jumpFloodOutlineDispatcher) {
            jumpFloodOutlineDispatcher.getShaderProgram().use();
            GL13.glActiveTexture(33984);
            GlStateManager.bindTexture(this.pingFramebuffer.framebufferTexture);
            jumpFloodOutlineDispatcher.getTexUniform().setInt(0);
            jumpFloodOutlineDispatcher.getJumpDistanceUniform().set4f(value2, 0.0F, 0.0F, 0.0F);
            jumpFloodOutlineDispatcher.getTexelSizeUniform().set2f(minecraft.displayWidth, minecraft.displayHeight);
         }

         MoonFramebuffer moonFramebuffer2 = this.pingFramebuffer;
         this.pingFramebuffer = this.pongFramebuffer;
         this.pongFramebuffer = moonFramebuffer2;
         this.jumpFloodTask.render();
      }

      GlStateManager.tryBlendFuncSeparate(1, 0, 1, 0);
      this.outputFramebuffer.bindFramebuffer(false);
      this.outputFramebuffer.clear();
      if (this.entityOutlineTask.getDispatcher() instanceof EntityOutlineDispatcher entityOutlineDispatcher) {
         entityOutlineDispatcher.getShaderProgram().use();
         GL13.glActiveTexture(TextureUnits.getGlTextureUnit1());
         entityOutlineDispatcher.getStencilTexUniform().setInt(TextureUnits.getTextureUnit1());
         GlStateManager.bindTexture(this.pingFramebuffer.framebufferTexture);
         GL13.glActiveTexture(33984);
         entityOutlineDispatcher.getTexUniform().setInt(0);
         GlStateManager.bindTexture(moonFramebuffer.framebufferTexture);
         entityOutlineDispatcher.getOutlineTexelSizeUniform().set2f(1.0F / minecraft.displayWidth, 1.0F / minecraft.displayHeight);
         entityOutlineDispatcher.getOutlineRadiusUniform().set1f(value);
         entityOutlineDispatcher.getBezierSamplesUniform().setFloatArray(this.esp.getGlowAlphaBezier().getLookupTable());
         boolean flag = this.esp.getGlowDistanceScale().getValue();
         entityOutlineDispatcher.getDistanceScaleEnabledUniform().setBoolean(flag);
         if (flag) {
            GL13.glActiveTexture(TextureUnits.getGlTextureUnit2());
            entityOutlineDispatcher.getDepthTexUniform().setInt(TextureUnits.getTextureUnit2());
            GlStateManager.bindTexture(moonFramebuffer.depthBuffer);
            GL13.glActiveTexture(33984);
            entityOutlineDispatcher.getDistanceScaleReferenceUniform().set1f(this.esp.getGlowScaleDistance().getValue());
            entityOutlineDispatcher.getDistanceScaleMinRadiusUniform().set1f(this.esp.getGlowMinRadius().getValue().intValue());
            entityOutlineDispatcher.getDistanceScaleProjectionUniform().set4f(floatBuffer.get(0), floatBuffer.get(5), floatBuffer.get(10), floatBuffer.get(14));
         }

         entityOutlineDispatcher.getBrightnessUniform().set1f(0.0F);
         entityOutlineDispatcher.getContrastUniform().set1f(1.0F);
         entityOutlineDispatcher.getSaturationUniform().set1f(1.0F);
      }

      this.entityOutlineTask.render();
      GL13.glActiveTexture(TextureUnits.getGlTextureUnit2());
      GlStateManager.bindTexture(0);
      GL13.glActiveTexture(TextureUnits.getGlTextureUnit1());
      GlStateManager.bindTexture(0);
      GL13.glActiveTexture(TextureUnits.getGlTextureUnit0());
      GlStateManager.bindTexture(0);
      GL13.glActiveTexture(33984);
      GlStateManager.bindTexture(0);
   }

   @Generated
   public ESP getEsp() {
      return this.esp;
   }

   @Generated
   public MoonFramebuffer getOutputFramebuffer() {
      return this.outputFramebuffer;
   }

   @Generated
   public MoonFramebuffer getPingFramebuffer() {
      return this.pingFramebuffer;
   }

   @Generated
   public MoonFramebuffer getPongFramebuffer() {
      return this.pongFramebuffer;
   }

   @Generated
   public RenderTask getJumpFloodTask() {
      return this.jumpFloodTask;
   }

   @Generated
   public RenderTask getEntityOutlineTask() {
      return this.entityOutlineTask;
   }

   @Generated
   public RenderTask getJumpFloodBaseTask() {
      return this.jumpFloodBaseTask;
   }

   @Generated
   public EspGlowMaskPass(ESP eSP) {
      this.esp = eSP;
   }
}
