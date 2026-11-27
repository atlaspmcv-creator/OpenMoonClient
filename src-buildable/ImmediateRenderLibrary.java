import com.moon.scripting.api.enums.CustomFontType;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;
import org.luaj.vm2.lib.VarArgFunction;
import org.luaj.vm2.lib.jse.CoerceLuaToJava;

public class ImmediateRenderLibrary extends LuaLibrary {
   private final ImmediateRenderFunctionsLua functions = new ImmediateRenderFunctionsLua();

   public ImmediateRenderLibrary() {
      super("render.immediate");
   }

   @Override
   public void compose(LuaTable luaTable) {
      luaTable.set("rect", new VarArgFunction() {
         public Varargs invoke(Varargs varargs) {
            LuaValue luaValue = varargs.arg(1);
            LuaValue luaValue2 = varargs.arg(2);
            LuaValue luaValue3 = varargs.arg(3);
            LuaValue luaValue4 = varargs.arg(4);
            LuaValue luaValue5 = varargs.arg(5);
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

            if (!luaValue5.isnumber()) {
               return LuaValue.error("Expected type number at 4, got " + luaValue5.typename());
            }

            ImmediateRenderLibrary.this.functions.rect(luaValue.tofloat(), luaValue2.tofloat(), luaValue3.tofloat(), luaValue4.tofloat(), luaValue5.toint());
            return NIL;
         }
      });
      luaTable.set(
         "gradient_rect",
         new VarArgFunction() {
            public Varargs invoke(Varargs varargs) {
               LuaValue luaValue = varargs.arg(1);
               LuaValue luaValue2 = varargs.arg(2);
               LuaValue luaValue3 = varargs.arg(3);
               LuaValue luaValue4 = varargs.arg(4);
               LuaValue luaValue5 = varargs.arg(5);
               LuaValue luaValue6 = varargs.arg(6);
               LuaValue luaValue7 = varargs.arg(7);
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

               if (!luaValue5.isnumber()) {
                  return LuaValue.error("Expected type number at 4, got " + luaValue5.typename());
               }

               if (!luaValue6.isnumber()) {
                  return LuaValue.error("Expected type number at 5, got " + luaValue6.typename());
               }

               if (!luaValue7.isboolean()) {
                  return LuaValue.error("Expected type boolean at 6, got " + luaValue7.typename());
               }

               ImmediateRenderLibrary.this.functions
                  .gradient_rect(luaValue.tofloat(), luaValue2.tofloat(), luaValue3.tofloat(), luaValue4.tofloat(), luaValue5.toint(), luaValue6.toint(), luaValue7.toboolean());
               return NIL;
            }
         }
      );
      luaTable.set("rounded_rect", new VarArgFunction() {
         public Varargs invoke(Varargs varargs) {
            LuaValue luaValue = varargs.arg(1);
            LuaValue luaValue2 = varargs.arg(2);
            LuaValue luaValue3 = varargs.arg(3);
            LuaValue luaValue4 = varargs.arg(4);
            LuaValue luaValue5 = varargs.arg(5);
            LuaValue luaValue6 = varargs.arg(6);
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

            if (!luaValue5.isnumber()) {
               return LuaValue.error("Expected type number at 4, got " + luaValue5.typename());
            }

            if (!luaValue6.isnumber()) {
               return LuaValue.error("Expected type number at 5, got " + luaValue6.typename());
            }

            ImmediateRenderLibrary.this.functions.rounded_rect(luaValue.tofloat(), luaValue2.tofloat(), luaValue3.tofloat(), luaValue4.tofloat(), luaValue5.tofloat(), luaValue6.toint());
            return NIL;
         }
      });
      luaTable.set(
         "outline_rounded_rect",
         new VarArgFunction() {
            public Varargs invoke(Varargs varargs) {
               LuaValue luaValue = varargs.arg(1);
               LuaValue luaValue2 = varargs.arg(2);
               LuaValue luaValue3 = varargs.arg(3);
               LuaValue luaValue4 = varargs.arg(4);
               LuaValue luaValue5 = varargs.arg(5);
               LuaValue luaValue6 = varargs.arg(6);
               LuaValue luaValue7 = varargs.arg(7);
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

               if (!luaValue5.isnumber()) {
                  return LuaValue.error("Expected type number at 4, got " + luaValue5.typename());
               }

               if (!luaValue6.isnumber()) {
                  return LuaValue.error("Expected type number at 5, got " + luaValue6.typename());
               }

               if (!luaValue7.isnumber()) {
                  return LuaValue.error("Expected type number at 6, got " + luaValue7.typename());
               }

               ImmediateRenderLibrary.this.functions
                  .outline_rounded_rect(luaValue.tofloat(), luaValue2.tofloat(), luaValue3.tofloat(), luaValue4.tofloat(), luaValue5.tofloat(), luaValue6.tofloat(), luaValue7.toint());
               return NIL;
            }
         }
      );
      luaTable.set(
         "triangle",
         new VarArgFunction() {
            public Varargs invoke(Varargs varargs) {
               LuaValue luaValue = varargs.arg(1);
               LuaValue luaValue2 = varargs.arg(2);
               LuaValue luaValue3 = varargs.arg(3);
               LuaValue luaValue4 = varargs.arg(4);
               LuaValue luaValue5 = varargs.arg(5);
               LuaValue luaValue6 = varargs.arg(6);
               LuaValue luaValue7 = varargs.arg(7);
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

               if (!luaValue5.isnumber()) {
                  return LuaValue.error("Expected type number at 4, got " + luaValue5.typename());
               }

               if (!luaValue6.isnumber()) {
                  return LuaValue.error("Expected type number at 5, got " + luaValue6.typename());
               }

               if (!luaValue7.isnumber()) {
                  return LuaValue.error("Expected type number at 6, got " + luaValue7.typename());
               }

               ImmediateRenderLibrary.this.functions
                  .triangle(luaValue.tofloat(), luaValue2.tofloat(), luaValue3.tofloat(), luaValue4.tofloat(), luaValue5.tofloat(), luaValue6.tofloat(), luaValue7.toint());
               return NIL;
            }
         }
      );
      luaTable.set("minecraft_text", new VarArgFunction() {
         public Varargs invoke(Varargs varargs) {
            LuaValue luaValue = varargs.arg(1);
            LuaValue luaValue2 = varargs.arg(2);
            LuaValue luaValue3 = varargs.arg(3);
            LuaValue luaValue4 = varargs.arg(4);
            LuaValue luaValue5 = varargs.arg(5);
            if (!luaValue.isstring()) {
               return LuaValue.error("Expected type string at 0, got " + luaValue.typename());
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

            if (!luaValue5.isboolean()) {
               return LuaValue.error("Expected type boolean at 4, got " + luaValue5.typename());
            }

            ImmediateRenderLibrary.this.functions.minecraft_text(luaValue.tojstring(), luaValue2.tofloat(), luaValue3.tofloat(), luaValue4.toint(), luaValue5.toboolean());
            return NIL;
         }
      });
      luaTable.set("text", new VarArgFunction() {
         public Varargs invoke(Varargs varargs) {
            LuaValue luaValue = varargs.arg(1);
            LuaValue luaValue2 = varargs.arg(2);
            LuaValue luaValue3 = varargs.arg(3);
            LuaValue luaValue4 = varargs.arg(4);
            LuaValue luaValue5 = varargs.arg(5);
            LuaValue luaValue6 = varargs.arg(6);
            LuaValue luaValue7 = varargs.arg(7);
            if (luaValue.isnil()) {
               return LuaValue.error("Expected type customfonttype at 0, got " + luaValue.typename());
            }

            if (CoerceLuaToJava.coerce(luaValue, Object.class) instanceof CustomFontType customFontType) {
               if (!luaValue2.isstring()) {
                  return LuaValue.error("Expected type string at 1, got " + luaValue2.typename());
               }

               if (!luaValue3.isstring()) {
                  return LuaValue.error("Expected type number at 1, got " + luaValue3.typename());
               }

               if (!luaValue4.isnumber()) {
                  return LuaValue.error("Expected type number at 3, got " + luaValue4.typename());
               }

               if (!luaValue5.isnumber()) {
                  return LuaValue.error("Expected type number at 4, got " + luaValue5.typename());
               }

               if (!luaValue6.isnumber()) {
                  return LuaValue.error("Expected type number at 5, got " + luaValue6.typename());
               }

               if (!luaValue7.isboolean()) {
                  return LuaValue.error("Expected type boolean at 6, got " + luaValue7.typename());
               }

               ImmediateRenderLibrary.this.functions.text(customFontType, luaValue2.tojstring(), luaValue3.tofloat(), luaValue4.tofloat(), luaValue5.tofloat(), luaValue6.toint(), luaValue7.toboolean());
               return NIL;
            } else {
               return LuaValue.error("Expected type customfonttype at 0, got " + luaValue.typename());
            }
         }
      });
   }
}
