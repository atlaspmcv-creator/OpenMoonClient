import lombok.Generated;
import net.minecraft.network.Packet;

public class PacketEvent extends CancellableEvent {
   private final boolean outgoing;
   private Packet packet;

   @Generated
   public boolean isOutgoing() {
      return this.outgoing;
   }

   @Generated
   public Packet getPacket() {
      return this.packet;
   }

   @Generated
   public PacketEvent setPacket(Packet packet2) {
      this.packet = packet2;
      return this;
   }

   @Generated
   public PacketEvent(boolean flag, Packet packet2) {
      this.outgoing = flag;
      this.packet = packet2;
   }
}
