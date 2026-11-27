import com.moon.scripting.api.types.Potion;
import com.moon.scripting.api.types.Vec3d;
import java.util.Arrays;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.lib.OneArgFunction;
import org.luaj.vm2.lib.ThreeArgFunction;
import org.luaj.vm2.lib.TwoArgFunction;
import org.luaj.vm2.lib.ZeroArgFunction;
import org.luaj.vm2.lib.jse.CoerceJavaToLua;

public class WorldLibrary extends LuaLibrary {
   private final WorldFunctionsLua NC = new WorldFunctionsLua();

   public WorldLibrary() {
      super("world");
   }

   @Override
   public void compose(LuaTable luaTable) {
      luaTable.set("remove", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            WorldLibrary.this.NC.remove(value);
            return LuaValue.NIL;
         }
      });
      luaTable.set("get_block_at", new ThreeArgFunction() {
         public LuaValue call(LuaValue luaValue, LuaValue luaValue2, LuaValue luaValue3) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            if (!luaValue2.isnumber()) {
               return LuaValue.error("Expected type number at 1, got " + luaValue2.typename());
            }

            if (!luaValue3.isnumber()) {
               return LuaValue.error("Expected type number at 2, got " + luaValue3.typename());
            }

            double doubleValue = luaValue.todouble();
            double doubleValue2 = luaValue2.todouble();
            double doubleValue3 = luaValue3.todouble();
            return LuaTypeTranslator.translate(WorldLibrary.this.NC.get_block_at(doubleValue, doubleValue2, doubleValue3));
         }
      });
      luaTable.set("get_block_at_vec", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isuserdata(Vec3d.class)) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            Vec3d vec3d = (Vec3d)luaValue.touserdata(Vec3d.class);
            return LuaTypeTranslator.translate(WorldLibrary.this.NC.get_block_at_vec(vec3d));
         }
      });
      luaTable.set("get_entities", new ZeroArgFunction() {
         public LuaValue call() {
            int[] valueArray = WorldLibrary.this.NC.get_entities();
            LuaValue[] luaValueArray = Arrays.stream(valueArray).mapToObj(LuaValue::valueOf).toArray(LuaValue[]::new);
            return LuaValue.listOf(luaValueArray);
         }
      });
      luaTable.set("get_players", new ZeroArgFunction() {
         public LuaValue call() {
            int[] valueArray = WorldLibrary.this.NC.get_players();
            LuaValue[] luaValueArray = Arrays.stream(valueArray).mapToObj(LuaValue::valueOf).toArray(LuaValue[]::new);
            return LuaValue.listOf(luaValueArray);
         }
      });
      luaTable.set("get_name", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.get_name(value));
         }
      });
      luaTable.set("get_display_name", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.get_display_name(value));
         }
      });
      luaTable.set("get_hurt_time", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.get_hurt_time(value));
         }
      });
      luaTable.set("get_hurt_resistant_time", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.get_hurt_resistant_time(value));
         }
      });
      luaTable.set("get_health", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.get_health(value));
         }
      });
      luaTable.set("get_max_health", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.get_max_health(value));
         }
      });
      luaTable.set("is_sprinting", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.is_sprinting(value));
         }
      });
      luaTable.set("is_sneaking", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.is_sneaking(value));
         }
      });
      luaTable.set("is_invisible", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.is_invisible(value));
         }
      });
      luaTable.set("is_burning", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.is_burning(value));
         }
      });
      luaTable.set("is_riding", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.is_riding(value));
         }
      });
      luaTable.set("get_facing", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return CoerceJavaToLua.coerce(WorldLibrary.this.NC.get_facing(value));
         }
      });
      luaTable.set("get_yaw", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.get_yaw(value));
         }
      });
      luaTable.set("get_pitch", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.get_pitch(value));
         }
      });
      luaTable.set("get_ticks_existed", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.get_ticks_existed(value));
         }
      });
      luaTable.set("is_player", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.is_player(value));
         }
      });
      luaTable.set("is_bot", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.is_bot(value));
         }
      });
      luaTable.set("is_target", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.is_target(value));
         }
      });
      luaTable.set("is_friend", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.is_friend(value));
         }
      });
      luaTable.set("held_item", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.held_item(value));
         }
      });
      luaTable.set("get_width", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.get_width(value));
         }
      });
      luaTable.set("get_height", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.get_height(value));
         }
      });
      luaTable.set("get_position_x", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.get_position_x(value));
         }
      });
      luaTable.set("get_position_y", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.get_position_y(value));
         }
      });
      luaTable.set("get_position_z", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.get_position_z(value));
         }
      });
      luaTable.set("get_position", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return CoerceJavaToLua.coerce(WorldLibrary.this.NC.get_position(value));
         }
      });
      luaTable.set("get_prev_position_x", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.get_prev_position_x(value));
         }
      });
      luaTable.set("get_prev_position_y", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.get_prev_position_y(value));
         }
      });
      luaTable.set("get_prev_position_z", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.get_prev_position_z(value));
         }
      });
      luaTable.set("get_prev_position", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            return CoerceJavaToLua.coerce(WorldLibrary.this.NC.get_prev_position(value));
         }
      });
      luaTable.set("get_active_effects", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            if (!luaValue.istable()) {
               return LuaValue.error("Expected type table at 0, got " + luaValue.typename());
            }

            int value = luaValue.toint();
            Potion[] potionArray = WorldLibrary.this.NC.get_active_effects(value);
            LuaValue[] luaValueArray = new LuaValue[potionArray.length];

            for (int value2 = 0; value2 < potionArray.length; value2++) {
               luaValueArray[value2] = LuaTypeTranslator.translate(potionArray[value2]);
            }

            return LuaTable.listOf(luaValueArray);
         }
      });
      luaTable.set("has_effect", new TwoArgFunction() {
         public LuaValue call(LuaValue luaValue, LuaValue luaValue2) {
            if (!luaValue.istable()) {
               return LuaValue.error("Expected type table at 0, got " + luaValue.typename());
            }

            if (!luaValue2.isnumber()) {
               return LuaValue.error("Expected type number at 1, got " + luaValue2.typename());
            }

            int value = luaValue.toint();
            int value2 = luaValue2.toint();
            return LuaValue.valueOf(WorldLibrary.this.NC.has_effect(value, value2));
         }
      });
      luaTable.set("get_effect", new TwoArgFunction() {
         public LuaValue call(LuaValue luaValue, LuaValue luaValue2) {
            if (!luaValue.istable()) {
               return LuaValue.error("Expected type table at 0, got " + luaValue.typename());
            }

            if (!luaValue2.isnumber()) {
               return LuaValue.error("Expected type number at 1, got " + luaValue2.typename());
            }

            int value = luaValue.toint();
            int value2 = luaValue2.toint();
            return LuaTypeTranslator.translate(WorldLibrary.this.NC.get_effect(value, value2));
         }
      });
      luaTable.set("get_biome", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(WorldLibrary.this.NC.get_biome());
         }
      });
   }
}
