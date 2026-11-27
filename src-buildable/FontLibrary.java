import com.moon.scripting.api.enums.CustomFontType;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.lib.OneArgFunction;
import org.luaj.vm2.lib.ThreeArgFunction;
import org.luaj.vm2.lib.ZeroArgFunction;
import org.luaj.vm2.lib.jse.CoerceLuaToJava;

public class FontLibrary extends LuaLibrary {
   private final FontFunctionsImpl fontFunctions = new FontFunctionsImpl();

   public FontLibrary() {
      super("font");
   }

   @Override
   public void compose(LuaTable luaTable) {
      luaTable.set("minecraft_width", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isstring()) {
               return LuaValue.error("Expected type string at 0, got " + luaValue.typename());
            }

            String text = luaValue.tojstring();
            return LuaValue.valueOf(FontLibrary.this.fontFunctions.minecraft_width(text));
         }
      });
      luaTable.set("minecraft_height", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(FontLibrary.this.fontFunctions.minecraft_height());
         }
      });
      luaTable.set(
         "width",
         new ThreeArgFunction() {
            public LuaValue call(LuaValue luaValue, LuaValue luaValue2, LuaValue luaValue3) {
               if (luaValue.isnil()) {
                  return LuaValue.error("Expected type customfonttype at 0, got " + luaValue.typename());
               }

               if (CoerceLuaToJava.coerce(luaValue, Object.class) instanceof CustomFontType customFontType) {
                  if (!luaValue2.isnumber()) {
                     return LuaValue.error("Expected type number at 1, got " + luaValue2.typename());
                  } else {
                     return (LuaValue)(!luaValue3.isstring()
                        ? LuaValue.error("Expected type string at 2, got " + luaValue3.typename())
                        : LuaValue.valueOf(FontLibrary.this.fontFunctions.width(customFontType, luaValue2.tofloat(), luaValue3.tojstring())));
                  }
               } else {
                  return LuaValue.error("Expected type customfonttype at 0, got " + luaValue.typename());
               }
            }
         }
      );
      luaTable.set(
         "height",
         new ThreeArgFunction() {
            public LuaValue call(LuaValue luaValue, LuaValue luaValue2, LuaValue luaValue3) {
               if (luaValue.isnil()) {
                  return LuaValue.error("Expected type customfonttype at 0, got " + luaValue.typename());
               }

               if (CoerceLuaToJava.coerce(luaValue, Object.class) instanceof CustomFontType customFontType) {
                  if (!luaValue2.isnumber()) {
                     return LuaValue.error("Expected type number at 1, got " + luaValue.typename());
                  } else {
                     return (LuaValue)(!luaValue3.isstring()
                        ? LuaValue.error("Expected type string at 2, got " + luaValue.typename())
                        : LuaValue.valueOf(FontLibrary.this.fontFunctions.height(customFontType, luaValue2.tofloat(), luaValue3.tojstring())));
                  }
               } else {
                  return LuaValue.error("Expected type customfonttype at 0, got " + luaValue.typename());
               }
            }
         }
      );
   }
}
