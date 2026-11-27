import org.jetbrains.annotations.ApiStatus.Internal;

public interface RewoundPacket {
   @Internal
   void a(RewoundPacketBuffer rewoundPacketBuffer);

   @Internal
   default String h() {
      return RewoundAPI.a().e().b((Class<? extends RewoundPacket>)this.getClass());
   }
}
