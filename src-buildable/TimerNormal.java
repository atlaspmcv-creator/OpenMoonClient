import com.moon.events.subscription.Subscribe;

public class TimerNormal extends ModuleReference<Timer> {
   public TimerNormal() {
      super(Timer.class);
   }

   @Override
   public void onDisable() {
      ek.timer.timerSpeed = 1.0F;
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         ek.timer.timerSpeed = ek.thePlayer.ticksExisted % this.module().jj().getValue() != 0.0F && this.module().ji().getValue()
            ? 1.0F
            : this.module().jg().getValue();
      }
   }
}
