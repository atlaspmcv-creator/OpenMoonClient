import com.moon.scripting.api.types.Enchantment;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class EnchantmentTranslator extends LuaValueTranslator<Enchantment> {
   public LuaValue translate(Enchantment enchantment) {
      LuaTable luaTable = new LuaTable();
      luaTable.set("id", enchantment.id);
      luaTable.set("level", enchantment.level);
      return luaTable;
   }
}
