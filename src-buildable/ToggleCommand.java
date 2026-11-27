public class ToggleCommand extends Command {
   private final ModuleArgument moduleArgument = ModuleArgument.builder().U("module").V("The module you want to toggle").greedy().build();

   public ToggleCommand(String text, String text2, String[] textArray) {
      super(text, text2, textArray);
   }

   @Override
   public CommandExecutionResult execute() {
      this.moduleArgument.getValue().toggle();
      MoonClient.getInstance()
         .getNotifications()
         .add(Notification.builder().title("Toggle").message("Toggled the module " + this.moduleArgument.getValue().name() + "!").type(NotificationType.SUCCESS).duration(3000L).build());
      return CommandExecutionResult.builder().setSuccess(true).build();
   }
}
