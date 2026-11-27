import com.moon.events.subscription.Subscribe;

public class FlightNegativity extends ModuleReference<Flight> {
   public FlightNegativity() {
      super(Flight.class);
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      float floatValue = this.module().vanillaVerticalSpeed.getValue();
      updateEvent.setY(updateEvent.getY() - 2.9430145066276694E-4);
      ek.thePlayer.motionY = ek.gameSettings.keyBindSneak.isKeyDown() ? -floatValue : (ek.gameSettings.keyBindJump.isKeyDown() ? floatValue : 0.0);
   }

   @Subscribe
   public void onMove(MoveEvent moveEvent) {
      if (ek.thePlayer.Lx()) {
         moveEvent.setDirection(0.82F);
      }
   }
}
