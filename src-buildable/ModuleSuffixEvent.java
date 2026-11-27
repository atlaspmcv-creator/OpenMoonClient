import lombok.Generated;

public class ModuleSuffixEvent extends Event {
   private final String suffix;
   private final Module module;

   @Generated
   public ModuleSuffixEvent(String text, Module module2) {
      this.suffix = text;
      this.module = module2;
   }
}
