import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;

public class EffectsManager {
   private static final Minecraft mc = Minecraft.getMinecraft();
   private static final ProfilerSection effectsProfiler = Profiler.gpuSection("Effects");
   private static final ProfilerSection preBlurProfiler = Profiler.section("Pre-blur hooks");
   private static final ProfilerSection espProfiler = Profiler.gpuSection("ESP");
   private final EffectsSection effectsSection;
   private final BlurRenderer blurRenderer;
   private final ShadowRenderer shadowRenderer;
   private final HudLayer hudLayer;
   private Boolean secretFogging = null;

   public EffectsManager(EffectsSection effectsSection) {
      this.effectsSection = effectsSection;
      this.blurRenderer = new BlurRenderer(effectsSection.getBlurIterations().getValue(), effectsSection.getBlurOffset().getValue());
      this.shadowRenderer = new ShadowRenderer(effectsSection.getShadowRadius().getValue());
      this.shadowRenderer.z(effectsSection.getShadowStrength().getValue());
      this.hudLayer = new HudLayer(effectsSection);
   }

   public boolean isBlurEnabled() {
      return this.effectsSection.getBlur().getValue();
   }

   public boolean isShadowEnabled() {
      return this.effectsSection.getShadow().getValue();
   }

   public void invalidate() {
      this.blurRenderer.y(true);
      this.shadowRenderer.invalidate();
      this.hudLayer.invalidate();
   }

   @Subscribe(priority = Priority.HIGH)
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() == TickEvent.a.PRE) {
         this.shadowRenderer.invalidate();
      }
   }

   @Subscribe
   public void onBlurRender(BlurRenderEvent blurRenderEvent) {
      if (this.isBlurEnabled()) {
         this.blurRenderer.prepareLayer();
      }
   }

   @Subscribe(priority = Priority.HIGH)
   public void onOverlayRenderPre(OverlayRenderEvent overlayRenderEvent) {
      if (overlayRenderEvent.getPhase() == OverlayRenderEvent.Phase.PRE) {
         if (this.secretFogging == null) {
            this.secretFogging = System.getProperty("UltraSecretFogging") != null;
         }

         if (!this.secretFogging) {
            this.effectsSection.getFogBlur().setValue(false);
         } else {
            this.effectsSection.getFogBlur().visibility(this::isBlurEnabled);
            this.effectsSection.getFogBlurDistance().visibility(() -> this.isBlurEnabled() && this.effectsSection.getFogBlur().getValue());
         }

         try (RenderProfiler$Scope renderProfiler$Scope = effectsProfiler.scope()) {
            try (RenderProfiler$Scope renderProfiler$Scope2 = preBlurProfiler.scope()) {
               Render2DEvent render2DEvent = new Render2DEvent();
               if (mc.currentScreen instanceof ClickGuiScreen clickGuiScreen) {
                  clickGuiScreen.onRender2D(render2DEvent);
               }

               MoonClient.getInstance().getEventBus().publish(render2DEvent);
            }

            GlStateManager.disableLighting();
            GlStateManager.RH();
            GlStateManager.disableDepth();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            if (this.isBlurEnabled()) {
               this.blurRenderer.renderLayer();
            } else {
               try (RenderProfiler$Scope renderProfiler$Scope3 = espProfiler.scope()) {
                  MoonClient.getInstance().getEventBus().publish(new PostBlurRenderEvent());
               }
            }

            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GlStateManager.disableDepth();
            if (this.isShadowEnabled()) {
               this.shadowRenderer.renderLayer();
            }

            GlStateManager.enableDepth();
         }
      }
   }

   @Subscribe(priority = Priority.LOWEST)
   public void onOverlayRenderPost(OverlayRenderEvent overlayRenderEvent) {
      if (overlayRenderEvent.getPhase() == OverlayRenderEvent.Phase.POST) {
         this.hudLayer.render();
      }
   }

   @Generated
   public EffectsSection getEffectsSection() {
      return this.effectsSection;
   }

   @Generated
   public BlurRenderer getBlurRenderer() {
      return this.blurRenderer;
   }

   @Generated
   public ShadowRenderer getShadowRenderer() {
      return this.shadowRenderer;
   }

   @Generated
   public HudLayer getHudLayer() {
      return this.hudLayer;
   }

   @Generated
   public Boolean getSecretFogging() {
      return this.secretFogging;
   }
}
