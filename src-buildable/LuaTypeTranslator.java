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
   private static final Map<Class<?>, LuaValueTranslator<?>> Ow = new HashMap<>();

   public static LuaValue translate(Object object) {
      if (object == null) {
         return LuaTable.NIL;
      }

      LuaValueTranslator luaValueTranslator = Ow.get(object.getClass());
      return luaValueTranslator == null ? LuaTable.NIL : luaValueTranslator.translate(c(object));
   }

   private static <T> T c(Object object) {
      try {
         return (T)object;
      } catch (Exception exception) {
         exception.printStackTrace();
         return null;
      }
   }

   static {
      Ow.put(Block.class, new BlockLuaTranslator());
      Ow.put(Potion.class, new PotionLuaTranslator());
      Ow.put(RayCastResult.class, new RayCastResultTranslator());
      Ow.put(Item.class, new ItemLuaTranslator());
      Ow.put(Enchantment.class, new EnchantmentTranslator());
      Ow.put(TextRenderBatch.class, new RenderBatchTranslator());
   }
}
