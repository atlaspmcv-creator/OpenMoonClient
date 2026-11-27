import java.util.function.Consumer;
import lombok.Generated;

public class EffectsSection extends SettingsSection {
   public static final int PB = 3;
   public static final int PC = 3;
   public static final float PD = 12.0F;
   private final BooleanSetting blur = BooleanSetting.builder("blur")
      .defaultValue("Blur", true)
      .tooltip("Blurs the background behind HUD elements and menus")
      .onChange((booleanValue, booleanValue2) -> withEffectsManager(EffectsManager::invalidate))
      .build();
   private final IntegerSetting blurIterations = IntegerSetting.builder("blur-iterations")
      .range("Blur Iterations", 3, 1, 5, 1)
      .visibility(this.blur::getValue)
      .onChange((integerValue, integerValue2) -> withEffectsManager(effectsManager -> effectsManager.getBlurRenderer().A(integerValue2)))
      .build();
   private final IntegerSetting blurOffset = IntegerSetting.builder("blur-offset")
      .range("Blur Offset", 3, 0, 10, 1)
      .visibility(this.blur::getValue)
      .onChange((integerValue, integerValue2) -> withEffectsManager(effectsManager -> effectsManager.getBlurRenderer().B(integerValue2)))
      .build();
   private final BooleanSetting fogBlur = BooleanSetting.builder("fog-blur").defaultValue("Blur fog", false).visibility(() -> false).build();
   private final FloatSetting fogBlurDistance = FloatSetting.builder("fog-blur-distance")
      .range("Fog distance", 0.75F, 0.0F, 1.0F, 0.01F)
      .visibility(() -> false)
      .build();
   private final BooleanSetting shadow = BooleanSetting.builder("shadow")
      .defaultValue("Shadow", true)
      .tooltip("Draws a soft drop shadow below HUD elements and menus")
      .onChange((booleanValue, booleanValue2) -> withEffectsManager(EffectsManager::invalidate))
      .build();
   private final FloatSetting shadowRadius = FloatSetting.builder("shadow-radius")
      .range("Shadow Radius", 12.0F, 2.0F, 64.0F, 1.0F)
      .visibility(this.shadow::getValue)
      .onChange((floatValue, floatValue2) -> withEffectsManager(effectsManager -> effectsManager.getShadowRenderer().y(floatValue2)))
      .build();
   private final FloatSetting shadowStrength = FloatSetting.builder("shadow-alpha")
      .range("Shadow Strength", 1.0F, 0.1F, 4.0F, 0.05F)
      .tooltip("Values above 1 make the shadow denser and spread it further")
      .visibility(this.shadow::getValue)
      .onChange((floatValue, floatValue2) -> withEffectsManager(effectsManager -> effectsManager.getShadowRenderer().z(floatValue2)))
      .build();
   private final BooleanSetting hudLayer = BooleanSetting.builder("hud-layer")
      .defaultValue("Refresh Rate HUD", true)
      .tooltip("Redraws HUD elements at your monitor's refresh rate and reuses them between frames")
      .onChange((booleanValue, booleanValue2) -> withEffectsManager(EffectsManager::invalidate))
      .build();
   private final BooleanSetting notificationBlurAnimation = BooleanSetting.builder("notification-blur-animation")
      .defaultValue("Blur Animation", false)
      .tooltip("Fades notifications in and out with the same blur as the click-gui")
      .build();

   public EffectsSection() {
      super("effects", "Effects", "Post processing used by the HUD and menus", "\ue3a5");
   }

   @Override
   public void init() {
      super.init();
      this.setHeading(this.blur, "Blur");
      this.setHeading(this.shadow, "Shadow");
      this.setHeading(this.hudLayer, "HUD");
      this.setHeading(this.notificationBlurAnimation, "Notifications");
   }

   private static void withEffectsManager(Consumer<EffectsManager> consumer) {
      EffectsManager effectsManager = MoonClient.getInstance().getEffectsManager();
      if (effectsManager != null) {
         consumer.accept(effectsManager);
      }
   }

   @Generated
   public BooleanSetting getBlur() {
      return this.blur;
   }

   @Generated
   public IntegerSetting getBlurIterations() {
      return this.blurIterations;
   }

   @Generated
   public IntegerSetting getBlurOffset() {
      return this.blurOffset;
   }

   @Generated
   public BooleanSetting getFogBlur() {
      return this.fogBlur;
   }

   @Generated
   public FloatSetting getFogBlurDistance() {
      return this.fogBlurDistance;
   }

   @Generated
   public BooleanSetting getShadow() {
      return this.shadow;
   }

   @Generated
   public FloatSetting getShadowRadius() {
      return this.shadowRadius;
   }

   @Generated
   public FloatSetting getShadowStrength() {
      return this.shadowStrength;
   }

   @Generated
   public BooleanSetting getHudLayer() {
      return this.hudLayer;
   }

   @Generated
   public BooleanSetting getNotificationBlurAnimation() {
      return this.notificationBlurAnimation;
   }
}
