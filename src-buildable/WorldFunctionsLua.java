import com.moon.scripting.api.enums.Facing;
import com.moon.scripting.api.functions.WorldFunctions;
import com.moon.scripting.api.types.Block;
import com.moon.scripting.api.types.Potion;
import com.moon.scripting.api.types.Vec3d;
import java.util.List;
import java.util.Map;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.BlockPos;

public class WorldFunctionsLua implements WorldFunctions {
   private static final Minecraft minecraft = Minecraft.getMinecraft();
   private AntiBot antiBot;

   public void remove(int value) {
      if (minecraft.theWorld != null) {
         minecraft.theWorld.removeEntityFromWorld(value);
      }
   }

   public Block get_block_at(double doubleValue, double doubleValue2, double doubleValue3) {
      if (minecraft.theWorld != null && minecraft.thePlayer != null) {
         BlockPos pos = new BlockPos(doubleValue, doubleValue2, doubleValue3);
         IBlockState state = minecraft.theWorld.getBlockState(pos);
         if (state == null) {
            return null;
         }

         net.minecraft.block.Block block = state.getBlock();
         return block == null
            ? null
            : new Block(
               block.getUnlocalizedName(),
               block.getLocalizedName(),
               block.isFullBlock(),
               block.isTranslucent(),
               block.getBlockHardness(minecraft.theWorld, pos),
               block.getPlayerRelativeBlockHardness(minecraft.thePlayer, minecraft.theWorld, pos),
               block.slipperiness
            );
      } else {
         return null;
      }
   }

   public Block get_block_at_vec(Vec3d vec3d) {
      if (minecraft.theWorld != null && minecraft.thePlayer != null) {
         BlockPos pos = new BlockPos(vec3d.x, vec3d.y, vec3d.z);
         IBlockState state = minecraft.theWorld.getBlockState(pos);
         if (state == null) {
            return null;
         }

         net.minecraft.block.Block block = state.getBlock();
         return block == null
            ? null
            : new Block(
               block.getUnlocalizedName(),
               block.getLocalizedName(),
               block.isFullBlock(),
               block.isTranslucent(),
               block.getBlockHardness(minecraft.theWorld, pos),
               block.getPlayerRelativeBlockHardness(minecraft.thePlayer, minecraft.theWorld, pos),
               block.slipperiness
            );
      } else {
         return null;
      }
   }

   public int[] get_entities() {
      if (minecraft.theWorld == null) {
         return new int[0];
      }

      List list = minecraft.theWorld.loadedEntityList;
      int[] valueArray = new int[list.size()];

      for (int value = 0; value < list.size(); value++) {
         Entity entity = (Entity)list.get(value);
         valueArray[value] = entity.getEntityId();
      }

      return valueArray;
   }

   public int[] get_players() {
      if (minecraft.theWorld == null) {
         return new int[0];
      }

      List list = minecraft.theWorld.playerEntities;
      int[] valueArray = new int[list.size()];

      for (int value = 0; value < list.size(); value++) {
         Entity entity = (Entity)list.get(value);
         valueArray[value] = entity.getEntityId();
      }

      return valueArray;
   }

   public String get_name(int value) {
      if (minecraft.theWorld == null) {
         return null;
      }

      Entity entity = minecraft.theWorld.getEntityByID(value);
      return entity == null ? null : entity.getName();
   }

   public String get_display_name(int value) {
      if (minecraft.theWorld == null) {
         return null;
      }

      Entity entity = minecraft.theWorld.getEntityByID(value);
      return entity == null ? null : entity.getDisplayName().azV();
   }

   public int get_hurt_time(int value) {
      if (minecraft.theWorld == null) {
         return 0;
      } else {
         return minecraft.theWorld.getEntityByID(value) instanceof EntityLivingBase entity ? entity.hurtTime : 0;
      }
   }

   public int get_hurt_resistant_time(int value) {
      if (minecraft.theWorld == null) {
         return 0;
      } else {
         return minecraft.theWorld.getEntityByID(value) instanceof EntityLivingBase entity ? entity.hurtResistantTime : 0;
      }
   }

