import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;
import org.luaj.vm2.lib.TwoArgFunction;
import org.luaj.vm2.lib.VarArgFunction;
import org.luaj.vm2.lib.ZeroArgFunction;

public class RenderStateLibrary extends LuaLibrary {
   private final StatesRenderFunctionsLua statesRenderFunctions = new StatesRenderFunctionsLua();

   public RenderStateLibrary() {
      super("render.state");
   }

   @Override
   public void compose(LuaTable luaTable) {
      luaTable.set("enable_depth", new ZeroArgFunction() {
         public LuaValue call() {
            RenderStateLibrary.this.statesRenderFunctions.enable_depth();
            return NIL;
         }
      });
      luaTable.set("disable_depth", new ZeroArgFunction() {
         public LuaValue call() {
            RenderStateLibrary.this.statesRenderFunctions.disable_depth();
            return NIL;
         }
      });
      luaTable.set("enable_blend", new ZeroArgFunction() {
         public LuaValue call() {
            RenderStateLibrary.this.statesRenderFunctions.enable_blend();
            return NIL;
         }
      });
      luaTable.set("disable_blend", new ZeroArgFunction() {
         public LuaValue call() {
            RenderStateLibrary.this.statesRenderFunctions.disable_blend();
            return NIL;
         }
      });
      luaTable.set("blend_func", new TwoArgFunction() {
         public LuaValue call(LuaValue luaValue, LuaValue luaValue2) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            if (!luaValue2.isnumber()) {
               return LuaValue.error("Expected type number at 1, got " + luaValue2.typename());
            }

            RenderStateLibrary.this.statesRenderFunctions.blend_func(luaValue.toint(), luaValue2.toint());
            return NIL;
         }
      });
      luaTable.set("blend_func_separate", new VarArgFunction() {
         public Varargs invoke(Varargs varargs) {
            LuaValue luaValue = varargs.arg(1);
            LuaValue luaValue2 = varargs.arg(2);
            LuaValue luaValue3 = varargs.arg(3);
            LuaValue luaValue4 = varargs.arg(4);
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            if (!luaValue2.isnumber()) {
               return LuaValue.error("Expected type number at 1, got " + luaValue2.typename());
            }

            if (!luaValue3.isnumber()) {
               return LuaValue.error("Expected type number at 2, got " + luaValue3.typename());
            }

            if (!luaValue4.isnumber()) {
               return LuaValue.error("Expected type number at 3, got " + luaValue4.typename());
            }

            RenderStateLibrary.this.statesRenderFunctions.blend_func_separate(luaValue.toint(), luaValue2.toint(), luaValue3.toint(), luaValue4.toint());
            return NIL;
         }
      });
   }
}
