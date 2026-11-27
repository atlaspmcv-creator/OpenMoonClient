import net.minecraft.network.play.server.S27PacketExplosion;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ClientboundExplosionPacketTranslator extends PacketTranslator<S27PacketExplosion> {
   public ClientboundExplosionPacketTranslator(Class<S27PacketExplosion> clazz) {
      super(clazz);
   }

   public LuaTable toLuaTable(S27PacketExplosion s27PacketExplosion) {
      LuaTable luaTable = new LuaTable();
      luaTable.set("ClientboundLocationPacket", LuaValue.valueOf(s27PacketExplosion.getX()));
      luaTable.set("ClientboundPitEventsPacket", LuaValue.valueOf(s27PacketExplosion.getY()));
      luaTable.set("ServerboundPartyInfoPacket", LuaValue.valueOf(s27PacketExplosion.getZ()));
      luaTable.set("strength", LuaValue.valueOf(s27PacketExplosion.getStrength()));
      luaTable.set("relative_x", LuaValue.valueOf(s27PacketExplosion.func_149149_c()));
      luaTable.set("relative_y", LuaValue.valueOf(s27PacketExplosion.func_149144_d()));
      luaTable.set("relative_z", LuaValue.valueOf(s27PacketExplosion.func_149147_e()));
      return luaTable;
   }

   public void fromLuaTable(LuaTable luaTable, S27PacketExplosion s27PacketExplosion) {
      double doubleValue = luaTable.get("ClientboundLocationPacket").todouble();
      double doubleValue2 = luaTable.get("ClientboundPitEventsPacket").todouble();
      double doubleValue3 = luaTable.get("ServerboundPartyInfoPacket").todouble();
      float floatValue = luaTable.get("strength").tofloat();
      float floatValue2 = luaTable.get("relative_x").tofloat();
      float floatValue3 = luaTable.get("relative_y").tofloat();
      float floatValue4 = luaTable.get("relative_z").tofloat();
      s27PacketExplosion.ad(doubleValue);
      s27PacketExplosion.ae(doubleValue2);
      s27PacketExplosion.af(doubleValue3);
      s27PacketExplosion.eH(floatValue);
      s27PacketExplosion.eI(floatValue2);
      s27PacketExplosion.eJ(floatValue3);
      s27PacketExplosion.eK(floatValue4);
   }
}
