import com.moon.events.subscription.Subscribe;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemSword;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;

public class NoSlowDownWatchdog extends ModuleReference<NoSlowDown> {
   private KillAura killAura;
   private int ticksUsingItem;

   public NoSlowDownWatchdog() {
      super(NoSlowDown.class);
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      this.resolveKillAura();
      EntityLivingBase entity = this.killAura.eZ().getTarget();
      if (ek.thePlayer.Lx() && ek.thePlayer.isUsingItem() && (entity == null || !this.killAura.isEnabled())) {
         int value = ek.thePlayer.inventory.currentItem;
         if (ek.thePlayer.isBlocking() && this.module().features.isSelected(NoSlowDown.Feature.SWORDS)) {
            if (updateEvent.getPhase() == UpdateEvent.Phase.POST) {
            }
         } else {
            Item item = ek.thePlayer.getHeldItem().getItem();
            boolean flag = false;
            if (item instanceof ItemSword) {
               return;
            }

            if (item instanceof ItemBow) {
               flag = this.module().features.isSelected(NoSlowDown.Feature.BOW);
            } else {
               flag = this.module().features.isSelected(NoSlowDown.Feature.CONSUMABLE);
            }

            if (updateEvent.getPhase() == UpdateEvent.Phase.POST && flag) {
               ek.thePlayer.sendQueue.addToSendQueue(new C08PacketPlayerBlockPlacement(ek.thePlayer.getCurrentEquippedItem()));
            }
         }

         this.ticksUsingItem++;
      } else {
         this.ticksUsingItem = 0;
      }
   }

   private void resolveKillAura() {
      if (this.killAura == null) {
         this.killAura = MoonClient.getInstance().getModuleManager().getByClass(KillAura.class);
      }
   }
}
