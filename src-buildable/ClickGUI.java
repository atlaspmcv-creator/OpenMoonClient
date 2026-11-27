import lombok.Generated;

public class ClickGUI extends Module {
   private ClickGuiScreen qn = null;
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
         if (this.qn != null) {
            this.qn.zV();
         }
      })
      .build();

   public ClickGUI(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Override
   public void onEnable() {
      if (this.qn == null) {
         this.qn = new ClickGuiScreen();
         this.qn.init();
      }

      mc.displayGuiScreen(this.qn);
      this.toggle();
   }

   public ColorSetting kK() {
      return Settings.zm().zL();
   }

   @Generated
   public ClickGUI a(ClickGuiScreen clickGuiScreen) {
      this.qn = clickGuiScreen;
      return this;
   }

   @Generated
   public ClickGuiScreen kL() {
      return this.qn;
   }

   @Generated
   public BooleanSetting kM() {
      return this.postProcessing;
   }

   @Generated
   public EnumSetting<ClickGUI.ModernAnimation> kN() {
      return this.modernAnimation;
   }

   @Generated
   public BooleanSetting kO() {
      return this.grayscale;
   }

   @Generated
   public BooleanSetting kP() {
      return this.blurGame;
   }

   @Generated
   public FloatSetting kQ() {
      return this.blurGameStrength;
   }

   @Generated
   public FloatSetting kg() {
      return this.scale;
   }

   @Generated
   public ButtonSetting kR() {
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
