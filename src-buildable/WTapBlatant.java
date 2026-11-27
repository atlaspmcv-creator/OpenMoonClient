import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C0BPacketEntityAction;

public class WTapBlatant extends ModuleReference<WTap> {
   public WTapBlatant() {
      super(WTap.class);
   }

   @Override
   public void onEnable() {
      super.onEnable();
   }

   @Override
   public void onDisable() {
      super.onDisable();
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      this.module().setSuffix("Blatant");
      if (packetEvent.getPacket() instanceof C02PacketUseEntity c02PacketUseEntity && c02PacketUseEntity.getAction() == C02PacketUseEntity.Action.ATTACK && minecraft.thePlayer.Lx()) {
         boolean flag = minecraft.thePlayer.isSprinting();
         if (flag) {
            minecraft.thePlayer.sendQueue.m(new C0BPacketEntityAction(minecraft.thePlayer, C0BPacketEntityAction.Action.STOP_SPRINTING));
         }

         minecraft.thePlayer.sendQueue.m(new C0BPacketEntityAction(minecraft.thePlayer, C0BPacketEntityAction.Action.START_SPRINTING));
         if (this.module().getDoublePacket().getValue()) {
            minecraft.thePlayer.sendQueue.m(new C0BPacketEntityAction(minecraft.thePlayer, C0BPacketEntityAction.Action.STOP_SPRINTING));
            minecraft.thePlayer.sendQueue.m(new C0BPacketEntityAction(minecraft.thePlayer, C0BPacketEntityAction.Action.START_SPRINTING));
         }

         minecraft.thePlayer.sendQueue.m(packetEvent.getPacket());
         if (!flag) {
            minecraft.thePlayer.sendQueue.m(new C0BPacketEntityAction(minecraft.thePlayer, C0BPacketEntityAction.Action.STOP_SPRINTING));
         }

         packetEvent.setCancelled(true);
      }
   }
}
