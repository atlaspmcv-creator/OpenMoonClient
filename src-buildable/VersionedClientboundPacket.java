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
   protected boolean b(RewoundPacketBuffer rewoundPacketBuffer) {
      this.version = rewoundPacketBuffer.aa();
      return this.I();
   }

   @Override
   public void a(RewoundPacketBuffer rewoundPacketBuffer) {
      rewoundPacketBuffer.b(this.version);
   }

   protected abstract int t();

   @Internal
   public boolean I() {
      return this.n() == this.t();
   }
}
