import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;

public class SpoofAutoBlock extends AutoBlockHandler {
   private boolean spoofed;

   @Override
   public void onPacket(PacketEvent packetEvent) {
   }

   @Override
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         if (this.spoofed) {
            int value = minecraft.thePlayer.inventory.currentItem;
            minecraft.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(value % 8 + 1));
            minecraft.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(value));
            this.spoofed = false;
         }

         if (this.isHoldingSword() && this.killAura.getTargetSelector().getTarget() != null) {
            minecraft.thePlayer.sendQueue.addToSendQueue(new C08PacketPlayerBlockPlacement(minecraft.thePlayer.getCurrentEquippedItem()));
            this.spoofed = true;
         }
      }
   }

   @Override
   public void reset() {
      this.spoofed = false;
   }

   @Override
   public void disable() {
   }

   @Override
   public void unblock() {
      if (this.spoofed) {
         int value = minecraft.thePlayer.inventory.currentItem;
         minecraft.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(value % 8 + 1));
         minecraft.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(value));
         this.spoofed = false;
      }
   }

   @Override
   public void reblock() {
   }
}
