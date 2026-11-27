import java.io.IOException;
import java.nio.file.Path;

public class ProfilerCommand extends Command {
   private static final String commandName = "profiler";
   private final EnumArgument<ProfilerCommand.a> actionArgument = EnumArgument.builder(ProfilerCommand.a.class)
      .U("action")
      .V("Dump writes the current render profile to a file, reset clears the collected history.")
      .greedy()
      .build();

   public ProfilerCommand(String text, String text2, String[] textArray) {
      super(text, text2, textArray);
   }

   @Override
   public CommandExecutionResult execute() {
      if (!Profiler.isEnabled()) {
         ChatUtils.sendMessage("<red>Enable the Render Profiler module first.");
         return CommandExecutionResult.builder().setSuccess(false).build();
      }

      return switch ((ProfilerCommand.a)this.actionArgument.getValue()) {
         case DUMP -> this.dumpProfile();
         case RESET -> this.resetHistory();
      };
   }

   private CommandExecutionResult dumpProfile() {
      RenderProfiler renderProfiler = MoonClient.getInstance().getModuleManager().getByClass(RenderProfiler.class);
      Path path = MoonClient.getInstance().getDataFolder().toPath().resolve("profiler");

      try {
         Path path2 = ProfilerReportWriter.writeReport(Profiler.H(renderProfiler.getWindowFrames().getValue()), path);
         ChatUtils.sendMessage("<aqua>Render profile saved to <gray>" + path2.toAbsolutePath());
         return CommandExecutionResult.builder().setSuccess(true).build();
      } catch (IOException iOException) {
         ChatUtils.sendMessage("<red>Could not save the render profile: " + iOException.getMessage());
         return CommandExecutionResult.builder().setSuccess(false).build();
      }
   }

   private CommandExecutionResult resetHistory() {
      Profiler.requestReset();
      ChatUtils.sendMessage("<aqua>Render profiler history cleared.");
      return CommandExecutionResult.builder().setSuccess(true).build();
   }

   @CommandAliases(value = {"dump", "reset"})
   public enum a {
      DUMP,
      RESET;
   }
}
