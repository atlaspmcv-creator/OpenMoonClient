import com.moon.scripting.api.enums.ClientStatusActions;
import com.moon.scripting.api.enums.DiggingActions;
import com.moon.scripting.api.enums.EntityAction;
import com.moon.scripting.api.enums.Facing;
import com.moon.scripting.api.enums.HitType;
import com.moon.scripting.api.enums.InteractActions;
import com.moon.scripting.api.functions.PlayerFunctions;
import com.moon.scripting.api.types.Potion;
import com.moon.scripting.api.types.RayCastResult;
import com.moon.scripting.api.types.Vec2f;
import com.moon.scripting.api.types.Vec3d;
import com.moon.scripting.api.types.Vec3i;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C0FPacketConfirmTransaction;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.luaj.vm2.LuaTable;

public class PlayerFunctionsLua implements PlayerFunctions {
   private static final Minecraft minecraft = Minecraft.getMinecraft();

   public void jump() {
      if (minecraft.thePlayer != null) {
         minecraft.thePlayer.jump();
      }
   }

   public void left_click() {
      if (minecraft.thePlayer != null) {
         int value = minecraft.gameSettings.keyBindAttack.getKeyCode();
         KeyBinding.setKeyBindState(value, true);
         KeyBinding.onTick(value);
         KeyBinding.setKeyBindState(value, false);
         KeyBinding.onTick(value);
      }
   }

   public void right_click() {
      if (minecraft.thePlayer != null) {
         int value = minecraft.gameSettings.keyBindUseItem.getKeyCode();
         KeyBinding.setKeyBindState(value, true);
         KeyBinding.setKeyBindState(value, false);
         KeyBinding.onTick(value);
      }
   }

   public void swing_item() {
      if (minecraft.thePlayer != null) {
         minecraft.thePlayer.swingItem();
      }
   }

   public void use_item() {
      if (minecraft.thePlayer != null) {
         ItemStack stack = minecraft.thePlayer.inventory.getCurrentItem();
         if (stack != null && minecraft.playerController.sendUseItem(minecraft.thePlayer, minecraft.theWorld, stack)) {
            minecraft.entityRenderer.itemRenderer.resetEquippedProgress2();
         }
      }
   }

   public boolean is_on_edge() {
      if (minecraft.thePlayer == null) {
         return false;
      }

      if (!minecraft.thePlayer.onGround) {
         return false;
      }

      BlockPos pos = new BlockPos(minecraft.thePlayer.posX, minecraft.thePlayer.posY - 0.5, minecraft.thePlayer.posZ);
      return minecraft.theWorld.ar(pos);
   }

   public Vec2f get_input() {
      return minecraft.thePlayer == null ? null : new Vec2f(minecraft.thePlayer.moveForward, minecraft.thePlayer.moveStrafing);
   }

   public float get_yaw() {
      return minecraft.thePlayer == null ? 0.0F : minecraft.thePlayer.rotationYaw;
   }

   public float get_pitch() {
      return minecraft.thePlayer == null ? 0.0F : minecraft.thePlayer.rotationPitch;
   }

   public float get_prev_yaw() {
      return minecraft.thePlayer == null ? 0.0F : minecraft.thePlayer.prevRotationYaw;
   }

   public float get_prev_pitch() {
      return minecraft.thePlayer == null ? 0.0F : minecraft.thePlayer.prevRotationPitch;
   }

   public double get_motion_x() {
      return minecraft.thePlayer == null ? 0.0 : minecraft.thePlayer.motionX;
   }

   public double get_motion_y() {
      return minecraft.thePlayer == null ? 0.0 : minecraft.thePlayer.motionY;
   }

   public double get_motion_z() {
      return minecraft.thePlayer == null ? 0.0 : minecraft.thePlayer.motionZ;
   }

   public Vec3d get_motion() {
      return minecraft.thePlayer == null ? null : new Vec3d(minecraft.thePlayer.motionX, minecraft.thePlayer.motionY, minecraft.thePlayer.motionZ);
   }

   public double get_position_x() {
      return minecraft.thePlayer == null ? 0.0 : minecraft.thePlayer.posX;
   }

   public double get_position_y() {
      return minecraft.thePlayer == null ? 0.0 : minecraft.thePlayer.posY;
   }

