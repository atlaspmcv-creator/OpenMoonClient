import com.moon.events.subscription.Subscribe;
import java.util.LinkedList;
import java.util.function.Predicate;
import lombok.Generated;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S00PacketKeepAlive;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S0CPacketSpawnPlayer;
import net.minecraft.network.play.server.S0EPacketSpawnObject;
import net.minecraft.network.play.server.S0FPacketSpawnMob;
import net.minecraft.network.play.server.S10PacketSpawnPainting;
import net.minecraft.network.play.server.S11PacketSpawnExperienceOrb;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S13PacketDestroyEntities;
import net.minecraft.network.play.server.S14PacketEntity;
import net.minecraft.network.play.server.S18PacketEntityTeleport;
import net.minecraft.network.play.server.S19PacketEntityHeadLook;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.network.play.server.S1BPacketEntityAttach;
import net.minecraft.network.play.server.S1CPacketEntityMetadata;
import net.minecraft.network.play.server.S1DPacketEntityEffect;
import net.minecraft.network.play.server.S1EPacketRemoveEntityEffect;
import net.minecraft.network.play.server.S1FPacketSetExperience;
import net.minecraft.network.play.server.S20PacketEntityProperties;
import net.minecraft.network.play.server.S21PacketChunkData;
import net.minecraft.network.play.server.S22PacketMultiBlockChange;
import net.minecraft.network.play.server.S23PacketBlockChange;
import net.minecraft.network.play.server.S24PacketBlockAction;
import net.minecraft.network.play.server.S25PacketBlockBreakAnim;
import net.minecraft.network.play.server.S26PacketMapChunkBulk;
import net.minecraft.network.play.server.S27PacketExplosion;
import net.minecraft.network.play.server.S2BPacketChangeGameState;
import net.minecraft.network.play.server.S2CPacketSpawnGlobalEntity;
import net.minecraft.network.play.server.S2DPacketOpenWindow;
import net.minecraft.network.play.server.S2EPacketCloseWindow;
import net.minecraft.network.play.server.S2FPacketSetSlot;
import net.minecraft.network.play.server.S30PacketWindowItems;
import net.minecraft.network.play.server.S31PacketWindowProperty;
import net.minecraft.network.play.server.S32PacketConfirmTransaction;
import net.minecraft.network.play.server.S33PacketUpdateSign;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.network.play.server.S36PacketSignEditorOpen;
import net.minecraft.network.play.server.S39PacketPlayerAbilities;
import net.minecraft.network.play.server.S44PacketWorldBorder;
import net.minecraft.network.play.server.S49PacketUpdateEntityNBT;
import net.minecraft.util.Tuple;

