import com.moon.events.subscription.Subscribe;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.util.BlockPos;
import org.lwjgl.input.d;

public class SafeWalk extends Module {
   private final BooleanSetting onlyIfNecessary = BooleanSetting.builder("only-if-necessary").defaultValue("Only if necessary", true).build();
   private final BooleanSetting sneak = BooleanSetting.builder("sneak").defaultValue("Sneak", true).build();

   public SafeWalk(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onSafeWalk(SafeWalkEvent safeWalkEvent) {
      if (!this.sneak.getValue()) {
         if (!this.onlyIfNecessary.getValue()) {
            if (minecraft.thePlayer.onGround) {
               safeWalkEvent.setCancelled(true);
            }
         } else {
            boolean flag = false;

            for (int value = 0; value <= 4; value++) {
               BlockPos pos = new BlockPos(minecraft.thePlayer.posX, minecraft.thePlayer.posY - value, minecraft.thePlayer.posZ);
               if (!minecraft.theWorld.ar(pos)) {
                  flag = true;
                  break;
               }
            }

            if (!flag && minecraft.thePlayer.onGround) {
               safeWalkEvent.setCancelled(true);
            }
         }
      }
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() == TickEvent.a.PRE && this.sneak.getValue() && minecraft.thePlayer != null && minecraft.theWorld != null) {
         if (!this.onlyIfNecessary.getValue()) {
            int value = minecraft.gameSettings.keyBindSneak.getKeyCode();
            BlockPos pos = new BlockPos(minecraft.thePlayer.posX, minecraft.thePlayer.posY - 1.0, minecraft.thePlayer.posZ);
            KeyBinding.onTick(value);
            boolean flag = minecraft.thePlayer.onGround && minecraft.theWorld.ar(pos) || d.kR(minecraft.gameSettings.keyBindSneak.getKeyCode()) && minecraft.currentScreen == null;
            KeyBinding.setKeyBindState(value, flag);
            return;
         }

         boolean flag2 = false;

         for (int value2 = 0; value2 <= 4; value2++) {
            BlockPos pos2 = new BlockPos(minecraft.thePlayer.posX, minecraft.thePlayer.posY - value2, minecraft.thePlayer.posZ);
            if (!minecraft.theWorld.ar(pos2)) {
               flag2 = true;
               break;
            }
         }

         int value3 = minecraft.gameSettings.keyBindSneak.getKeyCode();
         KeyBinding.onTick(value3);
         boolean flag3 = !flag2 && minecraft.thePlayer.onGround || d.kR(minecraft.gameSettings.keyBindSneak.getKeyCode()) && minecraft.currentScreen == null;
         KeyBinding.setKeyBindState(value3, flag3);
      }
   }
}
