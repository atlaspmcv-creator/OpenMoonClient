import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.server.S03PacketTimeUpdate;

public class TimeChanger extends Module {
   private final IntegerSetting time = IntegerSetting.builder("time").range("Time", 8000, 0, 24000, 500).build();

   public TimeChanger(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (minecraft.theWorld != null) {
         minecraft.theWorld.setWorldTime(this.time.getValue().intValue());
      }
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (packetEvent.getPacket() instanceof S03PacketTimeUpdate) {
         packetEvent.setCancelled(true);
      }
   }
}
