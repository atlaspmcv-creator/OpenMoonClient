import net.minecraft.network.play.client.C0FPacketConfirmTransaction;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ServerboundConfirmTransactionPacketTranslator extends PacketTranslator<C0FPacketConfirmTransaction> {
   public ServerboundConfirmTransactionPacketTranslator(Class<C0FPacketConfirmTransaction> clazz) {
      super(clazz);
   }

   public LuaTable toLuaTable(C0FPacketConfirmTransaction c0FPacketConfirmTransaction) {
      LuaTable luaTable = new LuaTable();
      luaTable.set("window_id", LuaValue.valueOf(c0FPacketConfirmTransaction.getWindowId()));
      luaTable.set("uid", LuaValue.valueOf(c0FPacketConfirmTransaction.getUid()));
      luaTable.set("accepted", LuaValue.valueOf(c0FPacketConfirmTransaction.aoe()));
      return luaTable;
   }

   public void fromLuaTable(LuaTable luaTable, C0FPacketConfirmTransaction c0FPacketConfirmTransaction) {
      int value = luaTable.get("window_id").toint();
      short shortValue = luaTable.get("uid").toshort();
      boolean flag = luaTable.get("accepted").toboolean();
      c0FPacketConfirmTransaction.gH(value);
      c0FPacketConfirmTransaction.b(shortValue);
      c0FPacketConfirmTransaction.dg(flag);
   }
}
