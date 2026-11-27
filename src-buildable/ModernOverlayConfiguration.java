import java.util.List;
import java.util.function.Supplier;
import lombok.Generated;

public class ModernOverlayConfiguration {
   private final String titleText;
   private final String descriptionText;
   private final Supplier<Float> x;
   private final Supplier<Float> y;
   private final ClickGuiScreen clickGuiScreen;
   private final ModernOverlayContent content;
   private final List<ModernOverlayButton> buttons;

   @Generated
   ModernOverlayConfiguration(
      String text, String text2, Supplier<Float> supplier, Supplier<Float> supplier2, ClickGuiScreen clickGuiScreen, ModernOverlayContent modernOverlayContent, List<ModernOverlayButton> list
   ) {
      this.titleText = text;
      this.descriptionText = text2;
      this.x = supplier;
      this.y = supplier2;
      this.clickGuiScreen = clickGuiScreen;
      this.content = modernOverlayContent;
      this.buttons = list;
   }

   @Generated
   public static ModernOverlayConfiguration.ModernOverlayConfigurationBuilder builder() {
      return new ModernOverlayConfiguration.ModernOverlayConfigurationBuilder();
   }

   @Generated
   public String title() {
      return this.titleText;
   }

   @Generated
   public String description() {
      return this.descriptionText;
   }

   @Generated
   public Supplier<Float> x() {
      return this.x;
   }

   @Generated
   public Supplier<Float> y() {
      return this.y;
   }

   @Generated
   public ClickGuiScreen clickGuiScreen() {
      return this.clickGuiScreen;
   }

   @Generated
   public ModernOverlayContent content() {
      return this.content;
   }

   @Generated
   public List<ModernOverlayButton> buttons() {
      return this.buttons;
   }

   @Generated
   public static class ModernOverlayConfigurationBuilder {
      @Generated
      private String title;
      @Generated
      private String description;
      @Generated
      private Supplier<Float> x;
      @Generated
      private Supplier<Float> y;
      @Generated
      private ClickGuiScreen clickGuiScreen;
      @Generated
      private ModernOverlayContent content;
      @Generated
      private List<ModernOverlayButton> buttons;

      @Generated
      ModernOverlayConfigurationBuilder() {
      }

      @Generated
      public ModernOverlayConfiguration.ModernOverlayConfigurationBuilder setTitle(String text) {
         this.title = text;
         return this;
      }

      @Generated
      public ModernOverlayConfiguration.ModernOverlayConfigurationBuilder setDescription(String text) {
         this.description = text;
         return this;
      }

      @Generated
      public ModernOverlayConfiguration.ModernOverlayConfigurationBuilder setX(Supplier<Float> supplier) {
         this.x = supplier;
         return this;
      }

      @Generated
      public ModernOverlayConfiguration.ModernOverlayConfigurationBuilder setY(Supplier<Float> supplier) {
         this.y = supplier;
         return this;
      }

      @Generated
      public ModernOverlayConfiguration.ModernOverlayConfigurationBuilder setClickGuiScreen(ClickGuiScreen clickGuiScreen) {
         this.clickGuiScreen = clickGuiScreen;
         return this;
      }

      @Generated
      public ModernOverlayConfiguration.ModernOverlayConfigurationBuilder setContent(ModernOverlayContent modernOverlayContent) {
         this.content = modernOverlayContent;
         return this;
      }

      @Generated
      public ModernOverlayConfiguration.ModernOverlayConfigurationBuilder setButtons(List<ModernOverlayButton> list) {
         this.buttons = list;
         return this;
      }

      @Generated
      public ModernOverlayConfiguration CA() {
         return new ModernOverlayConfiguration(this.title, this.description, this.x, this.y, this.clickGuiScreen, this.content, this.buttons);
      }

      @Generated
      @Override
      public String toString() {
         return "ModernOverlayConfiguration.ModernOverlayConfigurationBuilder(title="
            + this.title
            + ", description="
            + this.description
            + ", x="
            + this.x
            + ", y="
            + this.y
            + ", clickGuiScreen="
            + this.clickGuiScreen
            + ", content="
            + this.content
            + ", buttons="
            + this.buttons
            + ")";
      }
   }
}
