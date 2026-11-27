public class CommandArgumentBuilder<T extends CommandArgument<?>> {
   protected T cb;

   public CommandArgumentBuilder<T> U(String text) {
      this.cb.S(text);
      return this;
   }

   public CommandArgumentBuilder<T> V(String text) {
      this.cb.T(text);
      return this;
   }

   public CommandArgumentBuilder<T> cj() {
      this.cb.e(true);
      return this;
   }

   public T ck() {
      return this.cb;
   }
}
