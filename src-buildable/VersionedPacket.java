import org.jetbrains.annotations.ApiStatus.Internal;

public abstract class VersionedPacket implements RewoundPacket {
   protected int version;

   @Internal
   public VersionedPacket(int value) {
      this.version = value;
   }

   @Internal
   public VersionedPacket(RewoundPacketBuffer rewoundPacketBuffer) {
      this.b(rewoundPacketBuffer);
   }

   protected abstract boolean b(RewoundPacketBuffer rewoundPacketBuffer);

   @Override
   public void a(RewoundPacketBuffer rewoundPacketBuffer) {
      rewoundPacketBuffer.b(this.version);
   }

   public int n() {
      return this.version;
   }

   @Override
   public String toString() {
      return "VersionedPacket{version=" + this.version + "}";
   }
}
