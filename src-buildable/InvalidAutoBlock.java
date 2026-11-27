import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public class InvalidAutoBlock extends AutoBlockHandler {
   private boolean blocking;
   private int lastPlaceTick;

   @Override
   public void onPacket(PacketEvent packetEvent) {
   }

   @Override
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         if (this.isHoldingSword() && this.killAura.getTargetSelector().getTarget() != null) {
            if (!this.blocking) {
               minecraft.thePlayer.sendQueue.m(new C08PacketPlayerBlockPlacement(null));
               this.lastPlaceTick = minecraft.thePlayer.ticksExisted;
            }

            this.blocking = true;
         } else if ((!this.isHoldingSword() || this.killAura.getTargetSelector().getTarget() == null) && this.blocking) {
            minecraft.thePlayer.sendQueue.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN));
            this.blocking = false;
         }
      }
   }

   @Override
   public void reset() {
      this.blocking = false;
   }

   @Override
   public void disable() {
      if (this.blocking) {
         int value = minecraft.thePlayer.inventory.currentItem;
         minecraft.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(value % 8 + 1));
         minecraft.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(value));
      }
   }

   @Override
   public void unblock() {
      this.blocking = false;
   }

   @Override
   public void reblock() {
      if (!this.blocking && this.lastPlaceTick != minecraft.thePlayer.ticksExisted) {
         minecraft.thePlayer.sendQueue.m(new C08PacketPlayerBlockPlacement(null));
      }
   }
}
