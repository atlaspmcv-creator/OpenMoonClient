import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.util.BlockPos;

public class DisablerSentinel extends ModuleReference<Disabler> {
   public DisablerSentinel() {
      super(Disabler.class);
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (packetEvent.getPacket() instanceof C03PacketPlayer c03PacketPlayer) {
         double doubleValue = Math.round(minecraft.thePlayer.posY / 0.015625) * 0.015625;
         BlockPos pos = new BlockPos(minecraft.thePlayer.posX, 255.0, minecraft.thePlayer.posZ);
         minecraft.thePlayer.sendQueue.m(new C08PacketPlayerBlockPlacement(pos, 4, null, 0.0F, 1.0F, 0.0F));
         c03PacketPlayer.Y(doubleValue);
         c03PacketPlayer.da(true);
      }
   }
}
