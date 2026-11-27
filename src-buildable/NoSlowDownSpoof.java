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
      EntityLivingBase entity = this.killAura.getTargetSelector().getTarget();
      boolean flag = entity == null || !this.killAura.isEnabled();
      boolean flag2 = minecraft.thePlayer.isUsingItem() || minecraft.thePlayer.isBlocking();
      if (minecraft.thePlayer.Lx() && flag2 && flag && updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         int value = minecraft.thePlayer.inventory.currentItem;
         minecraft.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(value % 8 + 1));
         minecraft.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(value));
         if (this.module().reBlock.getValue()) {
            minecraft.thePlayer.sendQueue.addToSendQueue(new C08PacketPlayerBlockPlacement(minecraft.thePlayer.getCurrentEquippedItem()));
         }
      }
   }

   private void resolveModules() {
      if (this.killAura == null) {
         this.killAura = MoonClient.getInstance().getModuleManager().getByClass(KillAura.class);
      }
   }
}
