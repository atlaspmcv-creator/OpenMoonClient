import com.moon.events.subscription.Subscribe;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import lombok.Generated;

public class CommandHandler {
   private static final String commandPrefix = ".";
   private final Map<String, Command> commands;

   @Subscribe
   public void onChatSend(ChatSendEvent chatSendEvent) {
      String text = chatSendEvent.getMessage();
      if (text.startsWith(".")) {
         chatSendEvent.setCancelled(true);
         String[] textArray = text.substring(1).split(" ");
         String text2 = textArray[0];
         Command command = this.commands.get(text2.toLowerCase());
         if (command == null) {
            ChatUtils.sendMessage("<red>This command does not exist!");
            return;
         }

         for (CommandArgument commandArgument : command.getArguments()) {
            commandArgument.setValue(null);
         }

         List list = command.getArguments();
         List list2 = command.getRequiredArguments();
         if (list2.size() > textArray.length - 1) {
            this.sendUsage(command);
            return;
         }

         if (textArray.length > 1) {
            String[] textArray2 = Arrays.copyOfRange(textArray, 1, textArray.length);

            for (int value = 0; value < textArray2.length; value++) {
               String text3 = textArray2[value];
               if (list.size() - 1 >= value) {
                  CommandArgument commandArgument2 = (CommandArgument)list.get(value);
                  boolean flag = commandArgument2.isGreedy();
                  if (flag) {
                     if (!commandArgument2.parseAll(Arrays.copyOfRange(textArray2, value, textArray2.length))) {
                        ChatUtils.sendMessage("<red>Failed to parse argument at " + value + " found " + text3 + " expected " + commandArgument2.getType().getSimpleName() + "</red>");
                        this.sendUsage(command);
                        return;
                     }
                     break;
                  }

                  if (!commandArgument2.parse(text3)) {
                     ChatUtils.sendMessage("<red>Failed to parse argument at " + value + " found " + text3 + " expected " + commandArgument2.getType().getSimpleName() + "</red>");
                     this.sendUsage(command);
                     return;
                  }
               }
            }
         }

         CommandExecutionResult commandExecutionResult = command.execute();
         if (!commandExecutionResult.isSuccess()) {
            if (commandExecutionResult.getArgument() != null) {
               ChatUtils.sendMessage("<red>Failed to parse argument " + commandExecutionResult.getArgument().name() + "</red>");
               this.sendUsage(command);
            }

            if (commandExecutionResult.getInfo() != null) {
               ChatUtils.sendMessage("<gray>Useful Information: " + commandExecutionResult.getInfo());
            }
         }
      }
   }

   private void sendUsage(Command command) {
      StringBuilder stringBuilder = new StringBuilder();
      StringBuilder stringBuilder2 = new StringBuilder();
      stringBuilder.append(String.format("<aqua>%s</aqua><gray> Command (<aqua>%s arguments<gray>):\n", command.name(), command.getArguments().size()));

      for (CommandArgument commandArgument : command.getArguments()) {
         stringBuilder.append(String.format("<aqua>%s <gray>- %s (<red>%s<gray>)\n", commandArgument.name(), commandArgument.getDescription(), commandArgument.getType().getSimpleName()));
         if (commandArgument.isRequired()) {
            stringBuilder2.append(commandArgument.getUsage("")).append(" ");
         } else {
            stringBuilder2.append("(").append(commandArgument.getUsage("")).append(")").append(" ");
         }
      }

      stringBuilder.append(String.format("\n<gray>Example Syntax: <red>.%s %s", command.name(), stringBuilder2));
      ChatUtils.sendMessage(stringBuilder.toString());
   }

   @Generated
   public CommandHandler(Map<String, Command> map) {
      this.commands = map;
   }
}
