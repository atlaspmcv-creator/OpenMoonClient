import org.jetbrains.annotations.ApiStatus.Internal;

@Internal
public interface RewoundMod {
   void onRegistered();

   boolean send(RewoundPacket rewoundPacket);

   boolean isAvailable();
}
