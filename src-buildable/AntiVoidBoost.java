import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C03PacketPlayer;

public class AntiVoidBoost extends AntiVoidModeBase {
   private double referenceY;

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         float floatValue = this.module().gL().getValue();
         if (this.hasGroundBelow()) {
            this.referenceY = ek.thePlayer.posY;
            return;
         }

         double doubleValue = Math.abs(ek.thePlayer.posY - this.referenceY);
         if (doubleValue < floatValue) {
            return;
         }

         ek.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer(true));
         if (ek.thePlayer.hurtTime > 0) {
            ek.thePlayer.motionY = doubleValue * 0.282F;
         }
      }
   }
}
