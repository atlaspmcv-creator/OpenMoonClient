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
   protected boolean read(RewoundPacketBuffer rewoundPacketBuffer) {
      if (!super.read(rewoundPacketBuffer)) {
         return false;
      }

      this.L = rewoundPacketBuffer.readString();
      return true;
   }

   @Override
   public void write(RewoundPacketBuffer rewoundPacketBuffer) {
      super.write(rewoundPacketBuffer);
      rewoundPacketBuffer.writeString(this.L);
   }

   @Override
   protected int getProtocolVersion() {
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
