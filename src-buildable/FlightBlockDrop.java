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
         double doubleValue2 = minecraft.gameSettings.keyBindSneak.isKeyDown() ? -4.0 : (minecraft.gameSettings.keyBindJump.isKeyDown() ? 4.0 : 0.0);
         double doubleValue3 = Math.cos(MoveUtils.getMovementYaw()) * 24.0;
         minecraft.thePlayer
            .sendQueue
            .m(new C03PacketPlayer.C04PacketPlayerPosition(minecraft.thePlayer.posX + doubleValue, minecraft.thePlayer.posY + doubleValue2, minecraft.thePlayer.posZ + doubleValue3, false));
      } else if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         for (int value = 0; value < 3; value++) {
            minecraft.thePlayer
               .sendQueue
               .m(
                  new C03PacketPlayer.C06PacketPlayerPosLook(
                     minecraft.thePlayer.posX, minecraft.thePlayer.posY, minecraft.thePlayer.posZ, minecraft.thePlayer.rotationYaw, minecraft.thePlayer.rotationPitch, false
                  )
               );
         }

         minecraft.thePlayer.motionY = 0.0;
      }
   }

   @Subscribe
   public void onMove(MoveEvent moveEvent) {
      moveEvent.setDirection(0.0);
   }
}
