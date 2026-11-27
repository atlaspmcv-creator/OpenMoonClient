import org.jetbrains.annotations.ApiStatus.Internal;

public abstract class VersionedClientboundPacket extends VersionedPacket implements ClientboundRewoundPacket {
   @Internal
   public VersionedClientboundPacket(int value) {
      super(value);
   }

   @Internal
   public VersionedClientboundPacket(RewoundPacketBuffer rewoundPacketBuffer) {
      super(rewoundPacketBuffer);
   }

   @Override
   protected boolean read(RewoundPacketBuffer rewoundPacketBuffer) {
      this.version = rewoundPacketBuffer.readVarInt();
      return this.I();
   }

   @Override
   public void write(RewoundPacketBuffer rewoundPacketBuffer) {
      rewoundPacketBuffer.writeVarInt(this.version);
   }

   protected abstract int getProtocolVersion();

   @Internal
   public boolean I() {
      return this.getVersion() == this.getProtocolVersion();
   }
}
