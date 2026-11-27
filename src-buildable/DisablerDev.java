import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C03PacketPlayer;

public class DisablerDev extends ModuleReference<Disabler> {
   private int counter;

   public DisablerDev() {
      super(Disabler.class);
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (packetEvent.getPacket() instanceof C03PacketPlayer) {
      }
   }
}
