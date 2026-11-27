public class MessageArgumentBuilder extends CommandArgumentBuilder<MessageArgument> {
   public MessageArgumentBuilder() {
      this.argument = new MessageArgument();
      this.argument.setType(String.class);
   }
}
