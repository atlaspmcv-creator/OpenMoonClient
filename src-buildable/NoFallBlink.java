import com.moon.events.subscription.Subscribe;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.Packet;
import net.minecraft.util.AxisAlignedBB;

public class NoFallBlink extends ModuleReference<NoFall> {
   private final List<Packet<?>> packets = new ArrayList<>();

   public NoFallBlink() {
      super(NoFall.class);
   }

   @Override
   public void onDisable() {
      this.packets.forEach(ek.thePlayer.sendQueue::m);
      this.packets.clear();
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (packetEvent.isOutgoing()) {
         if (ek.thePlayer.fallDistance >= 2.5 && !ek.thePlayer.capabilities.isFlying && !ek.thePlayer.capabilities.allowFlying && this.hasGroundBelow()) {
            this.packets.add(packetEvent.getPacket());
            packetEvent.setCancelled(true);
         } else if (ek.thePlayer.onGround
            || ek.thePlayer.fallDistance <= 2.0F
            || ek.thePlayer.posY < 0.0
            || ek.thePlayer.isDead
            || ek.playerController.isSpectator()) {
            this.packets.forEach(ek.thePlayer.sendQueue::m);
            this.packets.clear();
         }
      }
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE && ek.thePlayer.fallDistance >= 2.5 && this.hasGroundBelow()) {
         updateEvent.setOnGround(true);
      }
   }

   public boolean hasGroundBelow() {
      if (ek.thePlayer == null) {
         return true;
      }

      for (int value = 0; value < ek.thePlayer.posY + ek.thePlayer.getEyeHeight(); value++) {
         AxisAlignedBB box = ek.thePlayer.getEntityBoundingBox().offset(0.0, -value, 0.0);
         if (!ek.theWorld.getCollidingBoundingBoxes(ek.thePlayer, box).isEmpty()) {
            return true;
         }
      }

      return false;
   }
}
