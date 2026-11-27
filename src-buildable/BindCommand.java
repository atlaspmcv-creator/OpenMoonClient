import org.lwjgl.input.d;

public class BindCommand extends Command {
   private final ModuleArgument cr = ModuleArgument.cs().U("module").V("The module you want to bind").cj().ck();
   private final StringArgument cs = StringArgument.ct().U("key").V("The key / button you want to bind the module to").cj().ck();
   private final EnumArgument<PressType> ct = EnumArgument.d(PressType.class)
      .U("action")
      .V("The action type you want to bind the module with, either hold or press.")
      .ck();

   public BindCommand(String text, String text2, String[] textArray) {
      super(text, text2, textArray);
   }

   @Override
   public CommandExecutionResult bS() {
      Module module = this.cr.ci();
      String text = this.cs.ci();
      boolean flag = text.startsWith("MOUSE");
      module.setKey(flag ? Integer.parseInt(text.substring(5)) : d.jT(text.toUpperCase()));
      module.setInputSource(flag ? InputSource.MOUSE : InputSource.KEYBOARD);
      if (this.ct.ci() != null) {
         module.setPressType(this.ct.ci());
      }

      MoonClient.getInstance()
         .getNotifications()
         .a(Notification.rK().ar("Binds").as("Successfully bound module " + module.name() + "!").a(NotificationType.SUCCESS).j(3000L).rT());
      return CommandExecutionResult.bY().d(true).cc();
   }
}
