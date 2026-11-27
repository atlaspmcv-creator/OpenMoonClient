public class MessageArgument extends CommandArgument<String> {
   @Override
   public boolean parse(String text) {
      return false;
   }

   @Override
   public boolean parseAll(String[] textArray) {
      this.value = String.join(" ", textArray);
      return true;
   }

   @Override
   public String getUsage(String text) {
      return "[<message>]";
   }

   @Override
   public ArgumentSeparator getSeparator() {
      return ArgumentSeparator.SPACE;
   }

   @Override
   public boolean isGreedy() {
      return true;
   }

   public static MessageArgumentBuilder builder() {
      return new MessageArgumentBuilder();
   }
}
