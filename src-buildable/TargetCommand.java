import java.util.Map;

public class TargetCommand extends Command {
   private final EnumArgument<TargetCommand.a> actionArgument = EnumArgument.builder(TargetCommand.a.class)
      .U("action")
      .V("The action you want to execute, either add, remove a target or list all targets.")
      .greedy()
      .build();
   private final StringArgument nameArgument = StringArgument.builder()
      .U("name")
      .V("The name of the target you want to add or remove. (Required when adding or removing targets)")
      .build();

   public TargetCommand(String text, String text2, String[] textArray) {
      super(text, text2, textArray);
   }

   @Override
   public CommandExecutionResult execute() {
      TargetManager targetManager = MoonClient.getInstance().getTargetManager();
      String text = this.nameArgument.getValue();
      switch ((TargetCommand.a)this.actionArgument.getValue()) {
         case ADD:
            boolean flag = text != null;
            if (!flag) {
               MoonClient.getInstance()
                  .getNotifications()
                  .add(Notification.builder().title("Toggle").message("Make sure to provide a player name when adding a target!").type(NotificationType.ERROR).duration(3000L).build());
               return CommandExecutionResult.builder().setSuccess(true).build();
            }

            targetManager.add(text);
            MoonClient.getInstance()
               .getNotifications()
               .add(Notification.builder().title("Targets").message("The target " + text + " was added successfully!").type(NotificationType.SUCCESS).duration(3000L).build());
            break;
         case REMOVE:
            boolean flag2 = text != null;
            if (!flag2) {
               MoonClient.getInstance()
                  .getNotifications()
                  .add(Notification.builder().title("Toggle").message("Make sure to provide a player name when removing a target!").type(NotificationType.ERROR).duration(3000L).build());
               return CommandExecutionResult.builder().setSuccess(true).build();
            }

            targetManager.remove(text);
            ChatUtils.sendMessage("<aqua>The target " + text + " was removed successfully!");
            MoonClient.getInstance()
               .getNotifications()
               .add(Notification.builder().title("Targets").message("The target " + text + " was removed successfully!").type(NotificationType.SUCCESS).duration(3000L).build());
            break;
         case CLEAR:
            targetManager.getTargets().clear();
            MoonClient.getInstance()
               .getNotifications()
               .add(Notification.builder().title("Targets").message("Your targets were cleared successfully!").type(NotificationType.SUCCESS).duration(3000L).build());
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

      return CommandExecutionResult.builder().setSuccess(true).build();
   }

   @CommandAliases(value = {"add", "remove", "clear", "list"})
   public enum a {
      ADD,
      REMOVE,
      CLEAR,
      LIST;
   }
}
