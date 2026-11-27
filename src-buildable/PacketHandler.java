@FunctionalInterface
public interface PacketHandler<T extends ClientboundRewoundPacket> {
   void handle(T clientboundRewoundPacket);
}
