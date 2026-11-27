import com.moon.events.subscription.Subscribe;

public class AutoRespawn extends Module {
   public AutoRespawn(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() == TickEvent.a.PRE && mc.thePlayer != null && (mc.thePlayer.isDead || mc.thePlayer.getHealth() <= 0.0F)) {
         mc.thePlayer.respawnPlayer();
         if (mc.currentScreen != null) {
            mc.displayGuiScreen(null);
         }
      }
   }
}
