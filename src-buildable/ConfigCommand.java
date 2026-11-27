import java.io.IOException;
import java.util.Map;

public class ConfigCommand extends Command {
   private final EnumArgument<ConfigCommand.a> cu = EnumArgument.d(ConfigCommand.a.class)
      .U("action")
      .V("The action you want to execute, either save config, load config or list all configs.")
      .cj()
      .ck();
   private final ConfigArgument cv = ConfigArgument.cn()
      .U("name")
      .V("The config name to load or save. This is required when loading or saving a config even tho it is marked as optional.")
      .ck();

   public ConfigCommand(String text, String text2, String[] textArray) {
      super(text, text2, textArray);
   }

   @Override
   public CommandExecutionResult bS() {
      ConfigManager configManager = MoonClient.getInstance().getConfigManager();
      String text = this.cv.ci();
      switch ((ConfigCommand.a)this.cu.ci()) {
         case LOAD:
            boolean flag = text != null;
            if (!flag) {
               MoonClient.getInstance()
                  .getNotifications()
                  .a(Notification.rK().ar("Configs").as("Make sure to provide a config name when loading a config!").a(NotificationType.ERROR).j(3000L).rT());
               return CommandExecutionResult.bY().d(true).cc();
            }

            Config config = configManager.get(text);
            if (config == null) {
               MoonClient.getInstance()
                  .getNotifications()
                  .a(Notification.rK().ar("Configs").as("The provided config could not be found!").a(NotificationType.ERROR).j(3000L).rT());
               return CommandExecutionResult.bY().d(true).cc();
            }

            configManager.load(config.name());
            MoonClient.getInstance()
               .getNotifications()
               .a(Notification.rK().ar("Configs").as("The config " + text + " was loaded successfully!").a(NotificationType.SUCCESS).j(3000L).rT());
            break;
         case SAVE:
            boolean flag2 = text != null;
            if (!flag2) {
               MoonClient.getInstance()
                  .getNotifications()
                  .a(Notification.rK().ar("Configs").as("Make sure to provide a config name when loading a config!").a(NotificationType.ERROR).j(3000L).rT());
               return CommandExecutionResult.bY().d(true).cc();
            }

            configManager.save(text);
            MoonClient.getInstance()
               .getNotifications()
               .a(Notification.rK().ar("Configs").as("The config " + text + " was saved successfully!").a(NotificationType.SUCCESS).j(3000L).rT());
            break;
         case DELETE:
            boolean flag3 = text != null;
            if (!flag3) {
               MoonClient.getInstance()
                  .getNotifications()
                  .a(Notification.rK().ar("Configs").as("Make sure to provide a config name when deleting a config!").a(NotificationType.ERROR).j(3000L).rT());
               return CommandExecutionResult.bY().d(true).cc();
            }

            configManager.delete(text);
            MoonClient.getInstance()
               .getNotifications()
               .a(Notification.rK().ar("Configs").as("The config " + text + " was deleted successfully!").a(NotificationType.SUCCESS).j(3000L).rT());
            break;
         case LIST:
            StringBuilder stringBuilder = new StringBuilder();
            Map map = configManager.getConfigMap();
            stringBuilder.append("<aqua>Available Configs <gray>(").append(map.size()).append("):");

            for (Config config2 : (Iterable<Config>)map.values()) {
               stringBuilder.append("\n <gray>- <aqua>").append(config2.name());
            }

            ChatUtils.sendMessage(stringBuilder.toString());
            break;
         case FOLDER:
            try {
               FileDialogUtils.openFile(configManager.getDirectory());
            } catch (IOException iOException) {
            }
      }

      return CommandExecutionResult.bY().d(true).cc();
   }

   @CommandAliases(value = {"load", "save", "delete", "list", "folder"})
   public enum a {
      LOAD,
      SAVE,
      DELETE,
      LIST,
      FOLDER;
   }
}
