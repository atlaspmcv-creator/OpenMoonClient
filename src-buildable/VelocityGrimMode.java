import com.moon.events.subscription.Subscribe;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import net.minecraft.network.play.client.C0FPacketConfirmTransaction;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;

public class VelocityGrimMode extends ModuleReference<Velocity> {
   private final Queue<C0FPacketConfirmTransaction> transactionQueue = new LinkedBlockingQueue<>();
   private boolean positionLookReceived = false;
   private boolean velocityPending = false;

   public VelocityGrimMode() {
      super(Velocity.class);
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (minecraft.thePlayer != null && minecraft.thePlayer.ticksExisted > 20) {
         if (packetEvent.getPacket() instanceof C0FPacketConfirmTransaction c0FPacketConfirmTransaction) {
            if (!this.positionLookReceived && this.velocityPending) {
               packetEvent.setCancelled(true);
               this.transactionQueue.add(c0FPacketConfirmTransaction);
            }

            this.positionLookReceived = false;
         } else if (packetEvent.getPacket() instanceof S08PacketPlayerPosLook) {
            this.positionLookReceived = true;
         }
      }
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.POST) {
         this.velocityPending = false;

         C0FPacketConfirmTransaction c0FPacketConfirmTransaction;
         while ((c0FPacketConfirmTransaction = this.transactionQueue.poll()) != null) {
            minecraft.thePlayer.sendQueue.m(c0FPacketConfirmTransaction);
         }

         this.module().setSuffix("Grim (2.0)");
      }
   }

   @Subscribe
   public void onVelocity(VelocityEvent velocityEvent) {
      if (!this.positionLookReceived) {
         velocityEvent.setCancelHorizontal(true);
         velocityEvent.setCancelVertical(true);
         this.velocityPending = true;
      }
   }
}
