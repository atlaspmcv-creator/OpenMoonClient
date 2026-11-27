import com.moon.events.subscription.Subscribe;

public class CriticalsVerusMode extends ModuleReference<Criticals> {
   private final Stopwatch stopwatch = new Stopwatch();
   private boolean criticalJump = false;
   private int jumpPhase = 0;

   public CriticalsVerusMode() {
      super(Criticals.class);
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         if (ek.thePlayer.onGround && this.criticalJump) {
            this.jumpPhase++;
            switch (this.jumpPhase) {
               case 1:
                  updateEvent.setY(updateEvent.getY() + 0.419999986886978);
                  break;
               case 2:
                  updateEvent.setY(updateEvent.getY() + 0.341599985361099);
                  break;
               case 3:
                  updateEvent.setY(updateEvent.getY() + 0.186367980844497);
                  this.criticalJump = false;
                  break;
               default:
                  this.criticalJump = false;
            }

            updateEvent.setOnGround(false);
         } else {
            this.criticalJump = false;
            this.jumpPhase = 0;
         }
      }
   }

   @Subscribe
   public void onAttack(AttackEvent attackEvent) {
      if (ek.thePlayer.onGround && !ek.thePlayer.isOnLadder() && this.stopwatch.checkAndReset(this.module().el().getValue().intValue())) {
         if (attackEvent.getTarget().isDead) {
            return;
         }

         this.criticalJump = true;
         ek.thePlayer.onCriticalHit(attackEvent.getTarget());
      }
   }
}
