public class ConfigArgumentBuilder extends CommandArgumentBuilder<ConfigArgument> {
   public ConfigArgumentBuilder() {
      this.cb = new ConfigArgument();
      this.cb.c(String.class);
   }
}
