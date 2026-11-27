import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.jetbrains.annotations.ApiStatus.Internal;

@Internal
public class ServerboundRegisterPacket extends VersionedServerboundPacket {
   private static final int maxIdentifierLength = 20;
   private static final int maxWantedPackets = 5;
   private static final int protocolVersion = 1;
   private Map<String, Integer> wantedPackets;

   public ServerboundRegisterPacket(RewoundPacketRegistry rewoundPacketRegistry, Set<String> set) {
      super(1);
      this.wantedPackets = rewoundPacketRegistry.versionMapFor(set);
      if (this.wantedPackets.size() > 5) {
         throw new IllegalArgumentException("wantedPackets cannot contain more than 5 identifiers");
      }
   }

   public ServerboundRegisterPacket(RewoundPacketBuffer rewoundPacketBuffer) {
      super(rewoundPacketBuffer);
   }

   @Override
   protected boolean read(RewoundPacketBuffer rewoundPacketBuffer) {
      super.read(rewoundPacketBuffer);
      int value = rewoundPacketBuffer.readVarInt();
      if (value > 5) {
         throw new IllegalArgumentException("wantedPackets cannot contain more than 5 identifiers");
      }

      this.wantedPackets = new HashMap<>(value);

      for (int value2 = 0; value2 < value; value2++) {
         this.wantedPackets.put(rewoundPacketBuffer.readString(20), rewoundPacketBuffer.readVarInt());
      }

      return true;
   }

   @Override
   public void write(RewoundPacketBuffer rewoundPacketBuffer) {
      super.write(rewoundPacketBuffer);
      rewoundPacketBuffer.writeVarInt(this.wantedPackets.size());

      for (Entry entry : this.wantedPackets.entrySet()) {
         rewoundPacketBuffer.writeString((String)entry.getKey(), 20);
         rewoundPacketBuffer.writeVarInt((Integer)entry.getValue());
      }
   }

   public Map<String, Integer> Z() {
      return Collections.unmodifiableMap(this.wantedPackets);
   }

   @Override
   public String toString() {
      return "ServerboundRegisterPacket{wantedPackets=" + this.wantedPackets + "} " + super.toString();
   }
}
