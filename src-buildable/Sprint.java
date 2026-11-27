import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import lombok.Generated;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.network.play.client.C0BPacketEntityAction;

public class Sprint extends Module {
   private final BooleanSetting omni = BooleanSetting.builder("omni").defaultValue("Multi-directional (Omni)", false).build();
   private final BooleanSetting noPackets = BooleanSetting.builder("no-packets").defaultValue("No Packets", false).build();

   public Sprint(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Override
   public void onDisable() {
      KeyBinding.setKeyBindState(minecraft.gameSettings.keyBindSprint.getKeyCode(), false);
   }

   @Subscribe(priority = Priority.LOWEST)
   public void onTick(TickEvent tickEvent) {
      if (minecraft.theWorld != null && minecraft.thePlayer != null) {
         if (tickEvent.getPhase() == TickEvent.a.PRE) {
            KeyBinding.setKeyBindState(minecraft.gameSettings.keyBindSprint.getKeyCode(), true);
         }
      }
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (packetEvent.getPacket() instanceof C0BPacketEntityAction c0BPacketEntityAction
         && this.noPackets.getValue()
         && (c0BPacketEntityAction.getAction() == C0BPacketEntityAction.Action.START_SPRINTING || c0BPacketEntityAction.getAction() == C0BPacketEntityAction.Action.STOP_SPRINTING)) {
         packetEvent.setCancelled(true);
      }
   }

   @Generated
   public BooleanSetting getOmni() {
      return this.omni;
   }

   @Generated
   public BooleanSetting getNoPackets() {
      return this.noPackets;
   }
}
