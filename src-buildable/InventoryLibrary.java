import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;
import org.luaj.vm2.lib.OneArgFunction;
import org.luaj.vm2.lib.TwoArgFunction;
import org.luaj.vm2.lib.VarArgFunction;
import org.luaj.vm2.lib.ZeroArgFunction;

public class InventoryLibrary extends LuaLibrary {
   private final InventoryFunctionsLua functions = new InventoryFunctionsLua();

   public InventoryLibrary() {
      super("inventory");
   }

   @Override
   public void compose(LuaTable luaTable) {
      luaTable.set("drop", new TwoArgFunction() {
         public LuaValue call(LuaValue luaValue, LuaValue luaValue2) {
            if (luaValue.isnil() || !luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            } else if (!luaValue2.isnil() && luaValue2.isboolean()) {
               int value = luaValue.toint();
               boolean flag = luaValue2.toboolean();
               InventoryLibrary.this.functions.drop(value, flag);
               return LuaValue.NIL;
            } else {
               return LuaValue.error("Expected type boolean at 1, got " + luaValue2.typename());
            }
         }
      });
      luaTable.set("shift", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnil() && luaValue.isnumber()) {
               int value = luaValue.toint();
               InventoryLibrary.this.functions.shift(value);
               return LuaValue.NIL;
            } else {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }
         }
      });
      luaTable.set("swap", new TwoArgFunction() {
         public LuaValue call(LuaValue luaValue, LuaValue luaValue2) {
            if (luaValue.isnil() || !luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            } else if (!luaValue2.isnil() && luaValue2.isnumber()) {
               int value = luaValue.toint();
               int value2 = luaValue2.toint();
               InventoryLibrary.this.functions.swap(value, value2);
               return LuaValue.NIL;
            } else {
               return LuaValue.error("Expected type number at 1, got " + luaValue2.typename());
            }
         }
      });
      luaTable.set("window_click", new VarArgFunction() {
         public Varargs invoke(Varargs varargs) {
            LuaValue luaValue = varargs.arg(1);
            LuaValue luaValue2 = varargs.arg(2);
            LuaValue luaValue3 = varargs.arg(3);
            LuaValue luaValue4 = varargs.arg(4);
            if (luaValue.isnil() || !luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            } else if (luaValue2.isnil() || !luaValue2.isnumber()) {
               return LuaValue.error("Expected type number at 1, got " + luaValue2.typename());
            } else if (luaValue3.isnil() || !luaValue3.isnumber()) {
               return LuaValue.error("Expected type number at 2, got " + luaValue3.typename());
            } else if (!luaValue4.isnil() && luaValue4.isnumber()) {
               int value = luaValue.toint();
               int value2 = luaValue2.toint();
               int value3 = luaValue3.toint();
               int value4 = luaValue4.toint();
               InventoryLibrary.this.functions.window_click(value, value2, value3, value4);
               return LuaValue.NIL;
            } else {
               return LuaValue.error("Expected type number at 3, got " + luaValue4.typename());
            }
         }
      });
      luaTable.set("get_item_in_window", new TwoArgFunction() {
         public LuaValue call(LuaValue luaValue, LuaValue luaValue2) {
            if (luaValue.isnil() || !luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            } else if (!luaValue2.isnil() && luaValue2.isnumber()) {
               int value = luaValue.toint();
               int value2 = luaValue2.toint();
               return LuaTypeTranslator.translate(InventoryLibrary.this.functions.get_item_in_window(value, value2));
            } else {
               return LuaValue.error("Expected type number at 1, got " + luaValue2.typename());
            }
         }
      });
      luaTable.set("get_item", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnil() && luaValue.isnumber()) {
               int value = luaValue.toint();
               return LuaTypeTranslator.translate(InventoryLibrary.this.functions.get_item(value));
            } else {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }
         }
      });
      luaTable.set("get_damage_reduction", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnil() && luaValue.isnumber()) {
               int value = luaValue.toint();
               return LuaValue.valueOf(InventoryLibrary.this.functions.get_damage_reduction(value));
            } else {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }
         }
      });
      luaTable.set("get_damage_amount", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnil() && luaValue.isnumber()) {
               int value = luaValue.toint();
               return LuaValue.valueOf(InventoryLibrary.this.functions.get_damage_amount(value));
            } else {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }
         }
      });
      luaTable.set("get_harvest_level", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnil() && luaValue.isnumber()) {
               int value = luaValue.toint();
               return LuaValue.valueOf(InventoryLibrary.this.functions.get_harvest_level(value));
            } else {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }
         }
      });
      luaTable.set("upper_container_id", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(InventoryLibrary.this.functions.upper_container_id());
         }
      });
      luaTable.set("lower_container_id", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(InventoryLibrary.this.functions.lower_container_id());
         }
      });
      luaTable.set("player_inventory_id", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(InventoryLibrary.this.functions.player_inventory_id());
         }
      });
      luaTable.set("current_inventory", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(InventoryLibrary.this.functions.current_inventory());
         }
      });
   }
}
