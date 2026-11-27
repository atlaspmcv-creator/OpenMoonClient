import java.util.Arrays;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;

public final class KawaseBlur {
   private static final ProfilerSection JB = Profiler.av("Kawase blur");
   private static final ProfilerSection JC = Profiler.av("Kawase pyramid");
   private static final ProfilerSection JD = Profiler.av("Masked blur composite");
   private static final int JE = 4;
   private static final float JF = 0.001F;
   private final int JG;
   private final int JH;
   private Framebuffer[] JI = new Framebuffer[0];
   private Framebuffer JJ;

   public KawaseBlur(int value, int value2) {
      this.JG = value;
      this.JH = value2;
   }

   public void a(int value, int value2, int value3, Framebuffer framebuffer, int value4, float floatValue) {
      try (RenderProfiler$Scope renderProfiler$Scope = JB.sr()) {
         for (int value5 = 1; value5 <= value4; value5++) {
            this.j(value5, value2, value3);
         }

         xv();

         for (int value6 = 0; value6 < value4; value6++) {
            KawasePass.d(ShaderType.KAWASE_DOWN).as(value6 == 0 ? value : this.JI[value6].framebufferTexture).b(this.JI[value6 + 1]).bi(floatValue).render();
         }

         for (int value7 = value4; value7 > 0; value7--) {
            KawasePass.d(ShaderType.KAWASE_UP).as(this.JI[value7].framebufferTexture).b(value7 == 1 ? framebuffer : this.JI[value7 - 1]).bi(floatValue).render();
         }
      }
   }

   public int a(int value, int value2, int value3, float floatValue, float floatValue2) {
      try (RenderProfiler$Scope renderProfiler$Scope = JC.sr()) {
         int value4 = 0;

         while (Math.min(value2, value3) >> value4 + 1 >= 4) {
            value4++;
         }

         floatValue = Math.clamp(floatValue, 0.0F, value4);
         int value5 = (int)Math.floor(floatValue);
         float floatValue3 = floatValue - value5;
         int value6 = floatValue3 > 0.001F ? value5 + 1 : value5;
         xv();

         for (int value7 = 1; value7 <= value6; value7++) {
            KawasePass.d(ShaderType.KAWASE_DOWN).as(this.l(value7 - 1, value)).b(this.j(value7 - this.JG, value2, value3)).bi(floatValue2).bj(0.0F).render();
         }

         if (value6 == value5) {
            return this.l(value5, value);
         }

         if (this.JJ == null) {
            this.JJ = new Framebuffer(1, 1, false);
         }

         FramebufferUtils.resize(this.JJ, value2, value3);
         this.JJ.bindFramebuffer(true);
         FramebufferUtils.clear();
         GlStateManager.RH();
         GlStateManager.enableTexture2D();
         GlStateManager.tryBlendFuncSeparate(1, 1, 1, 1);
         float floatValue4 = 1.0F - floatValue3;
         FramebufferBlit.b(this.l(value5, value), floatValue4, floatValue4, floatValue4, floatValue4);
         FramebufferBlit.b(this.l(value6, value), floatValue3, floatValue3, floatValue3, floatValue3);
         GlStateManager.bindTexture(0);
         return this.JJ.framebufferTexture;
      }
   }

   public void rV() {
      for (Framebuffer framebuffer : this.JI) {
         if (framebuffer != null) {
            framebuffer.deleteFramebuffer();
         }
      }

      this.JI = new Framebuffer[0];
      if (this.JJ != null) {
         this.JJ.deleteFramebuffer();
         this.JJ = null;
      }
   }

   public static void k(int value, int value2) {
      try (RenderProfiler$Scope renderProfiler$Scope = JD.sr()) {
         RenderTask task = KawasePass.e(ShaderType.KAWASE_STENCIL);
         task.tg().ty().ab(0);
         if (task.th() instanceof KawaseStencilDispatcher kawaseStencilDispatcher) {
            kawaseStencilDispatcher.tX().xH();
            kawaseStencilDispatcher.getStencilUniform().at(TextureUnits.getTextureUnit2());
            GlStateManager.setActiveTexture(TextureUnits.getGlTextureUnit2());
            GlStateManager.bindTexture(value2);
            kawaseStencilDispatcher.getTextureUniform().at(TextureUnits.getTextureUnit1());
            GlStateManager.setActiveTexture(TextureUnits.getGlTextureUnit1());
            GlStateManager.bindTexture(value);
            GlStateManager.setActiveTexture(33984);
         }

         task.render();
         GlStateManager.setActiveTexture(TextureUnits.getGlTextureUnit2());
         GlStateManager.bindTexture(0);
         GlStateManager.setActiveTexture(TextureUnits.getGlTextureUnit1());
         GlStateManager.bindTexture(0);
         GlStateManager.setActiveTexture(33984);
      }
   }

   private int l(int value, int value2) {
      return value == 0 ? value2 : this.JI[value - this.JG].framebufferTexture;
   }

   private Framebuffer j(int value, int value2, int value3) {
      if (value >= this.JI.length) {
         this.JI = Arrays.copyOf(this.JI, value + 1);
      }

      if (this.JI[value] == null) {
         this.JI[value] = new Framebuffer(1, 1, false);
      }

      Framebuffer framebuffer = this.JI[value];
      FramebufferUtils.resize(framebuffer, Math.max(2, value2 >> value + this.JG), Math.max(2, value3 >> value + this.JG), this.JH);
      return framebuffer;
   }

   private static void xv() {
      GlStateManager.RH();
      GlStateManager.RG();
      GlStateManager.LH();
      GlStateManager.Rz();
   }
}
