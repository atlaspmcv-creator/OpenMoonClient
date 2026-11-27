import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C0FPacketConfirmTransaction;
import net.minecraft.network.play.server.S07PacketRespawn;

public class DisablerUniverso extends ModuleReference<Disabler> {
   private boolean spoofTransactions;

   public DisablerUniverso() {
      super(Disabler.class);
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (packetEvent.getPacket() instanceof S07PacketRespawn) {
         this.spoofTransactions = true;
      } else if (packetEvent.getPacket() instanceof C02PacketUseEntity) {
         this.spoofTransactions = false;
      } else if (packetEvent.getPacket() instanceof C03PacketPlayer && minecraft.thePlayer.ticksExisted <= 10) {
         this.spoofTransactions = true;
      } else if (packetEvent.getPacket() instanceof C0FPacketConfirmTransaction c0FPacketConfirmTransaction) {
         short shortValue = c0FPacketConfirmTransaction.getUid();
         boolean flag = this.spoofTransactions && minecraft.thePlayer.ticksExisted <= 350;
         if (flag) {
            c0FPacketConfirmTransaction.b((short)(minecraft.thePlayer.ticksExisted % 2 == 0 ? -32768 : 32767));
         }
      }
   }
}
