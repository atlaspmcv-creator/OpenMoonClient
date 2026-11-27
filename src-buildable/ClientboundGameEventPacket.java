import java.util.Optional;
import net.hypixel.data.type.ServerType;
import org.jetbrains.annotations.ApiStatus.Internal;

public abstract class ClientboundGameEventPacket extends VersionedClientboundPacket implements RequiredRewoundPacket {
   private String serverName;
   private String U;
   private String V;
   private String W;

   @Internal
   protected ClientboundGameEventPacket(int value, String text, String text2, String text3, String text4) {
      super(value);
      this.serverName = text;
      this.U = text2;
      this.V = text3;
      this.W = text4;
   }

   @Internal
   protected ClientboundGameEventPacket(RewoundPacketBuffer rewoundPacketBuffer) {
      super(rewoundPacketBuffer);
   }

   @Override
   protected boolean read(RewoundPacketBuffer rewoundPacketBuffer) {
      if (!super.read(rewoundPacketBuffer)) {
         return false;
      }

      this.serverName = rewoundPacketBuffer.readString();
      this.U = rewoundPacketBuffer.readString();
      this.V = rewoundPacketBuffer.readString();
      this.W = rewoundPacketBuffer.readString();
      return true;
   }

   @Override
   public void write(RewoundPacketBuffer rewoundPacketBuffer) {
      super.write(rewoundPacketBuffer);
      rewoundPacketBuffer.writeString(this.serverName);
      rewoundPacketBuffer.writeString(this.U);
      rewoundPacketBuffer.writeString(this.V);
      rewoundPacketBuffer.writeString(this.W);
   }

   public String J() {
      return this.serverName;
   }

   public String K() {
      return this.U;
   }

   public Optional<ServerType> L() {
      return ServerType.valueOf(this.U);
   }

   public String M() {
      return this.V;
   }

   public String N() {
      return this.W;
   }

   @Override
   public String toString() {
      return "ClientboundGameEventPacket{serverName='"
         + this.serverName
         + "', serverTypeName='"
         + this.U
         + "', mode='"
         + this.V
         + "', map='"
         + this.W
         + "'} "
         + super.toString();
   }
}
