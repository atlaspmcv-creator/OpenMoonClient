public class StringArgumentBuilder extends CommandArgumentBuilder<StringArgument> {
   public StringArgumentBuilder() {
      this.argument = new StringArgument();
      this.argument.setType(String.class);
   }
}
