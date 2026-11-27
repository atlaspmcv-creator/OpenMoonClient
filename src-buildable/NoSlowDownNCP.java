import com.moon.events.subscription.Subscribe;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.util.EnumFacing;

public class NoSlowDownNCP extends ModuleReference<NoSlowDown> {
   private KillAura killAura;

   public NoSlowDownNCP() {
      super(NoSlowDown.class);
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      this.resolveKillAura();
      EntityLivingBase entity = this.killAura.eZ().getTarget();
      if (ek.thePlayer.Lx() && ek.thePlayer.isUsingItem() && (entity == null || !this.killAura.isEnabled())) {
         if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
            ek.thePlayer
               .sendQueue
               .addToSendQueue(
                  new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.RELEASE_USE_ITEM, C08PacketPlayerBlockPlacement.field_179726_a, EnumFacing.DOWN)
               );
         } else if (updateEvent.getPhase() == UpdateEvent.Phase.POST) {
            ek.thePlayer.sendQueue.addToSendQueue(new C08PacketPlayerBlockPlacement(ek.thePlayer.getCurrentEquippedItem()));
         }
      }
   }

   private void resolveKillAura() {
      if (this.killAura == null) {
         this.killAura = MoonClient.getInstance().getModuleManager().getByClass(KillAura.class);
      }
   }
}
