import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import lombok.Generated;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.util.Tuple;
import org.lwjgl.input.e;
import org.lwjgl.opengl.g;

public class TargetHud extends Module {
   private static final ProfilerSection profilerSection = Profiler.gpuSection("Target HUD");
   private final EnumSetting<TargetHud.Design> design = EnumSetting.builder("design", TargetHud.Design.class)
      .defaultValue("Design", TargetHud.Design.MOON)
      .build();
   private final BooleanSetting syncWithModuleList = BooleanSetting.builder("sync-with-module-list")
      .defaultValue("Sync with module-list", true)
      .visibility(() -> this.design.getValue() == TargetHud.Design.MOON)
      .build();
   private final ColorSetting moonColor = ColorSetting.builder("moon-color")
      .defaultValue("Color", java.awt.Color.RED.getRGB())
      .visibility(() -> this.design.getValue() == TargetHud.Design.MOON && !this.syncWithModuleList.getValue())
      .build();
   private final BooleanSetting blurAnimation = BooleanSetting.builder("blur-animation")
      .defaultValue("Blur Animation", false)
      .tooltip("Fades the target-hud in and out with the same blur as the click-gui")
      .build();
   private final FloatSetting x = FloatSetting.builder("ClientboundLocationPacket").range("X", 0.0F, 0.0F, 100000.0F, 1.0F).visibility(() -> false).build();
   private final FloatSetting y = FloatSetting.builder("ClientboundPitEventsPacket").range("Y", 0.0F, 0.0F, 100000.0F, 1.0F).visibility(() -> false).build();
   private EffectsManager effectsManager;
   private float dragOffsetX;
   private float dragOffsetY;
   private boolean hovered;
   private boolean dragging;

   public TargetHud(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe(priority = Priority.LOWEST)
   public void onHudRender(HudRenderEvent hudRenderEvent) {
      try (RenderProfiler$Scope renderProfiler$Scope = profilerSection.scope()) {
         this.ensureEffectsManager();
         TargetHudRenderer targetHudRenderer = this.getRenderer();
         Tuple tuple = this.getMousePosition();
         int value = (Integer)tuple.getFirst();
         int value2 = (Integer)tuple.getSecond();
         this.hovered = this.isMouseOver(value, value2, this.x.getValue(), this.y.getValue(), targetHudRenderer.width(), targetHudRenderer.height());
         if (!e.kU(0)) {
            this.dragging = false;
         }

         if ((this.hovered || this.dragging) && e.kU(0) && minecraft.currentScreen instanceof GuiChat) {
            if (!this.dragging) {
               this.dragOffsetX = this.x.getValue() - value;
               this.dragOffsetY = this.y.getValue() - value2;
               this.dragging = true;
            }

            this.x.setValue(value + this.dragOffsetX);
            this.y.setValue(value2 + this.dragOffsetY);
            this.effectsManager.getShadowRenderer().invalidate();
         }

         targetHudRenderer.render();
      }
   }

   @Subscribe(priority = Priority.LOWEST)
   public void onEffectRender(EffectRenderEvent effectRenderEvent) {
      this.getRenderer().E(effectRenderEvent.isDarkBackground());
   }

   @Subscribe
   public void onRender2D(Render2DEvent render2DEvent) {
      this.getRenderer().onRender2D();
   }

   private TargetHudRenderer getRenderer() {
      TargetHudRenderer targetHudRenderer = this.design.getValue().targetHud();
      targetHudRenderer.setTargetHud(this);
      return targetHudRenderer;
   }

   private boolean isMouseOver(int value, int value2, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      return value >= floatValue && value <= floatValue + floatValue3 && value2 >= floatValue2 && value2 <= floatValue2 + floatValue4;
   }

   private void ensureEffectsManager() {
      this.effectsManager = MoonClient.getInstance().getEffectsManager();
   }

   private Tuple<Integer, Integer> getMousePosition() {
      int value = e.aoW();
      int value2 = g.Ee() - e.aoX();
      float floatValue = ScaledResolutionManager.getScaledResolution().getScaleFactor();
      value = (int)(value / floatValue);
      value2 = (int)(value2 / floatValue);
      return new Tuple<>(value, value2);
   }

   @Generated
   public EnumSetting<TargetHud.Design> getDesignSetting() {
      return this.design;
   }

   @Generated
   public BooleanSetting getSyncWithModuleListSetting() {
      return this.syncWithModuleList;
   }

   @Generated
   public ColorSetting getMoonColorSetting() {
      return this.moonColor;
   }

   @Generated
   public BooleanSetting getBlurAnimationSetting() {
      return this.blurAnimation;
   }

   @Generated
   public FloatSetting getXSetting() {
      return this.x;
   }

   @Generated
   public FloatSetting getYSetting() {
      return this.y;
   }

   @Generated
   public EffectsManager getEffectsManager() {
      return this.effectsManager;
   }

   @Generated
   public float getDragOffsetX() {
      return this.dragOffsetX;
   }

   @Generated
   public float getDragOffsetY() {
      return this.dragOffsetY;
   }

   @Generated
   public boolean isHovered() {
      return this.hovered;
   }

   @Generated
   public boolean isDragging() {
      return this.dragging;
   }

   public enum Design implements DisplayNameProvider {
      MOON("Moon", new MoonTargetHudRenderer()),
      BASIC("Basic", new BasicTargetHudRenderer());

      private final String displayName;
      private final TargetHudRenderer targetHud;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      public TargetHudRenderer targetHud() {
         return this.targetHud;
      }

      @Generated
      Design(String text, TargetHudRenderer targetHudRenderer) {
         this.displayName = text;
         this.targetHud = targetHudRenderer;
      }
   }
}
