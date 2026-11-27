import java.io.IOException;
import java.util.Map;

public class ScriptCommand extends Command {
   private final EnumArgument<ScriptCommand.a> cD = EnumArgument.d(ScriptCommand.a.class)
      .U("action")
      .V("The action you want to execute: list, load, unload or reload.")
      .cj()
      .ck();
   private final StringArgument cE = StringArgument.ct()
      .U("name")
      .V("The script name to load, unload or reload. This is required when loading, unloading or reloading a script even tho it is marked as optional.")
      .ck();

   public ScriptCommand(String text, String text2, String[] textArray) {
      super(text, text2, textArray);
   }

   @Override
   public CommandExecutionResult bS() {
      ScriptManager scriptManager = MoonClient.getInstance().getScriptManager();
      String text = this.cE.ci();
      switch ((ScriptCommand.a)this.cD.ci()) {
         case LOAD:
            boolean flag = text != null;
            if (!flag) {
               MoonClient.getInstance()
                  .getNotifications()
                  .a(Notification.rK().ar("Scripts").as("Make sure to provide a script name when loading a script!").a(NotificationType.ERROR).j(3000L).rT());
               return CommandExecutionResult.bY().d(true).cc();
            }

            Script script = scriptManager.aZ(text);
            if (script == null) {
               MoonClient.getInstance()
                  .getNotifications()
                  .a(Notification.rK().ar("Scripts").as("The script " + text + " could not be found!").a(NotificationType.ERROR).j(3000L).rT());
               return CommandExecutionResult.bY().d(true).cc();
            }

            if (script.pG()) {
               MoonClient.getInstance()
                  .getNotifications()
                  .a(Notification.rK().ar("Scripts").as("The script " + text + " is loaded already!").a(NotificationType.ERROR).j(3000L).rT());
               return CommandExecutionResult.bY().d(true).cc();
            }

            this.a(script);
            MoonClient.getInstance()
               .getNotifications()
               .a(Notification.rK().ar("Scripts").as("The script " + text + " was loaded successfully!").a(NotificationType.SUCCESS).j(3000L).rT());
            break;
         case UNLOAD:
            boolean flag2 = text != null;
            if (!flag2) {
               MoonClient.getInstance()
                  .getNotifications()
                  .a(Notification.rK().ar("Scripts").as("Make sure to provide a script name when unloading a script!").a(NotificationType.ERROR).j(3000L).rT());
               return CommandExecutionResult.bY().d(true).cc();
            }

            Script script2 = scriptManager.aZ(text);
            if (script2 == null) {
               MoonClient.getInstance()
                  .getNotifications()
                  .a(Notification.rK().ar("Scripts").as("The script " + text + " could not be found!").a(NotificationType.ERROR).j(3000L).rT());
               return CommandExecutionResult.bY().d(true).cc();
            }

            if (!script2.pG()) {
               MoonClient.getInstance()
                  .getNotifications()
                  .a(Notification.rK().ar("Scripts").as("The script " + text + " is not loaded!").a(NotificationType.ERROR).j(3000L).rT());
               return CommandExecutionResult.bY().d(true).cc();
            }

            this.b(script2);
            MoonClient.getInstance()
               .getNotifications()
               .a(Notification.rK().ar("Scripts").as("The script " + text + " was unloaded successfully!").a(NotificationType.SUCCESS).j(3000L).rT());
            break;
         case RELOAD:
            boolean flag3 = text != null;
            if (!flag3) {
               MoonClient.getInstance()
                  .getNotifications()
                  .a(Notification.rK().ar("Scripts").as("Make sure to provide a script name when reloading a script!").a(NotificationType.ERROR).j(3000L).rT());
               return CommandExecutionResult.bY().d(true).cc();
            }

            Script script3 = scriptManager.aZ(text);
            if (script3 == null) {
               MoonClient.getInstance()
                  .getNotifications()
                  .a(Notification.rK().ar("Scripts").as("The script " + text + " could not be found!").a(NotificationType.ERROR).j(3000L).rT());
               return CommandExecutionResult.bY().d(true).cc();
            }

            if (!script3.pG()) {
               MoonClient.getInstance()
                  .getNotifications()
                  .a(Notification.rK().ar("Scripts").as("The script " + text + " is not loaded!").a(NotificationType.ERROR).j(3000L).rT());
               return CommandExecutionResult.bY().d(true).cc();
            }

            this.b(script3);
            this.a(script3);
            MoonClient.getInstance()
               .getNotifications()
               .a(Notification.rK().ar("Scripts").as("The script " + text + " was reloaded successfully!").a(NotificationType.SUCCESS).j(3000L).rT());
            break;
         case DELETE:
            boolean flag4 = text != null;
            if (!flag4) {
               MoonClient.getInstance()
                  .getNotifications()
                  .a(Notification.rK().ar("Scripts").as("Make sure to provide a script name when deleting a script!").a(NotificationType.ERROR).j(3000L).rT());
               return CommandExecutionResult.bY().d(true).cc();
            }

            scriptManager.aY(text);
            MoonClient.getInstance()
               .getNotifications()
               .a(Notification.rK().ar("Scripts").as("The script " + text + " was deleted successfully!").a(NotificationType.SUCCESS).j(3000L).rT());
            break;
         case LIST:
            StringBuilder stringBuilder = new StringBuilder();
            Map map = scriptManager.ym();
            stringBuilder.append("<aqua>Available Scripts <gray>(").append(map.size()).append("):");

            for (Script script4 : (Iterable<Script>)map.values()) {
               stringBuilder.append("\n <gray>- <aqua>").append(script4.name());
            }

            ChatUtils.sendMessage(stringBuilder.toString());
            break;
         case FOLDER:
            try {
               FileDialogUtils.openFile(scriptManager.cD());
            } catch (IOException iOException) {
            }
      }

      return CommandExecutionResult.bY().d(true).cc();
   }

   private void a(Script script) {
      MoonClient.getInstance().getScriptManager().e(script);
   }

   private void b(Script script) {
      MoonClient.getInstance().getScriptManager().f(script);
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
