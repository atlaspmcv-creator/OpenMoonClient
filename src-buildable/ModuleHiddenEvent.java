import lombok.Generated;

public class ModuleHiddenEvent extends Event {
   private final boolean hidden;
   private final boolean previousHidden;
   private final Module module;

   @Generated
   public ModuleHiddenEvent(boolean flag, boolean flag2, Module module2) {
      this.hidden = flag;
      this.previousHidden = flag2;
      this.module = module2;
   }

   @Generated
   public boolean isHidden() {
      return this.hidden;
   }

   @Generated
   public boolean wasHidden() {
      return this.previousHidden;
   }

   @Generated
   public Module module() {
      return this.module;
   }
}
