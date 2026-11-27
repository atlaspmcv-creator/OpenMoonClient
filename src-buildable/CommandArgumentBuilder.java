public class CommandArgumentBuilder<T extends CommandArgument<?>> {
   protected T argument;

   public CommandArgumentBuilder<T> U(String text) {
      this.argument.S(text);
      return this;
   }

   public CommandArgumentBuilder<T> V(String text) {
      this.argument.T(text);
      return this;
   }

   public CommandArgumentBuilder<T> greedy() {
      this.argument.setRequired(true);
      return this;
   }

   public T build() {
      return this.argument;
   }
}
