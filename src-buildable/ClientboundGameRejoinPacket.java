import org.jetbrains.annotations.ApiStatus.Internal;

public class ClientboundGameRejoinPacket extends ClientboundGameEventPacket {
   public static final int protocolVersion = 1;

   @Internal
   public ClientboundGameRejoinPacket(String text, String text2, String text3, String text4) {
      super(1, text, text2, text3, text4);
   }

   @Internal
   public ClientboundGameRejoinPacket(RewoundPacketBuffer rewoundPacketBuffer) {
      super(rewoundPacketBuffer);
   }

   @Override
   protected int getProtocolVersion() {
      return 1;
   }
}
