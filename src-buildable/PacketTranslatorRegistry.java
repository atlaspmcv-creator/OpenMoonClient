import java.util.HashMap;
import java.util.Map;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import net.minecraft.network.play.client.C01PacketChatMessage;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0CPacketInput;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C0EPacketClickWindow;
import net.minecraft.network.play.client.C0FPacketConfirmTransaction;
import net.minecraft.network.play.client.C11PacketEnchantItem;
import net.minecraft.network.play.client.C13PacketPlayerAbilities;
import net.minecraft.network.play.client.C14PacketTabComplete;
import net.minecraft.network.play.client.C18PacketSpectate;
import net.minecraft.network.play.client.C19PacketResourcePackStatus;
import net.minecraft.network.play.server.S00PacketKeepAlive;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S27PacketExplosion;
import net.minecraft.network.play.server.S32PacketConfirmTransaction;
import net.minecraft.network.play.server.S48PacketResourcePackSend;

public class PacketTranslatorRegistry {
   private static final Map<Class<? extends Packet<?>>, PacketTranslator<? extends Packet<?>>> OE = new HashMap<>();

   public static <T extends Packet<?>> PacketTranslator<T> getTranslator(Class<T> clazz) {
      return (PacketTranslator<T>)(!OE.containsKey(clazz) ? null : OE.get(clazz));
   }

   private static void register(Class<? extends Packet<?>> clazz, PacketTranslator<? extends Packet<?>> packetTranslator) {
      OE.put(clazz, packetTranslator);
   }

   static {
      register(C00PacketKeepAlive.class, new ServerboundKeepAlivePacketTranslator(C00PacketKeepAlive.class));
      register(C03PacketPlayer.class, new ServerboundPlayerPacketTranslator(C03PacketPlayer.class));
      register(C03PacketPlayer.C04PacketPlayerPosition.class, new ServerboundPlayerPositionPacketTranslator(C03PacketPlayer.C04PacketPlayerPosition.class));
      register(C03PacketPlayer.C05PacketPlayerLook.class, new ServerboundPlayerLookPacketTranslator(C03PacketPlayer.C05PacketPlayerLook.class));
      register(C03PacketPlayer.C06PacketPlayerPosLook.class, new ServerboundPlayerPosLookPacketTranslator(C03PacketPlayer.C06PacketPlayerPosLook.class));
      register(C0FPacketConfirmTransaction.class, new ServerboundConfirmTransactionPacketTranslator(C0FPacketConfirmTransaction.class));
      register(C08PacketPlayerBlockPlacement.class, new ServerboundPlayerBlockPlacementPacketTranslator(C08PacketPlayerBlockPlacement.class));
      register(C0BPacketEntityAction.class, new ServerboundEntityActionPacketTranslator(C0BPacketEntityAction.class));
      register(C0CPacketInput.class, new ServerboundInputPacketTranslator(C0CPacketInput.class));
      register(C0DPacketCloseWindow.class, new ServerboundCloseWindowPacketTranslator(C0DPacketCloseWindow.class));
      register(C0EPacketClickWindow.class, new ServerboundClickWindowPacketTranslator(C0EPacketClickWindow.class));
      register(C01PacketChatMessage.class, new ServerboundChatPacketTranslator(C01PacketChatMessage.class));
      register(C02PacketUseEntity.class, new ServerboundUseEntityPacketTranslator(C02PacketUseEntity.class));
      register(C07PacketPlayerDigging.class, new ServerboundPlayerDiggingPacketTranslator(C07PacketPlayerDigging.class));
      register(C09PacketHeldItemChange.class, new ServerboundHeldItemChangePacketTranslator(C09PacketHeldItemChange.class));
      register(C11PacketEnchantItem.class, new ServerboundEnchantItemPacketTranslator(C11PacketEnchantItem.class));
      register(C13PacketPlayerAbilities.class, new ServerboundPlayerAbilitiesPacketTranslator(C13PacketPlayerAbilities.class));
      register(C14PacketTabComplete.class, new ServerboundTabCompletePacketTranslator(C14PacketTabComplete.class));
      register(C18PacketSpectate.class, new ServerboundSpectatePacketTranslator(C18PacketSpectate.class));
      register(C19PacketResourcePackStatus.class, new ServerboundResourcePackStatusPacketTranslator(C19PacketResourcePackStatus.class));
      register(S02PacketChat.class, new ClientboundChatPacketTranslator(S02PacketChat.class));
      register(S08PacketPlayerPosLook.class, new ClientboundPlayerPosLookPacketTranslator(S08PacketPlayerPosLook.class));
      register(S12PacketEntityVelocity.class, new ClientboundEntityVelocityPacketTranslator(S12PacketEntityVelocity.class));
      register(S27PacketExplosion.class, new ClientboundExplosionPacketTranslator(S27PacketExplosion.class));
      register(S00PacketKeepAlive.class, new ClientboundKeepAlivePacketTranslator(S00PacketKeepAlive.class));
      register(S32PacketConfirmTransaction.class, new ClientboundConfirmTransactionPacketTranslator(S32PacketConfirmTransaction.class));
      register(S48PacketResourcePackSend.class, new ClientboundResourcePackSendPacketTranslator(S48PacketResourcePackSend.class));
   }
}
