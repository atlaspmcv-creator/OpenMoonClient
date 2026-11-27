import com.moon.scripting.api.types.Block;
import com.moon.scripting.api.types.Enchantment;
import com.moon.scripting.api.types.Item;
import com.moon.scripting.api.types.Potion;
import com.moon.scripting.api.types.RayCastResult;
import java.util.HashMap;
import java.util.Map;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class LuaTypeTranslator {
   private static final Map<Class<?>, LuaValueTranslator<?>> translators = new HashMap<>();

   public static LuaValue translate(Object object) {
      if (object == null) {
         return LuaTable.NIL;
      }

      LuaValueTranslator luaValueTranslator = translators.get(object.getClass());
      return luaValueTranslator == null ? LuaTable.NIL : luaValueTranslator.translate(cast(object));
   }

   private static <T> T cast(Object object) {
      try {
         return (T)object;
      } catch (Exception exception) {
         exception.printStackTrace();
         return null;
      }
   }

   static {
      translators.put(Block.class, new BlockLuaTranslator());
      translators.put(Potion.class, new PotionLuaTranslator());
      translators.put(RayCastResult.class, new RayCastResultTranslator());
      translators.put(Item.class, new ItemLuaTranslator());
      translators.put(Enchantment.class, new EnchantmentTranslator());
      translators.put(TextRenderBatch.class, new RenderBatchTranslator());
   }
}
