import com.moon.events.subscription.Subscribe;

public class TimerNormal extends ModuleReference<Timer> {
   public TimerNormal() {
      super(Timer.class);
   }

   @Override
   public void onDisable() {
      minecraft.timer.timerSpeed = 1.0F;
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         minecraft.timer.timerSpeed = minecraft.thePlayer.ticksExisted % this.module().getTicks().getValue() != 0.0F && this.module().getTickDelay().getValue()
            ? 1.0F
            : this.module().getSpeed().getValue();
      }
   }
}
