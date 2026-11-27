public class HClipCommand extends Command {
   private final FloatArgument distanceArgument = FloatArgument.builder().range(0.0F, 10.0F).U("distance").V("The distance you want to clip").greedy().build();

   public HClipCommand(String text, String text2, String[] textArray) {
      super(text, text2, textArray);
   }

   @Override
   public CommandExecutionResult execute() {
      float floatValue = MoveUtils.getMovementYaw();
      float floatValue2 = this.distanceArgument.getValue();
      minecraft.thePlayer.setPositionAndUpdate(minecraft.thePlayer.posX + -Math.sin(floatValue) * floatValue2, minecraft.thePlayer.posY, minecraft.thePlayer.posZ + Math.cos(floatValue) * floatValue2);
      return CommandExecutionResult.builder().setSuccess(true).build();
   }
}
