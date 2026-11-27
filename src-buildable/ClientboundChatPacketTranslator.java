import net.minecraft.network.play.server.S02PacketChat;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ClientboundChatPacketTranslator extends PacketTranslator<S02PacketChat> {
   public ClientboundChatPacketTranslator(Class<S02PacketChat> clazz) {
      super(clazz);
   }

   public LuaTable toLuaTable(S02PacketChat s02PacketChat) {
      LuaTable luaTable = new LuaTable();
      luaTable.set("message", LuaValue.valueOf(s02PacketChat.getChatComponent().azW()));
      return luaTable;
   }

   public void fromLuaTable(LuaTable luaTable, S02PacketChat s02PacketChat) {
   }
}
