import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ServerboundPlayerDiggingPacketTranslator extends PacketTranslator<C07PacketPlayerDigging> {
   public ServerboundPlayerDiggingPacketTranslator(Class<C07PacketPlayerDigging> clazz) {
      super(clazz);
   }

   public LuaTable toLuaTable(C07PacketPlayerDigging c07PacketPlayerDigging) {
      LuaTable luaTable = new LuaTable();
      BlockPos pos = c07PacketPlayerDigging.getPosition();
      luaTable.set("status", LuaValue.valueOf(c07PacketPlayerDigging.getStatus().ordinal()));
      luaTable.set("ClientboundLocationPacket", LuaValue.valueOf(pos.getX()));
      luaTable.set("ClientboundPitEventsPacket", LuaValue.valueOf(pos.getY()));
      luaTable.set("ServerboundPartyInfoPacket", LuaValue.valueOf(pos.getZ()));
      luaTable.set("facing", LuaValue.valueOf(c07PacketPlayerDigging.getFacing().ordinal()));
      return luaTable;
   }

   public void fromLuaTable(LuaTable luaTable, C07PacketPlayerDigging c07PacketPlayerDigging) {
      int value = luaTable.get("ClientboundLocationPacket").toint();
      int value2 = luaTable.get("ClientboundPitEventsPacket").toint();
      int value3 = luaTable.get("ServerboundPartyInfoPacket").toint();
      c07PacketPlayerDigging.a(C07PacketPlayerDigging.Action.values()[luaTable.get("status").toint()]);
      c07PacketPlayerDigging.T(new BlockPos(value, value2, value3));
      c07PacketPlayerDigging.q(EnumFacing.values()[luaTable.get("facing").toint()]);
   }
}