   public double get_health(int value) {
      if (minecraft.theWorld == null) {
         return 0.0;
      } else {
         return minecraft.theWorld.getEntityByID(value) instanceof EntityLivingBase entity ? entity.getHealth() : 0.0;
      }
   }

   public double get_max_health(int value) {
      if (minecraft.theWorld == null) {
         return 0.0;
      } else {
         return minecraft.theWorld.getEntityByID(value) instanceof EntityLivingBase entity ? entity.getMaxHealth() : 0.0;
      }
   }

   public boolean is_sprinting(int value) {
      if (minecraft.theWorld == null) {
         return false;
      }

      Entity entity = minecraft.theWorld.getEntityByID(value);
      return entity == null ? false : entity.isSprinting();
   }

   public boolean is_sneaking(int value) {
      if (minecraft.theWorld == null) {
         return false;
      }

      Entity entity = minecraft.theWorld.getEntityByID(value);
      return entity == null ? false : entity.isSneaking();
   }

   public boolean is_invisible(int value) {
      if (minecraft.theWorld == null) {
         return false;
      }

      Entity entity = minecraft.theWorld.getEntityByID(value);
      return entity == null ? false : entity.isInvisible();
   }

   public boolean is_burning(int value) {
      if (minecraft.theWorld == null) {
         return false;
      }

      Entity entity = minecraft.theWorld.getEntityByID(value);
      return entity == null ? false : entity.isBurning();
   }

   public boolean is_riding(int value) {
      if (minecraft.theWorld == null) {
         return false;
      }

      Entity entity = minecraft.theWorld.getEntityByID(value);
      return entity == null ? false : entity.isInvisible();
   }

   public Facing get_facing(int value) {
      if (minecraft.theWorld == null) {
         return null;
      }

      Entity entity = minecraft.theWorld.getEntityByID(value);
      return entity == null ? Facing.UP : Facing.values()[entity.getHorizontalFacing().ordinal()];
   }

   public float get_yaw(int value) {
      if (minecraft.theWorld == null) {
         return 0.0F;
      }

      Entity entity = minecraft.theWorld.getEntityByID(value);
      return entity == null ? 0.0F : entity.rotationYaw;
   }

   public float get_pitch(int value) {
      if (minecraft.theWorld == null) {
         return 0.0F;
      }

      Entity entity = minecraft.theWorld.getEntityByID(value);
      return entity == null ? 0.0F : entity.rotationPitch;
   }

   public int get_ticks_existed(int value) {
      if (minecraft.theWorld == null) {
         return 0;
      }

      Entity entity = minecraft.theWorld.getEntityByID(value);
      return entity == null ? 0 : entity.ticksExisted;
   }

   public boolean is_player(int value) {
      if (minecraft.theWorld == null) {
         return false;
      }

      Entity entity = minecraft.theWorld.getEntityByID(value);
      return entity instanceof EntityPlayer;
   }

   public boolean is_bot(int value) {
      if (minecraft.theWorld == null) {
         return false;
      }

      Entity entity = minecraft.theWorld.getEntityByID(value);
      if (entity == null) {
         return false;
      }

      if (this.antiBot == null) {
         this.antiBot = MoonClient.getInstance().getModuleManager().getByClass(AntiBot.class);
      }

      return this.antiBot.isBot(value);
   }

   public boolean is_target(int value) {
      if (minecraft.theWorld == null) {
         return false;
      } else {
         return minecraft.theWorld.getEntityByID(value) instanceof EntityPlayer player ? MoonClient.getInstance().getTargetManager().isTarget(player) : false;
      }
   }

   public boolean is_friend(int value) {
      if (minecraft.theWorld == null) {
         return false;
      } else {
         return minecraft.theWorld.getEntityByID(value) instanceof EntityPlayer player ? MoonClient.getInstance().getFriendManager().isFriend(player) : false;
      }
   }

