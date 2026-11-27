import lombok.Generated;

public class ClickGUI extends Module {
   private ClickGuiScreen clickGuiScreen = null;
   private final BooleanSetting postProcessing = BooleanSetting.builder("post-processing").defaultValue("Post processing", true).build();
   private final EnumSetting<ClickGUI.ModernAnimation> modernAnimation = EnumSetting.builder("modern-animation", ClickGUI.ModernAnimation.class)
      .defaultValue("Animation", ClickGUI.ModernAnimation.BLUR)
      .tooltip("This setting only applies on re-open")
      .build();
   private final BooleanSetting grayscale = BooleanSetting.builder("grayscale")
      .defaultValue("Grayscale Game", false)
      .tooltip("Turns the game behind the gui gray")
      .build();
   private final BooleanSetting blurGame = BooleanSetting.builder("blur-game")
      .defaultValue("Blur Game", false)
      .tooltip("Blurs the game behind the gui")
      .build();
   private final FloatSetting blurGameStrength = FloatSetting.builder("blur-game-strength")
      .range("Blur Strength", 4.0F, 1.0F, 8.0F, 0.5F)
      .visibility(this.blurGame::getValue)
      .build();
   private final FloatSetting scale = FloatSetting.builder("scale")
      .range("Scale", 1.0F, 0.5F, 2.0F, 0.1F)
      .tooltip("This setting only applies on re-open")
      .build();
   private final ButtonSetting resetLayout = ButtonSetting.builder("reset-layout")
      .displayName("Reset Panel Layout")
      .tooltip("Moves all panels back to their default position")
      .onChange((voidValue, voidValue2) -> {
         if (this.clickGuiScreen != null) {
            this.clickGuiScreen.resetLayout();
         }
      })
      .build();

   public ClickGUI(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Override
   public void onEnable() {
      if (this.clickGuiScreen == null) {
         this.clickGuiScreen = new ClickGuiScreen();
         this.clickGuiScreen.init();
      }

      minecraft.displayGuiScreen(this.clickGuiScreen);
      this.toggle();
   }

   public ColorSetting getAccentColor() {
      return Settings.getTheme().getAccent();
   }

   @Generated
   public ClickGUI setClickGuiScreen(ClickGuiScreen clickGuiScreen) {
      this.clickGuiScreen = clickGuiScreen;
      return this;
   }

   @Generated
   public ClickGuiScreen getClickGuiScreen() {
      return this.clickGuiScreen;
   }

   @Generated
   public BooleanSetting getPostProcessing() {
      return this.postProcessing;
   }

   @Generated
   public EnumSetting<ClickGUI.ModernAnimation> getModernAnimation() {
      return this.modernAnimation;
   }

   @Generated
   public BooleanSetting getGrayscale() {
      return this.grayscale;
   }

   @Generated
   public BooleanSetting getBlurGame() {
      return this.blurGame;
   }

   @Generated
   public FloatSetting getBlurGameStrength() {
      return this.blurGameStrength;
   }

   @Generated
   public FloatSetting getScale() {
      return this.scale;
   }

   @Generated
   public ButtonSetting getResetLayout() {
      return this.resetLayout;
   }

   public enum ModernAnimation implements DisplayNameProvider {
      SCALE("Scale"),
      BLUR("Blur");

      private final String displayName;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      ModernAnimation(String text) {
         this.displayName = text;
      }
   }
}
