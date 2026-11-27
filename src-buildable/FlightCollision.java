import com.moon.events.subscription.Subscribe;
import net.minecraft.util.AxisAlignedBB;

public class FlightCollision extends ModuleReference<Flight> {
   public FlightCollision() {
      super(Flight.class);
   }

   @Subscribe
   public void onCollisionBox(CollisionBoxEvent collisionBoxEvent) {
      collisionBoxEvent.getCollisionBoxes().add(new AxisAlignedBB(minecraft.thePlayer.posX, Math.floor(minecraft.thePlayer.posY), minecraft.thePlayer.posZ));
   }
}
