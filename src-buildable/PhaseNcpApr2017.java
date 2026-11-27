import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C03PacketPlayer;

public class PhaseNcpApr2017 extends ModuleReference<Phase> {
   public PhaseNcpApr2017() {
      super(Phase.class);
   }

   @Subscribe
   public void onMove(MoveEvent moveEvent) {
      if (ek.thePlayer.isCollidedHorizontally && ek.thePlayer.Lx() && ek.thePlayer.onGround && ek.thePlayer.isSneaking()) {
         float floatValue = ek.thePlayer.rotationYaw;
         double doubleValue = Math.toRadians(floatValue);
         double doubleValue2 = -Math.sin(doubleValue);
         double doubleValue3 = Math.cos(doubleValue);
         double doubleValue4 = 0.8;
         ek.thePlayer
            .sendQueue
            .addToSendQueue(
               new C03PacketPlayer.C04PacketPlayerPosition(
                  ek.thePlayer.posX + ek.thePlayer.motionX * (doubleValue4 / 2.0), ek.thePlayer.posY, ek.thePlayer.posZ + ek.thePlayer.motionZ * (doubleValue4 / 2.0), true
               )
            );

         for (int value = 0; value < 2; value++) {
            ek.thePlayer.setPosition(ek.thePlayer.posX + doubleValue4 * doubleValue2, ek.thePlayer.posY, ek.thePlayer.posZ + doubleValue4 * doubleValue3);
         }
      }
   }
}
