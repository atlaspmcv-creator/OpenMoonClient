import java.util.Map;

public class TargetCommand extends Command {
   private final EnumArgument<TargetCommand.a> cF = EnumArgument.d(TargetCommand.a.class)
      .U("action")
      .V("The action you want to execute, either add, remove a target or list all targets.")
      .cj()
      .ck();
   private final StringArgument cG = StringArgument.ct()
      .U("name")
      .V("The name of the target you want to add or remove. (Required when adding or removing targets)")
      .ck();

   public TargetCommand(String text, String text2, String[] textArray) {
      super(text, text2, textArray);
   }

   @Override
   public CommandExecutionResult bS() {
      TargetManager targetManager = MoonClient.getInstance().getTargetManager();
      String text = this.cG.ci();
      switch ((TargetCommand.a)this.cF.ci()) {
         case ADD:
            boolean flag = text != null;
            if (!flag) {
               MoonClient.getInstance()
                  .getNotifications()
                  .a(Notification.rK().ar("Toggle").as("Make sure to provide a player name when adding a target!").a(NotificationType.ERROR).j(3000L).rT());
               return CommandExecutionResult.bY().d(true).cc();
            }

            targetManager.add(text);
            MoonClient.getInstance()
               .getNotifications()
               .a(Notification.rK().ar("Targets").as("The target " + text + " was added successfully!").a(NotificationType.SUCCESS).j(3000L).rT());
            break;
         case REMOVE:
            boolean flag2 = text != null;
            if (!flag2) {
               MoonClient.getInstance()
                  .getNotifications()
                  .a(Notification.rK().ar("Toggle").as("Make sure to provide a player name when removing a target!").a(NotificationType.ERROR).j(3000L).rT());
               return CommandExecutionResult.bY().d(true).cc();
            }

            targetManager.remove(text);
            ChatUtils.sendMessage("<aqua>The target " + text + " was removed successfully!");
            MoonClient.getInstance()
               .getNotifications()
               .a(Notification.rK().ar("Targets").as("The target " + text + " was removed successfully!").a(NotificationType.SUCCESS).j(3000L).rT());
            break;
         case CLEAR:
            targetManager.getTargets().clear();
            MoonClient.getInstance()
               .getNotifications()
               .a(Notification.rK().ar("Targets").as("Your targets were cleared successfully!").a(NotificationType.SUCCESS).j(3000L).rT());
            break;
         case LIST:
            StringBuilder stringBuilder = new StringBuilder();
            Map map = targetManager.getTargets();
            stringBuilder.append("<aqua>Targets <gray>(").append(map.size()).append("):");

            for (Target target : (Iterable<Target>)map.values()) {
               stringBuilder.append("\n <gray>- <aqua>").append(target.name());
            }

            ChatUtils.sendMessage(stringBuilder.toString());
      }

      return CommandExecutionResult.bY().d(true).cc();
   }

   @CommandAliases(value = {"add", "remove", "clear", "list"})
   public enum a {
      ADD,
      REMOVE,
      CLEAR,
      LIST;
   }
}
