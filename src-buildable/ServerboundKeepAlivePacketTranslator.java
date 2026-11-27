import net.minecraft.network.play.client.C00PacketKeepAlive;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ServerboundKeepAlivePacketTranslator extends PacketTranslator<C00PacketKeepAlive> {
   public ServerboundKeepAlivePacketTranslator(Class<C00PacketKeepAlive> clazz) {
      super(clazz);
   }

   public LuaTable toLuaTable(C00PacketKeepAlive c00PacketKeepAlive) {
      LuaTable luaTable = new LuaTable();
      luaTable.set("key", LuaValue.valueOf(c00PacketKeepAlive.getKey()));
      return luaTable;
   }

   public void fromLuaTable(LuaTable luaTable, C00PacketKeepAlive c00PacketKeepAlive) {
      int value = luaTable.get("key").toint();
      c00PacketKeepAlive.gw(value);
   }
}
