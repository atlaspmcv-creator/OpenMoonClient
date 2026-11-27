import com.moon.events.subscription.Subscribe;
import java.util.List;
import net.minecraft.util.AxisAlignedBB;
import java.util.concurrent.atomic.AtomicBoolean;

public class SpiderVulcan extends ModuleReference<Spider> {
   private boolean climbing = false;

   public SpiderVulcan() {
      super(Spider.class);
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (ek.thePlayer.isCollidedHorizontally && !ek.thePlayer.isOnLadder()) {
         AtomicBoolean atomicBoolean = new AtomicBoolean(true);
         List<AxisAlignedBB> list = ek.theWorld.getCollidingBoundingBoxes(ek.thePlayer, ek.thePlayer.getEntityBoundingBox().expand(0.01, 0.0, 0.01));
         if (list.isEmpty()) {
            atomicBoolean.set(false);
         }

         list.forEach(box -> atomicBoolean.set(box.maxX == Math.round(box.maxX) || box.maxZ == Math.round(box.maxZ)));
         if (atomicBoolean.get()) {
            if (ek.thePlayer.ticksExisted % 2 == 0) {
               ek.thePlayer.motionY = 1.0;
            } else {
               ek.thePlayer.motionY = 0.20000005F + MathUtil.randomFloat(1.0E-4F, 0.001F);
            }

            this.climbing = true;
         } else {
            this.climbing = false;
         }
      } else if (this.climbing) {
         ek.thePlayer.motionY = 0.0;
         this.climbing = false;
      }
   }
}
