import net.minecraft.network.play.client.C11PacketEnchantItem;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ServerboundEnchantItemPacketTranslator extends PacketTranslator<C11PacketEnchantItem> {
   public ServerboundEnchantItemPacketTranslator(Class<C11PacketEnchantItem> clazz) {
      super(clazz);
   }

   public LuaTable toLuaTable(C11PacketEnchantItem c11PacketEnchantItem) {
      LuaTable luaTable = new LuaTable();
      luaTable.set("window_id", LuaValue.valueOf(c11PacketEnchantItem.anU()));
      luaTable.set("button", LuaValue.valueOf(c11PacketEnchantItem.aog()));
      return luaTable;
   }

   public void fromLuaTable(LuaTable luaTable, C11PacketEnchantItem c11PacketEnchantItem) {
      c11PacketEnchantItem.gJ(luaTable.get("window_id").toint());
      c11PacketEnchantItem.gK(luaTable.get("button").toint());
   }
}
