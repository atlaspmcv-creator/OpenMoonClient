import com.moon.events.subscription.Subscribe;

public class VelocityWatchdogMode extends ModuleReference<Velocity> {
   private boolean velocityActive;
   private double velocityY;
   private int ticksSinceVelocity;

   public VelocityWatchdogMode() {
      super(Velocity.class);
   }

   @Override
   public void onEnable() {
      super.onEnable();
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() == TickEvent.a.PRE) {
         this.module().setSuffix("Watchdog");
      }
   }

   @Subscribe
   public void onVelocity(VelocityEvent velocityEvent) {
      double doubleValue = velocityEvent.getMotion().y;
      if (doubleValue > 0.0) {
         this.velocityY = doubleValue;
         this.velocityActive = true;
         this.ticksSinceVelocity = 0;
      }

      velocityEvent.setCancelHorizontal(true);
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE && this.velocityActive) {
         if (this.ticksSinceVelocity == 3 && !MoonClient.getInstance().getModuleManager().<Module>getByClass(Speed.class).isEnabled()) {
            minecraft.thePlayer.motionY = -0.0784;
         }

         this.ticksSinceVelocity++;
      }
   }

   private void applyModifiers(MutableVector3d mutableVector3d) {
   }
}
