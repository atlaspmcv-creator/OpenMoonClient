import java.util.List;
import java.util.function.Supplier;
import lombok.Generated;

public class ModernOverlayConfiguration {
   private final String Xg;
   private final String Xh;
   private final Supplier<Float> Xi;
   private final Supplier<Float> Xj;
   private final ClickGuiScreen Xk;
   private final ModernOverlayContent Xl;
   private final List<ModernOverlayButton> Xm;

   @Generated
   ModernOverlayConfiguration(
      String text, String text2, Supplier<Float> supplier, Supplier<Float> supplier2, ClickGuiScreen clickGuiScreen, ModernOverlayContent modernOverlayContent, List<ModernOverlayButton> list
   ) {
      this.Xg = text;
      this.Xh = text2;
      this.Xi = supplier;
      this.Xj = supplier2;
      this.Xk = clickGuiScreen;
      this.Xl = modernOverlayContent;
      this.Xm = list;
   }

   @Generated
   public static ModernOverlayConfiguration.ModernOverlayConfigurationBuilder Cu() {
      return new ModernOverlayConfiguration.ModernOverlayConfigurationBuilder();
   }

   @Generated
   public String title() {
      return this.Xg;
   }

   @Generated
   public String bV() {
      return this.Xh;
   }

   @Generated
   public Supplier<Float> Cv() {
      return this.Xi;
   }

   @Generated
   public Supplier<Float> Cw() {
      return this.Xj;
   }

   @Generated
   public ClickGuiScreen Cx() {
      return this.Xk;
   }

   @Generated
   public ModernOverlayContent Cy() {
      return this.Xl;
   }

   @Generated
   public List<ModernOverlayButton> Cz() {
      return this.Xm;
   }

   @Generated
   public static class ModernOverlayConfigurationBuilder {
      @Generated
      private String title;
      @Generated
      private String description;
      @Generated
      private Supplier<Float> Xi;
      @Generated
      private Supplier<Float> Xj;
      @Generated
      private ClickGuiScreen Xk;
      @Generated
      private ModernOverlayContent Xl;
      @Generated
      private List<ModernOverlayButton> Xm;

      @Generated
      ModernOverlayConfigurationBuilder() {
      }

      @Generated
      public ModernOverlayConfiguration.ModernOverlayConfigurationBuilder bV(String text) {
         this.title = text;
         return this;
      }

      @Generated
      public ModernOverlayConfiguration.ModernOverlayConfigurationBuilder bW(String text) {
         this.description = text;
         return this;
      }

      @Generated
      public ModernOverlayConfiguration.ModernOverlayConfigurationBuilder q(Supplier<Float> supplier) {
         this.Xi = supplier;
         return this;
      }

      @Generated
      public ModernOverlayConfiguration.ModernOverlayConfigurationBuilder r(Supplier<Float> supplier) {
         this.Xj = supplier;
         return this;
      }

      @Generated
      public ModernOverlayConfiguration.ModernOverlayConfigurationBuilder b(ClickGuiScreen clickGuiScreen) {
         this.Xk = clickGuiScreen;
         return this;
      }

      @Generated
      public ModernOverlayConfiguration.ModernOverlayConfigurationBuilder a(ModernOverlayContent modernOverlayContent) {
         this.Xl = modernOverlayContent;
         return this;
      }

      @Generated
      public ModernOverlayConfiguration.ModernOverlayConfigurationBuilder j(List<ModernOverlayButton> list) {
         this.Xm = list;
         return this;
      }

      @Generated
      public ModernOverlayConfiguration CA() {
         return new ModernOverlayConfiguration(this.title, this.description, this.Xi, this.Xj, this.Xk, this.Xl, this.Xm);
      }

      @Generated
      @Override
      public String toString() {
         return "ModernOverlayConfiguration.ModernOverlayConfigurationBuilder(title="
            + this.title
            + ", description="
            + this.description
            + ", x="
            + this.Xi
            + ", y="
            + this.Xj
            + ", clickGuiScreen="
            + this.Xk
            + ", content="
            + this.Xl
            + ", buttons="
            + this.Xm
            + ")";
      }
   }
}
