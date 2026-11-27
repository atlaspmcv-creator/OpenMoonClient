import org.jetbrains.annotations.ApiStatus.Internal;

public interface RewoundPacket {
   @Internal
   void write(RewoundPacketBuffer rewoundPacketBuffer);

   @Internal
   default String getRegistryName() {
      return RewoundAPI.getInstance().getPacketRegistry().nameFor((Class<? extends RewoundPacket>)this.getClass());
   }
}
