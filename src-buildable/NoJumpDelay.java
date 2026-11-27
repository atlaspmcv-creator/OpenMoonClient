import com.moon.events.subscription.Subscribe;

public class NoJumpDelay extends Module {
   public NoJumpDelay(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      minecraft.thePlayer.jumpTicks = 0;
   }
}
