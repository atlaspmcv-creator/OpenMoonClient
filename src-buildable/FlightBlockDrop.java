import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C03PacketPlayer;

public class FlightBlockDrop extends ModuleReference<Flight> {
   public FlightBlockDrop() {
      super(Flight.class);
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.POST) {
         double doubleValue = -Math.sin(MoveUtils.getMovementYaw()) * 24.0;
         double doubleValue2 = ek.gameSettings.keyBindSneak.isKeyDown() ? -4.0 : (ek.gameSettings.keyBindJump.isKeyDown() ? 4.0 : 0.0);
         double doubleValue3 = Math.cos(MoveUtils.getMovementYaw()) * 24.0;
         ek.thePlayer
            .sendQueue
            .m(new C03PacketPlayer.C04PacketPlayerPosition(ek.thePlayer.posX + doubleValue, ek.thePlayer.posY + doubleValue2, ek.thePlayer.posZ + doubleValue3, false));
      } else if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         for (int value = 0; value < 3; value++) {
            ek.thePlayer
               .sendQueue
               .m(
                  new C03PacketPlayer.C06PacketPlayerPosLook(
                     ek.thePlayer.posX, ek.thePlayer.posY, ek.thePlayer.posZ, ek.thePlayer.rotationYaw, ek.thePlayer.rotationPitch, false
                  )
               );
         }

         ek.thePlayer.motionY = 0.0;
      }
   }

   @Subscribe
   public void onMove(MoveEvent moveEvent) {
      moveEvent.setDirection(0.0);
   }
}
