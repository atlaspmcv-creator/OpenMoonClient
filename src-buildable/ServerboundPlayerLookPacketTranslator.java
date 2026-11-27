import net.minecraft.network.play.client.C03PacketPlayer;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ServerboundPlayerLookPacketTranslator extends PacketTranslator<C03PacketPlayer.C05PacketPlayerLook> {
   public ServerboundPlayerLookPacketTranslator(Class<C03PacketPlayer.C05PacketPlayerLook> clazz) {
      super(clazz);
   }

   public LuaTable toLuaTable(C03PacketPlayer.C05PacketPlayerLook c05PacketPlayerLook) {
      LuaTable luaTable = new LuaTable();
      luaTable.set("on_ground", LuaValue.valueOf(c05PacketPlayerLook.isOnGround()));
      luaTable.set("yaw", LuaValue.valueOf(c05PacketPlayerLook.getYaw()));
      luaTable.set("pitch", LuaValue.valueOf(c05PacketPlayerLook.getPitch()));
      return luaTable;
   }

   public void fromLuaTable(LuaTable luaTable, C03PacketPlayer.C05PacketPlayerLook c05PacketPlayerLook) {
      boolean flag = luaTable.get("on_ground").toboolean();
      float floatValue = luaTable.get("yaw").tofloat();
      float floatValue2 = luaTable.get("pitch").tofloat();
      c05PacketPlayerLook.ev(floatValue);
      c05PacketPlayerLook.ew(floatValue2);
      c05PacketPlayerLook.da(flag);
   }
}
