import com.moon.events.subscription.Subscribe;

public class LongJumpVanilla extends ModuleReference<LongJump> {
   public LongJumpVanilla() {
      super(LongJump.class);
   }

   @Subscribe
   public void onMove(MoveEvent moveEvent) {
      if (ek.thePlayer.onGround) {
         moveEvent.setY(ek.thePlayer.motionY = this.module().hf().getValue().floatValue());
      }

      moveEvent.setDirection(ek.thePlayer.Lx() ? this.module().hg().getValue().floatValue() : 0.0);
   }
}
