import net.minecraft.network.play.server.S48PacketResourcePackSend;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ClientboundResourcePackSendPacketTranslator extends PacketTranslator<S48PacketResourcePackSend> {
   public ClientboundResourcePackSendPacketTranslator(Class<S48PacketResourcePackSend> clazz) {
      super(clazz);
   }

   public LuaTable toLuaTable(S48PacketResourcePackSend s48PacketResourcePackSend) {
      LuaTable luaTable = new LuaTable();
      luaTable.set("url", LuaValue.valueOf(s48PacketResourcePackSend.getURL()));
      luaTable.set("hash", LuaValue.valueOf(s48PacketResourcePackSend.getHash()));
      return luaTable;
   }

   public void fromLuaTable(LuaTable luaTable, S48PacketResourcePackSend s48PacketResourcePackSend) {
      s48PacketResourcePackSend.fb(luaTable.get("url").tojstring());
      s48PacketResourcePackSend.fc(luaTable.get("hash").tojstring());
   }
}
