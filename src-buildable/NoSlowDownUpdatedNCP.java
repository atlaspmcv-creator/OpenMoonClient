import com.moon.events.subscription.Subscribe;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public class NoSlowDownUpdatedNCP extends ModuleReference<NoSlowDown> {
   private KillAura killAura;
   private final List<Packet> queuedPackets = new CopyOnWriteArrayList<>();
   private boolean blockingQueued;

   public NoSlowDownUpdatedNCP() {
      super(NoSlowDown.class);
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      this.resolveKillAura();
      if (ek.thePlayer.Lx() && ek.thePlayer.isUsingItem() && !ek.thePlayer.isBlocking() && updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         ek.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(ek.thePlayer.inventory.currentItem + 1));
         ek.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(ek.thePlayer.inventory.currentItem));
      }
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      this.resolveKillAura();
      EntityLivingBase entity = this.killAura.eZ().getTarget();
      if (packetEvent.getPacket() instanceof C03PacketPlayer && (entity == null || !this.killAura.isEnabled())) {
         if (ek.thePlayer.isBlocking()) {
            this.queuedPackets.add(packetEvent.getPacket());
            packetEvent.setCancelled(true);
            if (this.queuedPackets.size() > 5) {
               ek.thePlayer.sendQueue.m(this.queuedPackets.get(0));
               ek.thePlayer.sendQueue.m(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN));

               for (int value = 1; value < this.queuedPackets.size(); value++) {
                  Packet packet = this.queuedPackets.get(value);
                  ek.thePlayer.sendQueue.m(packet);
               }

               this.queuedPackets.clear();
               ek.thePlayer.sendQueue.m(new C08PacketPlayerBlockPlacement(ek.thePlayer.getHeldItem()));
            }

            this.blockingQueued = true;
         } else if (this.blockingQueued && this.queuedPackets.size() > 3) {
            ek.thePlayer.sendQueue.m(this.queuedPackets.get(0));
            ek.thePlayer.sendQueue.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN));
            if (this.queuedPackets.size() > 1) {
               for (int value2 = 1; value2 < this.queuedPackets.size(); value2++) {
                  Packet packet2 = this.queuedPackets.get(value2);
                  ek.thePlayer.sendQueue.m(packet2);
               }

               this.queuedPackets.clear();
            }

            this.blockingQueued = false;
         } else if (this.blockingQueued) {
            this.queuedPackets.add(packetEvent.getPacket());
            packetEvent.setCancelled(true);
         }
      }
   }

   private void resolveKillAura() {
      if (this.killAura == null) {
         this.killAura = MoonClient.getInstance().getModuleManager().getByClass(KillAura.class);
      }
   }
}
