public class HClipCommand extends Command {
   private final FloatArgument cA = FloatArgument.cp().b(0.0F, 10.0F).U("distance").V("The distance you want to clip").cj().ck();

   public HClipCommand(String text, String text2, String[] textArray) {
      super(text, text2, textArray);
   }

   @Override
   public CommandExecutionResult bS() {
      float floatValue = MoveUtils.getMovementYaw();
      float floatValue2 = this.cA.ci();
      mc.thePlayer.setPositionAndUpdate(mc.thePlayer.posX + -Math.sin(floatValue) * floatValue2, mc.thePlayer.posY, mc.thePlayer.posZ + Math.cos(floatValue) * floatValue2);
      return CommandExecutionResult.bY().d(true).cc();
   }
}
