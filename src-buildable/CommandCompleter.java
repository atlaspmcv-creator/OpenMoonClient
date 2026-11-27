import com.moon.events.subscription.Subscribe;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import me.xdrop.fuzzywuzzy.FuzzySearch;
import net.minecraft.util.Tuple;

public class CommandCompleter {
   private static final String commandPrefix = ".";
   private Map<String, Command> commands;
   private String lastSuggestion;
   private boolean suggestionFound;
   private String lastMessage;

   public CommandCompleter(Map<String, Command> map) {
      this.commands = map;
   }

   @Subscribe
   public void onTabComplete(TabCompleteEvent tabCompleteEvent) {
      String text = tabCompleteEvent.getMessage().toLowerCase();
      if (text.startsWith(".")) {
         String[] textArray = text.substring(1).split(" ");
         if (this.lastMessage.equals(text)) {
            tabCompleteEvent.setSuggestion(this.lastSuggestion);
            tabCompleteEvent.setSuggestionFound(this.suggestionFound);
            return;
         }

         if (textArray.length == 0) {
            this.resetSuggestion(tabCompleteEvent, text);
            return;
         }

         boolean flag = textArray.length == 1 && !text.endsWith(" ");
         String text2 = textArray[0];
         if (flag) {
            Tuple tuple = this.commands.values().stream().map(command -> {
               int value = FuzzySearch.ratio(text2, command.name().toLowerCase());

               for (String text3 : command.getAliases()) {
                  int value2 = FuzzySearch.ratio(text2, text3.toLowerCase());
                  if (value > value2) {
                     value = value2;
                  }
               }

               return new Tuple<>(command, value);
            }).max(Comparator.comparing(Tuple::getSecond)).orElse(null);
            if (tuple == null || (Integer)tuple.getSecond() <= 0) {
               this.resetSuggestion(tabCompleteEvent, text);
               return;
            }

            String text4 = "." + ((Command)tuple.getFirst()).name().toLowerCase();
            tabCompleteEvent.setSuggestion(text4);
            tabCompleteEvent.setSuggestionFound(true);
            this.lastSuggestion = text4;
            this.suggestionFound = true;
         } else {
            Command command2 = this.commands.get(text2);
            if (command2 == null) {
               this.resetSuggestion(tabCompleteEvent, text);
               return;
            }

            int value3 = textArray.length - (text.endsWith(" ") ? 1 : 2);
            List list = command2.getArguments();
            if (list.size() - 1 < value3) {
               this.resetSuggestion(tabCompleteEvent, text);
               return;
            }

            CommandArgument commandArgument = (CommandArgument)list.get(value3);
            if (commandArgument.getSeparator() == ArgumentSeparator.ALWAYS) {
               String[] textArray2 = Arrays.copyOfRange(textArray, 0, value3 + 1);
               tabCompleteEvent.setSuggestion(this.buildSuggestion(commandArgument, textArray2, textArray));
               tabCompleteEvent.setSuggestionFound(true);
            } else if (text.endsWith(" ")) {
               tabCompleteEvent.setSuggestion(this.buildSuggestion(commandArgument, textArray, textArray));
               tabCompleteEvent.setSuggestionFound(false);
            } else {
               this.resetSuggestion(tabCompleteEvent, text);
            }
         }
      }

      this.lastMessage = text;
   }

   private void resetSuggestion(TabCompleteEvent tabCompleteEvent, String text) {
      tabCompleteEvent.setSuggestion("");
      this.lastSuggestion = "";
      this.suggestionFound = false;
      this.lastMessage = text;
   }

   private String buildSuggestion(CommandArgument<?> commandArgument, String[] textArray, String[] textArray2) {
      String text = String.join(" ", textArray);
      String text2 = textArray2[textArray2.length - 1];
      String text3 = "." + text + " " + commandArgument.getUsage(text2);
      this.lastSuggestion = text3;
      this.suggestionFound = commandArgument.getSeparator() == ArgumentSeparator.ALWAYS;
      return text3;
   }
}
