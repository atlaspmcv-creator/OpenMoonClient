import java.util.UUID;
import net.minecraft.network.play.client.C18PacketSpectate;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ServerboundSpectatePacketTranslator extends PacketTranslator<C18PacketSpectate> {
   public ServerboundSpectatePacketTranslator(Class<C18PacketSpectate> clazz) {
      super(clazz);
   }

   public LuaTable toLuaTable(C18PacketSpectate c18PacketSpectate) {
      LuaTable luaTable = new LuaTable();
      luaTable.set("uuid", LuaValue.valueOf(c18PacketSpectate.aoy().toString()));
      return luaTable;
   }

   public void fromLuaTable(LuaTable luaTable, C18PacketSpectate c18PacketSpectate) {
      String text = luaTable.get("uuid").tojstring();
      c18PacketSpectate.i(UUID.fromString(text));
   }
}
