import net.minecraft.network.play.server.S00PacketKeepAlive;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ClientboundKeepAlivePacketTranslator extends PacketTranslator<S00PacketKeepAlive> {
   public ClientboundKeepAlivePacketTranslator(Class<S00PacketKeepAlive> clazz) {
      super(clazz);
   }

   public LuaTable toLuaTable(S00PacketKeepAlive s00PacketKeepAlive) {
      LuaTable luaTable = new LuaTable();
      luaTable.set("id", LuaValue.valueOf(s00PacketKeepAlive.sH()));
      return luaTable;
   }

   public void fromLuaTable(LuaTable luaTable, S00PacketKeepAlive s00PacketKeepAlive) {
      s00PacketKeepAlive.gL(luaTable.get("id").toint());
   }
}
