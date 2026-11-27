import com.moon.events.subscription.Subscribe;
import java.util.LinkedList;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S32PacketConfirmTransaction;
import net.minecraft.util.Tuple;

public class FlightVelocity extends ModuleReference<Flight> {
   private final LinkedList<Tuple<Packet<?>, Long>> packetQueue = new LinkedList<>();
   private MutableVector3d velocity;
   private double velocityTime;

   public FlightVelocity() {
      super(Flight.class);
   }

   @Override
   public void onEnable() {
      this.releasePackets(0L);
   }

   @Override
   public void onDisable() {
      this.releasePackets(0L);
      this.velocity = null;
   }

   @Subscribe
   public void onVelocity(VelocityEvent velocityEvent) {
      if (!velocityEvent.isExplosion()) {
         ;
      }
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (!packetEvent.isOutgoing()) {
         if (this.velocity == null) {
            if (packetEvent.getPacket() instanceof S12PacketEntityVelocity s12PacketEntityVelocity && s12PacketEntityVelocity.getEntityID() == minecraft.thePlayer.getEntityId()) {
               MutableVector3d mutableVector3d = new MutableVector3d(s12PacketEntityVelocity.getMotionX() / 8000.0, s12PacketEntityVelocity.getMotionY() / 8000.0, s12PacketEntityVelocity.getMotionZ() / 8000.0);
               double doubleValue = mutableVector3d.magnitude();
               if (doubleValue > 0.05) {
                  this.velocity = mutableVector3d;
               }
            }

            if (packetEvent.getPacket() instanceof S32PacketConfirmTransaction) {
            }
         } else {
            Packet packet = packetEvent.getPacket();
            long longValue = System.currentTimeMillis();
            Tuple tuple = new Tuple<>(packet, longValue);
            this.packetQueue.add(tuple);
            packetEvent.setCancelled(true);
         }
      }
   }

   @Subscribe
   public void onRenderTick(RenderTickEvent renderTickEvent) {
      if (renderTickEvent.getPhase() == RenderTickEvent.Phase.PRE) {
         if (!this.packetQueue.isEmpty()) {
            if (minecraft.thePlayer == null || minecraft.thePlayer.ticksExisted <= 1 || minecraft.thePlayer.isDead) {
               this.module().toggle();
            }

            this.releasePackets(1000000L);
         }
      }
   }

   private void releasePackets(long longValue) {
      long longValue2 = System.currentTimeMillis();

      Tuple tuple;
      while ((tuple = this.packetQueue.peek()) != null) {
         Packet packet = (Packet)tuple.getFirst();
         long longValue3 = (Long)tuple.getSecond();
         if (longValue2 - longValue3 < longValue) {
            break;
         }

         if (minecraft.getNetHandler() != null) {
            minecraft.k(packet);
         }

         this.packetQueue.poll();
      }
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         if (this.velocity != null) {
            S12PacketEntityVelocity s12PacketEntityVelocity = new S12PacketEntityVelocity(minecraft.thePlayer.getEntityId(), this.velocity.getX(), this.velocity.getY(), this.velocity.getZ());
            if (minecraft.getNetHandler() != null) {
               minecraft.k(s12PacketEntityVelocity);
            }
         }
      }
   }

   @Subscribe
   public void onMove(MoveEvent moveEvent) {
   }
}
