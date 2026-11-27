import com.moon.events.subscription.Subscribe;
import net.minecraft.util.AxisAlignedBB;

public class NoFallCollision extends ModuleReference<NoFall> {
   public NoFallCollision() {
      super(NoFall.class);
   }

   @Subscribe
   public void onCollisionBox(CollisionBoxEvent collisionBoxEvent) {
      if (ek.thePlayer.fallDistance > 2.5) {
         collisionBoxEvent.getCollisionBoxes().add(new AxisAlignedBB(ek.thePlayer.posX, Math.floor(ek.thePlayer.posY / 0.25) * 0.25, ek.thePlayer.posZ));
      }
   }
}
