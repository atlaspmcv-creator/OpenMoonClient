import com.moon.events.subscription.Subscribe;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;

public class NoFallWatchdog extends ModuleReference<NoFall> {
   private final List<Packet<?>> packets = new CopyOnWriteArrayList<>();
   private boolean awaitingJump;
   private int groundTicks;

   public NoFallWatchdog() {
      super(NoFall.class);
   }

   @Subscribe
   public void onJump(JumpEvent jumpEvent) {
      if (this.awaitingJump) {
         this.awaitingJump = false;
         this.flush();
      }
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         BlockPos pos = new BlockPos(minecraft.thePlayer.posX, minecraft.thePlayer.posY - 0.5, minecraft.thePlayer.posZ);
         boolean flag = minecraft.theWorld.ar(pos);
         MovingObjectPosition movingObjectPosition = RayTraceUtils.rayTraceFromEyes(90.0F, 90.0F, 255.0F, 1.0F);
         if (minecraft.thePlayer.onGround && flag && movingObjectPosition != null) {
            BlockPos pos2 = movingObjectPosition.getBlockPos();
            if (movingObjectPosition.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK && pos2 != null) {
               double doubleValue = minecraft.thePlayer.getDistance(pos2.getX(), pos2.getY() + 1, pos2.getZ());
               boolean flag2 = !MoonClient.getInstance().getModuleManager().<Module>getByClass(ScaffoldWalk.class).isEnabled();
               if (doubleValue > 2.9 && !this.awaitingJump && flag2 && !minecraft.thePlayer.capabilities.allowFlying && !minecraft.thePlayer.isSneaking()) {
                  this.awaitingJump = true;
                  this.groundTicks = 0;
               }
            }
         }

         if (this.awaitingJump) {
            if (minecraft.thePlayer.fallDistance >= 2.9) {
               updateEvent.setOnGround(true);
               minecraft.thePlayer.fallDistance = 0.0F;
            }

            if (minecraft.thePlayer.onGround && ++this.groundTicks > 15) {
               this.awaitingJump = false;
               this.flush();
            }
         }
      }
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (packetEvent.isOutgoing()
         && this.awaitingJump
         && (
            packetEvent.getPacket() instanceof C03PacketPlayer
               || packetEvent.getPacket() instanceof C02PacketUseEntity
               || packetEvent.getPacket() instanceof C07PacketPlayerDigging
               || packetEvent.getPacket() instanceof C08PacketPlayerBlockPlacement
               || packetEvent.getPacket() instanceof C0APacketAnimation
         )) {
         this.packets.add(packetEvent.getPacket());
         packetEvent.setCancelled(true);
      }
   }

   @Override
   public void onDisable() {
      if (this.awaitingJump && minecraft.thePlayer != null) {
         this.awaitingJump = false;
         this.flush();
      }

      super.onDisable();
   }

   private void flush() {
      for (Packet packet : this.packets) {
         minecraft.thePlayer.sendQueue.m(packet);
      }

      this.packets.clear();
   }
}
