import com.moon.events.subscription.Subscribe;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import lombok.Generated;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S00PacketKeepAlive;
import net.minecraft.network.play.server.S05PacketSpawnPosition;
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

public class PacketSniffer extends Module {
   private static final Map<Class<?>, String> packetNames = new HashMap<>();
   public final MultiSelectSetting<PacketSniffer.PrintMethod> printMethods = MultiSelectSetting.builder("print-methods", PacketSniffer.PrintMethod.class)
      .defaults("Print method", PacketSniffer.PrintMethod.GAME_CHAT)
      .build();
   public final MultiSelectSetting<PacketSniffer.PacketType> sniffedPackets = MultiSelectSetting.builder("sniffed-packets", PacketSniffer.PacketType.class)
      .defaults(
         "Sniffed packet-types",
         PacketSniffer.PacketType.KEEPALIVE,
         PacketSniffer.PacketType.TRANSACTION,
         PacketSniffer.PacketType.VELOCITY,
         PacketSniffer.PacketType.TELEPORT
      )
      .build();
   private final Predicate<Packet<?>> packetFilter = packet -> packet instanceof S00PacketKeepAlive && this.sniffedPackets.isSelected(PacketSniffer.PacketType.KEEPALIVE)
      || (packet instanceof S32PacketConfirmTransaction || packet instanceof RawIntPacket) && this.sniffedPackets.isSelected(PacketSniffer.PacketType.TRANSACTION)
      || (packet instanceof S12PacketEntityVelocity || packet instanceof S27PacketExplosion) && this.sniffedPackets.isSelected(PacketSniffer.PacketType.VELOCITY)
      || packet instanceof S08PacketPlayerPosLook && this.sniffedPackets.isSelected(PacketSniffer.PacketType.TELEPORT)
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
         && this.sniffedPackets.isSelected(PacketSniffer.PacketType.ENTITIES)
      || packet instanceof S19PacketEntityStatus && this.sniffedPackets.isSelected(PacketSniffer.PacketType.ENTITIES_STATUS)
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
         && this.sniffedPackets.isSelected(PacketSniffer.PacketType.CHUNK)
      || (
            packet instanceof S2BPacketChangeGameState
               || packet instanceof S2DPacketOpenWindow
               || packet instanceof S2EPacketCloseWindow
               || packet instanceof S2FPacketSetSlot
               || packet instanceof S30PacketWindowItems
               || packet instanceof S31PacketWindowProperty
               || packet instanceof S39PacketPlayerAbilities
               || packet instanceof S05PacketSpawnPosition
         )
         && this.sniffedPackets.isSelected(PacketSniffer.PacketType.GAME_STATE);

   public PacketSniffer(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (packetEvent.isOutgoing()) {
         if (packetEvent.getPacket() instanceof RawIntPacket rawIntPacket) {
            this.logPacketWithDetails(new S32PacketConfirmTransaction(), String.format("id=%d", rawIntPacket.getIntValue()), false);
         }
      } else {
         Packet packet = packetEvent.getPacket();
         if (this.packetFilter.test(packet)) {
            if (packet instanceof S18PacketEntityTeleport s18PacketEntityTeleport) {
               this.logPacketWithDetails(packet, String.format("entityId: %d", s18PacketEntityTeleport.fx()), !packetEvent.isOutgoing());
            } else if (packet instanceof S19PacketEntityHeadLook s19PacketEntityHeadLook) {
               this.logPacketWithDetails(packet, String.format("entityId: %d", s19PacketEntityHeadLook.fx()), !packetEvent.isOutgoing());
            } else if (packet instanceof S14PacketEntity s14PacketEntity) {
               this.logPacketWithDetails(packet, String.format("entityId: %d ground: %b", s14PacketEntity.fx(), s14PacketEntity.Fv()), !packetEvent.isOutgoing());
            } else if (packet instanceof S08PacketPlayerPosLook s08PacketPlayerPosLook) {
               this.logPacketWithDetails(packet, String.format("x: %.3f y: %.3f z: %.3f", s08PacketPlayerPosLook.getX(), s08PacketPlayerPosLook.getY(), s08PacketPlayerPosLook.getZ()), !packetEvent.isOutgoing());
            } else if (packet instanceof S12PacketEntityVelocity s12PacketEntityVelocity) {
               if (minecraft.thePlayer != null && s12PacketEntityVelocity.getEntityID() == minecraft.thePlayer.getEntityId()) {
                  MutableVector3d mutableVector3d = new MutableVector3d(s12PacketEntityVelocity.getMotionX() / 8000.0, s12PacketEntityVelocity.getMotionY() / 8000.0, s12PacketEntityVelocity.getMotionZ() / 8000.0);
                  this.logPacketWithDetails(packet, String.format("x: %.3f y: %.3f z: %.3f", mutableVector3d.getX(), mutableVector3d.getY(), mutableVector3d.getZ()), !packetEvent.isOutgoing());
               }
            } else if (packet instanceof S00PacketKeepAlive s00PacketKeepAlive) {
               this.logPacketWithDetails(packet, String.format("id=%d", s00PacketKeepAlive.sH()), !packetEvent.isOutgoing());
            } else if (packet instanceof S32PacketConfirmTransaction s32PacketConfirmTransaction) {
               this.logPacketWithDetails(packet, String.format("id=%d windowID=%d", s32PacketConfirmTransaction.getActionNumber(), s32PacketConfirmTransaction.getWindowId()), !packetEvent.isOutgoing());
            } else {
               this.logPacket(packet, !packetEvent.isOutgoing());
            }
         }
      }
   }

