import com.moon.scripting.api.enums.TemplateType;
import com.moon.scripting.api.types.render.RenderBatch;
import com.moon.scripting.api.types.templates.RenderTemplate;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;
import org.luaj.vm2.lib.VarArgFunction;
import org.luaj.vm2.lib.jse.CoerceLuaToJava;

public class BatchedRenderLibrary extends LuaLibrary {
   private final BatchedRenderFunctionsImpl KS = new BatchedRenderFunctionsImpl();

   public BatchedRenderLibrary() {
      super("render.batched");
   }

   @Override
   public void compose(LuaTable luaTable) {
      luaTable.set("prepare_batch", new VarArgFunction() {
         public Varargs invoke(Varargs varargs) {
            LuaValue luaValue = varargs.arg(1);
            if (luaValue.isnil()) {
               return LuaValue.error("Expected type template_type at 0, got " + luaValue.typename());
            } else if (CoerceLuaToJava.coerce(luaValue, Object.class) instanceof TemplateType templateType) {
               RenderBatch renderBatch = BatchedRenderLibrary.this.KS.prepare_batch(templateType);
               return LuaTypeTranslator.translate(renderBatch);
            } else {
               return LuaValue.error("Expected type template_type at 0, got " + luaValue.typename());
            }
         }
      });
      luaTable.set("render_batch", new VarArgFunction() {
         public Varargs invoke(Varargs varargs) {
            LuaValue luaValue = varargs.arg(1);
            if (luaValue.isnil()) {
               return LuaValue.error("Expected type template_type at 0, got " + luaValue.typename());
            }

            if (CoerceLuaToJava.coerce(luaValue, Object.class) instanceof TemplateType templateType) {
               LuaValue luaValue2 = varargs.arg(2);
               if (!luaValue2.isnil() && luaValue2.istable()) {
                  RenderTemplate[] renderTemplateArray = (RenderTemplate[])CoerceLuaToJava.coerce(luaValue2, RenderTemplate[].class);
                  BatchedRenderLibrary.this.KS.render_batch(templateType, renderTemplateArray);
                  return NIL;
               } else {
                  return LuaValue.error("Expected type table at 1, got " + luaValue2.typename());
               }
            } else {
               return LuaValue.error("Expected type template_type at 0, got " + luaValue.typename());
            }
         }
      });
   }
}
