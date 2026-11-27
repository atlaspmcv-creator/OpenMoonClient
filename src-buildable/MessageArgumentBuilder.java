public class MessageArgumentBuilder extends CommandArgumentBuilder<MessageArgument> {
   public MessageArgumentBuilder() {
      this.cb = new MessageArgument();
      this.cb.c(String.class);
   }
}
