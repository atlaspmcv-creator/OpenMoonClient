import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C03PacketPlayer;

public class PhaseNcpApr2017 extends ModuleReference<Phase> {
   public PhaseNcpApr2017() {
      super(Phase.class);
   }

   @Subscribe
   public void onMove(MoveEvent moveEvent) {
      if (minecraft.thePlayer.isCollidedHorizontally && minecraft.thePlayer.Lx() && minecraft.thePlayer.onGround && minecraft.thePlayer.isSneaking()) {
         float floatValue = minecraft.thePlayer.rotationYaw;
         double doubleValue = Math.toRadians(floatValue);
         double doubleValue2 = -Math.sin(doubleValue);
         double doubleValue3 = Math.cos(doubleValue);
         double doubleValue4 = 0.8;
         minecraft.thePlayer
            .sendQueue
            .addToSendQueue(
               new C03PacketPlayer.C04PacketPlayerPosition(
                  minecraft.thePlayer.posX + minecraft.thePlayer.motionX * (doubleValue4 / 2.0), minecraft.thePlayer.posY, minecraft.thePlayer.posZ + minecraft.thePlayer.motionZ * (doubleValue4 / 2.0), true
               )
            );

         for (int value = 0; value < 2; value++) {
            minecraft.thePlayer.setPosition(minecraft.thePlayer.posX + doubleValue4 * doubleValue2, minecraft.thePlayer.posY, minecraft.thePlayer.posZ + doubleValue4 * doubleValue3);
         }
      }
   }
}
