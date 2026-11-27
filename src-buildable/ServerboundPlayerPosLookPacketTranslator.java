import net.minecraft.network.play.client.C03PacketPlayer;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ServerboundPlayerPosLookPacketTranslator extends PacketTranslator<C03PacketPlayer.C06PacketPlayerPosLook> {
   public ServerboundPlayerPosLookPacketTranslator(Class<C03PacketPlayer.C06PacketPlayerPosLook> clazz) {
      super(clazz);
   }

   public LuaTable toLuaTable(C03PacketPlayer.C06PacketPlayerPosLook c06PacketPlayerPosLook) {
      LuaTable luaTable = new LuaTable();
      luaTable.set("on_ground", LuaValue.valueOf(c06PacketPlayerPosLook.isOnGround()));
      luaTable.set("ClientboundLocationPacket", LuaValue.valueOf(c06PacketPlayerPosLook.getPositionX()));
      luaTable.set("ClientboundPitEventsPacket", LuaValue.valueOf(c06PacketPlayerPosLook.getPositionY()));
      luaTable.set("ServerboundPartyInfoPacket", LuaValue.valueOf(c06PacketPlayerPosLook.getPositionZ()));
      luaTable.set("yaw", LuaValue.valueOf(c06PacketPlayerPosLook.getYaw()));
      luaTable.set("pitch", LuaValue.valueOf(c06PacketPlayerPosLook.getPitch()));
      return luaTable;
   }

   public void fromLuaTable(LuaTable luaTable, C03PacketPlayer.C06PacketPlayerPosLook c06PacketPlayerPosLook) {
      boolean flag = luaTable.get("on_ground").toboolean();
      double doubleValue = luaTable.get("ClientboundLocationPacket").todouble();
      double doubleValue2 = luaTable.get("ClientboundPitEventsPacket").todouble();
      double doubleValue3 = luaTable.get("ServerboundPartyInfoPacket").todouble();
      float floatValue = luaTable.get("yaw").tofloat();
      float floatValue2 = luaTable.get("pitch").tofloat();
      c06PacketPlayerPosLook.X(doubleValue);
      c06PacketPlayerPosLook.Y(doubleValue2);
      c06PacketPlayerPosLook.Z(doubleValue3);
      c06PacketPlayerPosLook.ev(floatValue);
      c06PacketPlayerPosLook.ew(floatValue2);
      c06PacketPlayerPosLook.da(flag);
   }
}
