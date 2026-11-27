import net.minecraft.network.play.client.C0EPacketClickWindow;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ServerboundClickWindowPacketTranslator extends PacketTranslator<C0EPacketClickWindow> {
   public ServerboundClickWindowPacketTranslator(Class<C0EPacketClickWindow> clazz) {
      super(clazz);
   }

   public LuaTable toLuaTable(C0EPacketClickWindow c0EPacketClickWindow) {
      LuaTable luaTable = new LuaTable();
      luaTable.set("window_id", LuaValue.valueOf(c0EPacketClickWindow.getWindowId()));
      luaTable.set("slot", LuaValue.valueOf(c0EPacketClickWindow.getSlotId()));
      luaTable.set("button", LuaValue.valueOf(c0EPacketClickWindow.getUsedButton()));
      luaTable.set("action", LuaValue.valueOf(c0EPacketClickWindow.getActionNumber()));
      luaTable.set("mode", LuaValue.valueOf(c0EPacketClickWindow.getMode()));
      return luaTable;
   }

   public void fromLuaTable(LuaTable luaTable, C0EPacketClickWindow c0EPacketClickWindow) {
      int value = luaTable.get("slot").toint();
      c0EPacketClickWindow.gD(luaTable.get("window_id").toint());
      c0EPacketClickWindow.gF(luaTable.get("button").toint());
      c0EPacketClickWindow.a(luaTable.get("action").toshort());
      if (OC != null && OC.thePlayer != null && value != c0EPacketClickWindow.anI()) {
         c0EPacketClickWindow.aP(OC.thePlayer.inventory.getStackInSlot(value));
      }

      c0EPacketClickWindow.gE(value);
      c0EPacketClickWindow.gG(luaTable.get("mode").toint());
   }
}
