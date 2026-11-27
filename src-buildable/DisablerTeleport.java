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
         if (minecraft.thePlayer.ticksExisted % this.module().getTeleportDelay().getValue() == 0) {
            double doubleValue = Math.round(minecraft.thePlayer.posY / 0.015625) * 0.015625;
            minecraft.thePlayer.setPosition(minecraft.thePlayer.posX, doubleValue, minecraft.thePlayer.posZ);
            packetEvent.setCancelled(true);
            minecraft.thePlayer.sendQueue.m(new C03PacketPlayer.C04PacketPlayerPosition(minecraft.thePlayer.posX, minecraft.thePlayer.posY, minecraft.thePlayer.posZ, true));
            minecraft.thePlayer.sendQueue.m(new C03PacketPlayer.C04PacketPlayerPosition(minecraft.thePlayer.posX, minecraft.thePlayer.posY - 11.725, minecraft.thePlayer.posZ, false));
         }
      } else if (packetEvent.getPacket() instanceof S08PacketPlayerPosLook s08PacketPlayerPosLook) {
         if (minecraft.thePlayer == null || minecraft.thePlayer.ticksExisted <= 0) {
            return;
         }

         minecraft.thePlayer.sendQueue.m(new C03PacketPlayer.C06PacketPlayerPosLook(s08PacketPlayerPosLook.getX(), s08PacketPlayerPosLook.getY(), s08PacketPlayerPosLook.getZ(), s08PacketPlayerPosLook.getYaw(), s08PacketPlayerPosLook.getPitch(), true));
         packetEvent.setCancelled(true);
      }
   }
}
