import com.moon.events.subscription.Subscribe;
import net.minecraft.block.Block;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;

public class SpeedMine extends Module {
   private final BooleanSetting usePercentage = BooleanSetting.builder("use-percentage").defaultValue("Use percentage", false).build();
   private final FloatSetting normalSpeed = FloatSetting.builder("normal-speed")
      .range("Speed", 0.2F, 0.0F, 1.0F, 0.05F)
      .visibility(() -> !this.usePercentage.getValue())
      .build();
   private final FloatSetting percentageSpeed = FloatSetting.builder("percentage-speed")
      .range("Speed", 50.0F, 0.0F, 100.0F, 1.0F)
      .visibility(this.usePercentage::getValue)
      .build();

   public SpeedMine(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         minecraft.playerController.blockHitDelay = 0;
         float floatValue = 0.0F;
         BedBreaker bedBreaker = MoonClient.getInstance().getModuleManager().getByClass(BedBreaker.class);
         if (bedBreaker != null) {
            BlockPos pos = bedBreaker.getBreakingPos();
            if (pos != null && bedBreaker.isEnabled()) {
               if (!this.usePercentage.getValue()) {
                  floatValue = this.normalSpeed.getValue();
               } else {
                  Block block = minecraft.theWorld.getBlockState(pos).getBlock();
                  if (block != null) {
                     float floatValue2 = block.getPlayerRelativeBlockHardness(minecraft.thePlayer, minecraft.theWorld, pos);
                     floatValue = floatValue2 * (1.0F - this.percentageSpeed.getValue() / 100.0F) * (1.0F / floatValue2);
                  }
               }

               if (bedBreaker.getBreakProgress() > 1.0F - floatValue) {
                  bedBreaker.setBreakProgress(1.0);
               }
            } else {
               if (!this.usePercentage.getValue()) {
                  floatValue = this.normalSpeed.getValue();
               } else if (minecraft.objectMouseOver != null && minecraft.objectMouseOver.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
                  BlockPos pos2 = minecraft.objectMouseOver.getBlockPos();
                  Block block2 = minecraft.theWorld.getBlockState(pos2).getBlock();
                  if (block2 != null) {
                     float floatValue3 = block2.getPlayerRelativeBlockHardness(minecraft.thePlayer, minecraft.theWorld, pos2);
                     floatValue = floatValue3 * (1.0F - this.percentageSpeed.getValue() / 100.0F) * (1.0F / floatValue3);
                  }
               }

               if (minecraft.playerController.curBlockDamageMP > 1.0F - floatValue) {
                  minecraft.playerController.curBlockDamageMP = 1.0F;
               }
            }
         }
      }
   }
}
