import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public class WatchdogAutoBlock extends AutoBlockHandler {
   private boolean blocking;
   private int previousSlot = Integer.MAX_VALUE;
   private int blockCooldown;

   @Override
   public void onPacket(PacketEvent packetEvent) {
      if (packetEvent.getPacket() instanceof C07PacketPlayerDigging || packetEvent.getPacket() instanceof C09PacketHeldItemChange) {
         this.blocking = false;
      }
   }

   @Override
   public void onUpdate(UpdateEvent updateEvent) {
      int value = minecraft.thePlayer.inventory.currentItem;
      if (updateEvent.getPhase() == UpdateEvent.Phase.BEFORE) {
         if (this.isHoldingSword() && this.killAura.getTargetSelector().getTarget() != null) {
            if (this.killAura.getWatchdogAlternative().getValue()) {
               minecraft.thePlayer.sendQueue.addToSendQueue(new C08PacketPlayerBlockPlacement(null));
               this.blocking = true;
            } else if (MoonProtocolManager.getInstance().getProtocolVersion() != GameVersion.R1_12_2.version().getVersion()) {
               ChatUtils.sendMessage("Please use 1.12 for autoblock");
            } else if (!this.blocking && --this.blockCooldown <= 0) {
               minecraft.thePlayer.sendQueue.m(new RawVarIntPacket(32, 0));
               this.blocking = true;
               this.blockCooldown = 3;
            } else if (this.blocking && minecraft.thePlayer.ticksExisted % 3 == 0) {
               minecraft.thePlayer.sendQueue.m(new RawVarIntPacket(32, 1));
               this.blockCooldown = 3;
            }
         } else if ((!this.isHoldingSword() || this.killAura.getTargetSelector().getTarget() == null) && this.blocking) {
            minecraft.thePlayer.sendQueue.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN));
            this.blocking = false;
            this.blockCooldown = 0;
         }
      }
   }

   @Override
   public void reset() {
      this.previousSlot = minecraft.thePlayer.inventory.currentItem;
      this.blocking = false;
   }

   @Override
   public void disable() {
      if (this.blocking) {
         minecraft.thePlayer.sendQueue.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN));
         this.blocking = false;
      }
   }

   @Override
   public void unblock() {
   }

   @Override
   public void reblock() {
   }

   private boolean hasValidSlot() {
      return this.previousSlot < 10;
   }
}
