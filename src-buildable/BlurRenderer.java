import lombok.Generated;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.g;

public class BlurRenderer extends RenderLayer {
   private static final ProfilerSection vk = Profiler.av("Blur");
   private static final ProfilerSection vl = Profiler.av("Blur depth copy");
   private static final ProfilerSection vm = Profiler.av("Blur mask");
   private static final ProfilerSection vn = Profiler.av("Fog blur");
   private static final ProfilerSection vo = Profiler.av("ESP");
   private static final ProfilerSection vp = Profiler.av("Blur composite");
   private static final ProfilerCounter vq = Profiler.aw("Blur redraws");
   private final Framebuffer vr = new Framebuffer(1, 1, false);
   private final KawaseBlur vs = new KawaseBlur(1, 33648);
   private int vt;
   private int vu;
   private final FrameLimiter vv = new FrameLimiter();
   private final Thread vw;
   private boolean ua;
   private final Framebuffer vx = new Framebuffer(1, 1, false);
   private final MoonFramebuffer vy = new MoonFramebuffer(1, 1, false);
   private int vz;
   private int vA;
   private long vB = System.currentTimeMillis();
   private ESP vC;
   private EffectsManager bg;

   public BlurRenderer(int value, int value2) {
      this.vt = value;
      this.vu = value2;
      this.vw = new Thread(() -> {
         while (true) {
            this.ua = true;
            this.vv.C(this.pp());
         }
      }, "Moon Effect Ticking");
      this.vw.start();
   }

   @Override
   public void pl() {
      try (RenderProfiler$Scope renderProfiler$Scope = vl.sr()) {
         this.pm();
      }

      super.pl();
   }

   private void pm() {
      if (this.vy.resize(vD.displayWidth, vD.displayHeight)) {
         this.vy.bindFramebufferTexture();
         GlStateManager.glTexParameteri(3553, 10240, 9728);
         GlStateManager.glTexParameteri(3553, 10241, 9728);
      }

      GlStateManager.RH();
      GlStateManager.LH();
      GlStateManager.enableTexture2D();
      this.vy.bindFramebuffer(true);
      this.vy.clear();
      FramebufferBlit.a(vD.getFramebuffer().depthBufferTexture, 1.0F, 1.0F, 1.0F, 1.0F);
   }

   @Override
   public void pn() {
      try (RenderProfiler$Scope renderProfiler$Scope = vk.sr()) {
         this.render();
      }
   }

   private void render() {
      if (this.vC == null) {
         this.vC = MoonClient.getInstance().getModuleManager().getByClass(ESP.class);
      }

      if (g.aPJ()) {
         if (this.vx.aH(vD.displayWidth, vD.displayHeight)) {
            this.vx.setFramebufferColor(0.0F, 0.0F, 0.0F, 0.0F);
         }

         if (System.currentTimeMillis() - this.vB >= 1000L) {
            this.vA = this.vz;
            this.vz = 0;
            this.vB = System.currentTimeMillis();
         }

         if (this.ua) {
            this.vz++;
            vq.ss();
            this.vx.framebufferClear();
            if (this.vr.aH(vD.displayWidth, vD.displayHeight)) {
               this.vr.setFramebufferColor(0.0F, 0.0F, 0.0F, 0.0F);
            }

            try (RenderProfiler$Scope renderProfiler$Scope = vm.sr()) {
               this.vr.bindFramebuffer(false);
               this.vr.Zi();
               EffectRenderEvent effectRenderEvent = new EffectRenderEvent(false);
               MoonClient.getInstance().getEventBus().publish(effectRenderEvent);
               if (vD.currentScreen instanceof ClickGuiScreen clickGuiScreen) {
                  clickGuiScreen.d(effectRenderEvent);
               }
            }

            this.vs.a(vD.getFramebuffer().framebufferTexture, vD.displayWidth, vD.displayHeight, this.vx, this.vt, this.vu);
            this.ua = false;
         }

         GlStateManager.RH();
         GlStateManager.LH();
         GlStateManager.enableTexture2D();
         GlStateManager.alphaFunc(516, 0.0F);
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         if (this.bg == null) {
            this.bg = MoonClient.getInstance().getEffectsManager();
         }

         vD.getFramebuffer().bindFramebuffer(true);
         if (this.bg.pu().zx().getValue()) {
            this.po();
         }

         try (RenderProfiler$Scope renderProfiler$Scope2 = vo.sr()) {
            MoonClient.getInstance().getEventBus().publish(new PostBlurRenderEvent());
         }

         try (RenderProfiler$Scope renderProfiler$Scope3 = vp.sr()) {
            GlStateManager.RH();
            KawaseBlur.k(this.vx.framebufferTexture, this.vr.framebufferTexture);
         }
      }
   }

   private void po() {
      try (RenderProfiler$Scope renderProfiler$Scope = vn.sr()) {
         RenderTask task = RenderTask.tf().b(ShaderType.KAWASE_FOG).tm();
         if (task.th() instanceof KawaseFogDispatcher kawaseFogDispatcher) {
            kawaseFogDispatcher.tX().xH();
            kawaseFogDispatcher.getDistanceUniform().bk(this.bg.pu().zy().getValue());
            kawaseFogDispatcher.getDepthUniform().at(TextureUnits.getTextureUnit2());
            GlStateManager.setActiveTexture(TextureUnits.getGlTextureUnit2());
            GlStateManager.bindTexture(this.vy.framebufferTexture);
            kawaseFogDispatcher.getBlurUniform().at(TextureUnits.getTextureUnit1());
            GlStateManager.setActiveTexture(TextureUnits.getGlTextureUnit1());
            GlStateManager.bindTexture(this.vx.framebufferTexture);
         }

         GlStateManager.setActiveTexture(33984);
         task.render();
      }
   }

   private int pp() {
      return this.vt >= 3 && this.vu > 3 ? 45 : 60;
   }

   @Generated
   public BlurRenderer A(int value) {
      this.vt = value;
      return this;
   }

   @Generated
   public BlurRenderer B(int value) {
      this.vu = value;
      return this;
   }

   @Generated
   public BlurRenderer y(boolean flag) {
      this.ua = flag;
      return this;
   }

   @Generated
   public Framebuffer pq() {
      return this.vx;
   }

   @Generated
   public int fps() {
      return this.vA;
   }
}
