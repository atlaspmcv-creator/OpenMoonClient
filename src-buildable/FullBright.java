import com.moon.events.subscription.Subscribe;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;

public class FullBright extends Module {
   public FullBright(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Override
   public void onDisable() {
      if (minecraft.thePlayer != null && minecraft.thePlayer.isPotionActive(Potion.nightVision)) {
         minecraft.thePlayer.removePotionEffect(Potion.nightVision.id);
      }
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      PotionEffect potionEffect = new PotionEffect(Potion.nightVision.id, 16350, 1336);
      minecraft.thePlayer.addPotionEffect(potionEffect);
   }
}
