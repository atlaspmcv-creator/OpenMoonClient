import com.moon.events.subscription.Subscribe;
import net.minecraft.util.AxisAlignedBB;

public class NoFallReference extends ModuleReference<NoFall> {
   public NoFallReference() {
      super(NoFall.class);
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE && ek.thePlayer.fallDistance >= 2.9 && this.hasGroundBelow()) {
         updateEvent.setOnGround(true);
         ek.thePlayer.fallDistance = 0.0F;
      }
   }

   private boolean hasGroundBelow() {
      if (ek.thePlayer == null) {
         return true;
      }

      for (int value = 0; value < ek.thePlayer.posY + ek.thePlayer.getEyeHeight(); value++) {
         AxisAlignedBB box = ek.thePlayer.getEntityBoundingBox().offset(0.0, -value, 0.0);
         if (!ek.theWorld.getCollidingBoundingBoxes(ek.thePlayer, box).isEmpty()) {
            return true;
         }
      }

      return false;
   }
}
