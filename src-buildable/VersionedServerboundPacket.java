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
   protected boolean b(RewoundPacketBuffer rewoundPacketBuffer) {
      this.version = rewoundPacketBuffer.aa();
      return true;
   }

   @Override
   public void a(RewoundPacketBuffer rewoundPacketBuffer) {
      rewoundPacketBuffer.b(this.version);
   }
}