   private void logPacket(Packet<?> packet, boolean flag) {
      this.logPacketWithDetails(packet, "", flag);
   }

   private void logPacketWithDetails(Packet<?> packet, String text, boolean flag) {
      String text2 = packetNames.getOrDefault(packet.getClass(), "No translation");
      String text3 = flag ? "I" : "O";
      if (text2.startsWith("ConfirmT")) {
         text2 = "Transaction";
      }

      int value = minecraft.thePlayer != null ? minecraft.thePlayer.ticksExisted : 0;
      if (this.printMethods.isSelected(PacketSniffer.PrintMethod.GAME_CHAT)) {
         String text4 = String.format("§7%d §7[§6%s§7] §7-> §e%s §7(%s)", value, text3, text2, text);
         ChatUtils.sendRawMessage(text4);
      }

      if (this.printMethods.isSelected(PacketSniffer.PrintMethod.CONSOLE)) {
         String text5 = String.format("%d [%s] -> %s (%s)", value, text3, text2, text);
         System.out.println(text5);
      }
   }

   static {
      packetNames.put(S00PacketKeepAlive.class, "KeepAlive");
      packetNames.put(S32PacketConfirmTransaction.class, "Transaction");
      packetNames.put(S12PacketEntityVelocity.class, "EntityVelocity");
      packetNames.put(S27PacketExplosion.class, "Explosion");
      packetNames.put(S08PacketPlayerPosLook.class, "Teleport");
      packetNames.put(S18PacketEntityTeleport.class, "EntityTeleport");
      packetNames.put(S14PacketEntity.class, "Entity");
      packetNames.put(S14PacketEntity.S15PacketEntityRelMove.class, "Entity");
      packetNames.put(S14PacketEntity.S16PacketEntityLook.class, "Entity");
      packetNames.put(S14PacketEntity.S17PacketEntityLookMove.class, "Entity");
      packetNames.put(S19PacketEntityHeadLook.class, "EntityHeadLook");
      packetNames.put(S0CPacketSpawnPlayer.class, "SpawnPlayer");
      packetNames.put(S0EPacketSpawnObject.class, "SpawnObject");
      packetNames.put(S0FPacketSpawnMob.class, "SpawnMob");
      packetNames.put(S10PacketSpawnPainting.class, "SpawnPainting");
      packetNames.put(S11PacketSpawnExperienceOrb.class, "SpawnExperienceOrb");
      packetNames.put(S13PacketDestroyEntities.class, "DestroyEntities");
      packetNames.put(S1BPacketEntityAttach.class, "EntityAttach");
      packetNames.put(S1CPacketEntityMetadata.class, "EntityMetadata");
      packetNames.put(S1DPacketEntityEffect.class, "EntityEffect");
      packetNames.put(S1EPacketRemoveEntityEffect.class, "RemoveEntityEffect");
      packetNames.put(S1FPacketSetExperience.class, "SetExperience");
      packetNames.put(S20PacketEntityProperties.class, "EntityProperties");
      packetNames.put(S2CPacketSpawnGlobalEntity.class, "SpawnGlobalEntity");
      packetNames.put(S35PacketUpdateTileEntity.class, "UpdateTileEntity");
      packetNames.put(S49PacketUpdateEntityNBT.class, "UpdateEntityNBT");
      packetNames.put(S19PacketEntityStatus.class, "EntityStatus");
      packetNames.put(S21PacketChunkData.class, "ChunkData");
      packetNames.put(S22PacketMultiBlockChange.class, "MultiBlockChange");
      packetNames.put(S23PacketBlockChange.class, "BlockChange");
      packetNames.put(S24PacketBlockAction.class, "BlockAction");
      packetNames.put(S25PacketBlockBreakAnim.class, "BlockBreakAnim");
      packetNames.put(S26PacketMapChunkBulk.class, "MapChunkBulk");
      packetNames.put(S33PacketUpdateSign.class, "UpdateSign");
      packetNames.put(S36PacketSignEditorOpen.class, "SignEditorOpen");
      packetNames.put(S44PacketWorldBorder.class, "WorldBorder");
      packetNames.put(S2BPacketChangeGameState.class, "ChangeGameState");
      packetNames.put(S2DPacketOpenWindow.class, "OpenWindow");
      packetNames.put(S2EPacketCloseWindow.class, "CloseWindow");
      packetNames.put(S2FPacketSetSlot.class, "SetSlot");
      packetNames.put(S30PacketWindowItems.class, "WindowItems");
      packetNames.put(S31PacketWindowProperty.class, "WindowProperty");
      packetNames.put(S39PacketPlayerAbilities.class, "PlayerAbilities");
      packetNames.put(S05PacketSpawnPosition.class, "SpawnPosition");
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

   public enum PrintMethod implements DisplayNameProvider {
      GAME_CHAT("Game chat"),
      CONSOLE("Console");

      private final String name;

      @Override
      public String displayName() {
         return this.name;
      }

      @Generated
      PrintMethod(String text) {
         this.name = text;
      }
   }
}
