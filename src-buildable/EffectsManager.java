import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;

public class EffectsManager {
   private static final Minecraft vM = Minecraft.getMinecraft();
   private static final ProfilerSection vN = Profiler.av("Effects");
   private static final ProfilerSection vO = Profiler.au("Pre-blur hooks");
   private static final ProfilerSection vP = Profiler.av("ESP");
   private final EffectsSection vQ;
   private final BlurRenderer vR;
   private final ShadowRenderer vS;
   private final HudLayer vT;
   private Boolean vU = null;

   public EffectsManager(EffectsSection effectsSection) {
      this.vQ = effectsSection;
      this.vR = new BlurRenderer(effectsSection.zv().getValue(), effectsSection.zw().getValue());
      this.vS = new ShadowRenderer(effectsSection.zA().getValue());
      this.vS.z(effectsSection.zB().getValue());
      this.vT = new HudLayer(effectsSection);
   }

   public boolean pr() {
      return this.vQ.zu().getValue();
   }

   public boolean ps() {
      return this.vQ.zz().getValue();
   }

   public void pt() {
      this.vR.y(true);
      this.vS.pJ();
      this.vT.pt();
   }

   @Subscribe(priority = Priority.HIGH)
   public void b(TickEvent tickEvent) {
      if (tickEvent.getPhase() == TickEvent.a.PRE) {
         this.vS.pJ();
      }
   }

   @Subscribe
   public void a(BlurRenderEvent blurRenderEvent) {
      if (this.pr()) {
         this.vR.pl();
      }
   }

   @Subscribe(priority = Priority.HIGH)
   public void b(OverlayRenderEvent overlayRenderEvent) {
      if (overlayRenderEvent.dE() == OverlayRenderEvent.Phase.PRE) {
         if (this.vU == null) {
            this.vU = System.getProperty("UltraSecretFogging") != null;
         }

         if (!this.vU) {
            this.vQ.zx().setValue(false);
         } else {
            this.vQ.zx().visibility(this::pr);
            this.vQ.zy().visibility(() -> this.pr() && this.vQ.zx().getValue());
         }

         try (RenderProfiler$Scope renderProfiler$Scope = vN.sr()) {
            try (RenderProfiler$Scope renderProfiler$Scope2 = vO.sr()) {
               Render2DEvent render2DEvent = new Render2DEvent();
               if (vM.currentScreen instanceof ClickGuiScreen clickGuiScreen) {
                  clickGuiScreen.c(render2DEvent);
               }

               MoonClient.getInstance().getEventBus().publish(render2DEvent);
            }

            GlStateManager.disableLighting();
            GlStateManager.RH();
            GlStateManager.disableDepth();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            if (this.pr()) {
               this.vR.pn();
            } else {
               try (RenderProfiler$Scope renderProfiler$Scope3 = vP.sr()) {
                  MoonClient.getInstance().getEventBus().publish(new PostBlurRenderEvent());
               }
            }

            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GlStateManager.disableDepth();
            if (this.ps()) {
               this.vS.pn();
            }

            GlStateManager.enableDepth();
         }
      }
   }

   @Subscribe(priority = Priority.LOWEST)
   public void d(OverlayRenderEvent overlayRenderEvent) {
      if (overlayRenderEvent.dE() == OverlayRenderEvent.Phase.POST) {
         this.vT.render();
      }
   }

   @Generated
   public EffectsSection pu() {
      return this.vQ;
   }

   @Generated
   public BlurRenderer pv() {
      return this.vR;
   }

   @Generated
   public ShadowRenderer pw() {
      return this.vS;
   }

   @Generated
   public HudLayer px() {
      return this.vT;
   }

   @Generated
   public Boolean py() {
      return this.vU;
   }
}
