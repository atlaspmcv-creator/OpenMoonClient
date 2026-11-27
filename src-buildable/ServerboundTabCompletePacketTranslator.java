import net.minecraft.network.play.client.C14PacketTabComplete;
import net.minecraft.util.BlockPos;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ServerboundTabCompletePacketTranslator extends PacketTranslator<C14PacketTabComplete> {
   public ServerboundTabCompletePacketTranslator(Class<C14PacketTabComplete> clazz) {
      super(clazz);
   }

   public LuaTable toLuaTable(C14PacketTabComplete c14PacketTabComplete) {
      LuaTable luaTable = new LuaTable();
      luaTable.set("message", LuaValue.valueOf(c14PacketTabComplete.getMessage()));
      BlockPos pos = c14PacketTabComplete.getTargetBlock();
      if (pos != null) {
         luaTable.set("ClientboundLocationPacket", LuaValue.valueOf(pos.getX()));
         luaTable.set("ClientboundPitEventsPacket", LuaValue.valueOf(pos.getY()));
         luaTable.set("ServerboundPartyInfoPacket", LuaValue.valueOf(pos.getZ()));
      }

      return luaTable;
   }

   public void fromLuaTable(LuaTable luaTable, C14PacketTabComplete c14PacketTabComplete) {
      c14PacketTabComplete.eZ(luaTable.get("message").tojstring());
      if (!luaTable.get("ClientboundLocationPacket").isnil()) {
         int value = luaTable.get("ClientboundLocationPacket").toint();
         int value2 = luaTable.get("ClientboundPitEventsPacket").toint();
         int value3 = luaTable.get("ServerboundPartyInfoPacket").toint();
         c14PacketTabComplete.V(new BlockPos(value, value2, value3));
      }
   }
}
