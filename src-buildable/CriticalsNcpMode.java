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
         if (this.stopwatch.hasElapsed(this.module().getDelay().getValue().intValue())) {
            if (attackEvent.getTarget().hurtResistantTime <= 13) {
               double[] doubleValueArray = new double[]{0.0624F, 0.0, 1.13E-4F, 0.0};

               for (double doubleValue : doubleValueArray) {
                  minecraft.thePlayer
                     .sendQueue
                     .addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(minecraft.thePlayer.posX, minecraft.thePlayer.posY + doubleValue, minecraft.thePlayer.posZ, false));
               }

               this.stopwatch.reset();
            }
         }
      }
   }

   private boolean canCrit() {
      return minecraft.thePlayer.onGround
         && !MoonClient.getInstance().getModuleManager().<Module>getByClass(Speed.class).isEnabled()
         && !minecraft.gameSettings.keyBindJump.isKeyDown()
         && minecraft.thePlayer.fallDistance == 0.0F;
   }
}