   public double get_position_z() {
      return minecraft.thePlayer == null ? 0.0 : minecraft.thePlayer.posZ;
   }

   public Vec3d get_position() {
      return minecraft.thePlayer == null ? null : new Vec3d(minecraft.thePlayer.posX, minecraft.thePlayer.posY, minecraft.thePlayer.posZ);
   }

   public double get_prev_position_x() {
      return minecraft.thePlayer == null ? 0.0 : minecraft.thePlayer.prevPosX;
   }

   public double get_prev_position_y() {
      return minecraft.thePlayer == null ? 0.0 : minecraft.thePlayer.prevPosY;
   }

   public double get_prev_position_z() {
      return minecraft.thePlayer == null ? 0.0 : minecraft.thePlayer.prevPosZ;
   }

   public Vec3d get_prev_position() {
      return minecraft.thePlayer == null ? null : new Vec3d(minecraft.thePlayer.prevPosX, minecraft.thePlayer.prevPosY, minecraft.thePlayer.prevPosZ);
   }

   public boolean is_moving() {
      return minecraft.thePlayer == null ? false : minecraft.thePlayer.Lx();
   }

   public boolean is_on_ground() {
      return minecraft.thePlayer == null ? false : minecraft.thePlayer.onGround;
   }

   public boolean is_sprinting() {
      return minecraft.thePlayer == null ? false : minecraft.thePlayer.isSprinting();
   }

   public boolean is_using_item() {
      return minecraft.thePlayer == null ? false : minecraft.thePlayer.isUsingItem();
   }

   public boolean is_blocking() {
      return minecraft.thePlayer == null ? false : minecraft.thePlayer.isUsingItem();
   }

   public boolean is_in_water() {
      return minecraft.thePlayer == null ? false : minecraft.thePlayer.isInWater();
   }

   public boolean is_in_lava() {
      return minecraft.thePlayer == null ? false : minecraft.thePlayer.isInLava();
   }

   public boolean is_burning() {
      return minecraft.thePlayer == null ? false : minecraft.thePlayer.isBurning();
   }

   public boolean is_sneaking() {
      return minecraft.thePlayer == null ? false : minecraft.thePlayer.isSneaking();
   }

   public boolean is_in_cobweb() {
      return minecraft.thePlayer == null ? false : minecraft.thePlayer.acv();
   }

   public boolean is_dead() {
      return minecraft.thePlayer == null ? false : minecraft.thePlayer.isDead;
   }

   public boolean is_riding() {
      return minecraft.thePlayer == null ? false : minecraft.thePlayer.isRiding();
   }

   public boolean is_on_ladder() {
      return minecraft.thePlayer == null ? false : minecraft.thePlayer.isOnLadder();
   }

   public boolean collided_vertically() {
      return minecraft.thePlayer == null ? false : minecraft.thePlayer.isCollidedVertically;
   }

   public boolean collided_horizontally() {
      return minecraft.thePlayer == null ? false : minecraft.thePlayer.isCollidedHorizontally;
   }

   public int get_ticks_existed() {
      return minecraft.thePlayer == null ? 0 : minecraft.thePlayer.ticksExisted;
   }

   public double get_speed() {
      return minecraft.thePlayer == null ? 0.0 : MoveUtils.getHorizontalSpeed();
   }

   public double get_base_move_speed() {
      return minecraft.thePlayer == null ? 0.0 : MoveUtils.getBaseSpeed();
   }

   public double get_fall_distance() {
      return minecraft.thePlayer == null ? 0.0 : minecraft.thePlayer.fallDistance;
   }

   public double get_health() {
      return minecraft.thePlayer == null ? 0.0 : minecraft.thePlayer.getHealth();
   }

   public double get_max_health() {
      return minecraft.thePlayer == null ? 0.0 : minecraft.thePlayer.getMaxHealth();
   }

   public double get_absorption() {
      return minecraft.thePlayer == null ? 0.0 : minecraft.thePlayer.getAbsorptionAmount();
   }

   public double get_food_amount() {
      return minecraft.thePlayer == null ? 0.0 : minecraft.thePlayer.getFoodStats().getFoodLevel();
   }

