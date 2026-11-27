import com.moon.events.subscription.Subscribe;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;

public class NoSlowDownSpoof extends ModuleReference<NoSlowDown> {
   private KillAura killAura;

   public NoSlowDownSpoof() {
      super(NoSlowDown.class);
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      this.resolveModules();
      EntityLivingBase entity = this.killAura.eZ().getTarget();
      boolean flag = entity == null || !this.killAura.isEnabled();
      boolean flag2 = ek.thePlayer.isUsingItem() || ek.thePlayer.isBlocking();
      if (ek.thePlayer.Lx() && flag2 && flag && updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         int value = ek.thePlayer.inventory.currentItem;
         ek.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(value % 8 + 1));
         ek.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(value));
         if (this.module().reBlock.getValue()) {
            ek.thePlayer.sendQueue.addToSendQueue(new C08PacketPlayerBlockPlacement(ek.thePlayer.getCurrentEquippedItem()));
         }
      }
   }

   private void resolveModules() {
      if (this.killAura == null) {
         this.killAura = MoonClient.getInstance().getModuleManager().getByClass(KillAura.class);
      }
   }
}
