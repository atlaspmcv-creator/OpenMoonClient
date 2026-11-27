import net.minecraft.network.play.client.C03PacketPlayer;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ServerboundPlayerPacketTranslator extends PacketTranslator<C03PacketPlayer> {
   public ServerboundPlayerPacketTranslator(Class<C03PacketPlayer> clazz) {
      super(clazz);
   }

   public LuaTable toLuaTable(C03PacketPlayer c03PacketPlayer) {
      LuaTable luaTable = new LuaTable();
      luaTable.set("on_ground", LuaValue.valueOf(c03PacketPlayer.isOnGround()));
      return luaTable;
   }

   public void fromLuaTable(LuaTable luaTable, C03PacketPlayer c03PacketPlayer) {
      boolean flag = luaTable.get("on_ground").toboolean();
      c03PacketPlayer.da(flag);
   }
}