   public int get_hurt_time() {
      return minecraft.thePlayer == null ? 0 : minecraft.thePlayer.hurtTime;
   }

   public int get_held_item_slot() {
      return minecraft.thePlayer == null ? 0 : minecraft.thePlayer.inventory.currentItem;
   }

   public String get_name() {
      return minecraft.thePlayer == null ? null : minecraft.thePlayer.getName();
   }

   public int get_id() {
      return minecraft.thePlayer == null ? 0 : minecraft.thePlayer.getEntityId();
   }

   public Facing get_facing() {
      return minecraft.thePlayer == null ? Facing.UP : Facing.values()[minecraft.thePlayer.getHorizontalFacing().ordinal()];
   }

   public RayCastResult get_mouse_over() {
      MovingObjectPosition movingObjectPosition = minecraft.objectMouseOver;
      if (movingObjectPosition == null) {
         return null;
      }

      BlockPos pos = movingObjectPosition.getBlockPos();
      Vec3 vec = movingObjectPosition.hitVec;
      if (pos == null) {
         pos = new BlockPos(0, 0, 0);
      }

      if (vec == null) {
         vec = new Vec3(0.0, 0.0, 0.0);
      }

      return new RayCastResult(
         HitType.values()[movingObjectPosition.typeOfHit == null ? 0 : movingObjectPosition.typeOfHit.ordinal()],
         Facing.values()[movingObjectPosition.sideHit == null ? 0 : movingObjectPosition.sideHit.ordinal()],
         new Vec3i(pos.getX(), pos.getY(), pos.getZ()),
         new Vec3d(vec.xCoord, vec.yCoord, vec.zCoord),
         movingObjectPosition.entityHit == null ? 0 : movingObjectPosition.entityHit.getEntityId()
      );
   }

   public Potion[] get_active_effects() {
      if (minecraft.thePlayer == null) {
         return new Potion[0];
      }

      Map map = minecraft.thePlayer.aer();
      Potion[] potionArray = new Potion[map.size()];
      int value = 0;

      for (Integer integerValue : (Iterable<Integer>)map.keySet()) {
         potionArray[value] = this.get_effect(integerValue);
         value++;
      }

      return potionArray;
   }

   public boolean has_effect(int value) {
      return minecraft.thePlayer == null ? false : minecraft.thePlayer.aer().get(value) != null;
   }

   public Potion get_effect(int value) {
      if (minecraft.thePlayer == null) {
         return null;
      }

      PotionEffect potionEffect = minecraft.thePlayer.aer().get(value);
      if (potionEffect == null) {
         return null;
      }

      net.minecraft.potion.Potion potion = net.minecraft.potion.Potion.potionTypes[potionEffect.getPotionID()];
      Potion potion2 = new Potion();
      potion2.id = potionEffect.getPotionID();
      potion2.amplifier = potionEffect.getAmplifier();
      potion2.duration = potionEffect.getDuration();
      potion2.color = potion.getLiquidColor();
      potion2.name = potion.getName();
      potion2.bad_effect = potion.isBadEffect();
      return potion2;
   }

   public void set_speed(LuaTable luaTable, double doubleValue) {
      if (minecraft.thePlayer != null) {
         float floatValue = MoveUtils.getMovementYaw();
         luaTable.set("ClientboundLocationPacket", -Math.sin(floatValue) * doubleValue);
         luaTable.set("ServerboundPartyInfoPacket", Math.cos(floatValue) * doubleValue);
      }
   }

   public void set_motion_speed(double doubleValue) {
      if (minecraft.thePlayer != null) {
         MoveUtils.setSpeed(doubleValue);
      }
   }

   public boolean place_block(int value, Vec3i vec3i, Vec3d vec3d, Facing facing) {
      return minecraft.thePlayer == null
         ? false
         : minecraft.playerController
            .onPlayerRightClick(
               minecraft.thePlayer,
               minecraft.theWorld,
               minecraft.thePlayer.inventory.getStackInSlot(value),
               new BlockPos(vec3i.x, vec3i.y, vec3d.z),
               EnumFacing.values()[facing.ordinal()],
               new Vec3(vec3d.x, vec3d.y, vec3d.z)
            );
   }

