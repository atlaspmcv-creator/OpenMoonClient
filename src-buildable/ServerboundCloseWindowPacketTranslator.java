import net.minecraft.network.play.client.C0DPacketCloseWindow;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ServerboundCloseWindowPacketTranslator extends PacketTranslator<C0DPacketCloseWindow> {
   public ServerboundCloseWindowPacketTranslator(Class<C0DPacketCloseWindow> clazz) {
      super(clazz);
   }

   public LuaTable toLuaTable(C0DPacketCloseWindow c0DPacketCloseWindow) {
      LuaTable luaTable = new LuaTable();
      luaTable.set("window_id", LuaValue.valueOf(c0DPacketCloseWindow.anU()));
      return luaTable;
   }

   public void fromLuaTable(LuaTable luaTable, C0DPacketCloseWindow c0DPacketCloseWindow) {
      c0DPacketCloseWindow.gC(luaTable.get("window_id").toint());
   }
}