   public String held_item(int value) {
      if (minecraft.theWorld == null) {
         return "";
      } else {
         return minecraft.theWorld.getEntityByID(value) instanceof EntityPlayer player ? player.getHeldItem().getUnlocalizedName() : "";
      }
   }

   public float get_width(int value) {
      if (minecraft.theWorld == null) {
         return 0.0F;
      }

      Entity entity = minecraft.theWorld.getEntityByID(value);
      return entity == null ? 0.0F : entity.width;
   }

   public float get_height(int value) {
      if (minecraft.theWorld == null) {
         return 0.0F;
      }

      Entity entity = minecraft.theWorld.getEntityByID(value);
      return entity == null ? 0.0F : entity.height;
   }

   public double get_position_x(int value) {
      if (minecraft.theWorld == null) {
         return 0.0;
      }

      Entity entity = minecraft.theWorld.getEntityByID(value);
      return entity == null ? 0.0 : entity.posX;
   }

   public double get_position_y(int value) {
      if (minecraft.theWorld == null) {
         return 0.0;
      }

      Entity entity = minecraft.theWorld.getEntityByID(value);
      return entity == null ? 0.0 : entity.posY;
   }

   public double get_position_z(int value) {
      if (minecraft.theWorld == null) {
         return 0.0;
      }

      Entity entity = minecraft.theWorld.getEntityByID(value);
      return entity == null ? 0.0 : entity.posZ;
   }

   public Vec3d get_position(int value) {
      if (minecraft.theWorld == null) {
         return null;
      }

      Entity entity = minecraft.theWorld.getEntityByID(value);
      return entity == null ? null : new Vec3d(entity.posX, entity.posY, entity.posZ);
   }

   public double get_prev_position_x(int value) {
      if (minecraft.theWorld == null) {
         return 0.0;
      }

      Entity entity = minecraft.theWorld.getEntityByID(value);
      return entity == null ? 0.0 : entity.prevPosX;
   }

   public double get_prev_position_y(int value) {
      if (minecraft.theWorld == null) {
         return 0.0;
      }

      Entity entity = minecraft.theWorld.getEntityByID(value);
      return entity == null ? 0.0 : entity.prevPosY;
   }

   public double get_prev_position_z(int value) {
      if (minecraft.theWorld == null) {
         return 0.0;
      }

      Entity entity = minecraft.theWorld.getEntityByID(value);
      return entity == null ? 0.0 : entity.prevPosZ;
   }

   public Vec3d get_prev_position(int value) {
      if (minecraft.theWorld == null) {
         return null;
      }

      Entity entity = minecraft.theWorld.getEntityByID(value);
      return entity == null ? null : new Vec3d(entity.prevPosX, entity.prevPosY, entity.prevPosZ);
   }

   public Potion[] get_active_effects(int value) {
      if (minecraft.theWorld == null) {
         return new Potion[0];
      } else if (!(minecraft.theWorld.getEntityByID(value) instanceof EntityLiving entityLiving)) {
         return null;
      } else {
         Map map = entityLiving.aer();
         Potion[] potionArray = new Potion[map.size()];
         int value2 = 0;

         for (Integer integerValue : (Iterable<Integer>)map.keySet()) {
            potionArray[value2] = this.get_effect(value, integerValue);
            value2++;
         }

         return potionArray;
      }
   }

   public boolean has_effect(int value, int value2) {
      if (minecraft.theWorld == null) {
         return false;
      } else {
         return minecraft.theWorld.getEntityByID(value) instanceof EntityLiving entityLiving ? entityLiving.aer().get(value) != null : false;
      }
   }

   public Potion get_effect(int value, int value2) {
      if (minecraft.theWorld == null) {
         return null;
      }

      if (minecraft.theWorld.getEntityByID(value) instanceof EntityLiving entityLiving) {
         PotionEffect potionEffect = entityLiving.aer().get(value);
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
      } else {
         return null;
      }
   }

   public String get_biome() {
      return minecraft.theWorld == null ? null : minecraft.theWorld.getBiomeGenForCoords(minecraft.thePlayer.playerLocation).biomeName;
   }
}
