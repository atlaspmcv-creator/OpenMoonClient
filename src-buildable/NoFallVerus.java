import com.moon.events.subscription.Subscribe;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.util.BlockPos;

public class NoFallVerus extends ModuleReference<NoFall> {
   public NoFallVerus() {
      super(NoFall.class);
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE && ek.thePlayer.fallDistance >= 2.0F) {
         double doubleValue = Math.round(updateEvent.getY() / 0.25) * 0.25;
         BlockPos pos = new BlockPos(ek.thePlayer.posX, ek.thePlayer.posY, ek.thePlayer.posZ);
         ItemStack stack = new ItemStack(Item.getItemFromBlock(Blocks.stone));
         ek.thePlayer.sendQueue.addToSendQueue(new C08PacketPlayerBlockPlacement(pos, 1, stack, 0.5F, 0.5F, 0.5F));
         ek.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(updateEvent.getX(), doubleValue, updateEvent.getZ(), true));
         updateEvent.setCancelled(true);
      }
   }
}
