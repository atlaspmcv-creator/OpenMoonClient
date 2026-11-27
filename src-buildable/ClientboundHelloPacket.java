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
      this.E = (Environment)Environment.getById(rewoundPacketBuffer.aa()).orElseThrow(() -> new IllegalArgumentException("Invalid environment ID"));
      rewoundPacketBuffer.ad();
   }

   @Override
   public void a(RewoundPacketBuffer rewoundPacketBuffer) {
      rewoundPacketBuffer.b(this.E.getId());
   }

   public Environment r() {
      return this.E;
   }

   @Override
   public String toString() {
      return "ClientboundHelloPacket{environment=" + this.E + "}";
   }
}
