import com.moon.scripting.api.types.render.RenderBatch;
import com.moon.scripting.api.types.templates.RenderTemplate;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.lib.OneArgFunction;
import org.luaj.vm2.lib.ZeroArgFunction;
import org.luaj.vm2.lib.jse.CoerceLuaToJava;

public class RenderBatchTranslator extends LuaValueTranslator<RenderBatch> {
   public LuaValue translate(final RenderBatch renderBatch) {
      LuaTable luaTable = new LuaTable();
      luaTable.set("add", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (luaValue.isnil()) {
               return LuaValue.error("Expected type render_template extension at 0, got " + luaValue.typename());
            } else if (CoerceLuaToJava.coerce(luaValue, Object.class) instanceof RenderTemplate renderTemplate) {
               renderBatch.add(renderTemplate);
               return NIL;
            } else {
               return LuaValue.error("Expected type render_template extension at 0, got " + luaValue.typename());
            }
         }
      });
      luaTable.set("render", new ZeroArgFunction() {
         public LuaValue call() {
            renderBatch.render();
            return NIL;
         }
      });
      return luaTable;
   }
}
