public interface PacketSubscription<T extends ClientboundRewoundPacket> {
   void onError(PacketErrorHandler packetErrorHandler);
}
