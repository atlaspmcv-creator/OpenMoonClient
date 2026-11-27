import net.minecraft.network.play.client.C09PacketHeldItemChange;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ServerboundHeldItemChangePacketTranslator extends PacketTranslator<C09PacketHeldItemChange> {
   public ServerboundHeldItemChangePacketTranslator(Class<C09PacketHeldItemChange> clazz) {
      super(clazz);
   }

   public LuaTable toLuaTable(C09PacketHeldItemChange c09PacketHeldItemChange) {
      LuaTable luaTable = new LuaTable();
      luaTable.set("slot", LuaValue.valueOf(c09PacketHeldItemChange.getSlotId()));
      return luaTable;
   }

   public void fromLuaTable(LuaTable luaTable, C09PacketHeldItemChange c09PacketHeldItemChange) {
      c09PacketHeldItemChange.gz(luaTable.get("slot").toint());
   }
}
