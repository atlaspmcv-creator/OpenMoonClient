import com.moon.events.subscription.Subscribe;

public class AntiBlind extends Module {
   public AntiBlind(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onBlindness(BlindnessEvent blindnessEvent) {
      blindnessEvent.setCancelled(true);
   }
}
