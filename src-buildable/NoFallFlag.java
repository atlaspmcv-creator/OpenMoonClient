import com.moon.events.subscription.Subscribe;

public class NoFallFlag extends ModuleReference<NoFall> {
   private boolean falling;

   public NoFallFlag() {
      super(NoFall.class);
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         if (ek.thePlayer.fallDistance > 3.0F) {
            this.falling = true;
         } else if (this.falling && ek.thePlayer.onGround) {
            updateEvent.setY(updateEvent.getY() - 0.125);
            updateEvent.setOnGround(false);
            this.falling = false;
         }
      }
   }
}