   public RayCastResult ray_cast(float floatValue, float floatValue2, float floatValue3) {
      if (minecraft.thePlayer == null) {
         return null;
      }

      MovingObjectPosition movingObjectPosition = RayTraceUtils.rayTraceFromEyes(floatValue, floatValue2, floatValue3, 1.0F);
      if (movingObjectPosition == null) {
         return null;
      }

      BlockPos pos = movingObjectPosition.getBlockPos();
      Vec3 vec = movingObjectPosition.hitVec;
      if (pos == null) {
         pos = new BlockPos(0, 0, 0);
      }

      if (vec == null) {
         vec = new Vec3(0.0, 0.0, 0.0);
      }

      return new RayCastResult(
         HitType.values()[movingObjectPosition.typeOfHit == null ? 0 : movingObjectPosition.typeOfHit.ordinal()],
         Facing.values()[movingObjectPosition.sideHit == null ? 0 : movingObjectPosition.sideHit.ordinal()],
         new Vec3i(pos.getX(), pos.getY(), pos.getZ()),
         new Vec3d(vec.xCoord, vec.yCoord, vec.zCoord),
         movingObjectPosition.entityHit == null ? 0 : movingObjectPosition.entityHit.getEntityId()
      );
   }

   public void set_yaw(float floatValue) {
      if (minecraft.thePlayer != null) {
         minecraft.thePlayer.rotationYaw = floatValue;
      }
   }

   public void set_pitch(float floatValue) {
      if (minecraft.thePlayer != null) {
         minecraft.thePlayer.rotationPitch = floatValue;
      }
   }

   public void set_held_item(int value) {
      if (minecraft.thePlayer != null) {
         minecraft.thePlayer.inventory.currentItem = value;
         minecraft.playerController.syncCurrentPlayItem();
      }
   }

   public void set_sprinting(boolean flag) {
      if (minecraft.thePlayer != null) {
         minecraft.thePlayer.setSprinting(flag);
      }
   }

   public void set_motion_x(double doubleValue) {
      if (minecraft.thePlayer != null) {
         minecraft.thePlayer.motionX = doubleValue;
      }
   }

   public void set_motion_y(double doubleValue) {
      if (minecraft.thePlayer != null) {
         minecraft.thePlayer.motionY = doubleValue;
      }
   }

   public void set_motion_z(double doubleValue) {
      if (minecraft.thePlayer != null) {
         minecraft.thePlayer.motionZ = doubleValue;
      }
   }

   public void set_motion(Vec3d vec3d) {
      if (minecraft.thePlayer != null) {
         minecraft.thePlayer.motionX = vec3d.x;
         minecraft.thePlayer.motionY = vec3d.y;
         minecraft.thePlayer.motionZ = vec3d.z;
      }
   }

   public void set_position(Vec3d vec3d) {
      if (minecraft.thePlayer != null) {
         minecraft.thePlayer.setPosition(vec3d.x, vec3d.y, vec3d.z);
      }
   }

   public void set_position_and_update(Vec3d vec3d) {
      if (minecraft.thePlayer != null) {
         minecraft.thePlayer.setPositionAndUpdate(vec3d.x, vec3d.y, vec3d.z);
      }
   }

   public void set_sneaking(boolean flag) {
      if (minecraft.currentScreen == null) {
         int value = minecraft.gameSettings.keyBindSneak.getKeyCode();
         KeyBinding.setKeyBindState(value, flag);
      }
   }

