import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.util.EnumFacing;

public class PostAutoBlock extends AutoBlockHandler {
   private boolean blocking;

   @Override
   public void onPacket(PacketEvent packetEvent) {
   }

   @Override
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.POST && this.killAura.getTargetSelector().hasTarget() && this.isHoldingSword()) {
         minecraft.playerController.sendUseItem(minecraft.thePlayer, minecraft.theWorld, minecraft.thePlayer.getHeldItem());
         this.blocking = true;
      }
   }

   @Override
   public void reset() {
      this.blocking = false;
   }

   @Override
   public void disable() {
      if (this.blocking) {
         minecraft.thePlayer
            .sendQueue
            .addToSendQueue(
               new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.RELEASE_USE_ITEM, C08PacketPlayerBlockPlacement.field_179726_a, EnumFacing.DOWN)
            );
      }
   }

   @Override
   public void unblock() {
      if (this.killAura.getUnblockOnAttack().getValue() && this.blocking) {
         minecraft.playerController.syncCurrentPlayItem();
         minecraft.thePlayer
            .sendQueue
            .addToSendQueue(
               new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.RELEASE_USE_ITEM, C08PacketPlayerBlockPlacement.field_179726_a, EnumFacing.DOWN)
            );
         this.blocking = false;
      }
   }

   @Override
   public void reblock() {
      if (this.killAura.getUnblockOnAttack().getValue() && !this.blocking && this.isHoldingSword()) {
         minecraft.playerController.sendUseItem(minecraft.thePlayer, minecraft.theWorld, minecraft.thePlayer.getHeldItem());
         this.blocking = true;
      }
   }
}
