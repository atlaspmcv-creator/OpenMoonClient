import java.util.Arrays;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.GL13;

public class EspOutlineRenderer extends EspElementRenderer {
   private static final Minecraft minecraft = Minecraft.getMinecraft();
   private final MoonFramebuffer resultFramebuffer = new MoonFramebuffer(1, 1, false);
   private MoonFramebuffer pingFramebuffer = new MoonFramebuffer(1, 1, false, 33324);
   private MoonFramebuffer pongFramebuffer = new MoonFramebuffer(1, 1, false, 33324);
   private final float[] outlineWeights = new float[100];
   private final FrameLimiter frameLimiter = new FrameLimiter();
   private final EspGlowEntityPass glowEntityPass;
   private RenderTask entityOutlineTask;
   private RenderTask jumpFloodTask;
   private RenderTask jumpFloodBaseTask;

   public EspOutlineRenderer(ESP eSP, EspGlowEntityPass espGlowEntityPass) {
      super(eSP);
      this.glowEntityPass = espGlowEntityPass;
      Arrays.fill(this.outlineWeights, 1.0F);
   }

   @Override
   public void render() {
      ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
      double doubleValue = scaledResolution.getScaledWidth_double();
      double doubleValue2 = scaledResolution.getScaledHeight_double();
      double doubleValue3 = 0.0;
      double doubleValue4 = 0.0;
      double doubleValue5 = 0.0;
      double doubleValue6 = 1.0;
      double doubleValue7 = 1.0;
      double doubleValue8 = 0.0;
      GlStateManager.resetColor();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.RH();
      GlStateManager.LH();
      GlStateManager.enableTexture2D();
      GlStateManager.alphaFunc(516, 0.0F);
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      Tessellator tessellator = Tessellator.getInstance();
      WorldRenderer worldRenderer = tessellator.getWorldRenderer();
      worldRenderer.begin(7, DefaultVertexFormats.aqF);
      worldRenderer.pos(doubleValue3, doubleValue4 + doubleValue2, 0.0).tex(doubleValue5, doubleValue8).endVertex();
      worldRenderer.pos(doubleValue3 + doubleValue, doubleValue4 + doubleValue2, 0.0).tex(doubleValue6, doubleValue8).endVertex();
      worldRenderer.pos(doubleValue3 + doubleValue, doubleValue4, 0.0).tex(doubleValue6, doubleValue7).endVertex();
      worldRenderer.pos(doubleValue3, doubleValue4, 0.0).tex(doubleValue5, doubleValue7).endVertex();
      this.resultFramebuffer.bindFramebufferTexture();
      tessellator.draw();
      GlStateManager.bindTexture(0);
      GlStateManager.alphaFunc(516, 0.1F);
   }

   @Override
   public void buildRenderTasks() {
      this.renderOutlinePass(this.glowEntityPass.getGlowFramebuffer());
   }

   @Override
   public void clearRenderTasks() {
   }

   @Override
   public boolean isVisible() {
      return true;
   }

   public void renderOutlinePass(MoonFramebuffer moonFramebuffer) {
      if (this.jumpFloodBaseTask == null) {
         this.jumpFloodTask = RenderTask.builder().shader(ShaderType.ENTITY_OUTLINE).pipelineOption().vertexBuffer().build();
         this.entityOutlineTask = RenderTask.builder().shader(ShaderType.JUMP_FLOOD_OUTLINE).pipelineOption().vertexBuffer().build();
         this.jumpFloodBaseTask = RenderTask.builder().shader(ShaderType.JUMP_FLOOD_OUTLINE_BASE).pipelineOption().vertexBuffer().build();
      }

      if (this.pingFramebuffer.resize(minecraft.displayWidth, minecraft.displayHeight)) {
         this.pingFramebuffer.setFramebufferFilter(9728);
      }

      if (this.pongFramebuffer.resize(minecraft.displayWidth, minecraft.displayHeight)) {
         this.pongFramebuffer.setFramebufferFilter(9728);
      }

      if (this.resultFramebuffer.resize(minecraft.displayWidth, minecraft.displayHeight)) {
         this.resultFramebuffer.setFramebufferFilter(9728);
      }

      int value = this.getEsp().getOutlineOutlineIntensity().getValue();
      if (value <= 0) {
         this.resultFramebuffer.bindFramebuffer(false);
         this.resultFramebuffer.clear();
      } else {
         GlStateManager.RH();
         GlStateManager.RG();
         GlStateManager.LH();
         GlStateManager.Rz();
         this.renderBasePass(moonFramebuffer);
         this.renderJumpFloodPass(moonFramebuffer);
         GlStateManager.LH();
         GlStateManager.RH();
      }
   }

