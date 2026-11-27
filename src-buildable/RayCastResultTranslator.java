import com.moon.scripting.api.types.RayCastResult;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.lib.jse.CoerceJavaToLua;

public class RayCastResultTranslator extends LuaValueTranslator<RayCastResult> {
   public LuaValue translate(RayCastResult rayCastResult) {
      if (rayCastResult == null) {
         return LuaValue.NIL;
      }

      LuaTable luaTable = new LuaTable();
      luaTable.set("hit_type", CoerceJavaToLua.coerce(rayCastResult.hit_type));
      luaTable.set("side_hit", CoerceJavaToLua.coerce(rayCastResult.side_hit));
      luaTable.set("pos", CoerceJavaToLua.coerce(rayCastResult.pos));
      luaTable.set("hit_vec", CoerceJavaToLua.coerce(rayCastResult.hit_vec));
      luaTable.set("hit_entity_id", rayCastResult.hit_entity_id);
      return luaTable;
   }
}
