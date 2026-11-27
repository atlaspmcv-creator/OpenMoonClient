import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C03PacketPlayer;

public class CriticalsNcpMode extends ModuleReference<Criticals> {
   private final Stopwatch stopwatch = new Stopwatch();

   public CriticalsNcpMode() {
      super(Criticals.class);
   }

   @Subscribe
   public void onAttack(AttackEvent attackEvent) {
      if (this.canCrit()) {
         if (this.stopwatch.hasElapsed(this.module().el().getValue().intValue())) {
            if (attackEvent.getTarget().hurtResistantTime <= 13) {
               double[] doubleValueArray = new double[]{0.0624F, 0.0, 1.13E-4F, 0.0};

               for (double doubleValue : doubleValueArray) {
                  ek.thePlayer
                     .sendQueue
                     .addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(ek.thePlayer.posX, ek.thePlayer.posY + doubleValue, ek.thePlayer.posZ, false));
               }

               this.stopwatch.reset();
            }
         }
      }
   }

   private boolean canCrit() {
      return ek.thePlayer.onGround
         && !MoonClient.getInstance().getModuleManager().<Module>getByClass(Speed.class).isEnabled()
         && !ek.gameSettings.keyBindJump.isKeyDown()
         && ek.thePlayer.fallDistance == 0.0F;
   }
}
