import org.jetbrains.annotations.ApiStatus.Internal;

public class ServerboundPlayerInfoPacket extends VersionedServerboundPacket {
   private static final int ao = 1;

   public ServerboundPlayerInfoPacket() {
      super(1);
   }

   @Internal
   public ServerboundPlayerInfoPacket(RewoundPacketBuffer rewoundPacketBuffer) {
      super(rewoundPacketBuffer);
   }
}
