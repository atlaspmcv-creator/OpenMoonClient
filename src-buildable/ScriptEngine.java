import com.moon.scripting.api.enums.ClientStatusActions;
import com.moon.scripting.api.enums.CustomFontType;
import com.moon.scripting.api.enums.DiggingActions;
import com.moon.scripting.api.enums.EntityAction;
import com.moon.scripting.api.enums.Facing;
import com.moon.scripting.api.enums.HitType;
import com.moon.scripting.api.enums.InteractActions;
import com.moon.scripting.api.enums.TemplateType;
import com.moon.scripting.api.types.Vec2f;
import com.moon.scripting.api.types.Vec3d;
import com.moon.scripting.api.types.Vec3f;
import com.moon.scripting.api.types.Vec3i;
import com.moon.scripting.api.types.templates.GradientTemplate;
import com.moon.scripting.api.types.templates.OutlinedRoundedRectTemplate;
import com.moon.scripting.api.types.templates.RectTemplate;
import com.moon.scripting.api.types.templates.RoundedRectTemplate;
import com.moon.scripting.api.types.templates.TextTemplate;
import com.moon.scripting.api.types.templates.TriangleTemplate;
import java.util.ArrayList;
import org.luaj.vm2.Globals;
import org.luaj.vm2.LoadState;
import org.luaj.vm2.LuaError;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;
import org.luaj.vm2.compiler.LuaC;
import org.luaj.vm2.lib.Bit32Lib;
import org.luaj.vm2.lib.CoroutineLib;
import org.luaj.vm2.lib.PackageLib;
import org.luaj.vm2.lib.StringLib;
import org.luaj.vm2.lib.TableLib;
import org.luaj.vm2.lib.VarArgFunction;
import org.luaj.vm2.lib.ZeroArgFunction;
import org.luaj.vm2.lib.jse.CoerceJavaToLua;
import org.luaj.vm2.lib.jse.CoerceLuaToJava;
import org.luaj.vm2.lib.jse.JseBaseLib;
import org.luaj.vm2.lib.jse.JseIoLib;
import org.luaj.vm2.lib.jse.JseMathLib;
import org.luaj.vm2.lib.jse.JseOsLib;
import org.luaj.vm2.lib.jse.LuajavaLib;

public class ScriptEngine {
   public void runScript(Script script) {
      ModuleManager moduleManager = MoonClient.getInstance().getModuleManager();
      ArrayList list = new ArrayList<>(moduleManager.getRegistry().values());
      Globals globals = new Globals();
      this.initGlobals(globals);
      LoadState.install(globals);
      LuaC.install(globals);
      script.setError(null);

      try {
         LuaValue luaValue = globals.load(script.getSource());
         luaValue.call();
      } catch (LuaError luaError) {
         script.setError(luaError.getMessage());
         ChatUtils.sendMessage("<red>" + luaError.getMessage());
      }

      for (Module module : moduleManager.getRegistry().values()) {
         if (!list.contains(module) && module instanceof ScriptModule scriptModule) {
            scriptModule.setScript(script);
            script.getModules().add(scriptModule);
         }
      }

      script.setEnabled(true);
   }

   private void initGlobals(Globals globals) {
      globals.load(new JseBaseLib());
      globals.load(new PackageLib());
      globals.load(new Bit32Lib());
      globals.load(new TableLib());
      globals.load(new StringLib());
      globals.load(new CoroutineLib());
      globals.load(new JseMathLib());
      globals.load(new JseIoLib());
      globals.load(new JseOsLib());
      globals.load(new LuajavaLib());
      globals.set("collectgarbage", LuaValue.NIL);
      globals.set("dofile", LuaValue.NIL);
      globals.set("loadfile", LuaValue.NIL);
      globals.set("module", LuaValue.NIL);
      globals.set("require", LuaValue.NIL);
      globals.set("package", LuaValue.NIL);
      globals.set("io", LuaValue.NIL);
      globals.set("HudInfo", LuaValue.NIL);
      globals.set("print", LuaValue.NIL);
      globals.set("luajava", LuaValue.NIL);
      globals.set("debug", LuaValue.NIL);
      globals.set("newproxy", LuaValue.NIL);
      globals.set("__inext", LuaValue.NIL);
      LuaLibrary[] luaLibraryArray = new LuaLibrary[]{
         new ClientLibrary(), new ModulesLibrary(), new WorldLibrary(), new PlayerLibrary(), new InventoryLibrary(), new FontLibrary()
      };

      for (LuaLibrary luaLibrary : luaLibraryArray) {
         LuaTable luaTable = new LuaTable();
         luaLibrary.compose(luaTable);
         globals.set(luaLibrary.tableName(), luaTable);
      }

      LuaTable luaTable2 = new LuaTable();
      ImmediateRenderLibrary immediateRenderLibrary = new ImmediateRenderLibrary();
      LuaTable luaTable3 = new LuaTable();
      immediateRenderLibrary.compose(luaTable3);
      luaTable2.set("immediate", luaTable3);
      BatchedRenderLibrary batchedRenderLibrary = new BatchedRenderLibrary();
      LuaTable luaTable4 = new LuaTable();
      batchedRenderLibrary.compose(luaTable4);
      luaTable2.set("batched", luaTable4);
      RenderStateLibrary renderStateLibrary = new RenderStateLibrary();
      LuaTable luaTable5 = new LuaTable();
      renderStateLibrary.compose(luaTable5);
      luaTable2.set("state", luaTable5);
      globals.set("render", luaTable2);
      globals.set("enums", this.enumsTable());
      globals.set("types", this.typesTable());
   }

