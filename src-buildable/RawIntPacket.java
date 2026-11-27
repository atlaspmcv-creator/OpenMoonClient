import java.io.IOException;
import lombok.Generated;
import net.minecraft.network.INetHandler;
import net.minecraft.network.PacketBuffer;

public class RawIntPacket extends RawPacket {
   private final int varInt;
   private final int intValue;

   public void readPacketData(PacketBuffer packetBuffer) throws IOException {
   }

   public void writePacketData(PacketBuffer packetBuffer) throws IOException {
      packetBuffer.writeVarIntToBuffer(this.varInt);
      packetBuffer.writeInt(this.intValue);
   }

   public void processPacket(INetHandler iNetHandler) {
   }

   @Generated
   public int getVarInt() {
      return this.varInt;
   }

   @Generated
   public int getIntValue() {
      return this.intValue;
   }

   @Generated
   public RawIntPacket(int value, int value2) {
      this.varInt = value;
      this.intValue = value2;
   }
}
