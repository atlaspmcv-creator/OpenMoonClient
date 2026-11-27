public interface PacketSubscription<T extends ClientboundRewoundPacket> {
   void a(PacketErrorHandler packetErrorHandler);
}
