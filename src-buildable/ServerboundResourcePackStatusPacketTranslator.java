import net.minecraft.network.play.client.C19PacketResourcePackStatus;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ServerboundResourcePackStatusPacketTranslator extends PacketTranslator<C19PacketResourcePackStatus> {
   public ServerboundResourcePackStatusPacketTranslator(Class<C19PacketResourcePackStatus> clazz) {
      super(clazz);
   }

   public LuaTable toLuaTable(C19PacketResourcePackStatus c19PacketResourcePackStatus) {
      LuaTable luaTable = new LuaTable();
      luaTable.set("hash", LuaValue.valueOf(c19PacketResourcePackStatus.aoz()));
      luaTable.set("status", LuaValue.valueOf(c19PacketResourcePackStatus.aoA().ordinal()));
      return luaTable;
   }

   public void fromLuaTable(LuaTable luaTable, C19PacketResourcePackStatus c19PacketResourcePackStatus) {
      c19PacketResourcePackStatus.fa(luaTable.get("hash").tojstring());
      c19PacketResourcePackStatus.a(C19PacketResourcePackStatus.Action.values()[luaTable.get("status").toint()]);
   }
}
