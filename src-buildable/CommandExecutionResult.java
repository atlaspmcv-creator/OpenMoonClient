import lombok.Generated;

public class CommandExecutionResult {
   private boolean ca;
   private CommandArgument<?> cb;
   private String cc;

   @Generated
   CommandExecutionResult(boolean flag, CommandArgument<?> commandArgument, String text) {
      this.ca = flag;
      this.cb = commandArgument;
      this.cc = text;
   }

   @Generated
   public static CommandExecutionResult.a bY() {
      return new CommandExecutionResult.a();
   }

   @Generated
   public boolean bZ() {
      return this.ca;
   }

   @Generated
   public CommandArgument<?> ca() {
      return this.cb;
   }

   @Generated
   public String cb() {
      return this.cc;
   }

   @Generated
   public static class a {
      @Generated
      private boolean ca;
      @Generated
      private CommandArgument<?> cb;
      @Generated
      private String cc;

      @Generated
      a() {
      }

      @Generated
      public CommandExecutionResult.a d(boolean flag) {
         this.ca = flag;
         return this;
      }

      @Generated
      public CommandExecutionResult.a a(CommandArgument<?> commandArgument) {
         this.cb = commandArgument;
         return this;
      }

      @Generated
      public CommandExecutionResult.a P(String text) {
         this.cc = text;
         return this;
      }

      @Generated
      public CommandExecutionResult cc() {
         return new CommandExecutionResult(this.ca, this.cb, this.cc);
      }

      @Generated
      @Override
      public String toString() {
         return "CommandExecutionResult.CommandExecutionResultBuilder(success=" + this.ca + ", argument=" + this.cb + ", info=" + this.cc + ")";
      }
   }
}
