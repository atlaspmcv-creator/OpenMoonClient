import java.util.HashMap;
import java.util.Map;
import lombok.Generated;

public class CommandManager {
   private final Map<String, Command> commands = new HashMap<>();

   public void register(Command command) {
      this.commands.put(command.name().toLowerCase(), command);
   }

   @Generated
   public Map<String, Command> getCommands() {
      return this.commands;
   }
}
