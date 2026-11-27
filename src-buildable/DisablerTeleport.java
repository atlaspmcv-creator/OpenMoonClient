import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;

public class DisablerTeleport extends ModuleReference<Disabler> {
   public DisablerTeleport() {
      super(Disabler.class);
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (packetEvent.getPacket() instanceof C03PacketPlayer) {
         if (ek.thePlayer.ticksExisted % this.module().gy().getValue() == 0) {
            double doubleValue = Math.round(ek.thePlayer.posY / 0.015625) * 0.015625;
            ek.thePlayer.setPosition(ek.thePlayer.posX, doubleValue, ek.thePlayer.posZ);
            packetEvent.setCancelled(true);
            ek.thePlayer.sendQueue.m(new C03PacketPlayer.C04PacketPlayerPosition(ek.thePlayer.posX, ek.thePlayer.posY, ek.thePlayer.posZ, true));
            ek.thePlayer.sendQueue.m(new C03PacketPlayer.C04PacketPlayerPosition(ek.thePlayer.posX, ek.thePlayer.posY - 11.725, ek.thePlayer.posZ, false));
         }
      } else if (packetEvent.getPacket() instanceof S08PacketPlayerPosLook s08PacketPlayerPosLook) {
         if (ek.thePlayer == null || ek.thePlayer.ticksExisted <= 0) {
            return;
         }

         ek.thePlayer.sendQueue.m(new C03PacketPlayer.C06PacketPlayerPosLook(s08PacketPlayerPosLook.getX(), s08PacketPlayerPosLook.getY(), s08PacketPlayerPosLook.getZ(), s08PacketPlayerPosLook.getYaw(), s08PacketPlayerPosLook.getPitch(), true));
         packetEvent.setCancelled(true);
      }
   }
}
