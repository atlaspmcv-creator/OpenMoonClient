import lombok.Generated;

public class CommandExecutionResult {
   private boolean success;
   private CommandArgument<?> argument;
   private String info;

   @Generated
   CommandExecutionResult(boolean flag, CommandArgument<?> commandArgument, String text) {
      this.success = flag;
      this.argument = commandArgument;
      this.info = text;
   }

   @Generated
   public static CommandExecutionResult.a builder() {
      return new CommandExecutionResult.a();
   }

   @Generated
   public boolean isSuccess() {
      return this.success;
   }

   @Generated
   public CommandArgument<?> getArgument() {
      return this.argument;
   }

   @Generated
   public String getInfo() {
      return this.info;
   }

   @Generated
   public static class a {
      @Generated
      private boolean success;
      @Generated
      private CommandArgument<?> argument;
      @Generated
      private String info;

      @Generated
      a() {
      }

      @Generated
      public CommandExecutionResult.a setSuccess(boolean flag) {
         this.success = flag;
         return this;
      }

      @Generated
      public CommandExecutionResult.a setArgument(CommandArgument<?> commandArgument) {
         this.argument = commandArgument;
         return this;
      }

      @Generated
      public CommandExecutionResult.a P(String text) {
         this.info = text;
         return this;
      }

      @Generated
      public CommandExecutionResult build() {
         return new CommandExecutionResult(this.success, this.argument, this.info);
      }

      @Generated
      @Override
      public String toString() {
         return "CommandExecutionResult.CommandExecutionResultBuilder(success=" + this.success + ", argument=" + this.argument + ", info=" + this.info + ")";
      }
   }
}
