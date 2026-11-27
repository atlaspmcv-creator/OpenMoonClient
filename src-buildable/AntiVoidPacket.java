import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C03PacketPlayer;

public class AntiVoidPacket extends AntiVoidModeBase {
   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE && minecraft.thePlayer.fallDistance > this.module().getFallDistance().getValue() && !this.hasGroundBelow()) {
         minecraft.thePlayer
            .sendQueue
            .m(new C03PacketPlayer.C04PacketPlayerPosition(minecraft.thePlayer.posX, minecraft.thePlayer.posY + minecraft.thePlayer.fallDistance, minecraft.thePlayer.posZ, false));
      }
   }
}
