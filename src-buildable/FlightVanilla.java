import com.moon.events.subscription.Subscribe;

public class FlightVanilla extends ModuleReference<Flight> {
   public FlightVanilla() {
      super(Flight.class);
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      float floatValue = this.module().vanillaVerticalSpeed.getValue();
      minecraft.thePlayer.motionY = minecraft.gameSettings.keyBindSneak.isKeyDown() ? -floatValue : (minecraft.gameSettings.keyBindJump.isKeyDown() ? floatValue : 0.0);
   }

   @Subscribe
   public void onMove(MoveEvent moveEvent) {
      if (minecraft.thePlayer.Lx()) {
         float floatValue = this.module().vanillaHorizontalSpeed.getValue();
         moveEvent.setDirection(floatValue);
      } else {
         moveEvent.setDirection(0.0);
      }
   }
}
