import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import lombok.Generated;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.util.Tuple;
import org.lwjgl.input.e;
import org.lwjgl.opengl.g;

public class TargetHud extends Module {
   private static final ProfilerSection uZ = Profiler.av("Target HUD");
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
   private EffectsManager bg;
   private float nQ;
   private float nR;
   private boolean vg;
   private boolean dragging;

   public TargetHud(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe(priority = Priority.LOWEST)
   public void a(HudRenderEvent hudRenderEvent) {
      try (RenderProfiler$Scope renderProfiler$Scope = uZ.sr()) {
         this.eo();
         TargetHudRenderer targetHudRenderer = this.pa();
         Tuple tuple = this.iP();
         int value = (Integer)tuple.getFirst();
         int value2 = (Integer)tuple.getSecond();
         this.vg = this.a(value, value2, this.x.getValue(), this.y.getValue(), targetHudRenderer.width(), targetHudRenderer.height());
         if (!e.kU(0)) {
            this.dragging = false;
         }

         if ((this.vg || this.dragging) && e.kU(0) && mc.currentScreen instanceof GuiChat) {
            if (!this.dragging) {
               this.nQ = this.x.getValue() - value;
               this.nR = this.y.getValue() - value2;
               this.dragging = true;
            }

            this.x.setValue(value + this.nQ);
            this.y.setValue(value2 + this.nR);
            this.bg.pw().pJ();
         }

         targetHudRenderer.render();
      }
   }

   @Subscribe(priority = Priority.LOWEST)
   public void onEffectRender(EffectRenderEvent effectRenderEvent) {
      this.pa().E(effectRenderEvent.cG());
   }

   @Subscribe
   public void a(Render2DEvent render2DEvent) {
      this.pa().ry();
   }

   private TargetHudRenderer pa() {
      TargetHudRenderer targetHudRenderer = this.design.getValue().targetHud();
      targetHudRenderer.a(this);
      return targetHudRenderer;
   }

   private boolean a(int value, int value2, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      return value >= floatValue && value <= floatValue + floatValue3 && value2 >= floatValue2 && value2 <= floatValue2 + floatValue4;
   }

   private void eo() {
      this.bg = MoonClient.getInstance().getEffectsManager();
   }

   private Tuple<Integer, Integer> iP() {
      int value = e.aoW();
      int value2 = g.Ee() - e.aoX();
      float floatValue = ScaledResolutionManager.getScaledResolution().getScaleFactor();
      value = (int)(value / floatValue);
      value2 = (int)(value2 / floatValue);
      return new Tuple<>(value, value2);
   }

   @Generated
   public EnumSetting<TargetHud.Design> pb() {
      return this.design;
   }

   @Generated
   public BooleanSetting pc() {
      return this.syncWithModuleList;
   }

   @Generated
   public ColorSetting pd() {
      return this.moonColor;
   }

   @Generated
   public BooleanSetting pe() {
      return this.blurAnimation;
   }

   @Generated
   public FloatSetting ke() {
      return this.x;
   }

   @Generated
   public FloatSetting kf() {
      return this.y;
   }

   @Generated
   public EffectsManager aH() {
      return this.bg;
   }

   @Generated
   public float pf() {
      return this.nQ;
   }

   @Generated
   public float pg() {
      return this.nR;
   }

   @Generated
   public boolean ph() {
      return this.vg;
   }

   @Generated
   public boolean pi() {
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
