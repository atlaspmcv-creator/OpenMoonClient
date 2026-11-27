public class ConfigArgumentBuilder extends CommandArgumentBuilder<ConfigArgument> {
   public ConfigArgumentBuilder() {
      this.argument = new ConfigArgument();
      this.argument.setType(String.class);
   }
}
