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
   private static final Map<Class<?>, String> ia = new HashMap<>();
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
   private final Predicate<Packet<?>> ie = packet -> packet instanceof S00PacketKeepAlive && this.sniffedPackets.isSelected(PacketSniffer.PacketType.KEEPALIVE)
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
            this.a(new S32PacketConfirmTransaction(), String.format("id=%d", rawIntPacket.getIntValue()), false);
         }
      } else {
         Packet packet = packetEvent.getPacket();
         if (this.ie.test(packet)) {
            if (packet instanceof S18PacketEntityTeleport s18PacketEntityTeleport) {
               this.a(packet, String.format("entityId: %d", s18PacketEntityTeleport.fx()), !packetEvent.isOutgoing());
            } else if (packet instanceof S19PacketEntityHeadLook s19PacketEntityHeadLook) {
               this.a(packet, String.format("entityId: %d", s19PacketEntityHeadLook.fx()), !packetEvent.isOutgoing());
            } else if (packet instanceof S14PacketEntity s14PacketEntity) {
               this.a(packet, String.format("entityId: %d ground: %b", s14PacketEntity.fx(), s14PacketEntity.Fv()), !packetEvent.isOutgoing());
            } else if (packet instanceof S08PacketPlayerPosLook s08PacketPlayerPosLook) {
               this.a(packet, String.format("x: %.3f y: %.3f z: %.3f", s08PacketPlayerPosLook.getX(), s08PacketPlayerPosLook.getY(), s08PacketPlayerPosLook.getZ()), !packetEvent.isOutgoing());
            } else if (packet instanceof S12PacketEntityVelocity s12PacketEntityVelocity) {
               if (mc.thePlayer != null && s12PacketEntityVelocity.getEntityID() == mc.thePlayer.getEntityId()) {
                  MutableVector3d mutableVector3d = new MutableVector3d(s12PacketEntityVelocity.getMotionX() / 8000.0, s12PacketEntityVelocity.getMotionY() / 8000.0, s12PacketEntityVelocity.getMotionZ() / 8000.0);
                  this.a(packet, String.format("x: %.3f y: %.3f z: %.3f", mutableVector3d.getX(), mutableVector3d.getY(), mutableVector3d.getZ()), !packetEvent.isOutgoing());
               }
            } else if (packet instanceof S00PacketKeepAlive s00PacketKeepAlive) {
               this.a(packet, String.format("id=%d", s00PacketKeepAlive.sH()), !packetEvent.isOutgoing());
            } else if (packet instanceof S32PacketConfirmTransaction s32PacketConfirmTransaction) {
               this.a(packet, String.format("id=%d windowID=%d", s32PacketConfirmTransaction.getActionNumber(), s32PacketConfirmTransaction.getWindowId()), !packetEvent.isOutgoing());
            } else {
               this.a(packet, !packetEvent.isOutgoing());
            }
         }
      }
   }

   private void a(Packet<?> packet, boolean flag) {
      this.a(packet, "", flag);
   }

   private void a(Packet<?> packet, String text, boolean flag) {
      String text2 = ia.getOrDefault(packet.getClass(), "No translation");
      String text3 = flag ? "I" : "O";
      if (text2.startsWith("ConfirmT")) {
         text2 = "Transaction";
      }

      int value = mc.thePlayer != null ? mc.thePlayer.ticksExisted : 0;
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
      ia.put(S00PacketKeepAlive.class, "KeepAlive");
      ia.put(S32PacketConfirmTransaction.class, "Transaction");
      ia.put(S12PacketEntityVelocity.class, "EntityVelocity");
      ia.put(S27PacketExplosion.class, "Explosion");
      ia.put(S08PacketPlayerPosLook.class, "Teleport");
      ia.put(S18PacketEntityTeleport.class, "EntityTeleport");
      ia.put(S14PacketEntity.class, "Entity");
      ia.put(S14PacketEntity.S15PacketEntityRelMove.class, "Entity");
      ia.put(S14PacketEntity.S16PacketEntityLook.class, "Entity");
      ia.put(S14PacketEntity.S17PacketEntityLookMove.class, "Entity");
      ia.put(S19PacketEntityHeadLook.class, "EntityHeadLook");
      ia.put(S0CPacketSpawnPlayer.class, "SpawnPlayer");
      ia.put(S0EPacketSpawnObject.class, "SpawnObject");
      ia.put(S0FPacketSpawnMob.class, "SpawnMob");
      ia.put(S10PacketSpawnPainting.class, "SpawnPainting");
      ia.put(S11PacketSpawnExperienceOrb.class, "SpawnExperienceOrb");
      ia.put(S13PacketDestroyEntities.class, "DestroyEntities");
      ia.put(S1BPacketEntityAttach.class, "EntityAttach");
      ia.put(S1CPacketEntityMetadata.class, "EntityMetadata");
      ia.put(S1DPacketEntityEffect.class, "EntityEffect");
      ia.put(S1EPacketRemoveEntityEffect.class, "RemoveEntityEffect");
      ia.put(S1FPacketSetExperience.class, "SetExperience");
      ia.put(S20PacketEntityProperties.class, "EntityProperties");
      ia.put(S2CPacketSpawnGlobalEntity.class, "SpawnGlobalEntity");
      ia.put(S35PacketUpdateTileEntity.class, "UpdateTileEntity");
      ia.put(S49PacketUpdateEntityNBT.class, "UpdateEntityNBT");
      ia.put(S19PacketEntityStatus.class, "EntityStatus");
      ia.put(S21PacketChunkData.class, "ChunkData");
      ia.put(S22PacketMultiBlockChange.class, "MultiBlockChange");
      ia.put(S23PacketBlockChange.class, "BlockChange");
      ia.put(S24PacketBlockAction.class, "BlockAction");
      ia.put(S25PacketBlockBreakAnim.class, "BlockBreakAnim");
      ia.put(S26PacketMapChunkBulk.class, "MapChunkBulk");
      ia.put(S33PacketUpdateSign.class, "UpdateSign");
      ia.put(S36PacketSignEditorOpen.class, "SignEditorOpen");
      ia.put(S44PacketWorldBorder.class, "WorldBorder");
      ia.put(S2BPacketChangeGameState.class, "ChangeGameState");
      ia.put(S2DPacketOpenWindow.class, "OpenWindow");
      ia.put(S2EPacketCloseWindow.class, "CloseWindow");
      ia.put(S2FPacketSetSlot.class, "SetSlot");
      ia.put(S30PacketWindowItems.class, "WindowItems");
      ia.put(S31PacketWindowProperty.class, "WindowProperty");
      ia.put(S39PacketPlayerAbilities.class, "PlayerAbilities");
      ia.put(S05PacketSpawnPosition.class, "SpawnPosition");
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
