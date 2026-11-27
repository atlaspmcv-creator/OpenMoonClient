import org.jetbrains.annotations.ApiStatus.Internal;

public abstract class VersionedPacket implements RewoundPacket {
   protected int version;

   @Internal
   public VersionedPacket(int value) {
      this.version = value;
   }

   @Internal
   public VersionedPacket(RewoundPacketBuffer rewoundPacketBuffer) {
      this.read(rewoundPacketBuffer);
   }

   protected abstract boolean read(RewoundPacketBuffer rewoundPacketBuffer);

   @Override
   public void write(RewoundPacketBuffer rewoundPacketBuffer) {
      rewoundPacketBuffer.writeVarInt(this.version);
   }

   public int getVersion() {
      return this.version;
   }

   @Override
   public String toString() {
      return "VersionedPacket{version=" + this.version + "}";
   }
}
