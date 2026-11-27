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
   public void a(SafeWalkEvent safeWalkEvent) {
      if (!this.sneak.getValue()) {
         if (!this.onlyIfNecessary.getValue()) {
            if (mc.thePlayer.onGround) {
               safeWalkEvent.setCancelled(true);
            }
         } else {
            boolean flag = false;

            for (int value = 0; value <= 4; value++) {
               BlockPos pos = new BlockPos(mc.thePlayer.posX, mc.thePlayer.posY - value, mc.thePlayer.posZ);
               if (!mc.theWorld.ar(pos)) {
                  flag = true;
                  break;
               }
            }

            if (!flag && mc.thePlayer.onGround) {
               safeWalkEvent.setCancelled(true);
            }
         }
      }
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() == TickEvent.a.PRE && this.sneak.getValue() && mc.thePlayer != null && mc.theWorld != null) {
         if (!this.onlyIfNecessary.getValue()) {
            int value = mc.gameSettings.keyBindSneak.getKeyCode();
            BlockPos pos = new BlockPos(mc.thePlayer.posX, mc.thePlayer.posY - 1.0, mc.thePlayer.posZ);
            KeyBinding.onTick(value);
            boolean flag = mc.thePlayer.onGround && mc.theWorld.ar(pos) || d.kR(mc.gameSettings.keyBindSneak.getKeyCode()) && mc.currentScreen == null;
            KeyBinding.setKeyBindState(value, flag);
            return;
         }

         boolean flag2 = false;

         for (int value2 = 0; value2 <= 4; value2++) {
            BlockPos pos2 = new BlockPos(mc.thePlayer.posX, mc.thePlayer.posY - value2, mc.thePlayer.posZ);
            if (!mc.theWorld.ar(pos2)) {
               flag2 = true;
               break;
            }
         }

         int value3 = mc.gameSettings.keyBindSneak.getKeyCode();
         KeyBinding.onTick(value3);
         boolean flag3 = !flag2 && mc.thePlayer.onGround || d.kR(mc.gameSettings.keyBindSneak.getKeyCode()) && mc.currentScreen == null;
         KeyBinding.setKeyBindState(value3, flag3);
      }
   }
}
