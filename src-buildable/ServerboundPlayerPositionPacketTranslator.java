import net.minecraft.network.play.client.C03PacketPlayer;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ServerboundPlayerPositionPacketTranslator extends PacketTranslator<C03PacketPlayer.C04PacketPlayerPosition> {
   public ServerboundPlayerPositionPacketTranslator(Class<C03PacketPlayer.C04PacketPlayerPosition> clazz) {
      super(clazz);
   }

   public LuaTable toLuaTable(C03PacketPlayer.C04PacketPlayerPosition c04PacketPlayerPosition) {
      LuaTable luaTable = new LuaTable();
      luaTable.set("on_ground", LuaValue.valueOf(c04PacketPlayerPosition.isOnGround()));
      luaTable.set("ClientboundLocationPacket", LuaValue.valueOf(c04PacketPlayerPosition.getPositionX()));
      luaTable.set("ClientboundPitEventsPacket", LuaValue.valueOf(c04PacketPlayerPosition.getPositionY()));
      luaTable.set("ServerboundPartyInfoPacket", LuaValue.valueOf(c04PacketPlayerPosition.getPositionZ()));
      return luaTable;
   }

   public void fromLuaTable(LuaTable luaTable, C03PacketPlayer.C04PacketPlayerPosition c04PacketPlayerPosition) {
      boolean flag = luaTable.get("on_ground").toboolean();
      double doubleValue = luaTable.get("ClientboundLocationPacket").todouble();
      double doubleValue2 = luaTable.get("ClientboundPitEventsPacket").todouble();
      double doubleValue3 = luaTable.get("ServerboundPartyInfoPacket").todouble();
      c04PacketPlayerPosition.X(doubleValue);
      c04PacketPlayerPosition.Y(doubleValue2);
      c04PacketPlayerPosition.Z(doubleValue3);
      c04PacketPlayerPosition.da(flag);
   }
}
