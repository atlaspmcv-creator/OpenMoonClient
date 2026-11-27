import com.moon.events.subscription.Subscribe;
import net.minecraft.item.ItemBlock;

public class FastPlace extends Module {
   public final BooleanSetting blockOnly = BooleanSetting.builder("block-only").defaultValue("Block only", true).build();

   public FastPlace(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (minecraft.thePlayer != null) {
         boolean flag = !this.blockOnly.getValue() || minecraft.thePlayer.getHeldItem() != null && minecraft.thePlayer.getHeldItem().getItem() instanceof ItemBlock;
         if (tickEvent.getPhase() == TickEvent.a.PRE && flag) {
            minecraft.rightClickDelayTimer = 0;
         }
      }
   }
}
