import net.minecraft.network.play.client.C0BPacketEntityAction;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ServerboundEntityActionPacketTranslator extends PacketTranslator<C0BPacketEntityAction> {
   public ServerboundEntityActionPacketTranslator(Class<C0BPacketEntityAction> clazz) {
      super(clazz);
   }

   public LuaTable toLuaTable(C0BPacketEntityAction c0BPacketEntityAction) {
      LuaTable luaTable = new LuaTable();
      luaTable.set("entity_id", LuaValue.valueOf(c0BPacketEntityAction.anM()));
      luaTable.set("action", LuaValue.valueOf(c0BPacketEntityAction.getAction().ordinal()));
      luaTable.set("aux", LuaValue.valueOf(c0BPacketEntityAction.getAuxData()));
      return luaTable;
   }

   public void fromLuaTable(LuaTable luaTable, C0BPacketEntityAction c0BPacketEntityAction) {
      c0BPacketEntityAction.gA(luaTable.get("entity_id").toint());
      c0BPacketEntityAction.a(C0BPacketEntityAction.Action.values()[luaTable.get("action").toint()]);
      c0BPacketEntityAction.gB(luaTable.get("aux").toint());
   }
}
