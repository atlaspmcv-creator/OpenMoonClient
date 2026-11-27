import java.util.Optional;
import net.hypixel.data.type.ServerType;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

public class ClientboundLocationPacket extends VersionedClientboundPacket implements RequiredRewoundPacket {
   public static final int protocolVersion = 1;
   private String serverName;
   @Nullable
   private ServerType serverType;
   @Nullable
   private String lobbyName;
   @Nullable
   private String V;
   @Nullable
   private String W;

   @Internal
   public ClientboundLocationPacket(String text, @Nullable ServerType serverType, @Nullable String text2, @Nullable String text3, @Nullable String text4) {
      super(1);
      this.serverName = text;
      this.serverType = serverType;
      this.lobbyName = text2;
      this.V = text3;
      this.W = text4;
   }

   @Internal
   public ClientboundLocationPacket(RewoundPacketBuffer rewoundPacketBuffer) {
      super(rewoundPacketBuffer);
   }

   @Override
   protected boolean read(RewoundPacketBuffer rewoundPacketBuffer) {
      if (!super.read(rewoundPacketBuffer)) {
         return false;
      }

      this.serverName = rewoundPacketBuffer.readString();
      this.serverType = rewoundPacketBuffer.readOptional(RewoundPacketBuffer::readString).<ServerType>flatMap(ServerType::valueOf).orElse(null);
      this.lobbyName = rewoundPacketBuffer.readNullable(RewoundPacketBuffer::readString);
      this.V = rewoundPacketBuffer.readNullable(RewoundPacketBuffer::readString);
      this.W = rewoundPacketBuffer.readNullable(RewoundPacketBuffer::readString);
      return true;
   }

   @Override
   public void write(RewoundPacketBuffer rewoundPacketBuffer) {
      super.write(rewoundPacketBuffer);
      rewoundPacketBuffer.writeString(this.serverName);
      rewoundPacketBuffer.writeNullable(this.serverType, (rewoundPacketBuffer2, serverType) -> rewoundPacketBuffer2.writeString(serverType.name()));
      rewoundPacketBuffer.writeNullable(this.lobbyName, RewoundPacketBuffer::writeString);
      rewoundPacketBuffer.writeNullable(this.V, RewoundPacketBuffer::writeString);
      rewoundPacketBuffer.writeNullable(this.W, RewoundPacketBuffer::writeString);
   }

   @Override
   protected int getProtocolVersion() {
      return 1;
   }

   public String J() {
      return this.serverName;
   }

   public Optional<ServerType> L() {
      return Optional.ofNullable(this.serverType);
   }

   public Optional<String> Q() {
      return Optional.ofNullable(this.lobbyName);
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
         + this.serverType
         + "', lobbyName='"
         + this.lobbyName
         + "', mode='"
         + this.V
         + "', map='"
         + this.W
         + "'} "
         + super.toString();
   }
}
