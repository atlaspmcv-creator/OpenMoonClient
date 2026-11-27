import com.moon.events.subscription.Subscribe;

public class AutoRespawn extends Module {
   public AutoRespawn(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() == TickEvent.a.PRE && minecraft.thePlayer != null && (minecraft.thePlayer.isDead || minecraft.thePlayer.getHealth() <= 0.0F)) {
         minecraft.thePlayer.respawnPlayer();
         if (minecraft.currentScreen != null) {
            minecraft.displayGuiScreen(null);
         }
      }
   }
}
