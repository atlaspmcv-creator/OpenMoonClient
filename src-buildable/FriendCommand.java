import java.util.Map;
import java.util.Objects;

public class FriendCommand extends Command {
   private final EnumArgument<FriendCommand.a> action = EnumArgument.builder(FriendCommand.a.class)
      .U("action")
      .V("The action you want to execute, either add, remove a friend or list all friends.")
      .greedy()
      .build();
   private final StringArgument name = StringArgument.builder()
      .U("name")
      .V("The name of the friend you want to add or remove. (Required when adding or removing friends)")
      .build();
   private final StringArgument alias = StringArgument.builder().U("alias").V("The alias of the friend you want to add. (Optional)").build();

   public FriendCommand(String text, String text2, String[] textArray) {
      super(text, text2, textArray);
   }

   @Override
   public CommandExecutionResult execute() {
      FriendManager friendManager = MoonClient.getInstance().getFriendManager();
      String text = this.name.getValue();
      String text2 = Objects.requireNonNullElse(this.alias.getValue(), "");
      switch ((FriendCommand.a)this.action.getValue()) {
         case ADD:
            boolean flag = text != null;
            if (!flag) {
               MoonClient.getInstance()
                  .getNotifications()
                  .add(Notification.builder().title("Friends").message("Make sure to provide a player name when adding a friend!").type(NotificationType.ERROR).duration(3000L).build());
               return CommandExecutionResult.builder().setSuccess(true).build();
            }

            friendManager.add(text, text2);
            MoonClient.getInstance()
               .getNotifications()
               .add(Notification.builder().title("Friends").message("The friend " + text + " was added successfully!").type(NotificationType.SUCCESS).duration(3000L).build());
            break;
         case REMOVE:
            boolean flag2 = text != null;
            if (!flag2) {
               MoonClient.getInstance()
                  .getNotifications()
                  .add(Notification.builder().title("Friends").message("Make sure to provide a player name when removing a friend!").type(NotificationType.ERROR).duration(3000L).build());
               return CommandExecutionResult.builder().setSuccess(true).build();
            }

            friendManager.remove(text);
            MoonClient.getInstance()
               .getNotifications()
               .add(Notification.builder().title("Friends").message("The friend " + text + " was removed successfully!").type(NotificationType.SUCCESS).duration(3000L).build());
            break;
         case CLEAR:
            friendManager.getFriends().clear();
            MoonClient.getInstance()
               .getNotifications()
               .add(Notification.builder().title("Friends").message("Your friends were cleared successfully!").type(NotificationType.SUCCESS).duration(3000L).build());
            break;
         case LIST:
            StringBuilder stringBuilder = new StringBuilder();
            Map map = friendManager.getFriends();
            stringBuilder.append("<aqua>Friends <gray>(").append(map.size()).append("):");

            for (Friend friend : (Iterable<Friend>)map.values()) {
               stringBuilder.append("\n <gray>- <aqua>").append(friend.name());
               if (!friend.getAlias().isEmpty()) {
                  stringBuilder.append(" <gray>(").append(friend.getAlias()).append(")");
               }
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
