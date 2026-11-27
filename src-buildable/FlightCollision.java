import com.moon.events.subscription.Subscribe;
import net.minecraft.util.AxisAlignedBB;

public class FlightCollision extends ModuleReference<Flight> {
   public FlightCollision() {
      super(Flight.class);
   }

   @Subscribe
   public void onCollisionBox(CollisionBoxEvent collisionBoxEvent) {
      collisionBoxEvent.getCollisionBoxes().add(new AxisAlignedBB(ek.thePlayer.posX, Math.floor(ek.thePlayer.posY), ek.thePlayer.posZ));
   }
}
