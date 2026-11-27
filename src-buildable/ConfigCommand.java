import java.io.IOException;
import java.util.Map;

public class ConfigCommand extends Command {
   private final EnumArgument<ConfigCommand.a> actionArgument = EnumArgument.builder(ConfigCommand.a.class)
      .U("action")
      .V("The action you want to execute, either save config, load config or list all configs.")
      .greedy()
      .build();
   private final ConfigArgument nameArgument = ConfigArgument.builder()
      .U("name")
      .V("The config name to load or save. This is required when loading or saving a config even tho it is marked as optional.")
      .build();

   public ConfigCommand(String text, String text2, String[] textArray) {
      super(text, text2, textArray);
   }

   @Override
   public CommandExecutionResult execute() {
      ConfigManager configManager = MoonClient.getInstance().getConfigManager();
      String text = this.nameArgument.getValue();
      switch ((ConfigCommand.a)this.actionArgument.getValue()) {
         case LOAD:
            boolean flag = text != null;
            if (!flag) {
               MoonClient.getInstance()
                  .getNotifications()
                  .add(Notification.builder().title("Configs").message("Make sure to provide a config name when loading a config!").type(NotificationType.ERROR).duration(3000L).build());
               return CommandExecutionResult.builder().setSuccess(true).build();
            }

            Config config = configManager.get(text);
            if (config == null) {
               MoonClient.getInstance()
                  .getNotifications()
                  .add(Notification.builder().title("Configs").message("The provided config could not be found!").type(NotificationType.ERROR).duration(3000L).build());
               return CommandExecutionResult.builder().setSuccess(true).build();
            }

            configManager.load(config.name());
            MoonClient.getInstance()
               .getNotifications()
               .add(Notification.builder().title("Configs").message("The config " + text + " was loaded successfully!").type(NotificationType.SUCCESS).duration(3000L).build());
            break;
         case SAVE:
            boolean flag2 = text != null;
            if (!flag2) {
               MoonClient.getInstance()
                  .getNotifications()
                  .add(Notification.builder().title("Configs").message("Make sure to provide a config name when loading a config!").type(NotificationType.ERROR).duration(3000L).build());
               return CommandExecutionResult.builder().setSuccess(true).build();
            }

            configManager.save(text);
            MoonClient.getInstance()
               .getNotifications()
               .add(Notification.builder().title("Configs").message("The config " + text + " was saved successfully!").type(NotificationType.SUCCESS).duration(3000L).build());
            break;
         case DELETE:
            boolean flag3 = text != null;
            if (!flag3) {
               MoonClient.getInstance()
                  .getNotifications()
                  .add(Notification.builder().title("Configs").message("Make sure to provide a config name when deleting a config!").type(NotificationType.ERROR).duration(3000L).build());
               return CommandExecutionResult.builder().setSuccess(true).build();
            }

            configManager.delete(text);
            MoonClient.getInstance()
               .getNotifications()
               .add(Notification.builder().title("Configs").message("The config " + text + " was deleted successfully!").type(NotificationType.SUCCESS).duration(3000L).build());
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

      return CommandExecutionResult.builder().setSuccess(true).build();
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
