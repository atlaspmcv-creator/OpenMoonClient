import java.io.IOException;
import java.util.Map;

public class ScriptCommand extends Command {
   private final EnumArgument<ScriptCommand.a> actionArgument = EnumArgument.builder(ScriptCommand.a.class)
      .U("action")
      .V("The action you want to execute: list, load, unload or reload.")
      .greedy()
      .build();
   private final StringArgument nameArgument = StringArgument.builder()
      .U("name")
      .V("The script name to load, unload or reload. This is required when loading, unloading or reloading a script even tho it is marked as optional.")
      .build();

   public ScriptCommand(String text, String text2, String[] textArray) {
      super(text, text2, textArray);
   }

   @Override
   public CommandExecutionResult execute() {
      ScriptManager scriptManager = MoonClient.getInstance().getScriptManager();
      String text = this.nameArgument.getValue();
      switch ((ScriptCommand.a)this.actionArgument.getValue()) {
         case LOAD:
            boolean flag = text != null;
            if (!flag) {
               MoonClient.getInstance()
                  .getNotifications()
                  .add(Notification.builder().title("Scripts").message("Make sure to provide a script name when loading a script!").type(NotificationType.ERROR).duration(3000L).build());
               return CommandExecutionResult.builder().setSuccess(true).build();
            }

            Script script = scriptManager.loadScript(text);
            if (script == null) {
               MoonClient.getInstance()
                  .getNotifications()
                  .add(Notification.builder().title("Scripts").message("The script " + text + " could not be found!").type(NotificationType.ERROR).duration(3000L).build());
               return CommandExecutionResult.builder().setSuccess(true).build();
            }

            if (script.isEnabled()) {
               MoonClient.getInstance()
                  .getNotifications()
                  .add(Notification.builder().title("Scripts").message("The script " + text + " is loaded already!").type(NotificationType.ERROR).duration(3000L).build());
               return CommandExecutionResult.builder().setSuccess(true).build();
            }

            this.loadScript(script);
            MoonClient.getInstance()
               .getNotifications()
               .add(Notification.builder().title("Scripts").message("The script " + text + " was loaded successfully!").type(NotificationType.SUCCESS).duration(3000L).build());
            break;
         case UNLOAD:
            boolean flag2 = text != null;
            if (!flag2) {
               MoonClient.getInstance()
                  .getNotifications()
                  .add(Notification.builder().title("Scripts").message("Make sure to provide a script name when unloading a script!").type(NotificationType.ERROR).duration(3000L).build());
               return CommandExecutionResult.builder().setSuccess(true).build();
            }

            Script script2 = scriptManager.loadScript(text);
            if (script2 == null) {
               MoonClient.getInstance()
                  .getNotifications()
                  .add(Notification.builder().title("Scripts").message("The script " + text + " could not be found!").type(NotificationType.ERROR).duration(3000L).build());
               return CommandExecutionResult.builder().setSuccess(true).build();
            }

            if (!script2.isEnabled()) {
               MoonClient.getInstance()
                  .getNotifications()
                  .add(Notification.builder().title("Scripts").message("The script " + text + " is not loaded!").type(NotificationType.ERROR).duration(3000L).build());
               return CommandExecutionResult.builder().setSuccess(true).build();
            }

            this.unloadScript(script2);
            MoonClient.getInstance()
               .getNotifications()
               .add(Notification.builder().title("Scripts").message("The script " + text + " was unloaded successfully!").type(NotificationType.SUCCESS).duration(3000L).build());
            break;
         case RELOAD:
            boolean flag3 = text != null;
            if (!flag3) {
               MoonClient.getInstance()
                  .getNotifications()
                  .add(Notification.builder().title("Scripts").message("Make sure to provide a script name when reloading a script!").type(NotificationType.ERROR).duration(3000L).build());
               return CommandExecutionResult.builder().setSuccess(true).build();
            }

            Script script3 = scriptManager.loadScript(text);
            if (script3 == null) {
               MoonClient.getInstance()
                  .getNotifications()
                  .add(Notification.builder().title("Scripts").message("The script " + text + " could not be found!").type(NotificationType.ERROR).duration(3000L).build());
               return CommandExecutionResult.builder().setSuccess(true).build();
            }

            if (!script3.isEnabled()) {
               MoonClient.getInstance()
                  .getNotifications()
                  .add(Notification.builder().title("Scripts").message("The script " + text + " is not loaded!").type(NotificationType.ERROR).duration(3000L).build());
               return CommandExecutionResult.builder().setSuccess(true).build();
            }

            this.unloadScript(script3);
            this.loadScript(script3);
            MoonClient.getInstance()
               .getNotifications()
               .add(Notification.builder().title("Scripts").message("The script " + text + " was reloaded successfully!").type(NotificationType.SUCCESS).duration(3000L).build());
            break;
         case DELETE:
            boolean flag4 = text != null;
            if (!flag4) {
               MoonClient.getInstance()
                  .getNotifications()
                  .add(Notification.builder().title("Scripts").message("Make sure to provide a script name when deleting a script!").type(NotificationType.ERROR).duration(3000L).build());
               return CommandExecutionResult.builder().setSuccess(true).build();
            }

            scriptManager.removeScript(text);
            MoonClient.getInstance()
               .getNotifications()
               .add(Notification.builder().title("Scripts").message("The script " + text + " was deleted successfully!").type(NotificationType.SUCCESS).duration(3000L).build());
            break;
         case LIST:
            StringBuilder stringBuilder = new StringBuilder();
            Map map = scriptManager.getScriptMap();
            stringBuilder.append("<aqua>Available Scripts <gray>(").append(map.size()).append("):");

            for (Script script4 : (Iterable<Script>)map.values()) {
               stringBuilder.append("\n <gray>- <aqua>").append(script4.name());
            }

            ChatUtils.sendMessage(stringBuilder.toString());
            break;
         case FOLDER:
            try {
               FileDialogUtils.openFile(scriptManager.getDirectory());
            } catch (IOException iOException) {
            }
      }

      return CommandExecutionResult.builder().setSuccess(true).build();
   }

   private void loadScript(Script script) {
      MoonClient.getInstance().getScriptManager().enableScript(script);
   }

   private void unloadScript(Script script) {
      MoonClient.getInstance().getScriptManager().disableScript(script);
   }

   @CommandAliases(value = {"load", "unload", "reload", "delete", "list", "folder"})
   public enum a {
      LOAD,
      UNLOAD,
      RELOAD,
      DELETE,
      LIST,
      FOLDER;
   }
}
