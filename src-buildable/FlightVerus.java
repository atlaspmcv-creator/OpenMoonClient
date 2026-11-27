import com.moon.events.subscription.Subscribe;
import java.util.LinkedList;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0FPacketConfirmTransaction;
import net.minecraft.network.play.server.S00PacketKeepAlive;
import net.minecraft.network.play.server.S32PacketConfirmTransaction;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Tuple;

public class FlightVerus extends ModuleReference<Flight> {
   private static final int baseTicks = 9;
   private final LinkedList<Tuple<Packet<?>, Long>> pendingPackets = new LinkedList<>();
   private int blinkStage;
   private int slowdownTicks;
   private boolean blinkAllowed;
   private boolean transactionConfirmed;
   private boolean wasHit;
   private boolean jumped;

   public FlightVerus() {
      super(Flight.class);
   }

   @Override
   public void onEnable() {
      this.transactionConfirmed = false;
      this.blinkAllowed = true;
      this.slowdownTicks = 0;
      this.jumped = false;
      this.flushPackets(0L);
   }

   @Override
   public void onDisable() {
      this.blinkStage = 0;
      this.flushPackets(0L);
   }

   @Subscribe
   public void onAuraCheck(AuraCheckEvent auraCheckEvent) {
      if (this.module().getVerusDelayTransactions().getValue()) {
         auraCheckEvent.setCancelled(true);
      }
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      boolean flag = this.module().getVerusDelayTransactions().getValue();
      if (flag) {
         Packet packet = packetEvent.getPacket();
         boolean flag2 = packet instanceof S00PacketKeepAlive || packet instanceof S32PacketConfirmTransaction;
         if (flag2) {
            this.pendingPackets.add(new Tuple<>(packet, System.currentTimeMillis()));
            packetEvent.setCancelled(true);
         } else if (packetEvent.getPacket() instanceof C0FPacketConfirmTransaction) {
            this.transactionConfirmed = true;
            this.blinkAllowed = false;
         }
      }
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         boolean flag = this.module().getVerusDelayTransactions().getValue();
         int value = this.module().getVerusDelayTicks().getValue();
         boolean flag2 = this.module().getVerusWaitForDelay().getValue();
         if (!this.pendingPackets.isEmpty()) {
            this.flushPackets(value * 50L);
         }

         if (flag && !this.transactionConfirmed) {
            flag2 = true;
         }

         if (!this.blinkAllowed && flag2 && flag) {
            double doubleValue = minecraft.thePlayer.posX;
            double doubleValue2 = minecraft.thePlayer.posY;
            double doubleValue3 = minecraft.thePlayer.posZ;
            BlockPos pos = new BlockPos(doubleValue, doubleValue2 - 1.5, doubleValue3);
            ItemStack stack = new ItemStack(Blocks.stone.getItem(minecraft.theWorld, pos));
            minecraft.thePlayer.sendQueue.m(new C08PacketPlayerBlockPlacement(pos, 1, stack, 0.0F, (float)(0.5 + Math.random() * 0.1F), 0.0F));
            this.blinkStage++;
            if (this.blinkStage < 4) {
               updateEvent.setCancelled(true);
               if (this.blinkStage == 2) {
                  minecraft.thePlayer.sendQueue.m(new C0BPacketEntityAction(minecraft.thePlayer, C0BPacketEntityAction.Action.START_SPRINTING));
               }
            } else if (this.blinkStage == 4) {
               minecraft.thePlayer
                  .sendQueue
                  .m(new C03PacketPlayer.C06PacketPlayerPosLook(doubleValue, doubleValue2 + 5.0, doubleValue3, minecraft.thePlayer.rotationYaw, minecraft.thePlayer.rotationPitch, false));
               minecraft.thePlayer
                  .sendQueue
                  .m(new C03PacketPlayer.C06PacketPlayerPosLook(doubleValue, doubleValue2, doubleValue3, minecraft.thePlayer.rotationYaw, minecraft.thePlayer.rotationPitch, false));
               minecraft.thePlayer
                  .sendQueue
                  .m(new C03PacketPlayer.C06PacketPlayerPosLook(doubleValue, doubleValue2, doubleValue3, minecraft.thePlayer.rotationYaw, minecraft.thePlayer.rotationPitch, true));
            }

            if (minecraft.thePlayer.hurtResistantTime >= 15) {
               this.wasHit = true;
            }

            if (this.wasHit) {
               this.slowdownTicks++;
            }
         }
      }
   }

   private void flushPackets(long longValue) {
      long longValue2 = System.currentTimeMillis();

      Tuple tuple;
      while ((tuple = this.pendingPackets.peek()) != null) {
         Packet packet = (Packet)tuple.getFirst();
         long longValue3 = (Long)tuple.getSecond();
         if (longValue2 - longValue3 < longValue) {
            break;
         }

         if (minecraft.getNetHandler() != null) {
            minecraft.k(packet);
         }

         this.pendingPackets.poll();
      }
   }

   @Subscribe
   public void onMove(MoveEvent moveEvent) {
      if (this.blinkStage >= 5 && this.wasHit) {
         if (minecraft.thePlayer.onGround && !this.jumped) {
            moveEvent.setY(0.42F);
            this.jumped = true;
         } else {
            moveEvent.setY(0.0);
         }

         int value = 9 + this.module().getVerusDelayTicks().getValue() * 2;
         if (this.slowdownTicks < value) {
            moveEvent.setDirection(2.5);
         } else {
            moveEvent.setDirection(MoveUtils.getBaseSpeed());
         }
      } else {
         moveEvent.setDirection(0.0);
      }
   }

   @Subscribe
   public void onCollisionBox(CollisionBoxEvent collisionBoxEvent) {
      collisionBoxEvent.getCollisionBoxes().add(new AxisAlignedBB(minecraft.thePlayer.posX, Math.floor(minecraft.thePlayer.posY), minecraft.thePlayer.posZ));
   }
}
