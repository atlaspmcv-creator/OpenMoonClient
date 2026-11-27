import net.minecraft.client.gui.GuiScreen;

public class IgnCommand extends Command {
   public IgnCommand(String text, String text2, String[] textArray) {
      super(text, text2, textArray);
   }

   @Override
   public CommandExecutionResult execute() {
      String text = minecraft.thePlayer.getName();
      GuiScreen.cR(text);
      MoonClient.getInstance().getNotifications().add(Notification.builder().title("IGN").message("Copied IGN to your clipboard!").type(NotificationType.SUCCESS).duration(3000L).build());
      return CommandExecutionResult.builder().setSuccess(true).build();
   }
}
