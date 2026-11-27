import net.minecraft.network.play.client.C0CPacketInput;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ServerboundInputPacketTranslator extends PacketTranslator<C0CPacketInput> {
   public ServerboundInputPacketTranslator(Class<C0CPacketInput> clazz) {
      super(clazz);
   }

   public LuaTable toLuaTable(C0CPacketInput c0CPacketInput) {
      LuaTable luaTable = new LuaTable();
      luaTable.set("strafe", LuaValue.valueOf(c0CPacketInput.anS()));
      luaTable.set("forward", LuaValue.valueOf(c0CPacketInput.anT()));
      luaTable.set("jumping", LuaValue.valueOf(c0CPacketInput.Fx()));
      luaTable.set("sneaking", LuaValue.valueOf(c0CPacketInput.gI()));
      return luaTable;
   }

   public void fromLuaTable(LuaTable luaTable, C0CPacketInput c0CPacketInput) {
      c0CPacketInput.eA(luaTable.get("strafe").tofloat());
      c0CPacketInput.eB(luaTable.get("forward").tofloat());
      c0CPacketInput.de(luaTable.get("jumping").toboolean());
      c0CPacketInput.df(luaTable.get("sneaking").toboolean());
   }
}
