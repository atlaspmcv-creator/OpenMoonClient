import java.util.LinkedList;
import java.util.List;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.potion.Potion;

public class ScaffoldSprintHypixel extends ScaffoldSprintHandler {
   private final List<Packet> pendingPackets = new LinkedList<>();
   private int splitStage;
   private double blockTicks;
   private double storedZ;

   @Override
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.BEFORE) {
         if (minecraft.gameSettings.keyBindJump.isKeyDown() && minecraft.thePlayer.Lx()) {
            KeyBinding.setKeyBindState(minecraft.gameSettings.keyBindSprint.getKeyCode(), false);
            minecraft.thePlayer.setSprinting(false);
         }

         if (MoveUtils.getBaseSpeed() > 0.216 && minecraft.thePlayer.Lx() && minecraft.thePlayer.onGround && minecraft.thePlayer.isPotionActive(Potion.moveSpeed.id)) {
            MoveUtils.setSpeed(this.scaffold.getHypixelSlowSprint().getValue() ? 0.108 : (MoonProtocolManager.getInstance().getProtocolVersion() > GameVersion.R1_12_2.version().getVersion() ? 0.176 : 0.126));
         } else if (minecraft.thePlayer.Lx() && this.scaffold.getHypixelSlowSprint().getValue()) {
            MoveUtils.setSpeed(0.122);
         }
      }
   }

   @Override
   public void onMove(MoveEvent moveEvent) {
   }

   @Override
   public void onPacket(PacketEvent packetEvent) {
      boolean flag = !minecraft.gameSettings.keyBindJump.isKeyDown() || !minecraft.thePlayer.Lx();
      if (packetEvent.getPacket() instanceof S08PacketPlayerPosLook) {
         this.blockTicks = 20.0;
      }

      if (flag && this.blockTicks == 0.0) {
         if (!(packetEvent.getPacket() instanceof C0APacketAnimation) && !(packetEvent.getPacket() instanceof C08PacketPlayerBlockPlacement)) {
            if (packetEvent.getPacket() instanceof C03PacketPlayer c03PacketPlayer && !c03PacketPlayer.anq()) {
               double doubleValue = Math.hypot(minecraft.thePlayer.posX - minecraft.thePlayer.prevPosX, minecraft.thePlayer.posZ - minecraft.thePlayer.prevPosZ);
               if (c03PacketPlayer.isMoving() && minecraft.thePlayer.onGround) {
                  double doubleValue2 = MoveUtils.getMovementYaw();
                  double doubleValue3 = -Math.sin(doubleValue2);
                  double doubleValue4 = Math.cos(doubleValue2);
                  double doubleValue5 = this.scaffold.getHypixelSlowSprint().getValue()
                     ? Math.abs(doubleValue - (minecraft.thePlayer.isPotionActive(Potion.moveSpeed.id) ? MathUtil.randomDouble(0.16, 0.18) : MathUtil.randomDouble(0.08, 0.1)))
                     : Math.max(doubleValue - MathUtil.randomDouble(0.12, 0.125), 0.0);
                  this.splitStage++;
                  if (this.splitStage == 1) {
                     c03PacketPlayer.X(c03PacketPlayer.cX() - doubleValue3 * doubleValue5);
                     c03PacketPlayer.Z(c03PacketPlayer.cZ() - doubleValue4 * doubleValue5);
                  } else {
                     this.pendingPackets.forEach(packet -> minecraft.thePlayer.sendQueue.m((Packet<?>)packet));
                     this.pendingPackets.clear();
                     packetEvent.setCancelled(true);
                     minecraft.thePlayer.sendQueue.m(packetEvent.getPacket());
                     this.splitStage = 0;
                  }
               } else {
                  this.pendingPackets.forEach(packet2 -> minecraft.thePlayer.sendQueue.m((Packet<?>)packet2));
                  this.pendingPackets.clear();
                  packetEvent.setCancelled(true);
                  minecraft.thePlayer.sendQueue.m(packetEvent.getPacket());
                  this.splitStage = 0;
               }
            }
         } else {
            packetEvent.setCancelled(true);
            this.pendingPackets.add(packetEvent.getPacket());
         }
      } else if (packetEvent.isOutgoing()) {
         if (this.blockTicks > 0.0) {
            this.blockTicks--;
         }

         KeyBinding.setKeyBindState(minecraft.gameSettings.keyBindSprint.getKeyCode(), false);
         minecraft.thePlayer.setSprinting(false);
         this.pendingPackets.forEach(packet3 -> minecraft.thePlayer.sendQueue.m((Packet<?>)packet3));
         this.pendingPackets.clear();
         packetEvent.setCancelled(true);
         minecraft.thePlayer.sendQueue.m(packetEvent.getPacket());
         this.splitStage = 0;
      }
   }

   @Override
   public void onJump() {
   }

   @Override
   public void disable() {
   }

   @Override
   public void reset() {
      this.splitStage = 0;
   }
}
