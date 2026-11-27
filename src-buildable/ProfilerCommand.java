import java.io.IOException;
import java.nio.file.Path;

public class ProfilerCommand extends Command {
   private static final String cB = "profiler";
   private final EnumArgument<ProfilerCommand.a> cC = EnumArgument.d(ProfilerCommand.a.class)
      .U("action")
      .V("Dump writes the current render profile to a file, reset clears the collected history.")
      .cj()
      .ck();

   public ProfilerCommand(String text, String text2, String[] textArray) {
      super(text, text2, textArray);
   }

   @Override
   public CommandExecutionResult bS() {
      if (!Profiler.pG()) {
         ChatUtils.sendMessage("<red>Enable the Render Profiler module first.");
         return CommandExecutionResult.bY().d(false).cc();
      }

      return switch ((ProfilerCommand.a)this.cC.ci()) {
         case DUMP -> this.cu();
         case RESET -> this.cv();
      };
   }

   private CommandExecutionResult cu() {
      RenderProfiler renderProfiler = MoonClient.getInstance().getModuleManager().getByClass(RenderProfiler.class);
      Path path = MoonClient.getInstance().getDataFolder().toPath().resolve("profiler");

      try {
         Path path2 = ProfilerReportWriter.writeReport(Profiler.H(renderProfiler.oJ().getValue()), path);
         ChatUtils.sendMessage("<aqua>Render profile saved to <gray>" + path2.toAbsolutePath());
         return CommandExecutionResult.bY().d(true).cc();
      } catch (IOException iOException) {
         ChatUtils.sendMessage("<red>Could not save the render profile: " + iOException.getMessage());
         return CommandExecutionResult.bY().d(false).cc();
      }
   }

   private CommandExecutionResult cv() {
      Profiler.si();
      ChatUtils.sendMessage("<aqua>Render profiler history cleared.");
      return CommandExecutionResult.bY().d(true).cc();
   }

   @CommandAliases(value = {"dump", "reset"})
   public enum a {
      DUMP,
      RESET;
   }
}
