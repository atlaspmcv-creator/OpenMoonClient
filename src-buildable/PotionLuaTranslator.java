import com.moon.scripting.api.types.Potion;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class PotionLuaTranslator extends LuaValueTranslator<Potion> {
   public LuaValue translate(Potion potion) {
      if (potion == null) {
         return LuaValue.NIL;
      }

      LuaTable luaTable = new LuaTable();
      luaTable.set("id", LuaValue.valueOf(potion.id));
      luaTable.set("name", LuaValue.valueOf(potion.name));
      luaTable.set("duration", LuaValue.valueOf(potion.duration));
      luaTable.set("amplifier", LuaValue.valueOf(potion.amplifier));
      luaTable.set("bad_effect", LuaValue.valueOf(potion.bad_effect));
      luaTable.set("color", LuaValue.valueOf(potion.color));
      return luaTable;
   }
}
