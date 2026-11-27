import java.util.function.Consumer;
import lombok.Generated;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.g;

public class ShadowRenderer extends RenderLayer {
   private static final ProfilerSection wr = Profiler.av("Shadow");
   private static final ProfilerSection ws = Profiler.av("Shadow composite");
   private final Framebuffer wt = new Framebuffer(1, 1, true);
   private float wu;
   private float strength = 1.0F;
   private Consumer<Boolean> wv;
   private boolean wm;
   private long ww;
   private int vz;
   private int vA;
   private long vB = System.currentTimeMillis();

   public ShadowRenderer(float floatValue) {
      this.wu = floatValue;
   }

   public void y(float floatValue) {
      if (this.wu != floatValue) {
         this.wu = floatValue;
         this.pJ();
      }
   }

   public void z(float floatValue) {
      if (this.strength != floatValue) {
         this.strength = floatValue;
         this.pJ();
      }
   }

   @Override
   public void pn() {
      try (RenderProfiler$Scope renderProfiler$Scope = wr.sr()) {
         this.render();
      }
   }

   private void render() {
      if (g.aPJ()) {
         if (this.wt.framebufferWidth != vD.displayWidth || this.wt.framebufferHeight != vD.displayHeight) {
            FramebufferUtils.resize(this.wt, vD.displayWidth, vD.displayHeight);
            this.pJ();
         }

         if (System.currentTimeMillis() - this.vB >= 1000L) {
            this.vA = this.vz;
            this.vz = 0;
            this.vB = System.currentTimeMillis();
         }

         if (this.wm) {
            this.vz++;
            SdfShadow.a(this.wt, this.wu, this.strength, this::pK);
            this.wm = false;
         }

         try (RenderProfiler$Scope renderProfiler$Scope = ws.sr()) {
            vD.getFramebuffer().bindFramebuffer(true);
            SdfShadow.xO();
            FramebufferBlit.a(this.wt.framebufferTexture, 1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.bindTexture(0);
            GlStateManager.LH();
            GlStateManager.alphaFunc(516, 0.1F);
         }
      }
   }

   public void pJ() {
      this.wm = true;
      this.ww++;
   }

   private void pK() {
      if (this.wv != null) {
         this.wv.accept(true);
      } else {
         EffectRenderEvent effectRenderEvent = new EffectRenderEvent(true);
         if (vD.currentScreen instanceof ClickGuiScreen clickGuiScreen) {
            clickGuiScreen.d(effectRenderEvent);
         }

         MoonClient.getInstance().getEventBus().publish(effectRenderEvent);
      }
   }

   @Generated
   public float radius() {
      return this.wu;
   }

   @Generated
   public float strength() {
      return this.strength;
   }

   @Generated
   public Consumer<Boolean> pL() {
      return this.wv;
   }

   @Generated
   public ShadowRenderer b(Consumer<Boolean> consumer) {
      this.wv = consumer;
      return this;
   }

   @Generated
   public boolean pM() {
      return this.wm;
   }

   @Generated
   public long pN() {
      return this.ww;
   }

   @Generated
   public int fps() {
      return this.vA;
   }
}
