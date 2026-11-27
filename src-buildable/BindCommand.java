import org.lwjgl.input.d;

public class BindCommand extends Command {
   private final ModuleArgument moduleArgument = ModuleArgument.builder().U("module").V("The module you want to bind").greedy().build();
   private final StringArgument keyArgument = StringArgument.builder().U("key").V("The key / button you want to bind the module to").greedy().build();
   private final EnumArgument<PressType> actionArgument = EnumArgument.builder(PressType.class)
      .U("action")
      .V("The action type you want to bind the module with, either hold or press.")
      .build();

   public BindCommand(String text, String text2, String[] textArray) {
      super(text, text2, textArray);
   }

   @Override
   public CommandExecutionResult execute() {
      Module module = this.moduleArgument.getValue();
      String text = this.keyArgument.getValue();
      boolean flag = text.startsWith("MOUSE");
      module.setKey(flag ? Integer.parseInt(text.substring(5)) : d.jT(text.toUpperCase()));
      module.setInputSource(flag ? InputSource.MOUSE : InputSource.KEYBOARD);
      if (this.actionArgument.getValue() != null) {
         module.setPressType(this.actionArgument.getValue());
      }

      MoonClient.getInstance()
         .getNotifications()
         .add(Notification.builder().title("Binds").message("Successfully bound module " + module.name() + "!").type(NotificationType.SUCCESS).duration(3000L).build());
      return CommandExecutionResult.builder().setSuccess(true).build();
   }
}
