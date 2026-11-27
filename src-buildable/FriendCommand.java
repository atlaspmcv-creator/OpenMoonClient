import java.util.Map;
import java.util.Objects;

public class FriendCommand extends Command {
   private final EnumArgument<FriendCommand.a> cw = EnumArgument.d(FriendCommand.a.class)
      .U("action")
      .V("The action you want to execute, either add, remove a friend or list all friends.")
      .cj()
      .ck();
   private final StringArgument cx = StringArgument.ct()
      .U("name")
      .V("The name of the friend you want to add or remove. (Required when adding or removing friends)")
      .ck();
   private final StringArgument cy = StringArgument.ct().U("alias").V("The alias of the friend you want to add. (Optional)").ck();

   public FriendCommand(String text, String text2, String[] textArray) {
      super(text, text2, textArray);
   }

   @Override
   public CommandExecutionResult bS() {
      FriendManager friendManager = MoonClient.getInstance().getFriendManager();
      String text = this.cx.ci();
      String text2 = Objects.requireNonNullElse(this.cy.ci(), "");
      switch ((FriendCommand.a)this.cw.ci()) {
         case ADD:
            boolean flag = text != null;
            if (!flag) {
               MoonClient.getInstance()
                  .getNotifications()
                  .a(Notification.rK().ar("Friends").as("Make sure to provide a player name when adding a friend!").a(NotificationType.ERROR).j(3000L).rT());
               return CommandExecutionResult.bY().d(true).cc();
            }

            friendManager.add(text, text2);
            MoonClient.getInstance()
               .getNotifications()
               .a(Notification.rK().ar("Friends").as("The friend " + text + " was added successfully!").a(NotificationType.SUCCESS).j(3000L).rT());
            break;
         case REMOVE:
            boolean flag2 = text != null;
            if (!flag2) {
               MoonClient.getInstance()
                  .getNotifications()
                  .a(Notification.rK().ar("Friends").as("Make sure to provide a player name when removing a friend!").a(NotificationType.ERROR).j(3000L).rT());
               return CommandExecutionResult.bY().d(true).cc();
            }

            friendManager.remove(text);
            MoonClient.getInstance()
               .getNotifications()
               .a(Notification.rK().ar("Friends").as("The friend " + text + " was removed successfully!").a(NotificationType.SUCCESS).j(3000L).rT());
            break;
         case CLEAR:
            friendManager.getFriends().clear();
            MoonClient.getInstance()
               .getNotifications()
               .a(Notification.rK().ar("Friends").as("Your friends were cleared successfully!").a(NotificationType.SUCCESS).j(3000L).rT());
            break;
         case LIST:
            StringBuilder stringBuilder = new StringBuilder();
            Map map = friendManager.getFriends();
            stringBuilder.append("<aqua>Friends <gray>(").append(map.size()).append("):");

            for (Friend friend : (Iterable<Friend>)map.values()) {
               stringBuilder.append("\n <gray>- <aqua>").append(friend.name());
               if (!friend.dS().isEmpty()) {
                  stringBuilder.append(" <gray>(").append(friend.dS()).append(")");
               }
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
