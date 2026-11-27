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
   public void a(PacketEvent packetEvent) {
      this.module().setSuffix("Blatant");
      if (packetEvent.getPacket() instanceof C02PacketUseEntity c02PacketUseEntity && c02PacketUseEntity.getAction() == C02PacketUseEntity.Action.ATTACK && ek.thePlayer.Lx()) {
         boolean flag = ek.thePlayer.isSprinting();
         if (flag) {
            ek.thePlayer.sendQueue.m(new C0BPacketEntityAction(ek.thePlayer, C0BPacketEntityAction.Action.STOP_SPRINTING));
         }

         ek.thePlayer.sendQueue.m(new C0BPacketEntityAction(ek.thePlayer, C0BPacketEntityAction.Action.START_SPRINTING));
         if (this.module().fo().getValue()) {
            ek.thePlayer.sendQueue.m(new C0BPacketEntityAction(ek.thePlayer, C0BPacketEntityAction.Action.STOP_SPRINTING));
            ek.thePlayer.sendQueue.m(new C0BPacketEntityAction(ek.thePlayer, C0BPacketEntityAction.Action.START_SPRINTING));
         }

         ek.thePlayer.sendQueue.m(packetEvent.getPacket());
         if (!flag) {
            ek.thePlayer.sendQueue.m(new C0BPacketEntityAction(ek.thePlayer, C0BPacketEntityAction.Action.STOP_SPRINTING));
         }

         packetEvent.setCancelled(true);
      }
   }
}