   private LuaValue enumsTable() {
      LuaTable luaTable = new LuaTable();
      luaTable.set("facing", CoerceJavaToLua.coerce(Facing.class));
      luaTable.set("hittype", CoerceJavaToLua.coerce(HitType.class));
      luaTable.set("digging_action", CoerceJavaToLua.coerce(DiggingActions.class));
      luaTable.set("entity_action", CoerceJavaToLua.coerce(EntityAction.class));
      luaTable.set("interact_actions", CoerceJavaToLua.coerce(InteractActions.class));
      luaTable.set("custom_font_type", CoerceJavaToLua.coerce(CustomFontType.class));
      luaTable.set("template_type", CoerceJavaToLua.coerce(TemplateType.class));
      luaTable.set("client_status_actions", CoerceJavaToLua.coerce(ClientStatusActions.class));
      return luaTable;
   }

   private LuaValue typesTable() {
      LuaTable luaTable = new LuaTable();
      luaTable.set("vec2f", this.vec2fTable());
      luaTable.set("vec3f", this.vec3fTable());
      luaTable.set("vec3d", this.vec3dTable());
      luaTable.set("vec3i", this.vec3iTable());
      luaTable.set("template", this.templateTable());
      return luaTable;
   }

   private LuaTable templateTable() {
      LuaTable luaTable = new LuaTable();
      luaTable.set("outlined_rounded_rect", this.outlinedRoundedRectTable());
      luaTable.set("gradient", this.gradientTable());
      luaTable.set("rect", this.rectTable());
      luaTable.set("rounded_rect", this.roundedRectTable());
      luaTable.set("text", this.textTable());
      luaTable.set("triangle", this.triangleTable());
      return luaTable;
   }

