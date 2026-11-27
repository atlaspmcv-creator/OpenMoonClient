public class HideCommand extends Command {
   private final ModuleArgument cz = ModuleArgument.cs().U("module").V("The module you want to hide or unhide").cj().ck();

   public HideCommand(String text, String text2, String[] textArray) {
      super(text, text2, textArray);
   }

   @Override
   public CommandExecutionResult bS() {
      Module module = this.cz.ci();
      module.setHidden(!module.isHidden());
      MoonClient.getInstance()
         .getNotifications()
         .a(Notification.rK().ar("Hiding").as("Toggled the hiding state of the module " + module.name() + "!").a(NotificationType.SUCCESS).j(3000L).rT());
      return CommandExecutionResult.bY().d(true).cc();
   }
}
