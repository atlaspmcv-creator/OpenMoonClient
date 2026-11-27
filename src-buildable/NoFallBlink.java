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
      this.packets.forEach(minecraft.thePlayer.sendQueue::m);
      this.packets.clear();
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (packetEvent.isOutgoing()) {
         if (minecraft.thePlayer.fallDistance >= 2.5 && !minecraft.thePlayer.capabilities.isFlying && !minecraft.thePlayer.capabilities.allowFlying && this.hasGroundBelow()) {
            this.packets.add(packetEvent.getPacket());
            packetEvent.setCancelled(true);
         } else if (minecraft.thePlayer.onGround
            || minecraft.thePlayer.fallDistance <= 2.0F
            || minecraft.thePlayer.posY < 0.0
            || minecraft.thePlayer.isDead
            || minecraft.playerController.isSpectator()) {
            this.packets.forEach(minecraft.thePlayer.sendQueue::m);
            this.packets.clear();
         }
      }
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE && minecraft.thePlayer.fallDistance >= 2.5 && this.hasGroundBelow()) {
         updateEvent.setOnGround(true);
      }
   }

   public boolean hasGroundBelow() {
      if (minecraft.thePlayer == null) {
         return true;
      }

      for (int value = 0; value < minecraft.thePlayer.posY + minecraft.thePlayer.getEyeHeight(); value++) {
         AxisAlignedBB box = minecraft.thePlayer.getEntityBoundingBox().offset(0.0, -value, 0.0);
         if (!minecraft.theWorld.getCollidingBoundingBoxes(minecraft.thePlayer, box).isEmpty()) {
            return true;
         }
      }

      return false;
   }
}
