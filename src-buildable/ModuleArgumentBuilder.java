public class ModuleArgumentBuilder extends CommandArgumentBuilder<ModuleArgument> {
   public ModuleArgumentBuilder() {
      this.cb = new ModuleArgument();
      this.cb.c(Module.class);
   }
}
