import lombok.Generated;

public class ModuleToggleEvent extends Event {
   private final boolean enabled;
   private final Module module;

   @Generated
   public ModuleToggleEvent(boolean flag, Module module2) {
      this.enabled = flag;
      this.module = module2;
   }

   @Generated
   public boolean isEnabled() {
      return this.enabled;
   }

   @Generated
   public Module module() {
      return this.module;
   }
}