public class PingSpoof extends Module {
   private final IntegerSetting latency = IntegerSetting.builder("latency").range("Latency", 250, 10, 5000, 10).build();
   public final MultiSelectSetting<PingSpoof.PacketType> delayedPackets = MultiSelectSetting.builder("delayed-packets", PingSpoof.PacketType.class)
      .defaults(
         "Delayed packets", PingSpoof.PacketType.KEEPALIVE, PingSpoof.PacketType.TRANSACTION, PingSpoof.PacketType.VELOCITY, PingSpoof.PacketType.TELEPORT
      )
      .build();
   private final Predicate<Packet<?>> delayFilter = packet -> packet instanceof S00PacketKeepAlive && this.delayedPackets.isSelected(PingSpoof.PacketType.KEEPALIVE)
      || packet instanceof S32PacketConfirmTransaction && this.delayedPackets.isSelected(PingSpoof.PacketType.TRANSACTION)
      || (packet instanceof S12PacketEntityVelocity || packet instanceof S27PacketExplosion) && this.delayedPackets.isSelected(PingSpoof.PacketType.VELOCITY)
      || packet instanceof S08PacketPlayerPosLook && this.delayedPackets.isSelected(PingSpoof.PacketType.TELEPORT)
      || (
            packet instanceof S18PacketEntityTeleport
               || packet instanceof S14PacketEntity
               || packet instanceof S19PacketEntityHeadLook
               || packet instanceof S0CPacketSpawnPlayer
               || packet instanceof S0EPacketSpawnObject
               || packet instanceof S0FPacketSpawnMob
               || packet instanceof S10PacketSpawnPainting
               || packet instanceof S11PacketSpawnExperienceOrb
               || packet instanceof S13PacketDestroyEntities
               || packet instanceof S1BPacketEntityAttach
               || packet instanceof S1CPacketEntityMetadata
               || packet instanceof S1DPacketEntityEffect
               || packet instanceof S1EPacketRemoveEntityEffect
               || packet instanceof S1FPacketSetExperience
               || packet instanceof S20PacketEntityProperties
               || packet instanceof S2CPacketSpawnGlobalEntity
               || packet instanceof S35PacketUpdateTileEntity
               || packet instanceof S49PacketUpdateEntityNBT
         )
         && this.delayedPackets.isSelected(PingSpoof.PacketType.ENTITIES)
      || packet instanceof S19PacketEntityStatus && this.delayedPackets.isSelected(PingSpoof.PacketType.ENTITIES_STATUS)
      || (
            packet instanceof S21PacketChunkData
               || packet instanceof S22PacketMultiBlockChange
               || packet instanceof S23PacketBlockChange
               || packet instanceof S24PacketBlockAction
               || packet instanceof S25PacketBlockBreakAnim
               || packet instanceof S26PacketMapChunkBulk
               || packet instanceof S33PacketUpdateSign
               || packet instanceof S36PacketSignEditorOpen
               || packet instanceof S44PacketWorldBorder
         )
         && this.delayedPackets.isSelected(PingSpoof.PacketType.CHUNK)
      || (
            packet instanceof S2BPacketChangeGameState
               || packet instanceof S2DPacketOpenWindow
               || packet instanceof S2EPacketCloseWindow
               || packet instanceof S2FPacketSetSlot
               || packet instanceof S30PacketWindowItems
               || packet instanceof S31PacketWindowProperty
               || packet instanceof S39PacketPlayerAbilities
         )
         && this.delayedPackets.isSelected(PingSpoof.PacketType.GAME_STATE);
   private final LinkedList<Tuple<Packet<?>, Long>> queue = new LinkedList<>();

   public PingSpoof(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (!packetEvent.isOutgoing()) {
         Packet packet = packetEvent.getPacket();
         if (this.delayFilter.test(packet)) {
            long longValue = System.currentTimeMillis();
            Tuple tuple = new Tuple<>(packet, longValue);
            this.queue.add(tuple);
            packetEvent.setCancelled(true);
         }
      }
   }

   @Subscribe
   public void onRenderTick(RenderTickEvent renderTickEvent) {
      if (renderTickEvent.getPhase() == RenderTickEvent.Phase.PRE) {
         if (!this.queue.isEmpty()) {
            this.flushDelayed(this.latency.getValue().intValue());
         }
      }
   }

   private void flushDelayed(long longValue) {
      long longValue2 = System.currentTimeMillis();

      Tuple tuple;
      while ((tuple = this.queue.peek()) != null) {
         Packet packet = (Packet)tuple.getFirst();
         long longValue3 = (Long)tuple.getSecond();
         if (longValue2 - longValue3 < longValue) {
            break;
         }

         if (minecraft.getNetHandler() != null) {
            minecraft.k(packet);
         }

         this.queue.poll();
      }
   }

   @Override
   public void onDisable() {
      this.flushDelayed(0L);
   }

   @Override
   public void onEnable() {
      this.flushDelayed(0L);
   }

   public enum PacketType implements DisplayNameProvider {
      KEEPALIVE("Keep-alive"),
      TRANSACTION("Transaction"),
      VELOCITY("Velocity"),
      TELEPORT("Teleport"),
      ENTITIES("Entities"),
      ENTITIES_STATUS("Entities status"),
      CHUNK("Chunks"),
      GAME_STATE("Game-state");

      private final String name;

      @Override
      public String displayName() {
         return this.name;
      }

      @Generated
      PacketType(String text) {
         this.name = text;
      }
   }
}
