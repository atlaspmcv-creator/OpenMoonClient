import lombok.Generated;

public class ModuleListEvent extends Event {
   private final ModuleCategory category;
   private final boolean enabled;

   @Generated
   public ModuleListEvent(ModuleCategory moduleCategory, boolean flag) {
      this.category = moduleCategory;
      this.enabled = flag;
   }

   @Generated
   public ModuleCategory getCategory() {
      return this.category;
   }

   @Generated
   public boolean isEnabled() {
      return this.enabled;
   }
}
