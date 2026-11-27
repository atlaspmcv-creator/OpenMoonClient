import net.minecraft.network.play.server.S12PacketEntityVelocity;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ClientboundEntityVelocityPacketTranslator extends PacketTranslator<S12PacketEntityVelocity> {
   public ClientboundEntityVelocityPacketTranslator(Class<S12PacketEntityVelocity> clazz) {
      super(clazz);
   }

   public LuaTable toLuaTable(S12PacketEntityVelocity s12PacketEntityVelocity) {
      LuaTable luaTable = new LuaTable();
      luaTable.set("entity_id", LuaValue.valueOf(s12PacketEntityVelocity.getEntityID()));
      luaTable.set("ClientboundLocationPacket", LuaValue.valueOf(s12PacketEntityVelocity.getMotionX()));
      luaTable.set("ClientboundPitEventsPacket", LuaValue.valueOf(s12PacketEntityVelocity.getMotionY()));
      luaTable.set("ServerboundPartyInfoPacket", LuaValue.valueOf(s12PacketEntityVelocity.getMotionZ()));
      return luaTable;
   }

   public void fromLuaTable(LuaTable luaTable, S12PacketEntityVelocity s12PacketEntityVelocity) {
      int value = luaTable.get("ClientboundLocationPacket").toint();
      int value2 = luaTable.get("ClientboundPitEventsPacket").toint();
      int value3 = luaTable.get("ServerboundPartyInfoPacket").toint();
      s12PacketEntityVelocity.gU(value);
      s12PacketEntityVelocity.gV(value2);
      s12PacketEntityVelocity.gW(value3);
   }
}
