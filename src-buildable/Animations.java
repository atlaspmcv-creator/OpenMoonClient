import lombok.Generated;

public class Animations extends Module {
   private final EnumSetting<Animations.Mode> mode = EnumSetting.builder("mode", Animations.Mode.class).defaultValue("Mode", Animations.Mode.V1_7).build();
   private final BooleanSetting slowAnimationDown = BooleanSetting.builder("slow-animation-down").defaultValue("Slow animation down", true).build();
   private final IntegerSetting slowDownStrength = IntegerSetting.builder("slow-down-strength")
      .range("Slow down strength", 5, 1, 15, 1)
      .visibility(this.slowAnimationDown::getValue)
      .build();
   private final BooleanSetting alwaysTranslate = BooleanSetting.builder("always-translate").defaultValue("Always translate", false).build();
   private final FloatSetting xPos = FloatSetting.builder("x-pos").range("X Position", 0.0F, -1.5F, 1.0F, 0.025F).build();
   private final FloatSetting yPos = FloatSetting.builder("y-pos").range("Y Position", 0.0F, -0.5F, 1.0F, 0.025F).build();
   private final FloatSetting scale = FloatSetting.builder("scale").range("Scale", 1.0F, 0.1F, 3.0F, 0.025F).build();

   public Animations(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Generated
   public EnumSetting<Animations.Mode> getMode() {
      return this.mode;
   }

   @Generated
   public BooleanSetting getSlowAnimationDown() {
      return this.slowAnimationDown;
   }

   @Generated
   public IntegerSetting getSlowDownStrength() {
      return this.slowDownStrength;
   }

   @Generated
   public BooleanSetting getAlwaysTranslate() {
      return this.alwaysTranslate;
   }

   @Generated
   public FloatSetting getXPos() {
      return this.xPos;
   }

   @Generated
   public FloatSetting getYPos() {
      return this.yPos;
   }

   @Generated
   public FloatSetting getScale() {
      return this.scale;
   }

   public enum Mode implements DisplayNameProvider {
      V1_8("1.8"),
      V1_7("1.7"),
      SLIDE("Slide"),
      XIV("XIV"),
      EXHIBITION("Exhibition"),
      OLD_EXHIBITION("Old Exhibition"),
      WINGY("Wingy");

      private final String name;

      @Override
      public String displayName() {
         return this.name;
      }

      @Generated
      Mode(String text) {
         this.name = text;
      }
   }
}
