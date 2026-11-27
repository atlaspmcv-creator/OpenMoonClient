public class StringArgument extends CommandArgument<String> {
   public static StringArgumentBuilder builder() {
      return new StringArgumentBuilder();
   }

   @Override
   public boolean parse(String text) {
      this.value = text;
      return true;
   }

   @Override
   public String getUsage(String text) {
      return "[<text>]";
   }

   @Override
   public ArgumentSeparator getSeparator() {
      return ArgumentSeparator.SPACE;
   }

   @Override
   public boolean isGreedy() {
      return false;
   }
}
