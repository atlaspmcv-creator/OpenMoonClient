import com.moon.events.subscription.Subscribe;
import java.util.LinkedList;
import net.minecraft.util.Tuple;

public class VelocityDelayedMode extends ModuleReference<Velocity> {
   private final LinkedList<Tuple<VelocityEvent, Integer>> pendingVelocities = new LinkedList<>();

   public VelocityDelayedMode() {
      super(Velocity.class);
   }

   @Subscribe
   public void onVelocity(VelocityEvent velocityEvent) {
      if (!velocityEvent.isExplosion() || this.module().modifyExplosions.getValue()) {
         Tuple tuple = null;
         if (this.module().delayedStackVelocities.getValue()) {
            tuple = this.pendingVelocities.peek();
            this.pendingVelocities.clear();
         }

         int value = tuple != null ? (Integer)tuple.getSecond() : minecraft.thePlayer.ticksExisted;
         this.pendingVelocities.add(new Tuple<>(velocityEvent, value));
         velocityEvent.setCancelled(true);
      }
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         Tuple tuple;
         while ((tuple = this.pendingVelocities.peek()) != null) {
            VelocityEvent velocityEvent = (VelocityEvent)tuple.getFirst();
            MutableVector3d mutableVector3d = velocityEvent.getMotion();
            int value = (Integer)tuple.getSecond();
            if (minecraft.thePlayer.ticksExisted - value < this.module().delayedTimeoutTicks.getValue()) {
               break;
            }

            if (velocityEvent.isExplosion()) {
               minecraft.thePlayer.f(mutableVector3d);
            } else {
               minecraft.thePlayer.g(mutableVector3d);
            }

            this.pendingVelocities.poll();
         }

         this.module().setSuffix("Delayed");
      }
   }
}
