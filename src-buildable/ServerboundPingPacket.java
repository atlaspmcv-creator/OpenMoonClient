import org.jetbrains.annotations.ApiStatus.Internal;

public class ServerboundPingPacket extends VersionedServerboundPacket {
   private static final int packetVersion = 1;

   public ServerboundPingPacket() {
      super(1);
   }

   @Internal
   public ServerboundPingPacket(RewoundPacketBuffer rewoundPacketBuffer) {
      super(rewoundPacketBuffer);
   }
}
