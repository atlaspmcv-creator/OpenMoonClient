import java.io.IOException;
import lombok.Generated;
import net.minecraft.network.INetHandler;
import net.minecraft.network.PacketBuffer;

public class RawVarIntPacket extends RawPacket {
   private final int firstVarInt;
   private final int secondVarInt;

   public void readPacketData(PacketBuffer packetBuffer) throws IOException {
   }

   public void writePacketData(PacketBuffer packetBuffer) throws IOException {
      packetBuffer.writeVarIntToBuffer(this.firstVarInt);
      packetBuffer.writeVarIntToBuffer(this.secondVarInt);
   }

   public void processPacket(INetHandler iNetHandler) {
   }

   @Generated
   public RawVarIntPacket(int value, int value2) {
      this.firstVarInt = value;
      this.secondVarInt = value2;
   }
}
