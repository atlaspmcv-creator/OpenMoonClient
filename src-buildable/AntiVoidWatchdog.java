import com.moon.events.subscription.Subscribe;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;

public class AntiVoidWatchdog extends AntiVoidModeBase {
   private final List<Packet> pendingPackets = new ArrayList<>();
   private Vec3 lastGroundPos;
   private BlockPos groundBlockPos;
   private boolean positionAdjusted;
   private boolean watching;
   private int fallTicks;

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (packetEvent.isOutgoing()
         && (
            packetEvent.getPacket() instanceof C02PacketUseEntity
               || packetEvent.getPacket() instanceof C07PacketPlayerDigging
               || packetEvent.getPacket() instanceof C08PacketPlayerBlockPlacement
               || packetEvent.getPacket() instanceof C0APacketAnimation
         )) {
         if (minecraft.getNetHandler().doneLoadingTerrain
            && !minecraft.thePlayer.capabilities.allowFlying
            && !minecraft.thePlayer.capabilities.isFlying
            && !this.hasGroundBelow()
            && this.lastGroundPos != null) {
            if (minecraft.thePlayer.fallDistance > 20.0F) {
               return;
            }

            if (this.groundBlockPos == null) {
               return;
            }

            Block block = minecraft.theWorld.getBlockState(this.groundBlockPos).getBlock();
            if (block.getMaterial() == Material.air) {
               return;
            }

            this.pendingPackets.add(packetEvent.getPacket());
            packetEvent.setCancelled(true);
         }
      } else if (packetEvent.getPacket() instanceof C03PacketPlayer c03PacketPlayer) {
         if (minecraft.thePlayer.ticksExisted <= 100) {
            this.pendingPackets.clear();
            return;
         }

         if (minecraft.getNetHandler().doneLoadingTerrain && !minecraft.thePlayer.capabilities.allowFlying && !minecraft.thePlayer.capabilities.isFlying) {
            if (!this.hasGroundBelow()) {
               if (this.lastGroundPos != null) {
                  if (minecraft.thePlayer.fallDistance > 20.0F) {
                     return;
                  }

                  if (this.groundBlockPos == null) {
                     return;
                  }

                  Block block2 = minecraft.theWorld.getBlockState(this.groundBlockPos).getBlock();
                  if (block2.getMaterial() == Material.air) {
                     return;
                  }

                  this.pendingPackets.add(packetEvent.getPacket());
                  packetEvent.setCancelled(true);
                  if (minecraft.thePlayer.fallDistance > this.module().getFallDistance().getValue() && ++this.fallTicks >= 20) {
                     minecraft.thePlayer.sendQueue.m(new C03PacketPlayer.C04PacketPlayerPosition(this.lastGroundPos.xCoord, this.lastGroundPos.yCoord - 1.0, this.lastGroundPos.zCoord, false));
                     this.fallTicks = 0;
                     this.positionAdjusted = true;
                  }
               }
            } else {
               if (minecraft.thePlayer.onGround) {
                  this.lastGroundPos = minecraft.thePlayer.getPositionVector();
                  BlockPos pos = new BlockPos(this.lastGroundPos.xCoord, this.lastGroundPos.yCoord - 1.0, this.lastGroundPos.zCoord);
                  Block block3 = minecraft.theWorld.getBlockState(pos).getBlock();
                  if (block3.getMaterial() != Material.air) {
                     this.groundBlockPos = pos;
                  }

                  this.fallTicks = 20;
               }

               if (!this.pendingPackets.isEmpty()) {
                  this.pendingPackets.forEach(minecraft.thePlayer.sendQueue::m);
                  this.pendingPackets.clear();
               }
            }
         }
      } else if (packetEvent.getPacket() instanceof S08PacketPlayerPosLook s08PacketPlayerPosLook) {
         this.pendingPackets.clear();
         this.positionAdjusted = false;
         if (this.lastGroundPos != null) {
            double doubleValue = s08PacketPlayerPosLook.getY() - this.lastGroundPos.yCoord;
            if (Math.abs(doubleValue) > 2.0) {
               this.lastGroundPos = null;
            }
         }

         this.fallTicks = 0;
      }
   }
}
