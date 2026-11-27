import org.jetbrains.annotations.ApiStatus.Internal;

public class ServerboundPartyInfoPacket extends VersionedServerboundPacket {
   private static final int packetVersion = 2;

   public ServerboundPartyInfoPacket() {
      super(2);
   }

   @Internal
   public ServerboundPartyInfoPacket(RewoundPacketBuffer rewoundPacketBuffer) {
      super(rewoundPacketBuffer);
   }
}
