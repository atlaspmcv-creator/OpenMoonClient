import com.moon.events.subscription.Subscribe;

public class NoRotate extends Module {
   public NoRotate(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onTeleport(TeleportEvent teleportEvent) {
      teleportEvent.setKeepRotation(true);
   }
}
