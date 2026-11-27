import com.moon.scripting.api.enums.Facing;
import com.moon.scripting.api.types.Potion;
import com.moon.scripting.api.types.Vec3d;
import com.moon.scripting.api.types.Vec3i;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;
import org.luaj.vm2.lib.OneArgFunction;
import org.luaj.vm2.lib.ThreeArgFunction;
import org.luaj.vm2.lib.TwoArgFunction;
import org.luaj.vm2.lib.VarArgFunction;
import org.luaj.vm2.lib.ZeroArgFunction;
import org.luaj.vm2.lib.jse.CoerceJavaToLua;
import org.luaj.vm2.lib.jse.CoerceLuaToJava;

public class PlayerLibrary extends LuaLibrary {
   private final PlayerFunctionsLua LW = new PlayerFunctionsLua();

   public PlayerLibrary() {
      super("player");
   }

   @Override
   public void compose(LuaTable luaTable) {
      luaTable.set("jump", new ZeroArgFunction() {
         public LuaValue call() {
            PlayerLibrary.this.LW.jump();
            return LuaValue.NIL;
         }
      });
      luaTable.set("left_click", new ZeroArgFunction() {
         public LuaValue call() {
            PlayerLibrary.this.LW.left_click();
            return LuaValue.NIL;
         }
      });
      luaTable.set("right_click", new ZeroArgFunction() {
         public LuaValue call() {
            PlayerLibrary.this.LW.right_click();
            return LuaValue.NIL;
         }
      });
      luaTable.set("swing_item", new ZeroArgFunction() {
         public LuaValue call() {
            PlayerLibrary.this.LW.swing_item();
            return LuaValue.NIL;
         }
      });
      luaTable.set("use_item", new ZeroArgFunction() {
         public LuaValue call() {
            PlayerLibrary.this.LW.use_item();
            return LuaValue.NIL;
         }
      });
      luaTable.set("is_on_edge", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.is_on_edge());
         }
      });
      luaTable.set("get_input", new ZeroArgFunction() {
         public LuaValue call() {
            return CoerceJavaToLua.coerce(PlayerLibrary.this.LW.get_input());
         }
      });
      luaTable.set("get_yaw", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.get_yaw());
         }
      });
      luaTable.set("get_pitch", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.get_pitch());
         }
      });
      luaTable.set("get_prev_yaw", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.get_prev_yaw());
         }
      });
      luaTable.set("get_prev_pitch", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.get_prev_pitch());
         }
      });
      luaTable.set("get_motion_x", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.get_motion_x());
         }
      });
      luaTable.set("get_motion_y", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.get_motion_y());
         }
      });
      luaTable.set("get_motion_z", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.get_motion_z());
         }
      });
      luaTable.set("get_motion", new ZeroArgFunction() {
         public LuaValue call() {
            return CoerceJavaToLua.coerce(PlayerLibrary.this.LW.get_motion());
         }
      });
      luaTable.set("get_position_x", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.get_position_x());
         }
      });
      luaTable.set("get_position_y", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.get_position_y());
         }
      });
      luaTable.set("get_position_z", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.get_position_z());
         }
      });
      luaTable.set("get_prev_position_x", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.get_prev_position_x());
         }
      });
      luaTable.set("get_prev_position_y", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.get_prev_position_y());
         }
      });
      luaTable.set("get_prev_position_z", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.get_prev_position_z());
         }
      });
      luaTable.set("get_position", new ZeroArgFunction() {
         public LuaValue call() {
            return CoerceJavaToLua.coerce(PlayerLibrary.this.LW.get_position());
         }
      });
      luaTable.set("is_moving", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.is_moving());
         }
      });
      luaTable.set("is_on_ground", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.is_on_ground());
         }
      });
      luaTable.set("is_sprinting", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.is_sprinting());
         }
      });
      luaTable.set("is_using_item", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.is_using_item());
         }
      });
      luaTable.set("is_blocking", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.is_blocking());
         }
      });
      luaTable.set("is_in_water", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.is_in_water());
         }
      });
      luaTable.set("is_in_lava", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.is_in_lava());
         }
      });
      luaTable.set("is_burning", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.is_burning());
         }
      });
      luaTable.set("is_sneaking", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.is_sneaking());
         }
      });
      luaTable.set("is_in_cobweb", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.is_in_cobweb());
         }
      });
      luaTable.set("is_dead", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.is_dead());
         }
      });
      luaTable.set("is_riding", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.is_riding());
         }
      });
      luaTable.set("is_on_ladder", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.is_on_ladder());
         }
      });
      luaTable.set("collided_vertically", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.collided_vertically());
         }
      });
      luaTable.set("collided_horizontally", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.collided_horizontally());
         }
      });
      luaTable.set("get_ticks_existed", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.get_ticks_existed());
         }
      });
      luaTable.set("get_speed", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.get_speed());
         }
      });
      luaTable.set("get_base_move_speed", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.get_base_move_speed());
         }
      });
      luaTable.set("get_fall_distance", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.get_fall_distance());
         }
      });
      luaTable.set("get_health", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.get_health());
         }
      });
      luaTable.set("get_max_health", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.get_max_health());
         }
      });
      luaTable.set("get_absorption", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.get_absorption());
         }
      });
      luaTable.set("get_food_amount", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.get_food_amount());
         }
      });
      luaTable.set("get_hurt_time", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.get_hurt_time());
         }
      });
      luaTable.set("get_held_item_slot", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.get_held_item_slot());
         }
      });
      luaTable.set("get_name", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.get_name());
         }
      });
      luaTable.set("get_id", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaValue.valueOf(PlayerLibrary.this.LW.get_id());
         }
      });
      luaTable.set("get_facing", new ZeroArgFunction() {
         public LuaValue call() {
            return CoerceJavaToLua.coerce(PlayerLibrary.this.LW.get_facing());
         }
      });
      luaTable.set("get_mouse_over", new ZeroArgFunction() {
         public LuaValue call() {
            return LuaTypeTranslator.translate(PlayerLibrary.this.LW.get_mouse_over());
         }
      });
      luaTable.set("get_active_effects", new ZeroArgFunction() {
         public LuaValue call() {
            Potion[] potionArray = PlayerLibrary.this.LW.get_active_effects();
            LuaValue[] luaValueArray = new LuaValue[potionArray.length];

            for (int value = 0; value < potionArray.length; value++) {
               luaValueArray[value] = LuaTypeTranslator.translate(potionArray[value]);
            }

            return LuaValue.listOf(luaValueArray);
         }
      });
      luaTable.set(
         "has_effect",
         new OneArgFunction() {
            public LuaValue call(LuaValue luaValue) {
               LuaValue luaValue2 = luaValue.arg(1);
               return (LuaValue)(!luaValue2.isnil() && luaValue2.isnumber()
                  ? LuaValue.valueOf(PlayerLibrary.this.LW.has_effect(luaValue2.toint()))
                  : LuaValue.error("Expected type number at 0, got " + luaValue2.typename()));
            }
         }
      );
      luaTable.set(
         "get_effect",
         new OneArgFunction() {
            public LuaValue call(LuaValue luaValue) {
               LuaValue luaValue2 = luaValue.arg(1);
               return !luaValue2.isnil() && luaValue2.isnumber()
                  ? LuaTypeTranslator.translate(PlayerLibrary.this.LW.get_effect(luaValue2.toint()))
                  : LuaValue.error("Expected type number at 0, got " + luaValue2.typename());
            }
         }
      );
      luaTable.set("set_speed", new TwoArgFunction() {
         public LuaValue call(LuaValue luaValue, LuaValue luaValue2) {
            LuaValue luaValue3 = luaValue2.arg(1);
            if (!luaValue3.isnil() && luaValue3.isnumber()) {
               PlayerLibrary.this.LW.set_speed(luaValue.checktable(), luaValue3.todouble());
               return LuaValue.NIL;
            } else {
               return LuaValue.error("Expected type number at 0, got " + luaValue3.typename());
            }
         }
      });
      luaTable.set("set_motion_speed", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            LuaValue luaValue2 = luaValue.arg(1);
            if (!luaValue2.isnil() && luaValue2.isnumber()) {
               PlayerLibrary.this.LW.set_motion_speed(luaValue2.todouble());
               return LuaValue.NIL;
            } else {
               return LuaValue.error("Expected type number at 0, got " + luaValue2.typename());
            }
         }
      });
      luaTable.set(
         "place_block",
         new VarArgFunction() {
            public Varargs invoke(Varargs varargs) {
               LuaValue luaValue = varargs.arg(1);
               LuaValue luaValue2 = varargs.arg(2);
               LuaValue luaValue3 = varargs.arg(3);
               LuaValue luaValue4 = varargs.arg(4);
               if (luaValue.isnil() || !luaValue.isnumber()) {
                  return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
               } else if (luaValue2.isnil() || !luaValue2.isuserdata(Vec3i.class)) {
                  return LuaValue.error("Expected type vec3i at 1, got " + luaValue2.typename());
               } else if (luaValue3.isnil() || !luaValue3.isuserdata(Vec3d.class)) {
                  return LuaValue.error("Expected type vec3d at 2, got " + luaValue3.typename());
               } else {
                  return (Varargs)(!luaValue4.isnil() && luaValue4.isuserdata(Facing.class)
                     ? LuaValue.valueOf(
                        PlayerLibrary.this.LW
                           .place_block(
                              luaValue.toint(), (Vec3i)luaValue2.touserdata(Vec3i.class), (Vec3d)luaValue3.touserdata(Vec3d.class), (Facing)luaValue4.touserdata(Facing.class)
                           )
                     )
                     : LuaValue.error("Expected type facing at 3, got " + luaValue4.typename()));
               }
            }
         }
      );
      luaTable.set(
         "ray_cast",
         new ThreeArgFunction() {
            public LuaValue call(LuaValue luaValue, LuaValue luaValue2, LuaValue luaValue3) {
               LuaValue luaValue4 = luaValue.arg(1);
               LuaValue luaValue5 = luaValue2.arg(1);
               LuaValue luaValue6 = luaValue3.arg(1);
               if (luaValue4.isnil() || !luaValue4.isnumber()) {
                  return LuaValue.error("Expected type number at 0, got " + luaValue4.typename());
               } else if (luaValue5.isnil() || !luaValue5.isnumber()) {
                  return LuaValue.error("Expected type number at 1, got " + luaValue5.typename());
               } else {
                  return !luaValue6.isnil() && luaValue6.isnumber()
                     ? LuaTypeTranslator.translate(PlayerLibrary.this.LW.ray_cast(luaValue4.tofloat(), luaValue5.tofloat(), luaValue6.tofloat()))
                     : LuaValue.error("Expected type number at 2, got " + luaValue6.typename());
               }
            }
         }
      );
      luaTable.set("set_yaw", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            LuaValue luaValue2 = luaValue.arg(1);
            if (!luaValue2.isnil() && luaValue2.isnumber()) {
               PlayerLibrary.this.LW.set_yaw(luaValue2.tofloat());
               return LuaValue.NIL;
            } else {
               return LuaValue.error("Expected type number at 0, got " + luaValue2.typename());
            }
         }
      });
      luaTable.set("set_pitch", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            LuaValue luaValue2 = luaValue.arg(1);
            if (!luaValue2.isnil() && luaValue2.isnumber()) {
               PlayerLibrary.this.LW.set_pitch(luaValue2.tofloat());
               return LuaValue.NIL;
            } else {
               return LuaValue.error("Expected type number at 0, got " + luaValue2.typename());
            }
         }
      });
      luaTable.set("set_held_item", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            LuaValue luaValue2 = luaValue.arg(1);
            if (!luaValue2.isnil() && luaValue2.isnumber()) {
               PlayerLibrary.this.LW.set_held_item(luaValue2.toint());
               return LuaValue.NIL;
            } else {
               return LuaValue.error("Expected type number at 0, got " + luaValue2.typename());
            }
         }
      });
      luaTable.set("set_sprinting", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            LuaValue luaValue2 = luaValue.arg(1);
            if (!luaValue2.isnil() && luaValue2.isboolean()) {
               PlayerLibrary.this.LW.set_sprinting(luaValue2.toboolean());
               return LuaValue.NIL;
            } else {
               return LuaValue.error("Expected type boolean at 0, got " + luaValue2.typename());
            }
         }
      });
      luaTable.set("set_motion_x", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            LuaValue luaValue2 = luaValue.arg(1);
            if (!luaValue2.isnil() && luaValue2.isnumber()) {
               PlayerLibrary.this.LW.set_motion_x(luaValue2.todouble());
               return LuaValue.NIL;
            } else {
               return LuaValue.error("Expected type number at 0, got " + luaValue2.typename());
            }
         }
      });
      luaTable.set("set_motion_y", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            LuaValue luaValue2 = luaValue.arg(1);
            if (!luaValue2.isnil() && luaValue2.isnumber()) {
               PlayerLibrary.this.LW.set_motion_y(luaValue2.todouble());
               return LuaValue.NIL;
            } else {
               return LuaValue.error("Expected type number at 0, got " + luaValue2.typename());
            }
         }
      });
      luaTable.set("set_motion_z", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            LuaValue luaValue2 = luaValue.arg(1);
            if (!luaValue2.isnil() && luaValue2.isnumber()) {
               PlayerLibrary.this.LW.set_motion_z(luaValue2.todouble());
               return LuaValue.NIL;
            } else {
               return LuaValue.error("Expected type number at 0, got " + luaValue2.typename());
            }
         }
      });
      luaTable.set("set_motion", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            LuaValue luaValue2 = luaValue.arg(1);
            if (!luaValue2.isnil() && luaValue2.isuserdata(Vec3d.class)) {
               PlayerLibrary.this.LW.set_motion((Vec3d)luaValue2.touserdata(Vec3d.class));
               return LuaValue.NIL;
            } else {
               return LuaValue.error("Expected type table at 0, got " + luaValue2.typename());
            }
         }
      });
      luaTable.set("set_position", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            LuaValue luaValue2 = luaValue.arg(1);
            if (!luaValue2.isnil() && luaValue2.isuserdata(Vec3d.class)) {
               PlayerLibrary.this.LW.set_position((Vec3d)luaValue2.touserdata(Vec3d.class));
               return LuaValue.NIL;
            } else {
               return LuaValue.error("Expected type table at 0, got " + luaValue2.typename());
            }
         }
      });
      luaTable.set("set_position_and_update", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            LuaValue luaValue2 = luaValue.arg(1);
            if (!luaValue2.isnil() && luaValue2.isuserdata(Vec3d.class)) {
               PlayerLibrary.this.LW.set_position_and_update((Vec3d)luaValue2.touserdata(Vec3d.class));
               return LuaValue.NIL;
            } else {
               return LuaValue.error("Expected type table at 0, got " + luaValue2.typename());
            }
         }
      });
      luaTable.set("set_sneaking", new OneArgFunction() {
         public LuaValue call(LuaValue luaValue) {
            LuaValue luaValue2 = luaValue.arg(1);
            if (!luaValue2.isboolean()) {
               return LuaValue.error("Expected type boolean at 0, got " + luaValue2.typename());
            }

            PlayerLibrary.this.LW.set_sneaking(luaValue2.toboolean());
            return LuaValue.NIL;
         }
      });
      luaTable.set("send_packet", new VarArgFunction() {
         public Varargs invoke(Varargs varargs) {
            LuaValue luaValue = varargs.arg(1);
            LuaTable luaTable = varargs.arg(2).checktable();
            if (luaValue.isnil() || !luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            } else if (!luaTable.isnil() && luaTable.istable()) {
               Object[] objectArray = (Object[])CoerceLuaToJava.coerce(luaTable, Object[].class);
               PlayerLibrary.this.LW.send_packet(luaValue.toint(), objectArray);
               return LuaValue.NIL;
            } else {
               return LuaValue.error("Expected type table at 1, got " + luaTable.typename());
            }
         }
      });
      luaTable.set("send_packet_no_event", new VarArgFunction() {
         public Varargs invoke(Varargs varargs) {
            LuaValue luaValue = varargs.arg(1);
            LuaTable luaTable = varargs.arg(2).checktable();
            if (luaValue.isnil() || !luaValue.isnumber()) {
               return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
            } else if (!luaTable.isnil() && luaTable.istable()) {
               Object[] objectArray = (Object[])CoerceLuaToJava.coerce(luaTable, Object[].class);
               PlayerLibrary.this.LW.send_packet_no_event(luaValue.toint(), objectArray);
               return LuaValue.NIL;
            } else {
               return LuaValue.error("Expected type table at 1, got " + luaTable.typename());
            }
         }
      });
      luaTable.set(
         "distance_to",
         new ThreeArgFunction() {
            public LuaValue call(LuaValue luaValue, LuaValue luaValue2, LuaValue luaValue3) {
               if (luaValue.isnil() || !luaValue.isnumber()) {
                  return LuaValue.error("Expected type number at 0, got " + luaValue.typename());
               } else if (luaValue2.isnil() || !luaValue2.isnumber()) {
                  return LuaValue.error("Expected type number at 1, got " + luaValue2.typename());
               } else {
                  return (LuaValue)(!luaValue3.isnil() && luaValue3.isnumber()
                     ? LuaValue.valueOf(PlayerLibrary.this.LW.distance_to(luaValue.tofloat(), luaValue2.tofloat(), luaValue3.tofloat()))
                     : LuaValue.error("Expected type number at 2, got " + luaValue3.typename()));
               }
            }
         }
      );
      luaTable.set(
         "distance_to_vec",
         new OneArgFunction() {
            public LuaValue call(LuaValue luaValue) {
               LuaValue luaValue2 = luaValue.arg(1);
               return (LuaValue)(!luaValue2.isnil() && luaValue2.isuserdata(Vec3d.class)
                  ? LuaValue.valueOf(PlayerLibrary.this.LW.distance_to_vec((Vec3d)luaValue2.touserdata(Vec3d.class)))
                  : LuaValue.error("Expected type table at 0, got " + luaValue2.typename()));
            }
         }
      );
      luaTable.set(
         "distance_to_entity",
         new OneArgFunction() {
            public LuaValue call(LuaValue luaValue) {
               return (LuaValue)(!luaValue.isnil() && luaValue.isnumber()
                  ? LuaValue.valueOf(PlayerLibrary.this.LW.distance_to_entity(luaValue.toint()))
                  : LuaValue.error("Expected type number at 0, got " + luaValue.typename()));
            }
         }
      );
      luaTable.set(
         "rotations_to",
         new OneArgFunction() {
            public LuaValue call(LuaValue luaValue) {
               return !luaValue.isnil() && luaValue.isuserdata(Vec3d.class)
                  ? CoerceJavaToLua.coerce(PlayerLibrary.this.LW.rotations_to((Vec3d)luaValue.touserdata(Vec3d.class)))
                  : LuaValue.error("Expected type table at 0, got " + luaValue.typename());
            }
         }
      );
   }
}
