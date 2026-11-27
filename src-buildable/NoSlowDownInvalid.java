import com.moon.events.subscription.Subscribe;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemSword;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;

public class NoSlowDownInvalid extends ModuleReference<NoSlowDown> {
   private KillAura killAura;

   public NoSlowDownInvalid() {
      super(NoSlowDown.class);
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (minecraft.thePlayer != null) {
         this.resolveKillAura();
         EntityLivingBase entity = this.killAura.getTargetSelector().getTarget();
         boolean flag = entity == null || !this.killAura.isEnabled();
         boolean flag2 = minecraft.thePlayer.isUsingItem() || minecraft.thePlayer.isBlocking();
         if (minecraft.thePlayer.Lx() && flag2 && flag && updateEvent.getPhase() == UpdateEvent.Phase.BEFORE && minecraft.thePlayer.getHeldItem() != null) {
            Item item = minecraft.thePlayer.getHeldItem().getItem();
            if (item instanceof ItemSword) {
               minecraft.thePlayer.sendQueue.addToSendQueue(new C08PacketPlayerBlockPlacement(null));
               return;
            }

            boolean flag3;
            if (item instanceof ItemBow) {
               flag3 = this.module().features.isSelected(NoSlowDown.Feature.BOW);
            } else {
               flag3 = this.module().features.isSelected(NoSlowDown.Feature.CONSUMABLE);
            }

            if (flag3) {
               int value = minecraft.thePlayer.inventory.currentItem;
               minecraft.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(value % 8 + 1));
               minecraft.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(value));
            }
         }
      }
   }

   private void resolveKillAura() {
      if (this.killAura == null) {
         this.killAura = MoonClient.getInstance().getModuleManager().getByClass(KillAura.class);
      }
   }
}
