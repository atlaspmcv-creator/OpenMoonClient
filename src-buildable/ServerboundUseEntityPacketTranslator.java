import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.util.Vec3;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ServerboundUseEntityPacketTranslator extends PacketTranslator<C02PacketUseEntity> {
   public ServerboundUseEntityPacketTranslator(Class<C02PacketUseEntity> clazz) {
      super(clazz);
   }

   public LuaTable toLuaTable(C02PacketUseEntity c02PacketUseEntity) {
      LuaTable luaTable = new LuaTable();
      Vec3 vec = c02PacketUseEntity.getHitVec();
      luaTable.set("entity_id", LuaValue.valueOf(c02PacketUseEntity.fx()));
      luaTable.set("action", LuaValue.valueOf(c02PacketUseEntity.getAction().ordinal()));
      luaTable.set("ClientboundLocationPacket", LuaValue.valueOf(vec.xCoord));
      luaTable.set("ClientboundPitEventsPacket", LuaValue.valueOf(vec.yCoord));
      luaTable.set("ServerboundPartyInfoPacket", LuaValue.valueOf(vec.zCoord));
      return luaTable;
   }

   public void fromLuaTable(LuaTable luaTable, C02PacketUseEntity c02PacketUseEntity) {
      double doubleValue = luaTable.get("ClientboundLocationPacket").todouble();
      double doubleValue2 = luaTable.get("ClientboundPitEventsPacket").todouble();
      double doubleValue3 = luaTable.get("ServerboundPartyInfoPacket").todouble();
      c02PacketUseEntity.gx(luaTable.get("entity_id").toint());
      c02PacketUseEntity.a(C02PacketUseEntity.Action.values()[luaTable.get("action").toint()]);
      c02PacketUseEntity.h(new Vec3(doubleValue, doubleValue2, doubleValue3));
   }
}