   private LuaTable outlinedRoundedRectTable() {
      LuaTable luaTable = new LuaTable();
      luaTable.set(
         "new",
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
               } else if (!luaValue2.isnumber()) {
                  return LuaValue.error("Expected type number at 1, got " + luaValue2.typename());
               } else if (!luaValue3.isnumber()) {
                  return LuaValue.error("Expected type number at 2, got " + luaValue3.typename());
               } else if (!luaValue4.isnumber()) {
                  return LuaValue.error("Expected type number at 3, got " + luaValue4.typename());
               } else if (!luaValue5.isnumber()) {
                  return LuaValue.error("Expected type number at 4, got " + luaValue5.typename());
               } else if (!luaValue6.isnumber()) {
                  return LuaValue.error("Expected type number at 5, got " + luaValue6.typename());
               } else {
                  return !luaValue7.isnumber()
                     ? LuaValue.error("Expected type number at 6, got " + luaValue7.typename())
                     : CoerceJavaToLua.coerce(
                        new OutlinedRoundedRectTemplate(
                           luaValue.tofloat(), luaValue2.tofloat(), luaValue3.tofloat(), luaValue4.tofloat(), luaValue5.tofloat(), luaValue6.tofloat(), luaValue7.toint()
                        )
                     );
               }
            }
         }
      );
      return luaTable;
   }

   private LuaTable gradientTable() {
      LuaTable luaTable = new LuaTable();
      luaTable.set(
         "new",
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
               } else if (!luaValue2.isnumber()) {
                  return LuaValue.error("Expected type number at 1, got " + luaValue2.typename());
               } else if (!luaValue3.isnumber()) {
                  return LuaValue.error("Expected type number at 2, got " + luaValue3.typename());
               } else if (!luaValue4.isnumber()) {
                  return LuaValue.error("Expected type number at 3, got " + luaValue4.typename());
               } else if (!luaValue5.isnumber()) {
                  return LuaValue.error("Expected type number at 4, got " + luaValue5.typename());
               } else if (!luaValue6.isnumber()) {
                  return LuaValue.error("Expected type number at 5, got " + luaValue6.typename());
               } else {
                  return !luaValue7.isboolean()
                     ? LuaValue.error("Expected type boolean at 6, got " + luaValue7.typename())
                     : CoerceJavaToLua.coerce(
                        new GradientTemplate(luaValue.tofloat(), luaValue2.tofloat(), luaValue3.tofloat(), luaValue4.tofloat(), luaValue5.toint(), luaValue6.toint(), luaValue7.toboolean())
                     );
               }
            }
         }
      );
      return luaTable;
   }

   private LuaTable rectTable() {
      LuaTable luaTable = new LuaTable();
      luaTable.set(
         "new",
         new VarArgFunction() {
            public Varargs invoke(Varargs varargs) {
               LuaValue luaValue = varargs.arg(1);
               LuaValue luaValue2 = varargs.arg(2);
               LuaValue luaValue3 = varargs.arg(3);
               LuaValue luaValue4 = varargs.arg(4);
               LuaValue luaValue5 = varargs.arg(5);
               if (!luaValue.isnumber()) {
                  return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
               } else if (!luaValue2.isnumber()) {
                  return LuaValue.error("Expected type number at 1, got " + luaValue2.typename());
               } else if (!luaValue3.isnumber()) {
                  return LuaValue.error("Expected type number at 2, got " + luaValue3.typename());
               } else if (!luaValue4.isnumber()) {
                  return LuaValue.error("Expected type number at 3, got " + luaValue4.typename());
               } else {
                  return !luaValue5.isnumber()
                     ? LuaValue.error("Expected type number at 4, got " + luaValue5.typename())
                     : CoerceJavaToLua.coerce(new RectTemplate(luaValue.tofloat(), luaValue2.tofloat(), luaValue3.tofloat(), luaValue4.tofloat(), luaValue5.toint()));
               }
            }
         }
      );
      return luaTable;
   }

   private LuaTable roundedRectTable() {
      LuaTable luaTable = new LuaTable();
      luaTable.set(
         "new",
         new VarArgFunction() {
            public Varargs invoke(Varargs varargs) {
               LuaValue luaValue = varargs.arg(1);
               LuaValue luaValue2 = varargs.arg(2);
               LuaValue luaValue3 = varargs.arg(3);
               LuaValue luaValue4 = varargs.arg(4);
               LuaValue luaValue5 = varargs.arg(5);
               LuaValue luaValue6 = varargs.arg(6);
               if (!luaValue.isnumber()) {
                  return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
               } else if (!luaValue2.isnumber()) {
                  return LuaValue.error("Expected type number at 1, got " + luaValue2.typename());
               } else if (!luaValue3.isnumber()) {
                  return LuaValue.error("Expected type number at 2, got " + luaValue3.typename());
               } else if (!luaValue4.isnumber()) {
                  return LuaValue.error("Expected type number at 3, got " + luaValue4.typename());
               } else if (!luaValue5.isnumber()) {
                  return LuaValue.error("Expected type number at 4, got " + luaValue5.typename());
               } else {
                  return !luaValue6.isnumber()
                     ? LuaValue.error("Expected type number at 5, got " + luaValue6.typename())
                     : CoerceJavaToLua.coerce(
                        new RoundedRectTemplate(luaValue.tofloat(), luaValue2.tofloat(), luaValue3.tofloat(), luaValue4.tofloat(), luaValue5.tofloat(), luaValue6.toint())
                     );
               }
            }
         }
      );
      return luaTable;
   }

   private LuaTable textTable() {
      LuaTable luaTable = new LuaTable();
      luaTable.set(
         "new",
         new VarArgFunction() {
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
                  } else if (!luaValue3.isstring()) {
                     return LuaValue.error("Expected type number at 1, got " + luaValue3.typename());
                  } else if (!luaValue4.isnumber()) {
                     return LuaValue.error("Expected type number at 3, got " + luaValue4.typename());
                  } else if (!luaValue5.isnumber()) {
                     return LuaValue.error("Expected type number at 4, got " + luaValue5.typename());
                  } else if (!luaValue6.isnumber()) {
                     return LuaValue.error("Expected type number at 5, got " + luaValue6.typename());
                  } else {
                     return !luaValue7.isboolean()
                        ? LuaValue.error("Expected type boolean at 6, got " + luaValue7.typename())
                        : CoerceJavaToLua.coerce(
                           new TextTemplate(customFontType, luaValue2.tojstring(), luaValue3.tofloat(), luaValue4.tofloat(), luaValue5.tofloat(), luaValue6.toint(), luaValue7.toboolean())
                        );
                  }
               } else {
                  return LuaValue.error("Expected type customfonttype at 0, got " + luaValue.typename());
               }
            }
         }
      );
      return luaTable;
   }

   private LuaTable triangleTable() {
      LuaTable luaTable = new LuaTable();
      luaTable.set(
         "new",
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
               } else if (!luaValue2.isnumber()) {
                  return LuaValue.error("Expected type number at 1, got " + luaValue2.typename());
               } else if (!luaValue3.isnumber()) {
                  return LuaValue.error("Expected type number at 2, got " + luaValue3.typename());
               } else if (!luaValue4.isnumber()) {
                  return LuaValue.error("Expected type number at 3, got " + luaValue4.typename());
               } else if (!luaValue5.isnumber()) {
                  return LuaValue.error("Expected type number at 4, got " + luaValue5.typename());
               } else if (!luaValue6.isnumber()) {
                  return LuaValue.error("Expected type number at 5, got " + luaValue6.typename());
               } else {
                  return !luaValue7.isnumber()
                     ? LuaValue.error("Expected type number at 6, got " + luaValue7.typename())
                     : CoerceJavaToLua.coerce(
                        new TriangleTemplate(luaValue.tofloat(), luaValue2.tofloat(), luaValue3.tofloat(), luaValue4.tofloat(), luaValue5.tofloat(), luaValue6.tofloat(), luaValue7.toint())
                     );
               }
            }
         }
      );
      return luaTable;
   }

   private LuaTable vec2fTable() {
      LuaTable luaTable = new LuaTable();
      luaTable.set("empty", new ZeroArgFunction() {
         public LuaValue call() {
            return CoerceJavaToLua.coerce(new Vec2f());
         }
      });
      luaTable.set("new", new VarArgFunction() {
         public Varargs invoke(Varargs varargs) {
            LuaValue luaValue = varargs.arg(1);
            LuaValue luaValue2 = varargs.arg(2);
            return CoerceJavaToLua.coerce(new Vec2f(luaValue.tofloat(), luaValue2.tofloat()));
         }
      });
      return luaTable;
   }

   private LuaTable vec3dTable() {
      LuaTable luaTable = new LuaTable();
      luaTable.set("empty", new ZeroArgFunction() {
         public LuaValue call() {
            return CoerceJavaToLua.coerce(new Vec3d());
         }
      });
      luaTable.set("new", new VarArgFunction() {
         public Varargs invoke(Varargs varargs) {
            LuaValue luaValue = varargs.arg(1);
            LuaValue luaValue2 = varargs.arg(2);
            LuaValue luaValue3 = varargs.arg(3);
            return CoerceJavaToLua.coerce(new Vec3d(luaValue.todouble(), luaValue2.todouble(), luaValue3.todouble()));
         }
      });
      return luaTable;
   }

   private LuaTable vec3fTable() {
      LuaTable luaTable = new LuaTable();
      luaTable.set("empty", new ZeroArgFunction() {
         public LuaValue call() {
            return CoerceJavaToLua.coerce(new Vec3f());
         }
      });
      luaTable.set("new", new VarArgFunction() {
         public Varargs invoke(Varargs varargs) {
            LuaValue luaValue = varargs.arg(1);
            LuaValue luaValue2 = varargs.arg(2);
            LuaValue luaValue3 = varargs.arg(3);
            return CoerceJavaToLua.coerce(new Vec3f(luaValue.tofloat(), luaValue2.tofloat(), luaValue3.tofloat()));
         }
      });
      return luaTable;
   }

   private LuaTable vec3iTable() {
      LuaTable luaTable = new LuaTable();
      luaTable.set("empty", new ZeroArgFunction() {
         public LuaValue call() {
            return CoerceJavaToLua.coerce(new Vec3i());
         }
      });
      luaTable.set("new", new VarArgFunction() {
         public Varargs invoke(Varargs varargs) {
            LuaValue luaValue = varargs.arg(1);
            LuaValue luaValue2 = varargs.arg(2);
            LuaValue luaValue3 = varargs.arg(3);
            return CoerceJavaToLua.coerce(new Vec3i(luaValue.toint(), luaValue2.toint(), luaValue3.toint()));
         }
      });
      return luaTable;
   }
}
