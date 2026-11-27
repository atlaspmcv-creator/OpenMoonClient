import com.moon.events.subscription.Subscribe;

public class CriticalsVulcanMode extends ModuleReference<Criticals> {
   private final Stopwatch stopwatch = new Stopwatch();
   private boolean criticalActive = false;
   private int phase = 0;

   public CriticalsVulcanMode() {
      super(Criticals.class);
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         if (minecraft.thePlayer.onGround && this.criticalActive) {
            this.phase++;
            switch (this.phase) {
               case 1:
                  updateEvent.setY(updateEvent.getY() + 0.07);
                  break;
               case 2:
                  updateEvent.setY(updateEvent.getY() + 0.04);
                  break;
               case 3:
                  updateEvent.setY(updateEvent.getY() + 0.03);
                  this.criticalActive = false;
                  break;
               default:
                  this.criticalActive = false;
            }

            updateEvent.setOnGround(false);
         } else {
            this.criticalActive = false;
            this.phase = 0;
         }
      }
   }

   @Subscribe
   public void onAttack(AttackEvent attackEvent) {
      if (minecraft.thePlayer.onGround && !minecraft.thePlayer.isOnLadder() && this.stopwatch.checkAndReset(this.module().getDelay().getValue().intValue())) {
         if (attackEvent.getTarget().isDead) {
            return;
         }

         this.criticalActive = true;
         minecraft.thePlayer.onCriticalHit(attackEvent.getTarget());
      }
   }
}
