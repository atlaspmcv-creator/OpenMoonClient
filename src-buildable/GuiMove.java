import com.moon.events.subscription.Subscribe;
import java.util.Arrays;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.network.play.client.C16PacketClientStatus;
import org.lwjgl.input.d;

public class GuiMove extends Module {
   private final BooleanSetting allowInInventories = BooleanSetting.builder("allow-in-inventories").defaultValue("Allow in inventories", false).build();
   private final BooleanSetting cancelOpen = BooleanSetting.builder("cancel-open")
      .defaultValue("Cancel open packet", false)
      .visibility(this.allowInInventories::getValue)
      .build();
   private final BooleanSetting watchdog = BooleanSetting.builder("watchdog").defaultValue("Watchdog", false).build();
   private final KeyBinding[] movementKeys = new KeyBinding[]{
      minecraft.gameSettings.keyBindForward,
      minecraft.gameSettings.keyBindLeft,
      minecraft.gameSettings.keyBindForward,
      minecraft.gameSettings.keyBindBack,
      minecraft.gameSettings.keyBindRight,
      minecraft.gameSettings.keyBindJump
   };

   public GuiMove(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Override
   public void onDisable() {
      Arrays.stream(this.movementKeys).forEach(keyBinding -> KeyBinding.setKeyBindState(keyBinding.getKeyCode(), false));
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (packetEvent.isOutgoing()) {
         if (this.cancelOpen.getValue()
            && packetEvent.getPacket() instanceof C16PacketClientStatus c16PacketClientStatus
            && c16PacketClientStatus.getStatus() == C16PacketClientStatus.EnumState.OPEN_INVENTORY_ACHIEVEMENT) {
            packetEvent.setCancelled(true);
         }
      }
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.BEFORE
         && !(minecraft.currentScreen instanceof GuiChat)
         && !ClickGuiState.RH
         && (!(minecraft.currentScreen instanceof GuiContainer) || this.allowInInventories.getValue())
         && minecraft.currentScreen != null) {
         Arrays.stream(this.movementKeys).forEach(keyBinding -> KeyBinding.setKeyBindState(keyBinding.getKeyCode(), d.kR(keyBinding.getKeyCode())));
         if (this.watchdog.getValue() && minecraft.currentScreen instanceof GuiContainer) {
            minecraft.thePlayer.motionX *= 0.55;
            minecraft.thePlayer.motionZ *= 0.55;
         }
      }
   }
}
