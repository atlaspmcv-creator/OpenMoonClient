public class HideCommand extends Command {
   private final ModuleArgument moduleArgument = ModuleArgument.builder().U("module").V("The module you want to hide or unhide").greedy().build();

   public HideCommand(String text, String text2, String[] textArray) {
      super(text, text2, textArray);
   }

   @Override
   public CommandExecutionResult execute() {
      Module module = this.moduleArgument.getValue();
      module.setHidden(!module.isHidden());
      MoonClient.getInstance()
         .getNotifications()
         .add(Notification.builder().title("Hiding").message("Toggled the hiding state of the module " + module.name() + "!").type(NotificationType.SUCCESS).duration(3000L).build());
      return CommandExecutionResult.builder().setSuccess(true).build();
   }
}
