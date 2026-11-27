import org.jetbrains.annotations.ApiStatus.Internal;

public class ClientboundGameStartPacket extends ClientboundGameEventPacket {
   public static final int ae = 1;

   @Internal
   public ClientboundGameStartPacket(String text, String text2, String text3, String text4) {
      super(1, text, text2, text3, text4);
   }

   @Internal
   public ClientboundGameStartPacket(RewoundPacketBuffer rewoundPacketBuffer) {
      super(rewoundPacketBuffer);
   }

   @Override
   protected int t() {
      return 1;
   }
}
