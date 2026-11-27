public class VClipCommand extends Command {
   private final FloatArgument cI = FloatArgument.cp().b(-10.0F, 10.0F).U("distance").V("The distance you want to clip").cj().ck();

   public VClipCommand(String text, String text2, String[] textArray) {
      super(text, text2, textArray);
   }

   @Override
   public CommandExecutionResult bS() {
      mc.thePlayer.setPositionAndUpdate(mc.thePlayer.posX, mc.thePlayer.posY + this.cI.ci().floatValue(), mc.thePlayer.posZ);
      return CommandExecutionResult.bY().d(true).cc();
   }
}
