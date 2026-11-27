import net.minecraft.network.play.client.C01PacketChatMessage;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ServerboundChatPacketTranslator extends PacketTranslator<C01PacketChatMessage> {
   public ServerboundChatPacketTranslator(Class<C01PacketChatMessage> clazz) {
      super(clazz);
   }

   public LuaTable toLuaTable(C01PacketChatMessage c01PacketChatMessage) {
      LuaTable luaTable = new LuaTable();
      luaTable.set("message", LuaValue.valueOf(c01PacketChatMessage.getMessage()));
      return luaTable;
   }

   public void fromLuaTable(LuaTable luaTable, C01PacketChatMessage c01PacketChatMessage) {
      String text = luaTable.get("message").tojstring();
      if (text.length() > 100) {
         text = text.substring(0, 100);
      }

      c01PacketChatMessage.eY(text);
   }
}
