import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;
import org.luaj.vm2.lib.OneArgFunction;
import org.luaj.vm2.lib.ThreeArgFunction;
import org.luaj.vm2.lib.TwoArgFunction;
import org.luaj.vm2.lib.VarArgFunction;
import org.luaj.vm2.lib.jse.CoerceJavaToLua;
import org.luaj.vm2.lib.jse.CoerceLuaToJava;

public class ModulesLibrary extends LuaLibrary {
   private final ModulesFunctionsLua LK = new ModulesFunctionsLua();

   public ModulesLibrary() {
      super("modules");
   }

   @Override
   public void compose(LuaTable luaTable) {
      luaTable.set("register", new VarArgFunction() {
         public Varargs invoke(Varargs varargs) {
            if (varargs.narg() == 3) {
               LuaValue luaValue = varargs.arg(1);
               LuaValue luaValue2 = varargs.arg(2);
               LuaValue luaValue3 = varargs.arg(3);
               if (luaValue.isnil() || !luaValue.isstring()) {
                  return LuaValue.error("Expected type string at 0, got " + luaValue.typename());
               }

               if (luaValue2.isnil() || !luaValue2.isstring()) {
                  return LuaValue.error("Expected type string at 1, got " + luaValue2.typename());
               }

               if (luaValue3.isnil() || !luaValue3.istable()) {
                  return LuaValue.error("Expected type table at 2, got " + luaValue3.typename());
               }

               ModulesLibrary.this.LK.register(luaValue.tojstring(), luaValue2.tojstring(), "No description", luaValue3.checktable());
            } else {
               LuaValue luaValue4 = varargs.arg(1);
               LuaValue luaValue5 = varargs.arg(2);
               LuaValue luaValue6 = varargs.arg(3);
               LuaValue luaValue7 = varargs.arg(4);
               if (luaValue4.isnil() || !luaValue4.isstring()) {
                  return LuaValue.error("Expected type string at 0, got " + luaValue4.typename());
               }

               if (luaValue5.isnil() || !luaValue5.isstring()) {
                  return LuaValue.error("Expected type string at 1, got " + luaValue5.typename());
               }

               if (luaValue6.isnil() || !luaValue6.isstring()) {
                  return LuaValue.error("Expected type string at 2, got " + luaValue5.typename());
               }

               if (luaValue7.isnil() || !luaValue7.istable()) {
                  return LuaValue.error("Expected type table at 3, got " + luaValue7.typename());
               }

               ModulesLibrary.this.LK.register(luaValue4.tojstring(), luaValue5.tojstring(), luaValue6.tojstring(), luaValue7.checktable());
            }

            return LuaValue.NIL;
         }
      });
      luaTable.set("is_enabled", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isstring()) {
               return LuaValue.error("Expected type string at 0, got " + luaValue.typename());
            }

            String text = luaValue.tojstring();
            return LuaValue.valueOf(ModulesLibrary.this.LK.is_enabled(text));
         }
      });
      luaTable.set("set_state", new TwoArgFunction() {
         public LuaValue call(LuaValue luaValue, LuaValue luaValue2) {
            if (luaValue.isnil() || !luaValue.isstring()) {
               return LuaValue.error("Expected type string at 0, got " + luaValue.typename());
            } else if (!luaValue2.isnil() && luaValue2.isboolean()) {
               ModulesLibrary.this.LK.set_state(luaValue.tojstring(), luaValue2.toboolean());
               return LuaValue.NIL;
            } else {
               return LuaValue.error("Expected type boolean at 1, got " + luaValue2.typename());
            }
         }
      });
      luaTable.set("toggle", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isstring()) {
               return LuaValue.error("Expected type string at 0, got " + luaValue.typename());
            }

            String text = luaValue.tojstring();
            ModulesLibrary.this.LK.toggle(text);
            return LuaValue.NIL;
         }
      });
      luaTable.set("set_setting", new ThreeArgFunction() {
         public LuaValue call(LuaValue luaValue, LuaValue luaValue2, LuaValue luaValue3) {
            if (luaValue.isnil() || !luaValue.isstring()) {
               return LuaValue.error("Expected type string at 0, got " + luaValue.typename());
            }

            if (luaValue2.isnil() || !luaValue2.isstring()) {
               return LuaValue.error("Expected type string at 1, got " + luaValue2.typename());
            }

            if (luaValue3.isnil()) {
               return LuaValue.error("Expected type any at 2, got " + luaValue3.typename());
            }

            String text = luaValue.tojstring();
            String text2 = luaValue2.tojstring();
            Object object = CoerceLuaToJava.coerce(luaValue3, Object.class);
            ModulesLibrary.this.LK.set_setting(text, text2, object);
            return LuaValue.NIL;
         }
      });
      luaTable.set("create_boolean_setting", new VarArgFunction() {
         public Varargs invoke(Varargs varargs) {
            LuaValue luaValue = varargs.arg(1);
            LuaValue luaValue2 = varargs.arg(2);
            LuaValue luaValue3 = varargs.arg(3);
            LuaValue luaValue4 = varargs.arg(4);
            if (luaValue.isnil() || !luaValue.isstring()) {
               return LuaValue.error("Expected type string at 0, got " + luaValue.typename());
            } else if (luaValue2.isnil() || !luaValue2.isstring()) {
               return LuaValue.error("Expected type string at 1, got " + luaValue2.typename());
            } else if (luaValue3.isnil() || !luaValue3.isstring()) {
               return LuaValue.error("Expected type string at 2, got " + luaValue3.typename());
            } else if (!luaValue4.isnil() && luaValue4.isboolean()) {
               ModulesLibrary.this.LK.create_boolean_setting(luaValue.tojstring(), luaValue2.tojstring(), luaValue3.tojstring(), luaValue4.toboolean());
               return LuaValue.NIL;
            } else {
               return LuaValue.error("Expected type boolean at 3, got " + luaValue4.typename());
            }
         }
      });
      luaTable.set(
         "create_integer_setting",
         new VarArgFunction() {
            public Varargs invoke(Varargs varargs) {
               LuaValue luaValue = varargs.arg(1);
               LuaValue luaValue2 = varargs.arg(2);
               LuaValue luaValue3 = varargs.arg(3);
               LuaValue luaValue4 = varargs.arg(4);
               LuaValue luaValue5 = varargs.arg(5);
               LuaValue luaValue6 = varargs.arg(6);
               LuaValue luaValue7 = varargs.arg(7);
               if (luaValue.isnil() || !luaValue.isstring()) {
                  return LuaValue.error("Expected type string at 0, got " + luaValue.typename());
               } else if (luaValue2.isnil() || !luaValue2.isstring()) {
                  return LuaValue.error("Expected type string at 1, got " + luaValue2.typename());
               } else if (luaValue3.isnil() || !luaValue3.isstring()) {
                  return LuaValue.error("Expected type string at 2, got " + luaValue3.typename());
               } else if (luaValue4.isnil() || !luaValue4.isnumber()) {
                  return LuaValue.error("Expected type number at 3, got " + luaValue4.typename());
               } else if (luaValue5.isnil() || !luaValue5.isnumber()) {
                  return LuaValue.error("Expected type number at 4, got " + luaValue5.typename());
               } else if (luaValue6.isnil() || !luaValue6.isnumber()) {
                  return LuaValue.error("Expected type number at 5, got " + luaValue6.typename());
               } else if (!luaValue7.isnil() && luaValue7.isnumber()) {
                  ModulesLibrary.this.LK
                     .create_integer_setting(luaValue.tojstring(), luaValue2.tojstring(), luaValue3.tojstring(), luaValue4.toint(), luaValue5.toint(), luaValue6.toint(), luaValue7.toint());
                  return LuaValue.NIL;
               } else {
                  return LuaValue.error("Expected type number at 6, got " + luaValue7.typename());
               }
            }
         }
      );
      luaTable.set(
         "create_float_setting",
         new VarArgFunction() {
            public Varargs invoke(Varargs varargs) {
               LuaValue luaValue = varargs.arg(1);
               LuaValue luaValue2 = varargs.arg(2);
               LuaValue luaValue3 = varargs.arg(3);
               LuaValue luaValue4 = varargs.arg(4);
               LuaValue luaValue5 = varargs.arg(5);
               LuaValue luaValue6 = varargs.arg(6);
               LuaValue luaValue7 = varargs.arg(7);
               if (luaValue.isnil() || !luaValue.isstring()) {
                  return LuaValue.error("Expected type string at 0, got " + luaValue.typename());
               } else if (luaValue2.isnil() || !luaValue2.isstring()) {
                  return LuaValue.error("Expected type string at 1, got " + luaValue2.typename());
               } else if (luaValue3.isnil() || !luaValue3.isstring()) {
                  return LuaValue.error("Expected type string at 2, got " + luaValue3.typename());
               } else if (luaValue4.isnil() || !luaValue4.isnumber()) {
                  return LuaValue.error("Expected type number at 3, got " + luaValue4.typename());
               } else if (luaValue5.isnil() || !luaValue5.isnumber()) {
                  return LuaValue.error("Expected type number at 4, got " + luaValue5.typename());
               } else if (luaValue6.isnil() || !luaValue6.isnumber()) {
                  return LuaValue.error("Expected type number at 5, got " + luaValue6.typename());
               } else if (!luaValue7.isnil() && luaValue7.isnumber()) {
                  ModulesLibrary.this.LK
                     .create_float_setting(luaValue.tojstring(), luaValue2.tojstring(), luaValue3.tojstring(), luaValue4.tofloat(), luaValue5.tofloat(), luaValue6.tofloat(), luaValue7.tofloat());
                  return LuaValue.NIL;
               } else {
                  return LuaValue.error("Expected type number at 6, got " + luaValue7.typename());
               }
            }
         }
      );
      luaTable.set("create_color_setting", new VarArgFunction() {
         public Varargs invoke(Varargs varargs) {
            LuaValue luaValue = varargs.arg(1);
            LuaValue luaValue2 = varargs.arg(2);
            LuaValue luaValue3 = varargs.arg(3);
            LuaValue luaValue4 = varargs.arg(4);
            if (luaValue.isnil() || !luaValue.isstring()) {
               return LuaValue.error("Expected type string at 0, got " + luaValue.typename());
            } else if (luaValue2.isnil() || !luaValue2.isstring()) {
               return LuaValue.error("Expected type string at 1, got " + luaValue2.typename());
            } else if (luaValue3.isnil() || !luaValue3.isstring()) {
               return LuaValue.error("Expected type string at 2, got " + luaValue3.typename());
            } else if (!luaValue4.isnil() && luaValue4.isnumber()) {
               ModulesLibrary.this.LK.create_color_setting(luaValue.tojstring(), luaValue2.tojstring(), luaValue3.tojstring(), luaValue4.toint());
               return LuaValue.NIL;
            } else {
               return LuaValue.error("Expected type number at 3, got " + luaValue4.typename());
            }
         }
      });
      luaTable.set("create_text_setting", new VarArgFunction() {
         public Varargs invoke(Varargs varargs) {
            LuaValue luaValue = varargs.arg(1);
            LuaValue luaValue2 = varargs.arg(2);
            LuaValue luaValue3 = varargs.arg(3);
            LuaValue luaValue4 = varargs.arg(4);
            if (luaValue.isnil() || !luaValue.isstring()) {
               return LuaValue.error("Expected type string at 0, got " + luaValue.typename());
            } else if (luaValue2.isnil() || !luaValue2.isstring()) {
               return LuaValue.error("Expected type string at 1, got " + luaValue2.typename());
            } else if (luaValue3.isnil() || !luaValue3.isstring()) {
               return LuaValue.error("Expected type string at 2, got " + luaValue3.typename());
            } else if (!luaValue4.isnil() && luaValue4.isstring()) {
               ModulesLibrary.this.LK.create_text_setting(luaValue.tojstring(), luaValue2.tojstring(), luaValue3.tojstring(), luaValue4.tojstring());
               return LuaValue.NIL;
            } else {
               return LuaValue.error("Expected type string at 3, got " + luaValue4.typename());
            }
         }
      });
      luaTable.set(
         "get_setting",
         new VarArgFunction() {
            public Varargs invoke(Varargs varargs) {
               LuaValue luaValue = varargs.arg(1);
               LuaValue luaValue2 = varargs.arg(2);
               if (luaValue.isnil() || !luaValue.isstring()) {
                  return LuaValue.error("Expected type string at 0, got " + luaValue.typename());
               } else {
                  return !luaValue2.isnil() && luaValue2.isstring()
                     ? CoerceJavaToLua.coerce(ModulesLibrary.this.LK.get_setting(luaValue.tojstring(), luaValue2.tojstring()))
                     : LuaValue.error("Expected type string at 1, got " + luaValue2.typename());
               }
            }
         }
      );
   }
}
