import net.minecraft.network.play.server.S32PacketConfirmTransaction;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ClientboundConfirmTransactionPacketTranslator extends PacketTranslator<S32PacketConfirmTransaction> {
   public ClientboundConfirmTransactionPacketTranslator(Class<S32PacketConfirmTransaction> clazz) {
      super(clazz);
   }

   public LuaTable toLuaTable(S32PacketConfirmTransaction s32PacketConfirmTransaction) {
      LuaTable luaTable = new LuaTable();
      luaTable.set("window_id", LuaValue.valueOf(s32PacketConfirmTransaction.getWindowId()));
      luaTable.set("action_number", LuaValue.valueOf(s32PacketConfirmTransaction.getActionNumber()));
      luaTable.set("accepted", LuaValue.valueOf(s32PacketConfirmTransaction.ard()));
      return luaTable;
   }

   public void fromLuaTable(LuaTable luaTable, S32PacketConfirmTransaction s32PacketConfirmTransaction) {
      s32PacketConfirmTransaction.hb(luaTable.get("window_id").toint());
      s32PacketConfirmTransaction.c(luaTable.get("action_number").toshort());
      s32PacketConfirmTransaction.setAccepted(luaTable.get("accepted").toboolean());
   }
}
