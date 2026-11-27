import com.moon.events.subscription.Subscribe;
import java.util.LinkedList;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.network.play.client.C0APacketAnimation;

public class ClientStats {
   private static final Minecraft minecraft = Minecraft.getMinecraft();
   private float aaa;
   private final LinkedList<Long> aab = new LinkedList<>();

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      this.pruneClicks();
      if (minecraft.thePlayer != null && minecraft.theWorld != null) {
         float floatValue = (float)Math.sqrt(
            (minecraft.thePlayer.posX - minecraft.thePlayer.prevPosX) * (minecraft.thePlayer.posX - minecraft.thePlayer.prevPosX)
               + (minecraft.thePlayer.posZ - minecraft.thePlayer.prevPosZ) * (minecraft.thePlayer.posZ - minecraft.thePlayer.prevPosZ)
         );
         this.aaa = floatValue * 20.0F * minecraft.timer.timerSpeed;
      }
   }

   public int getCps() {
      return this.aab.size();
   }

   private void pruneClicks() {
      long longValue = System.currentTimeMillis();

      while (this.aab.peek() != null && longValue > this.aab.peek() + 1000L) {
         this.aab.poll();
      }
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (packetEvent.getPacket() instanceof C0APacketAnimation) {
         this.aab.add(System.currentTimeMillis());
      }
   }

   @Generated
   public float getSpeed() {
      return this.aaa;
   }

   @Generated
   public LinkedList<Long> getClickTimestamps() {
      return this.aab;
   }
}
