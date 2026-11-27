public class ModuleArgumentBuilder extends CommandArgumentBuilder<ModuleArgument> {
   public ModuleArgumentBuilder() {
      this.argument = new ModuleArgument();
      this.argument.setType(Module.class);
   }
}
