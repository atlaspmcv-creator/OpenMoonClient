import com.moon.events.subscription.Subscribe;

public class LongJumpVanilla extends ModuleReference<LongJump> {
   public LongJumpVanilla() {
      super(LongJump.class);
   }

   @Subscribe
   public void onMove(MoveEvent moveEvent) {
      if (minecraft.thePlayer.onGround) {
         moveEvent.setY(minecraft.thePlayer.motionY = this.module().getVanillaHeightSetting().getValue().floatValue());
      }

      moveEvent.setDirection(minecraft.thePlayer.Lx() ? this.module().getVanillaSpeedSetting().getValue().floatValue() : 0.0);
   }
}
