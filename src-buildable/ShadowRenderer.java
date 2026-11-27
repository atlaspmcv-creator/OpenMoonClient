import java.util.function.Consumer;
import lombok.Generated;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.g;

public class ShadowRenderer extends RenderLayer {
   private static final ProfilerSection shadowSection = Profiler.gpuSection("Shadow");
   private static final ProfilerSection compositeSection = Profiler.gpuSection("Shadow composite");
   private final Framebuffer framebuffer = new Framebuffer(1, 1, true);
   private float shadowRadius;
   private float strength = 1.0F;
   private Consumer<Boolean> callback;
   private boolean dirty;
   private long renderCount;
   private int frameCounter;
   private int measuredFps;
   private long lastFpsUpdate = System.currentTimeMillis();

   public ShadowRenderer(float floatValue) {
      this.shadowRadius = floatValue;
   }

   public void y(float floatValue) {
      if (this.shadowRadius != floatValue) {
         this.shadowRadius = floatValue;
         this.invalidate();
      }
   }

   public void z(float floatValue) {
      if (this.strength != floatValue) {
         this.strength = floatValue;
         this.invalidate();
      }
   }

   @Override
   public void renderLayer() {
      try (RenderProfiler$Scope renderProfiler$Scope = shadowSection.scope()) {
         this.render();
      }
   }

   private void render() {
      if (g.aPJ()) {
         if (this.framebuffer.framebufferWidth != mc.displayWidth || this.framebuffer.framebufferHeight != mc.displayHeight) {
            FramebufferUtils.resize(this.framebuffer, mc.displayWidth, mc.displayHeight);
            this.invalidate();
         }

         if (System.currentTimeMillis() - this.lastFpsUpdate >= 1000L) {
            this.measuredFps = this.frameCounter;
            this.frameCounter = 0;
            this.lastFpsUpdate = System.currentTimeMillis();
         }

         if (this.dirty) {
            this.frameCounter++;
            SdfShadow.render(this.framebuffer, this.shadowRadius, this.strength, this::onShadowRendered);
            this.dirty = false;
         }

         try (RenderProfiler$Scope renderProfiler$Scope = compositeSection.scope()) {
            mc.getFramebuffer().bindFramebuffer(true);
            SdfShadow.restoreBlendState();
            FramebufferBlit.blitToScreen(this.framebuffer.framebufferTexture, 1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.bindTexture(0);
            GlStateManager.LH();
            GlStateManager.alphaFunc(516, 0.1F);
         }
      }
   }

   public void invalidate() {
      this.dirty = true;
      this.renderCount++;
   }

   private void onShadowRendered() {
      if (this.callback != null) {
         this.callback.accept(true);
      } else {
         EffectRenderEvent effectRenderEvent = new EffectRenderEvent(true);
         if (mc.currentScreen instanceof ClickGuiScreen clickGuiScreen) {
            clickGuiScreen.onEffectRender(effectRenderEvent);
         }

         MoonClient.getInstance().getEventBus().publish(effectRenderEvent);
      }
   }

   @Generated
   public float radius() {
      return this.shadowRadius;
   }

   @Generated
   public float strength() {
      return this.strength;
   }

   @Generated
   public Consumer<Boolean> getCallback() {
      return this.callback;
   }

   @Generated
   public ShadowRenderer callback(Consumer<Boolean> consumer) {
      this.callback = consumer;
      return this;
   }

   @Generated
   public boolean isDirty() {
      return this.dirty;
   }

   @Generated
   public long getRenderCount() {
      return this.renderCount;
   }

   @Generated
   public int fps() {
      return this.measuredFps;
   }
}
