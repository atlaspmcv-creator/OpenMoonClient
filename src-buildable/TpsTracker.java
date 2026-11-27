import com.moon.events.subscription.Subscribe;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.minecraft.network.play.server.S03PacketTimeUpdate;

public class TpsTracker {
   private static float aag = 0.0F;
   private static long aah;
   private final List<Float> aai = new ArrayList<>();

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (packetEvent.getPacket() instanceof S03PacketTimeUpdate) {
         float floatValue = 0.0F;

         for (Float floatValue2 : this.aai) {
            floatValue += floatValue2;
         }

         floatValue /= this.aai.size();
         aag = (float)MathUtil.round(floatValue, 2);
         if (this.aai.size() >= 5) {
            this.aai.clear();
         }

         this.aai.add((float)(System.currentTimeMillis() - aah) / 50.0F);
         aah = System.currentTimeMillis();
      }
   }

   @Generated
   public static float getTps() {
      return aag;
   }
}
