import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C03PacketPlayer;

public class AntiVoidPacket extends AntiVoidModeBase {
   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE && ek.thePlayer.fallDistance > this.module().gL().getValue() && !this.hasGroundBelow()) {
         ek.thePlayer
            .sendQueue
            .m(new C03PacketPlayer.C04PacketPlayerPosition(ek.thePlayer.posX, ek.thePlayer.posY + ek.thePlayer.fallDistance, ek.thePlayer.posZ, false));
      }
   }
}
