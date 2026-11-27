import org.jetbrains.annotations.ApiStatus.Internal;

public class ClientboundPingPacket extends VersionedClientboundPacket {
   private static final int K = 1;
   private String L;

   @Internal
   public ClientboundPingPacket(String text) {
      super(1);
      this.L = text;
   }

   @Internal
   public ClientboundPingPacket(RewoundPacketBuffer rewoundPacketBuffer) {
      super(rewoundPacketBuffer);
   }

   @Override
   protected boolean b(RewoundPacketBuffer rewoundPacketBuffer) {
      if (!super.b(rewoundPacketBuffer)) {
         return false;
      }

      this.L = rewoundPacketBuffer.ab();
      return true;
   }

   @Override
   public void a(RewoundPacketBuffer rewoundPacketBuffer) {
      super.a(rewoundPacketBuffer);
      rewoundPacketBuffer.g(this.L);
   }

   @Override
   protected int t() {
      return 1;
   }

   public String D() {
      return this.L;
   }

   @Override
   public String toString() {
      return "ClientboundPingPacket{response='" + this.L + "'} " + super.toString();
   }
}
