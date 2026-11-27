import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ClientboundPlayerPosLookPacketTranslator extends PacketTranslator<S08PacketPlayerPosLook> {
   public ClientboundPlayerPosLookPacketTranslator(Class<S08PacketPlayerPosLook> clazz) {
      super(clazz);
   }

   public LuaTable toLuaTable(S08PacketPlayerPosLook s08PacketPlayerPosLook) {
      LuaTable luaTable = new LuaTable();
      luaTable.set("ClientboundLocationPacket", LuaValue.valueOf(s08PacketPlayerPosLook.getX()));
      luaTable.set("ClientboundPitEventsPacket", LuaValue.valueOf(s08PacketPlayerPosLook.getY()));
      luaTable.set("ServerboundPartyInfoPacket", LuaValue.valueOf(s08PacketPlayerPosLook.getZ()));
      luaTable.set("yaw", LuaValue.valueOf(s08PacketPlayerPosLook.getYaw()));
      luaTable.set("pitch", LuaValue.valueOf(s08PacketPlayerPosLook.getPitch()));
      return luaTable;
   }

   public void fromLuaTable(LuaTable luaTable, S08PacketPlayerPosLook s08PacketPlayerPosLook) {
      double doubleValue = luaTable.get("ClientboundLocationPacket").todouble();
      double doubleValue2 = luaTable.get("ClientboundPitEventsPacket").todouble();
      double doubleValue3 = luaTable.get("ServerboundPartyInfoPacket").todouble();
      float floatValue = luaTable.get("yaw").tofloat();
      float floatValue2 = luaTable.get("pitch").tofloat();
      s08PacketPlayerPosLook.aa(doubleValue);
      s08PacketPlayerPosLook.ab(doubleValue2);
      s08PacketPlayerPosLook.ac(doubleValue3);
      s08PacketPlayerPosLook.eF(floatValue);
      s08PacketPlayerPosLook.eG(floatValue2);
   }
}