   public void renderBasePass(MoonFramebuffer moonFramebuffer) {
      GlStateManager.enableTexture2D();
      GL13.glActiveTexture(33984);
      moonFramebuffer.bindFramebufferTexture();
      this.pingFramebuffer.bindFramebuffer(false);
      this.pingFramebuffer.clear();
      if (this.jumpFloodBaseTask.getDispatcher() instanceof JumpFloodOutlineBaseDispatcher jumpFloodOutlineBaseDispatcher) {
         jumpFloodOutlineBaseDispatcher.getShaderProgram().use();
         GL13.glActiveTexture(33984);
         GlStateManager.bindTexture(moonFramebuffer.framebufferTexture);
         jumpFloodOutlineBaseDispatcher.getTextureUniform().setInt(0);
      }

      this.jumpFloodBaseTask.render();
   }

   public void renderJumpFloodPass(MoonFramebuffer moonFramebuffer) {
      int value = this.getEsp().getOutlineOutlineIntensity().getValue();

      for (int value2 = Integer.highestOneBit(value); value2 > 0; value2 >>= 1) {
         this.pongFramebuffer.bindFramebuffer(false);
         if (this.entityOutlineTask.getDispatcher() instanceof JumpFloodOutlineDispatcher jumpFloodOutlineDispatcher) {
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
         this.entityOutlineTask.render();
      }

      GlStateManager.tryBlendFuncSeparate(1, 0, 1, 0);
      this.resultFramebuffer.bindFramebuffer(false);
      this.resultFramebuffer.clear();
      if (this.jumpFloodTask.getDispatcher() instanceof EntityOutlineDispatcher entityOutlineDispatcher) {
         entityOutlineDispatcher.getShaderProgram().use();
         GL13.glActiveTexture(TextureUnits.getGlTextureUnit1());
         entityOutlineDispatcher.getStencilTexUniform().setInt(TextureUnits.getTextureUnit1());
         GlStateManager.bindTexture(this.pingFramebuffer.framebufferTexture);
         GL13.glActiveTexture(33984);
         entityOutlineDispatcher.getTexUniform().setInt(0);
         GlStateManager.bindTexture(moonFramebuffer.framebufferTexture);
         entityOutlineDispatcher.getOutlineTexelSizeUniform().set2f(1.0F / minecraft.displayWidth, 1.0F / minecraft.displayHeight);
         entityOutlineDispatcher.getOutlineRadiusUniform().set1f(value);
         entityOutlineDispatcher.getBezierSamplesUniform().setFloatArray(this.outlineWeights);
         entityOutlineDispatcher.getDistanceScaleEnabledUniform().setBoolean(false);
         entityOutlineDispatcher.getBrightnessUniform().set1f(this.getEsp().getOutlineBrightness().getValue());
         entityOutlineDispatcher.getContrastUniform().set1f(this.getEsp().getOutlineContrast().getValue());
         entityOutlineDispatcher.getSaturationUniform().set1f(this.getEsp().getOutlineSaturation().getValue());
      }

      this.jumpFloodTask.render();
      GL13.glActiveTexture(TextureUnits.getGlTextureUnit1());
      GlStateManager.bindTexture(0);
      GL13.glActiveTexture(TextureUnits.getGlTextureUnit0());
      GlStateManager.bindTexture(0);
      GL13.glActiveTexture(33984);
      GlStateManager.bindTexture(0);
   }

   @Generated
   public MoonFramebuffer getResultFramebuffer() {
      return this.resultFramebuffer;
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
   public float[] getOutlineWeights() {
      return this.outlineWeights;
   }

   @Generated
   public FrameLimiter getFrameLimiter() {
      return this.frameLimiter;
   }

   @Generated
   public EspGlowEntityPass getGlowEntityPass() {
      return this.glowEntityPass;
   }

   @Generated
   public RenderTask getEntityOutlineTask() {
      return this.entityOutlineTask;
   }

   @Generated
   public RenderTask getJumpFloodTask() {
      return this.jumpFloodTask;
   }

   @Generated
   public RenderTask getJumpFloodBaseTask() {
      return this.jumpFloodBaseTask;
   }
}
