import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.jetbrains.annotations.ApiStatus.Internal;

@Internal
public class ServerboundRegisterPacket extends VersionedServerboundPacket {
   private static final int ap = 20;
   private static final int aq = 5;
   private static final int ar = 1;
   private Map<String, Integer> as;

   public ServerboundRegisterPacket(RewoundPacketRegistry rewoundPacketRegistry, Set<String> set) {
      super(1);
      this.as = rewoundPacketRegistry.a(set);
      if (this.as.size() > 5) {
         throw new IllegalArgumentException("wantedPackets cannot contain more than 5 identifiers");
      }
   }

   public ServerboundRegisterPacket(RewoundPacketBuffer rewoundPacketBuffer) {
      super(rewoundPacketBuffer);
   }

   @Override
   protected boolean b(RewoundPacketBuffer rewoundPacketBuffer) {
      super.b(rewoundPacketBuffer);
      int value = rewoundPacketBuffer.aa();
      if (value > 5) {
         throw new IllegalArgumentException("wantedPackets cannot contain more than 5 identifiers");
      }

      this.as = new HashMap<>(value);

      for (int value2 = 0; value2 < value; value2++) {
         this.as.put(rewoundPacketBuffer.c(20), rewoundPacketBuffer.aa());
      }

      return true;
   }

   @Override
   public void a(RewoundPacketBuffer rewoundPacketBuffer) {
      super.a(rewoundPacketBuffer);
      rewoundPacketBuffer.b(this.as.size());

      for (Entry entry : this.as.entrySet()) {
         rewoundPacketBuffer.a((String)entry.getKey(), 20);
         rewoundPacketBuffer.b((Integer)entry.getValue());
      }
   }

   public Map<String, Integer> Z() {
      return Collections.unmodifiableMap(this.as);
   }

   @Override
   public String toString() {
      return "ServerboundRegisterPacket{wantedPackets=" + this.as + "} " + super.toString();
   }
}
