import net.minecraft.client.gui.GuiScreen;

public class IgnCommand extends Command {
   public IgnCommand(String text, String text2, String[] textArray) {
      super(text, text2, textArray);
   }

   @Override
   public CommandExecutionResult bS() {
      String text = mc.thePlayer.getName();
      GuiScreen.cR(text);
      MoonClient.getInstance().getNotifications().a(Notification.rK().ar("IGN").as("Copied IGN to your clipboard!").a(NotificationType.SUCCESS).j(3000L).rT());
      return CommandExecutionResult.bY().d(true).cc();
   }
}
