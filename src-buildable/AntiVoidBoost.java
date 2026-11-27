import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C03PacketPlayer;

public class AntiVoidBoost extends AntiVoidModeBase {
   private double referenceY;

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         float floatValue = this.module().getFallDistance().getValue();
         if (this.hasGroundBelow()) {
            this.referenceY = minecraft.thePlayer.posY;
            return;
         }

         double doubleValue = Math.abs(minecraft.thePlayer.posY - this.referenceY);
         if (doubleValue < floatValue) {
            return;
         }

         minecraft.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer(true));
         if (minecraft.thePlayer.hurtTime > 0) {
            minecraft.thePlayer.motionY = doubleValue * 0.282F;
         }
      }
   }
}
