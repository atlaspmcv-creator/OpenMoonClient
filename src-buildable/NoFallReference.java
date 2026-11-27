import com.moon.events.subscription.Subscribe;
import net.minecraft.util.AxisAlignedBB;

public class NoFallReference extends ModuleReference<NoFall> {
   public NoFallReference() {
      super(NoFall.class);
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE && minecraft.thePlayer.fallDistance >= 2.9 && this.hasGroundBelow()) {
         updateEvent.setOnGround(true);
         minecraft.thePlayer.fallDistance = 0.0F;
      }
   }

   private boolean hasGroundBelow() {
      if (minecraft.thePlayer == null) {
         return true;
      }

      for (int value = 0; value < minecraft.thePlayer.posY + minecraft.thePlayer.getEyeHeight(); value++) {
         AxisAlignedBB box = minecraft.thePlayer.getEntityBoundingBox().offset(0.0, -value, 0.0);
         if (!minecraft.theWorld.getCollidingBoundingBoxes(minecraft.thePlayer, box).isEmpty()) {
            return true;
         }
      }

      return false;
   }
}