   public void send_packet(int value, Object... objectArray) {
      switch (value) {
         case 0:
            if (objectArray.length == 1) {
               int value2 = NumberUtils.toInteger(objectArray[0]);
               minecraft.thePlayer.sendQueue.addToSendQueue(new C00PacketKeepAlive(value2));
            } else {
               this.reportInvalidParameterCount(objectArray.length, 1);
            }
         case 1:
         case 12:
         case 14:
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:
         default:
            break;
         case 2:
            if (objectArray.length == 2) {
               int value3 = NumberUtils.toInteger(objectArray[0]);
               Object object = objectArray[1];
               if (object instanceof InteractActions interactActions) {
                  C02PacketUseEntity.Action action = C02PacketUseEntity.Action.values()[interactActions.ordinal()];
                  minecraft.thePlayer.sendQueue.addToSendQueue(new C02PacketUseEntity(value3, action));
               } else if (object instanceof Vec3d vec3d) {
                  minecraft.thePlayer.sendQueue.addToSendQueue(new C02PacketUseEntity(value3, new Vec3(vec3d.x, vec3d.y, vec3d.z)));
               }
            } else {
               this.reportInvalidParameterCount(objectArray.length, 2);
            }
            break;
         case 3:
            if (objectArray.length == 1) {
               boolean flag = (Boolean)objectArray[0];
               minecraft.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer(flag));
            } else {
               this.reportInvalidParameterCount(objectArray.length, 1);
            }
            break;
         case 4:
            if (objectArray.length == 4) {
               double doubleValue = NumberUtils.toDouble(objectArray[0]);
               double doubleValue2 = NumberUtils.toDouble(objectArray[1]);
               double doubleValue3 = NumberUtils.toDouble(objectArray[2]);
               boolean flag2 = (Boolean)objectArray[3];
               minecraft.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(doubleValue, doubleValue2, doubleValue3, flag2));
            } else {
               this.reportInvalidParameterCount(objectArray.length, 4);
            }
            break;
         case 5:
            if (objectArray.length == 3) {
               float floatValue = NumberUtils.toFloat(objectArray[0]);
               float floatValue2 = NumberUtils.toFloat(objectArray[1]);
               boolean flag3 = (Boolean)objectArray[2];
               minecraft.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer.C05PacketPlayerLook(floatValue, floatValue2, flag3));
            } else {
               this.reportInvalidParameterCount(objectArray.length, 3);
            }
            break;
         case 6:
            if (objectArray.length == 6) {
               double doubleValue4 = NumberUtils.toDouble(objectArray[0]);
               double doubleValue5 = NumberUtils.toDouble(objectArray[1]);
               double doubleValue6 = NumberUtils.toDouble(objectArray[2]);
               float floatValue3 = NumberUtils.toFloat(objectArray[3]);
               float floatValue4 = NumberUtils.toFloat(objectArray[4]);
               boolean flag4 = (Boolean)objectArray[5];
               minecraft.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer.C06PacketPlayerPosLook(doubleValue4, doubleValue5, doubleValue6, floatValue3, floatValue4, flag4));
            } else {
               this.reportInvalidParameterCount(objectArray.length, 6);
            }
            break;
         case 7:
            if (objectArray.length == 3) {
               DiggingActions diggingActions = (DiggingActions)objectArray[0];
               Vec3i vec3i = (Vec3i)objectArray[1];
               Facing facing = (Facing)objectArray[2];
               minecraft.thePlayer
                  .sendQueue
                  .addToSendQueue(
                     new C07PacketPlayerDigging(
                        C07PacketPlayerDigging.Action.values()[diggingActions.ordinal()], new BlockPos(vec3i.x, vec3i.y, vec3i.z), EnumFacing.values()[facing.ordinal()]
                     )
                  );
            } else {
               this.reportInvalidParameterCount(objectArray.length, 3);
            }
            break;
         case 8:
            if (objectArray.length == 6) {
               Vec3i vec3i2 = (Vec3i)objectArray[0];
               int value4 = NumberUtils.toInteger(objectArray[1]);
               int value5 = NumberUtils.toInteger(objectArray[2]);
               float floatValue5 = NumberUtils.toFloat(objectArray[3]);
               float floatValue6 = NumberUtils.toFloat(objectArray[4]);
               float floatValue7 = NumberUtils.toFloat(objectArray[5]);
               minecraft.thePlayer
                  .sendQueue
                  .addToSendQueue(
                     new C08PacketPlayerBlockPlacement(
                        new BlockPos(vec3i2.x, vec3i2.y, vec3i2.z), value4, value5 == -1 ? null : minecraft.thePlayer.inventory.getStackInSlot(value5), floatValue5, floatValue6, floatValue7
                     )
                  );
            } else {
               this.reportInvalidParameterCount(objectArray.length, 6);
            }
            break;
         case 9:
            if (objectArray.length == 0) {
               minecraft.thePlayer.sendQueue.m(new C09PacketHeldItemChange());
            } else if (objectArray.length == 1) {
               int value6 = NumberUtils.toInteger(objectArray[0]);
               minecraft.thePlayer.sendQueue.m(new C09PacketHeldItemChange(value6));
            } else {
               this.reportInvalidParameterCount(objectArray.length, 1);
            }
            break;
         case 10:
            if (objectArray.length == 0) {
               minecraft.thePlayer.sendQueue.addToSendQueue(new C0APacketAnimation());
            } else {
               this.reportInvalidParameterCount(objectArray.length, 0);
            }
            break;
         case 11:
            if (objectArray.length == 2) {
               int value7 = NumberUtils.toInteger(objectArray[0]);
               EntityAction entityAction = (EntityAction)objectArray[1];
               minecraft.thePlayer
                  .sendQueue
                  .addToSendQueue(new C0BPacketEntityAction(minecraft.theWorld.getEntityByID(value7), C0BPacketEntityAction.Action.values()[entityAction.ordinal()]));
            } else if (objectArray.length == 3) {
               int value8 = NumberUtils.toInteger(objectArray[0]);
               EntityAction entityAction2 = (EntityAction)objectArray[1];
               int value9 = NumberUtils.toInteger(objectArray[2]);
               minecraft.thePlayer
                  .sendQueue
                  .addToSendQueue(new C0BPacketEntityAction(minecraft.theWorld.getEntityByID(value8), C0BPacketEntityAction.Action.values()[entityAction2.ordinal()], value9));
            } else {
               this.reportInvalidParameterCount(objectArray.length, 2);
            }
            break;
         case 13:
            if (objectArray.length == 1) {
               int value10 = NumberUtils.toInteger(objectArray[0]);
               minecraft.thePlayer.sendQueue.addToSendQueue(new C0DPacketCloseWindow(value10));
            } else {
               this.reportInvalidParameterCount(objectArray.length, 1);
            }
            break;
         case 15:
            if (objectArray.length == 3) {
               int value11 = NumberUtils.toInteger(objectArray[0]);
               short shortValue = NumberUtils.toShort(objectArray[1]);
               boolean flag5 = (Boolean)objectArray[2];
               minecraft.thePlayer.sendQueue.addToSendQueue(new C0FPacketConfirmTransaction(value11, shortValue, flag5));
            } else {
               this.reportInvalidParameterCount(objectArray.length, 3);
            }
            break;
         case 22:
            if (objectArray.length == 1) {
               ClientStatusActions clientStatusActions = (ClientStatusActions)objectArray[0];
               minecraft.thePlayer.sendQueue.addToSendQueue(new C16PacketClientStatus(C16PacketClientStatus.EnumState.values()[clientStatusActions.ordinal()]));
            } else {
               this.reportInvalidParameterCount(objectArray.length, 1);
            }
      }
   }

   public void send_packet_no_event(int value, Object... objectArray) {
      switch (value) {
         case 0:
            if (objectArray.length == 1) {
               int value2 = NumberUtils.toInteger(objectArray[0]);
               minecraft.thePlayer.sendQueue.m(new C00PacketKeepAlive(value2));
            } else {
               this.reportInvalidParameterCount(objectArray.length, 1);
            }
         case 1:
         case 12:
         case 14:
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:
         default:
            break;
         case 2:
            if (objectArray.length == 2) {
               int value3 = NumberUtils.toInteger(objectArray[0]);
               Object object = objectArray[1];
               if (object instanceof InteractActions interactActions) {
                  C02PacketUseEntity.Action action = C02PacketUseEntity.Action.values()[interactActions.ordinal()];
                  minecraft.thePlayer.sendQueue.m(new C02PacketUseEntity(value3, action));
               } else if (object instanceof Vec3d vec3d) {
                  minecraft.thePlayer.sendQueue.m(new C02PacketUseEntity(value3, new Vec3(vec3d.x, vec3d.y, vec3d.z)));
               }
            } else {
               this.reportInvalidParameterCount(objectArray.length, 2);
            }
            break;
         case 3:
            if (objectArray.length == 1) {
               boolean flag = (Boolean)objectArray[0];
               minecraft.thePlayer.sendQueue.m(new C03PacketPlayer(flag));
            } else {
               this.reportInvalidParameterCount(objectArray.length, 1);
            }
            break;
         case 4:
            if (objectArray.length == 4) {
               double doubleValue = NumberUtils.toDouble(objectArray[0]);
               double doubleValue2 = NumberUtils.toDouble(objectArray[1]);
               double doubleValue3 = NumberUtils.toDouble(objectArray[2]);
               boolean flag2 = (Boolean)objectArray[3];
               minecraft.thePlayer.sendQueue.m(new C03PacketPlayer.C04PacketPlayerPosition(doubleValue, doubleValue2, doubleValue3, flag2));
            } else {
               this.reportInvalidParameterCount(objectArray.length, 4);
            }
            break;
         case 5:
            if (objectArray.length == 3) {
               float floatValue = NumberUtils.toFloat(objectArray[0]);
               float floatValue2 = NumberUtils.toFloat(objectArray[1]);
               boolean flag3 = (Boolean)objectArray[2];
               minecraft.thePlayer.sendQueue.m(new C03PacketPlayer.C05PacketPlayerLook(floatValue, floatValue2, flag3));
            } else {
               this.reportInvalidParameterCount(objectArray.length, 3);
            }
            break;
         case 6:
            if (objectArray.length == 6) {
               double doubleValue4 = NumberUtils.toDouble(objectArray[0]);
               double doubleValue5 = NumberUtils.toDouble(objectArray[1]);
               double doubleValue6 = NumberUtils.toDouble(objectArray[2]);
               float floatValue3 = NumberUtils.toFloat(objectArray[3]);
               float floatValue4 = NumberUtils.toFloat(objectArray[4]);
               boolean flag4 = (Boolean)objectArray[5];
               minecraft.thePlayer.sendQueue.m(new C03PacketPlayer.C06PacketPlayerPosLook(doubleValue4, doubleValue5, doubleValue6, floatValue3, floatValue4, flag4));
            } else {
               this.reportInvalidParameterCount(objectArray.length, 6);
            }
            break;
         case 7:
            if (objectArray.length == 3) {
               DiggingActions diggingActions = (DiggingActions)objectArray[0];
               Vec3i vec3i = (Vec3i)objectArray[1];
               Facing facing = (Facing)objectArray[2];
               minecraft.thePlayer
                  .sendQueue
                  .m(
                     new C07PacketPlayerDigging(
                        C07PacketPlayerDigging.Action.values()[diggingActions.ordinal()], new BlockPos(vec3i.x, vec3i.y, vec3i.z), EnumFacing.values()[facing.ordinal()]
                     )
                  );
            } else {
               this.reportInvalidParameterCount(objectArray.length, 3);
            }
            break;
         case 8:
            if (objectArray.length == 6) {
               Vec3i vec3i2 = (Vec3i)objectArray[0];
               int value4 = NumberUtils.toInteger(objectArray[1]);
               int value5 = NumberUtils.toInteger(objectArray[2]);
               float floatValue5 = NumberUtils.toFloat(objectArray[3]);
               float floatValue6 = NumberUtils.toFloat(objectArray[4]);
               float floatValue7 = NumberUtils.toFloat(objectArray[5]);
               minecraft.thePlayer
                  .sendQueue
                  .m(
                     new C08PacketPlayerBlockPlacement(
                        new BlockPos(vec3i2.x, vec3i2.y, vec3i2.z), value4, value5 == -1 ? null : minecraft.thePlayer.inventory.getStackInSlot(value5), floatValue5, floatValue6, floatValue7
                     )
                  );
            } else {
               this.reportInvalidParameterCount(objectArray.length, 6);
            }
            break;
         case 9:
            if (objectArray.length == 0) {
               minecraft.thePlayer.sendQueue.m(new C09PacketHeldItemChange());
            } else if (objectArray.length == 1) {
               int value6 = NumberUtils.toInteger(objectArray[0]);
               minecraft.thePlayer.sendQueue.m(new C09PacketHeldItemChange(value6));
            } else {
               this.reportInvalidParameterCount(objectArray.length, 1);
            }
            break;
         case 10:
            if (objectArray.length == 0) {
               minecraft.thePlayer.sendQueue.m(new C0APacketAnimation());
            } else {
               this.reportInvalidParameterCount(objectArray.length, 0);
            }
            break;
         case 11:
            if (objectArray.length == 2) {
               int value7 = NumberUtils.toInteger(objectArray[0]);
               EntityAction entityAction = (EntityAction)objectArray[1];
               minecraft.thePlayer.sendQueue.m(new C0BPacketEntityAction(minecraft.theWorld.getEntityByID(value7), C0BPacketEntityAction.Action.values()[entityAction.ordinal()]));
            } else if (objectArray.length == 3) {
               int value8 = NumberUtils.toInteger(objectArray[0]);
               EntityAction entityAction2 = (EntityAction)objectArray[1];
               int value9 = NumberUtils.toInteger(objectArray[2]);
               minecraft.thePlayer
                  .sendQueue
                  .m(new C0BPacketEntityAction(minecraft.theWorld.getEntityByID(value8), C0BPacketEntityAction.Action.values()[entityAction2.ordinal()], value9));
            } else {
               this.reportInvalidParameterCount(objectArray.length, 2);
            }
            break;
         case 13:
            if (objectArray.length == 1) {
               int value10 = NumberUtils.toInteger(objectArray[0]);
               minecraft.thePlayer.sendQueue.m(new C0DPacketCloseWindow(value10));
            } else {
               this.reportInvalidParameterCount(objectArray.length, 1);
            }
            break;
         case 15:
            if (objectArray.length == 3) {
               int value11 = NumberUtils.toInteger(objectArray[0]);
               short shortValue = NumberUtils.toShort(objectArray[1]);
               boolean flag5 = (Boolean)objectArray[2];
               minecraft.thePlayer.sendQueue.m(new C0FPacketConfirmTransaction(value11, shortValue, flag5));
            } else {
               this.reportInvalidParameterCount(objectArray.length, 3);
            }
            break;
         case 22:
            if (objectArray.length == 1) {
               ClientStatusActions clientStatusActions = (ClientStatusActions)objectArray[0];
               minecraft.thePlayer.sendQueue.m(new C16PacketClientStatus(C16PacketClientStatus.EnumState.values()[clientStatusActions.ordinal()]));
            } else {
               this.reportInvalidParameterCount(objectArray.length, 1);
            }
      }
   }

   private void reportInvalidParameterCount(int value, int value2) {
      ChatUtils.sendMessage("<dark_red>Invalid packet parameter size, got " + value + " expected " + value2 + "!");
   }

   public double distance_to(float floatValue, float floatValue2, float floatValue3) {
      return minecraft.thePlayer == null ? 0.0 : minecraft.thePlayer.getDistanceSq(floatValue, floatValue2, floatValue3);
   }

   public double distance_to_vec(Vec3d vec3d) {
      return minecraft.thePlayer == null ? 0.0 : minecraft.thePlayer.getDistanceSq(vec3d.x, vec3d.y, vec3d.z);
   }

   public double distance_to_entity(int value) {
      Entity entity = minecraft.theWorld.getEntityByID(value);
      if (entity == null) {
         return 0.0;
      } else {
         return minecraft.thePlayer == null ? 0.0 : minecraft.thePlayer.getDistanceSqToEntity(entity);
      }
   }

   public Vec2f rotations_to(Vec3d vec3d) {
      if (minecraft.thePlayer == null) {
         return null;
      }

      Vector3f vector3f = new Vector3f((float)minecraft.thePlayer.posX, (float)minecraft.thePlayer.posY + minecraft.thePlayer.getEyeHeight(), (float)minecraft.thePlayer.posZ);
      System.out.println(vec3d.x);
      Vector3f vector3f2 = new Vector3f((float)vec3d.x, (float)vec3d.y, (float)vec3d.z).sub(vector3f);
      float floatValue = MathHelper.sqrt_float(vector3f2.x() * vector3f2.x() + vector3f2.z() * vector3f2.z());
      float floatValue2 = MathHelper.O(vector3f2.z(), vector3f2.x()) * MathUtil.radToDeg - 90.0F;
      float floatValue3 = -MathHelper.O(vector3f2.y(), floatValue) * MathUtil.radToDeg;
      return new Vec2f(floatValue2, MathHelper.clamp_float(floatValue3, -90.0F, 90.0F));
   }
}
