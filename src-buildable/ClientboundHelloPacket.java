import net.hypixel.data.region.Environment;
import org.jetbrains.annotations.ApiStatus.Internal;

public class ClientboundHelloPacket implements ClientboundRewoundPacket {
   private final Environment E;

   @Internal
   public ClientboundHelloPacket(Environment environment) {
      this.E = environment;
   }

   @Internal
   public ClientboundHelloPacket(RewoundPacketBuffer rewoundPacketBuffer) {
      this.E = (Environment)Environment.getById(rewoundPacketBuffer.readVarInt()).orElseThrow(() -> new IllegalArgumentException("Invalid environment ID"));
      rewoundPacketBuffer.skipReadableBytes();
   }

   @Override
   public void write(RewoundPacketBuffer rewoundPacketBuffer) {
      rewoundPacketBuffer.writeVarInt(this.E.getId());
   }

   public Environment getEnvironment() {
      return this.E;
   }

   @Override
   public String toString() {
      return "ClientboundHelloPacket{environment=" + this.E + "}";
   }
}
