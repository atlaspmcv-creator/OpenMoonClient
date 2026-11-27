import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.lib.OneArgFunction;
import org.luaj.vm2.lib.ZeroArgFunction;

public class ClientLibrary extends LuaLibrary {
   private final ClientFunctionsLua KV = new ClientFunctionsLua();

   public ClientLibrary() {
      super("client");
   }

   @Override
   public void compose(LuaTable luaTable) {
      luaTable.set("print", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            ClientLibrary.this.KV.print(ClientLibrary.this.toLuaString(luaValue));
            return LuaValue.NIL;
         }
      });
      luaTable.set("message", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            ClientLibrary.this.KV.message(ClientLibrary.this.toLuaString(luaValue));
            return LuaValue.NIL;
         }
      });
      luaTable.set("set_timer_speed", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            double doubleValue = luaValue.todouble();
            ClientLibrary.this.KV.set_timer_speed(doubleValue);
            return LuaValue.NIL;
         }
      });
      luaTable.set("force_effects_redraw", new ZeroArgFunction() {
         public LuaValue call() {
            ClientLibrary.this.KV.force_effects_redraw();
            return LuaValue.NIL;
         }
      });
      luaTable.set("is_key_down", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(ClientLibrary.this.KV.is_key_down(value));
         }
      });
      luaTable.set("is_mouse_down", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(ClientLibrary.this.KV.is_mouse_down(value));
         }
      });
      luaTable.set("accent_color", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(Settings.getTheme().getAccentColor());
         }
      });
      luaTable.set("theme_color", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            return LuaValue.valueOf(HudColors.L((float)luaValue.optdouble(0.0)));
         }
      });
      luaTable.set("fps", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            return LuaValue.valueOf(ClientLibrary.this.KV.fps());
         }
      });
      luaTable.set("time", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            return LuaValue.valueOf(ClientLibrary.this.KV.time());
         }
      });
      luaTable.set("current_kill_aura_target", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(ClientLibrary.this.KV.current_kill_aura_target());
         }
      });
      luaTable.set("get_scaled_width", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(ClientLibrary.this.KV.get_scaled_width());
         }
      });
      luaTable.set("get_scaled_height", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(ClientLibrary.this.KV.get_scaled_height());
         }
      });
      luaTable.set("get_width", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(ClientLibrary.this.KV.get_width());
         }
      });
      luaTable.set("get_height", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(ClientLibrary.this.KV.get_height());
         }
      });
   }

   private String toLuaString(LuaValue luaValue) {
      return luaValue.isnil() ? "nil" : luaValue.tojstring();
   }
}
