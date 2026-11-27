import org.jetbrains.annotations.ApiStatus.Internal;

public abstract class VersionedServerboundPacket extends VersionedPacket implements RewoundPacket {
   @Internal
   public VersionedServerboundPacket(int value) {
      super(value);
   }

   @Internal
   public VersionedServerboundPacket(RewoundPacketBuffer rewoundPacketBuffer) {
      super(rewoundPacketBuffer);
   }

   @Override
   protected boolean read(RewoundPacketBuffer rewoundPacketBuffer) {
      this.version = rewoundPacketBuffer.readVarInt();
      return true;
   }

   @Override
   public void write(RewoundPacketBuffer rewoundPacketBuffer) {
      rewoundPacketBuffer.writeVarInt(this.version);
   }
}
