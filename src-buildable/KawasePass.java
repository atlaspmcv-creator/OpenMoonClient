import java.util.EnumMap;
import java.util.Map;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;

public final class KawasePass {
   private static final Map<ShaderType, RenderTask> JK = new EnumMap<>(ShaderType.class);
   private static final ProfilerCounter JL = Profiler.aw("Kawase passes");
   private static final ProfilerCounter JM = Profiler.a("Kawase pixels written", ProfilerCounter.Unit.PIXELS);
   private final ShaderType JN;
   private RenderTask qk;
   private int JO;
   private Framebuffer JP;
   private MoonFramebuffer JQ;
   private float pq;
   private float alpha = 1.0F;
   private int JR = -1;
   private boolean JS;

   private KawasePass(ShaderType shaderType) {
      this.JN = shaderType;
   }

   public static KawasePass d(ShaderType shaderType) {
      return new KawasePass(shaderType);
   }

   public KawasePass i(RenderTask task) {
      this.qk = task;
      return this;
   }

   public KawasePass as(int value) {
      this.JO = value;
      return this;
   }

   public KawasePass b(Framebuffer framebuffer) {
      this.JP = framebuffer;
      this.JQ = null;
      return this;
   }

   public KawasePass d(MoonFramebuffer moonFramebuffer) {
      this.JQ = moonFramebuffer;
      this.JP = null;
      return this;
   }

   public KawasePass bi(float floatValue) {
      this.pq = floatValue;
      return this;
   }

   public KawasePass bj(float floatValue) {
      this.alpha = floatValue;
      return this;
   }

   public KawasePass b(int value, boolean flag) {
      this.JR = value;
      this.JS = flag;
      return this;
   }

   public void render() {
      RenderTask task = this.qk != null ? this.qk : e(this.JN);
      task.tg().ty().ab(0);
      if (task.th() instanceof KawaseDispatcher kawaseDispatcher) {
         kawaseDispatcher.tX().xH();
         this.xw();
         FramebufferUtils.clear();
         kawaseDispatcher.vq().at(TextureUnits.getTextureUnit0());
         m(TextureUnits.getTextureUnit0(), this.JO);
         kawaseDispatcher.vp().k(1.0F / this.xx(), 1.0F / this.xy());
         kawaseDispatcher.vK().k(this.pq, this.pq);
         kawaseDispatcher.vL().bk(this.alpha);
         if (this.JR >= 0) {
            this.a(kawaseDispatcher);
         }
      }

      task.render();
      JL.ss();
      JM.h((long)this.xx() * this.xy());
      if (this.JR >= 0) {
         m(TextureUnits.getTextureUnit1(), 0);
      }

      m(TextureUnits.getTextureUnit0(), 0);
      GlStateManager.setActiveTexture(33984);
   }

   static RenderTask e(ShaderType shaderType) {
      return JK.computeIfAbsent(shaderType, shaderType2 -> RenderTask.tf().b(shaderType2).tl().tm());
   }

   private void a(KawaseDispatcher kawaseDispatcher) {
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

      uniform.at(TextureUnits.getTextureUnit1());
      m(TextureUnits.getTextureUnit1(), this.JR);
      uniform2.ai(this.JS);
   }

   private void xw() {
      if (this.JP != null) {
         this.JP.bindFramebuffer(true);
      } else if (this.JQ != null) {
         this.JQ.bindFramebuffer(true);
      }
   }

   private int xx() {
      return this.JP != null ? this.JP.framebufferWidth : this.JQ.framebufferWidth;
   }

   private int xy() {
      return this.JP != null ? this.JP.framebufferHeight : this.JQ.framebufferHeight;
   }

   private static void m(int value, int value2) {
      GlStateManager.setActiveTexture(33984 + value);
      GlStateManager.bindTexture(value2);
   }
}
