import com.moon.scripting.api.functions.ModulesFunctions;
import java.util.List;
import net.minecraft.client.Minecraft;
import org.luaj.vm2.LuaTable;

public class ModulesFunctionsLua implements ModulesFunctions {
   public void register(String text, String text2, String text3, LuaTable luaTable) {
      ModuleManager moduleManager = MoonClient.getInstance().getModuleManager();
      HUD hUD = moduleManager.getByClass(HUD.class);
      if (moduleManager.getByName(text) != null) {
         ChatUtils.sendMessage("<red>Unable to register script module " + text + " as another module already uses this name.");
      } else {
         ScriptModule scriptModule = new ScriptModule(text, text2, text3, luaTable);
         List list = scriptModule.getSettings();
         ColorSetting colorSetting = ColorSetting.builder("individual-module-color")
            .defaultValue("Arraylist Color", -1)
            .visibility(new IndividualModuleColorPredicate(hUD))
            .onChange(new IndividualModuleColorResetListener(hUD, hUD.getModuleListComponent()))
            .build();
         list.add(colorSetting);
         MoonClient.getInstance().getBindableManager().add(scriptModule);
         moduleManager.add(scriptModule);
         this.refreshClickGui();
      }
   }

   public boolean is_enabled(String text) {
      ModuleManager moduleManager = MoonClient.getInstance().getModuleManager();
      Module module = moduleManager.getByName(text);
      return module == null ? false : module.isEnabled();
   }

   public void set_state(String text, boolean flag) {
      ModuleManager moduleManager = MoonClient.getInstance().getModuleManager();
      Module module = moduleManager.getByName(text);
      if (module != null) {
         Minecraft.getMinecraft().h(() -> module.setEnabled(flag));
      }
   }

   public void toggle(String text) {
      ModuleManager moduleManager = MoonClient.getInstance().getModuleManager();
      Module module = moduleManager.getByName(text);
      if (module != null) {
         Minecraft.getMinecraft().h(() -> module.toggle());
      }
   }

   public void set_setting(String text, String text2, Object object) {
      ModuleManager moduleManager = MoonClient.getInstance().getModuleManager();
      Module module = moduleManager.getByName(text);
      if (module != null) {
         Setting setting = module.getSetting(text2);
         if (!(setting instanceof BooleanSetting) && !(setting instanceof StringSetting)) {
            if (setting instanceof FloatSetting) {
               if (object != null) {
                  Number number = (Number)object;
                  setting.setValue(number.floatValue());
               }
            } else if (!(setting instanceof IntegerSetting) && !(setting instanceof ColorSetting)) {
               if (setting instanceof ModeSetting modeSetting) {
                  Enum enumValue = modeSetting.getEnumConstants()[(Integer)object];
                  Object object2 = this.cast(enumValue);
                  if (object2 != null) {
                     setting.setValue(this.cast(enumValue));
                  }
               } else if (setting instanceof EnumSetting enumSetting) {
                  Enum enumValue2 = enumSetting.getEnumConstants()[(Integer)object];
                  Object object3 = this.cast(enumValue2);
                  if (object3 != null) {
                     setting.setValue(this.cast(enumValue2));
                  }
               } else if (setting instanceof MultiSelectSetting multiSelectSetting) {
                  Enum enumValue3 = multiSelectSetting.getEnumConstants()[(Integer)object];
                  Object object4 = this.cast(enumValue3);
                  if (object4 != null) {
                     multiSelectSetting.toggle(this.cast(enumValue3));
                  }
               }
            } else if (object != null) {
               Number number2 = (Number)object;
               setting.setValue(number2.intValue());
            }
         } else if (object != null) {
            setting.setValue(object);
         }
      }
   }

   private <T> T cast(Object object) {
      try {
         return (T)object;
      } catch (Exception exception) {
         exception.printStackTrace();
         return null;
      }
   }

   public void create_boolean_setting(String text, String text2, String text3, boolean flag) {
      ModuleManager moduleManager = MoonClient.getInstance().getModuleManager();
      if (moduleManager.getByName(text) instanceof ScriptModule scriptModule) {
         BooleanSetting booleanSetting = BooleanSetting.builder(text2).defaultValue(text3, flag).build();
         scriptModule.getSettings().add(booleanSetting);
         this.refreshClickGui();
      }
   }

   public void create_integer_setting(String text, String text2, String text3, int value, int value2, int value3, int value4) {
      ModuleManager moduleManager = MoonClient.getInstance().getModuleManager();
      if (moduleManager.getByName(text) instanceof ScriptModule scriptModule) {
         IntegerSetting integerSetting = IntegerSetting.builder(text2).range(text3, value, value2, value3, value4).build();
         scriptModule.getSettings().add(integerSetting);
         this.refreshClickGui();
      }
   }

   public void create_float_setting(String text, String text2, String text3, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      ModuleManager moduleManager = MoonClient.getInstance().getModuleManager();
      if (moduleManager.getByName(text) instanceof ScriptModule scriptModule) {
         FloatSetting floatSetting = FloatSetting.builder(text2).range(text3, floatValue, floatValue2, floatValue3, floatValue4).build();
         scriptModule.getSettings().add(floatSetting);
         this.refreshClickGui();
      }
   }

   public void create_color_setting(String text, String text2, String text3, int value) {
      ModuleManager moduleManager = MoonClient.getInstance().getModuleManager();
      if (moduleManager.getByName(text) instanceof ScriptModule scriptModule) {
         ColorSetting colorSetting = ColorSetting.builder(text2).defaultValue(text3, value).build();
         scriptModule.getSettings().add(colorSetting);
         this.refreshClickGui();
      }
   }

   public void create_text_setting(String text, String text2, String text3, String text4) {
      ModuleManager moduleManager = MoonClient.getInstance().getModuleManager();
      if (moduleManager.getByName(text) instanceof ScriptModule scriptModule) {
         StringSetting stringSetting = StringSetting.builder(text2).defaultValue(text3, text4).build();
         scriptModule.getSettings().add(stringSetting);
         this.refreshClickGui();
      }
   }

   public Object get_setting(String text, String text2) {
      ModuleManager moduleManager = MoonClient.getInstance().getModuleManager();
      Module module = moduleManager.getByName(text);
      if (module == null) {
         return null;
      }

      Setting setting = module.getSetting(text2);
      return setting.getValue();
   }

   private void refreshClickGui() {
      ModuleManager moduleManager = MoonClient.getInstance().getModuleManager();
      ClickGUI clickGUI = moduleManager.getByClass(ClickGUI.class);
      Minecraft.getMinecraft().addScheduledTask(() -> {
         if (clickGUI.getClickGuiScreen() != null) {
            clickGUI.getClickGuiScreen().getScriptsPanel().CG();
         }
      });
   }
}
