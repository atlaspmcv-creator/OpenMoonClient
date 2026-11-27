public class StringArgumentBuilder extends CommandArgumentBuilder<StringArgument> {
   public StringArgumentBuilder() {
      this.cb = new StringArgument();
      this.cb.c(String.class);
   }
}
