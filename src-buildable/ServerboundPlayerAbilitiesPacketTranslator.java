import net.minecraft.network.play.client.C13PacketPlayerAbilities;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ServerboundPlayerAbilitiesPacketTranslator extends PacketTranslator<C13PacketPlayerAbilities> {
   public ServerboundPlayerAbilitiesPacketTranslator(Class<C13PacketPlayerAbilities> clazz) {
      super(clazz);
   }

   public LuaTable toLuaTable(C13PacketPlayerAbilities c13PacketPlayerAbilities) {
      LuaTable luaTable = new LuaTable();
      luaTable.set("invulnerable", LuaValue.valueOf(c13PacketPlayerAbilities.aol()));
      luaTable.set("flying", LuaValue.valueOf(c13PacketPlayerAbilities.Fi()));
      luaTable.set("allow_flying", LuaValue.valueOf(c13PacketPlayerAbilities.aom()));
      luaTable.set("creative", LuaValue.valueOf(c13PacketPlayerAbilities.aon()));
      luaTable.set("fly_speed", LuaValue.valueOf(c13PacketPlayerAbilities.aoo()));
      luaTable.set("walk_speed", LuaValue.valueOf(c13PacketPlayerAbilities.aop()));
      return luaTable;
   }

   public void fromLuaTable(LuaTable luaTable, C13PacketPlayerAbilities c13PacketPlayerAbilities) {
      c13PacketPlayerAbilities.dk(luaTable.get("invulnerable").toboolean());
      c13PacketPlayerAbilities.dl(luaTable.get("flying").toboolean());
      c13PacketPlayerAbilities.dm(luaTable.get("allow_flying").toboolean());
      c13PacketPlayerAbilities.dn(luaTable.get("creative").toboolean());
      c13PacketPlayerAbilities.eD(luaTable.get("fly_speed").tofloat());
      c13PacketPlayerAbilities.eE(luaTable.get("walk_speed").tofloat());
   }
}
