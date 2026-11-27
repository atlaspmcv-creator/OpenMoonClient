import java.util.EnumMap;
import java.util.Map;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;

public final class KawasePass {
   private static final Map<ShaderType, RenderTask> JK = new EnumMap<>(ShaderType.class);
   private static final ProfilerCounter JL = Profiler.counter("Kawase passes");
   private static final ProfilerCounter JM = Profiler.counter("Kawase pixels written", ProfilerCounter.Unit.PIXELS);
   private final ShaderType JN;
   private RenderTask task;
   private int JO;
   private Framebuffer JP;
   private MoonFramebuffer JQ;
   private float offset;
   private float alpha = 1.0F;
   private int JR = -1;
   private boolean JS;

   private KawasePass(ShaderType shaderType) {
      this.JN = shaderType;
   }

   public static KawasePass create(ShaderType shaderType) {
      return new KawasePass(shaderType);
   }

   public KawasePass withTask(RenderTask task) {
      this.task = task;
      return this;
   }

   public KawasePass withTexture(int value) {
      this.JO = value;
      return this;
   }

   public KawasePass withFramebuffer(Framebuffer framebuffer) {
      this.JP = framebuffer;
      this.JQ = null;
      return this;
   }

   public KawasePass withMoonFramebuffer(MoonFramebuffer moonFramebuffer) {
      this.JQ = moonFramebuffer;
      this.JP = null;
      return this;
   }

   public KawasePass withOffset(float floatValue) {
      this.offset = floatValue;
      return this;
   }

   public KawasePass withAlpha(float floatValue) {
      this.alpha = floatValue;
      return this;
   }

   public KawasePass withStencil(int value, boolean flag) {
      this.JR = value;
      this.JS = flag;
      return this;
   }

   public void render() {
      RenderTask task = this.task != null ? this.task : getTask(this.JN);
      task.getState().getVertexWriter().setOffset(0);
      if (task.getDispatcher() instanceof KawaseDispatcher kawaseDispatcher) {
         kawaseDispatcher.getShaderProgram().use();
         this.bindFramebuffer();
         FramebufferUtils.clear();
         kawaseDispatcher.getTextureUniform().setInt(TextureUnits.getTextureUnit0());
         bindTexture(TextureUnits.getTextureUnit0(), this.JO);
         kawaseDispatcher.getTexelSizeUniform().set2f(1.0F / this.getWidth(), 1.0F / this.getHeight());
         kawaseDispatcher.getOffsetUniform().set2f(this.offset, this.offset);
         kawaseDispatcher.getAlphaUniform().set1f(this.alpha);
         if (this.JR >= 0) {
            this.applyStencil(kawaseDispatcher);
         }
      }

      task.render();
      JL.increment();
      JM.add((long)this.getWidth() * this.getHeight());
      if (this.JR >= 0) {
         bindTexture(TextureUnits.getTextureUnit1(), 0);
      }

      bindTexture(TextureUnits.getTextureUnit0(), 0);
      GlStateManager.setActiveTexture(33984);
   }

   static RenderTask getTask(ShaderType shaderType) {
      return JK.computeIfAbsent(shaderType, shaderType2 -> RenderTask.builder().shader(shaderType2).pipelineOption().build());
   }

   private void applyStencil(KawaseDispatcher kawaseDispatcher) {
      Uniform uniform;
      Uniform uniform2;
      if (kawaseDispatcher instanceof GlowUpDispatcher glowUpDispatcher) {
         uniform = glowUpDispatcher.getStencilUniform();
         uniform2 = glowUpDispatcher.getDoStencilUniform();
      } else {
         if (!(kawaseDispatcher instanceof KawaseUpDispatcher kawaseUpDispatcher)) {
            return;
         }

         uniform = kawaseUpDispatcher.getStencilUniform();
         uniform2 = kawaseUpDispatcher.getDoStencilUniform();
      }

      uniform.setInt(TextureUnits.getTextureUnit1());
      bindTexture(TextureUnits.getTextureUnit1(), this.JR);
      uniform2.setBoolean(this.JS);
   }

   private void bindFramebuffer() {
      if (this.JP != null) {
         this.JP.bindFramebuffer(true);
      } else if (this.JQ != null) {
         this.JQ.bindFramebuffer(true);
      }
   }

   private int getWidth() {
      return this.JP != null ? this.JP.framebufferWidth : this.JQ.framebufferWidth;
   }

   private int getHeight() {
      return this.JP != null ? this.JP.framebufferHeight : this.JQ.framebufferHeight;
   }

   private static void bindTexture(int value, int value2) {
      GlStateManager.setActiveTexture(33984 + value);
      GlStateManager.bindTexture(value2);
   }
}
