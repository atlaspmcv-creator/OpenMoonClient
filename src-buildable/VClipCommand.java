public class VClipCommand extends Command {
   private final FloatArgument distance = FloatArgument.builder().range(-10.0F, 10.0F).U("distance").V("The distance you want to clip").greedy().build();

   public VClipCommand(String text, String text2, String[] textArray) {
      super(text, text2, textArray);
   }

   @Override
   public CommandExecutionResult execute() {
      minecraft.thePlayer.setPositionAndUpdate(minecraft.thePlayer.posX, minecraft.thePlayer.posY + this.distance.getValue().floatValue(), minecraft.thePlayer.posZ);
      return CommandExecutionResult.builder().setSuccess(true).build();
   }
}
