@FunctionalInterface
public interface PacketErrorHandler {
   void onError(ErrorReason errorReason);
}
