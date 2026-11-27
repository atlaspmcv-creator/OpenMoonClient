import com.moon.scripting.api.types.Enchantment;
import com.moon.scripting.api.types.Item;
import java.util.ArrayList;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ItemLuaTranslator extends LuaValueTranslator<Item> {
   public LuaValue translate(Item item) {
      if (item == null) {
         return LuaValue.NIL;
      }

      LuaTable luaTable = new LuaTable();
      luaTable.set("name", item.name);
      luaTable.set("display_name", item.display_name);
      luaTable.set("max_stack_size", item.max_stack_size);
      luaTable.set("stack_size", item.stack_size);
      luaTable.set("max_damage", item.max_damage);
      luaTable.set("damage", item.damage);
      ArrayList list = new ArrayList();
      if (item.enchantments != null) {
         for (Enchantment enchantment : item.enchantments) {
            LuaValue luaValue = LuaTypeTranslator.translate(enchantment);
            list.add(luaValue);
         }
      }

      luaTable.set("enchantments", LuaTable.listOf((LuaValue[])list.toArray(new LuaValue[0])));
      return luaTable;
   }
}
