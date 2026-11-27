import java.util.Optional;
import net.hypixel.data.type.ServerType;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

public class ClientboundLocationPacket extends VersionedClientboundPacket implements RequiredRewoundPacket {
   public static final int af = 1;
   private String serverName;
   @Nullable
   private ServerType ag;
   @Nullable
   private String ah;
   @Nullable
   private String V;
   @Nullable
   private String W;

   @Internal
   public ClientboundLocationPacket(String text, @Nullable ServerType serverType, @Nullable String text2, @Nullable String text3, @Nullable String text4) {
      super(1);
      this.serverName = text;
      this.ag = serverType;
      this.ah = text2;
      this.V = text3;
      this.W = text4;
   }

   @Internal
   public ClientboundLocationPacket(RewoundPacketBuffer rewoundPacketBuffer) {
      super(rewoundPacketBuffer);
   }

   @Override
   protected boolean b(RewoundPacketBuffer rewoundPacketBuffer) {
      if (!super.b(rewoundPacketBuffer)) {
         return false;
      }

      this.serverName = rewoundPacketBuffer.ab();
      this.ag = rewoundPacketBuffer.a(RewoundPacketBuffer::ab).<ServerType>flatMap(ServerType::valueOf).orElse(null);
      this.ah = rewoundPacketBuffer.b(RewoundPacketBuffer::ab);
      this.V = rewoundPacketBuffer.b(RewoundPacketBuffer::ab);
      this.W = rewoundPacketBuffer.b(RewoundPacketBuffer::ab);
      return true;
   }

   @Override
   public void a(RewoundPacketBuffer rewoundPacketBuffer) {
      super.a(rewoundPacketBuffer);
      rewoundPacketBuffer.g(this.serverName);
      rewoundPacketBuffer.a(this.ag, (rewoundPacketBuffer2, serverType) -> rewoundPacketBuffer2.g(serverType.name()));
      rewoundPacketBuffer.a(this.ah, RewoundPacketBuffer::g);
      rewoundPacketBuffer.a(this.V, RewoundPacketBuffer::g);
      rewoundPacketBuffer.a(this.W, RewoundPacketBuffer::g);
   }

   @Override
   protected int t() {
      return 1;
   }

   public String J() {
      return this.serverName;
   }

   public Optional<ServerType> L() {
      return Optional.ofNullable(this.ag);
   }

   public Optional<String> Q() {
      return Optional.ofNullable(this.ah);
   }

   public Optional<String> R() {
      return Optional.ofNullable(this.V);
   }

   public Optional<String> S() {
      return Optional.ofNullable(this.W);
   }

   @Override
   public String toString() {
      return "ClientboundLocationPacket{serverName='"
         + this.serverName
         + "', serverType='"
         + this.ag
         + "', lobbyName='"
         + this.ah
         + "', mode='"
         + this.V
         + "', map='"
         + this.W
         + "'} "
         + super.toString();
   }
}
