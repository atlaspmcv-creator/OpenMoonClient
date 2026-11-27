public class ToggleCommand extends Command {
   private final ModuleArgument cH = ModuleArgument.cs().U("module").V("The module you want to toggle").cj().ck();

   public ToggleCommand(String text, String text2, String[] textArray) {
      super(text, text2, textArray);
   }

   @Override
   public CommandExecutionResult bS() {
      this.cH.ci().toggle();
      MoonClient.getInstance()
         .getNotifications()
         .a(Notification.rK().ar("Toggle").as("Toggled the module " + this.cH.ci().name() + "!").a(NotificationType.SUCCESS).j(3000L).rT());
      return CommandExecutionResult.bY().d(true).cc();
   }
}
