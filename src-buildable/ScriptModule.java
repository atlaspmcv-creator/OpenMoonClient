import com.moon.events.subscription.Subscribe;
import java.util.HashMap;
import java.util.Map;
import lombok.Generated;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.EnumPacketDirection;
import net.minecraft.network.Packet;
import org.luaj.vm2.LuaError;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ScriptModule extends Module {
   private final Map<String, LuaValue> Oz = new HashMap<>();
   private final LuaTable OA;
   private Script OB;

   public ScriptModule(String text, String text2, String text3, LuaTable luaTable) {
      super(text, text2, text3, ModuleCategory.SCRIPTS);
      this.OA = luaTable;
   }

   @Override
   public void onEnable() {
      this.bd("on_enable");
      super.onEnable();
   }

   @Override
   public void onDisable() {
      this.bd("on_disable");
      super.onDisable();
   }

   @Subscribe
   public void b(TickEvent tickEvent) {
      if (tickEvent.getPhase() == TickEvent.a.PRE) {
         this.bd("on_tick");
      }
   }

   @Subscribe
   public void a(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() != UpdateEvent.Phase.BEFORE) {
         LuaTable luaTable = new LuaTable();
         luaTable.set("pre", LuaValue.valueOf(updateEvent.getPhase() == UpdateEvent.Phase.PRE));
         luaTable.set("ClientboundLocationPacket", updateEvent.getX());
         luaTable.set("ClientboundPitEventsPacket", updateEvent.getY());
         luaTable.set("ServerboundPartyInfoPacket", updateEvent.getZ());
         luaTable.set("yaw", updateEvent.getYaw());
         luaTable.set("pitch", updateEvent.getPitch());
         luaTable.set("ground", LuaValue.valueOf(updateEvent.isOnGround()));
         this.a("on_update", luaTable);
         updateEvent.setX(luaTable.get("ClientboundLocationPacket").todouble());
         updateEvent.setY(luaTable.get("ClientboundPitEventsPacket").todouble());
         updateEvent.setZ(luaTable.get("ServerboundPartyInfoPacket").todouble());
         updateEvent.setYaw(luaTable.get("yaw").tofloat());
         updateEvent.setPitch(luaTable.get("pitch").tofloat());
         updateEvent.setOnGround(luaTable.get("ground").toboolean());
      }
   }

   @Subscribe
   public void a(MoveEvent moveEvent) {
      LuaTable luaTable = new LuaTable();
      luaTable.set("ClientboundLocationPacket", moveEvent.getX());
      luaTable.set("ClientboundPitEventsPacket", moveEvent.getY());
      luaTable.set("ServerboundPartyInfoPacket", moveEvent.getZ());
      this.a("on_move", luaTable);
      moveEvent.setX(luaTable.get("ClientboundLocationPacket").todouble());
      moveEvent.setY(luaTable.get("ClientboundPitEventsPacket").todouble());
      moveEvent.setZ(luaTable.get("ServerboundPartyInfoPacket").todouble());
   }

   @Subscribe
   public void a(PacketEvent packetEvent) {
      Packet packet = packetEvent.getPacket();
      PacketTranslator packetTranslator = PacketTranslatorRegistry.h(packet.getClass());
      EnumConnectionState enumConnectionState = EnumConnectionState.getFromPacket(packet);
      if (enumConnectionState != EnumConnectionState.HANDSHAKING && enumConnectionState != EnumConnectionState.LOGIN) {
         EnumPacketDirection enumPacketDirection = packetEvent.isOutgoing() ? EnumPacketDirection.SERVERBOUND : EnumPacketDirection.CLIENTBOUND;
         Integer integerValue = enumConnectionState.getPacketId(enumPacketDirection, packet);
         if (integerValue == null) {
            return;
         }

         LuaTable luaTable = packetTranslator != null ? packetTranslator.toLuaTable(this.c(packet)) : new LuaTable();
         luaTable.set("packet_id", LuaTable.valueOf(integerValue));
         luaTable.set("cancel", LuaValue.valueOf(packetEvent.isCancelled()));
         this.a(packetEvent.isOutgoing() ? "on_packet_send" : "on_packet_receive", luaTable);
         if (packetTranslator != null) {
            packetTranslator.fromLuaTable(luaTable, this.c(packet));
         }

         packetEvent.setCancelled(luaTable.get("cancel").toboolean());
      }
   }

   @Subscribe
   public void b(OverlayRenderEvent overlayRenderEvent) {
      GlStateManager.RH();
      boolean flag = overlayRenderEvent.dE() == OverlayRenderEvent.Phase.PRE;
      LuaTable luaTable = new LuaTable();
      luaTable.set("pre", LuaValue.valueOf(flag));
      luaTable.set("partial_ticks", LuaValue.valueOf(mc.timer.renderPartialTicks));
      this.a("on_overlay_render", luaTable);
   }

   @Subscribe
   public void a(WorldRenderEvent worldRenderEvent) {
      if (worldRenderEvent.getPhase() == WorldRenderEvent.a.PRE) {
         GlStateManager.RH();
         LuaTable luaTable = new LuaTable();
         luaTable.set("partial_ticks", LuaValue.valueOf(mc.timer.renderPartialTicks));
         this.a("on_world_render", luaTable);
      }
   }

   @Subscribe
   public void c(EffectRenderEvent effectRenderEvent) {
      GlStateManager.RH();
      boolean flag = !effectRenderEvent.cG();
      LuaTable luaTable = new LuaTable();
      luaTable.set("blur", LuaValue.valueOf(flag));
      luaTable.set("partial_ticks", LuaValue.valueOf(mc.timer.renderPartialTicks));
      this.a("on_effect_render", luaTable);
   }

   private <T> T c(Object object) {
      try {
         return (T)object;
      } catch (Exception exception) {
         exception.printStackTrace();
         return null;
      }
   }

   private void bd(String text) {
      LuaValue luaValue = this.Oz.computeIfAbsent(text, this.OA::get);
      if (!luaValue.isnil()) {
         try {
            luaValue.invoke();
         } catch (LuaError luaError) {
            ChatUtils.sendMessage("<red>Error while executing script module" + this.name() + " " + luaError.getMessage());
         }
      }
   }

   private void a(String text, LuaTable luaTable) {
      try {
         LuaValue luaValue = this.Oz.computeIfAbsent(text, this.OA::get);
         if (!luaValue.isnil()) {
            try {
               luaValue.invoke(luaTable);
            } catch (LuaError luaError) {
               ChatUtils.sendMessage("<red>Error while executing script module" + this.name() + " " + luaError.getMessage());
            }
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   @Generated
   public Map<String, LuaValue> yq() {
      return this.Oz;
   }

   @Generated
   public LuaTable yr() {
      return this.OA;
   }

   @Generated
   public Script ys() {
      return this.OB;
   }

   @Generated
   public ScriptModule j(Script script) {
      this.OB = script;
      return this;
   }
}
