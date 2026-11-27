import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;

public class DynamicLights {
   private static final DynamicLightsMap mapDynamicLights = new DynamicLightsMap();
   private static final Map<Class, Integer> mapEntityLightLevels = new HashMap<>();
   private static final Map<Item, Integer> mapItemLightLevels = new HashMap<>();
   private static long timeUpdateMs = 0L;
   private static final double MAX_DIST = 7.5;
   private static final double MAX_DIST_SQ = 56.25;
   private static final int LIGHT_LEVEL_MAX = 15;
   private static final int aUxx = 15;
   private static final int LIGHT_LEVEL_BLAZE = 10;
   private static final int LIGHT_LEVEL_MAGMA_CUBE = 8;
   private static final int LIGHT_LEVEL_MAGMA_CUBE_CORE = 13;
   private static final int LIGHT_LEVEL_GLOWSTONE_DUST = 8;
   private static final int LIGHT_LEVEL_PRISMARINE_CRYSTALS = 8;
   private static boolean initialized;

   public static void entityAdded(Entity entity, RenderGlobal renderGlobal) {
   }

   public static void entityRemoved(Entity entity, RenderGlobal renderGlobal) {
      synchronized (mapDynamicLights) {
         DynamicLight dynamicLight = mapDynamicLights.remove(entity.getEntityId());
         if (dynamicLight != null) {
            dynamicLight.updateLitChunks(renderGlobal);
         }
      }
   }

   public static void update(RenderGlobal renderGlobal) {
      long longValue = System.currentTimeMillis();
      if (longValue >= timeUpdateMs + 50L) {
         timeUpdateMs = longValue;
         if (!initialized) {
            initialize();
         }

         synchronized (mapDynamicLights) {
            updateMapDynamicLights(renderGlobal);
            if (mapDynamicLights.size() > 0) {
               for (DynamicLight dynamicLight : mapDynamicLights.valueList()) {
                  dynamicLight.update(renderGlobal);
               }
            }
         }
      }
   }

   private static void initialize() {
      initialized = true;
      mapEntityLightLevels.clear();
      mapItemLightLevels.clear();
      if (mapEntityLightLevels.size() > 0) {
         OptiFineConfig.dbg("DynamicLights entities: " + mapEntityLightLevels.size());
      }

      if (mapItemLightLevels.size() > 0) {
         OptiFineConfig.dbg("DynamicLights items: " + mapItemLightLevels.size());
      }
   }

   private static void loadModConfiguration(InputStream inputStream, String text, String text2) {
      if (inputStream != null) {
         try {
            PropertiesOrdered propertiesOrdered = new PropertiesOrdered();
            propertiesOrdered.load(inputStream);
            inputStream.close();
            OptiFineConfig.dbg("DynamicLights: Parsing " + text);
            ConnectedParser connectedParser = new ConnectedParser("DynamicLights");
            loadModLightLevels(propertiesOrdered.getProperty("entities"), mapEntityLightLevels, new EntityClassLocator(), connectedParser, text, text2);
            loadModLightLevels(propertiesOrdered.getProperty("items"), mapItemLightLevels, new ItemLocator(), connectedParser, text, text2);
         } catch (IOException iOException) {
            OptiFineConfig.warn("DynamicLights: Error reading " + text);
         }
      }
   }

   private static void loadModLightLevels(String text, Map map, IObjectLocator iObjectLocator, ConnectedParser connectedParser, String text2, String text3) {
      if (text != null) {
         String[] textArray = OptiFineConfig.z(text, " ");

         for (String text4 : textArray) {
            String[] textArray2 = OptiFineConfig.z(text4, ":");
            if (textArray2.length != 2) {
               connectedParser.warn("Invalid entry: " + text4 + ", in:" + text2);
            } else {
               String text5 = textArray2[0];
               String text6 = textArray2[1];
               String text7 = text3 + ":" + text5;
               ResourceLocation location = new ResourceLocation(text7);
               Object object = iObjectLocator.getObject(location);
               if (object == null) {
                  connectedParser.warn("Object not found: " + text7);
               } else {
                  int value = connectedParser.parseInt(text6, -1);
                  if (value >= 0 && value <= 15) {
                     map.put(object, value);
                  } else {
                     connectedParser.warn("Invalid light level: " + text4);
                  }
               }
            }
         }
      }
   }

   private static void updateMapDynamicLights(RenderGlobal renderGlobal) {
      WorldClient worldClient = renderGlobal.Tb();
      if (worldClient != null) {
         for (Entity entity : worldClient.getLoadedEntityList()) {
            int value = getLightLevel(entity);
            if (value > 0) {
               int value2 = entity.getEntityId();
               DynamicLight dynamicLight = mapDynamicLights.get(value2);
               if (dynamicLight == null) {
                  dynamicLight = new DynamicLight(entity);
                  mapDynamicLights.put(value2, dynamicLight);
               }
            } else {
               int value3 = entity.getEntityId();
               DynamicLight dynamicLight2 = mapDynamicLights.remove(value3);
               if (dynamicLight2 != null) {
                  dynamicLight2.updateLitChunks(renderGlobal);
               }
            }
         }
      }
   }

   public static int getCombinedLight(BlockPos pos, int value) {
      double doubleValue = getLightLevel(pos);
      return getCombinedLight(doubleValue, value);
   }

   public static int getCombinedLight(Entity entity, int value) {
      double doubleValue = getLightLevel(entity);
      return getCombinedLight(doubleValue, value);
   }

   public static int getCombinedLight(double doubleValue, int value) {
      if (doubleValue > 0.0) {
         int value2 = (int)(doubleValue * 16.0);
         int value3 = value & 0xFF;
         if (value2 > value3) {
            value &= -256;
            value |= value2;
         }
      }

      return value;
   }

   public static double getLightLevel(BlockPos pos) {
      double doubleValue = 0.0;
      synchronized (mapDynamicLights) {
         List list = mapDynamicLights.valueList();
         int value = list.size();

         for (DynamicLight dynamicLight : (Iterable<DynamicLight>)list) {
            int value2 = dynamicLight.getLastLightLevel();
            if (value2 > 0) {
               double doubleValue2 = dynamicLight.getLastPosX();
               double doubleValue3 = dynamicLight.getLastPosY();
               double doubleValue4 = dynamicLight.getLastPosZ();
               double doubleValue5 = pos.getX() - doubleValue2;
               double doubleValue6 = pos.getY() - doubleValue3;
               double doubleValue7 = pos.getZ() - doubleValue4;
               double doubleValue8 = doubleValue5 * doubleValue5 + doubleValue6 * doubleValue6 + doubleValue7 * doubleValue7;
               if (dynamicLight.isUnderwater() && !OptiFineConfig.isClearWater()) {
                  value2 = OptiFineConfig.limit(value2 - 2, 0, 15);
                  doubleValue8 *= 2.0;
               }

               if (doubleValue8 <= 56.25) {
                  double doubleValue9 = Math.sqrt(doubleValue8);
                  double doubleValue10 = 1.0 - doubleValue9 / 7.5;
                  double doubleValue11 = doubleValue10 * value2;
                  if (doubleValue11 > doubleValue) {
                     doubleValue = doubleValue11;
                  }
               }
            }
         }
      }

      return OptiFineConfig.limit(doubleValue, 0.0, 15.0);
   }

   public static int getLightLevel(ItemStack stack) {
      if (stack == null) {
         return 0;
      }

      Item item = stack.getItem();
      if (item instanceof ItemBlock itemBlock) {
         Block block = itemBlock.getBlock();
         if (block != null) {
            return block.getLightValue();
         }
      }

      if (item == Items.lava_bucket) {
         return Blocks.lava.getLightValue();
      }

      if (item == Items.blaze_rod || item == Items.blaze_powder) {
         return 10;
      }

      if (item == Items.glowstone_dust) {
         return 8;
      }

      if (item == Items.prismarine_crystals) {
         return 8;
      }

      if (item == Items.magma_cream) {
         return 8;
      }

      if (item == Items.nether_star) {
         return Blocks.beacon.getLightValue() / 2;
      }

      if (!mapItemLightLevels.isEmpty()) {
         Integer integerValue = mapItemLightLevels.get(item);
         if (integerValue != null) {
            return integerValue;
         }
      }

      return 0;
   }

   public static int getLightLevel(Entity entity) {
      if (entity == OptiFineConfig.getMinecraft().getRenderViewEntity() && !OptiFineConfig.isDynamicHandLight()) {
         return 0;
      } else if (entity instanceof EntityPlayer player && player.isSpectator()) {
         return 0;
      } else {
         if (entity.isBurning()) {
            return 15;
         }

         if (!mapEntityLightLevels.isEmpty()) {
            Integer integerValue = mapEntityLightLevels.get(entity.getClass());
            if (integerValue != null) {
               return integerValue;
            }
         }

         if (entity instanceof EntityFireball) {
            return 15;
         } else if (entity instanceof EntityTNTPrimed) {
            return 15;
         } else if (entity instanceof EntityBlaze entityBlaze) {
            return entityBlaze.func_70845_n() ? 15 : 10;
         } else if (entity instanceof EntityMagmaCube entityMagmaCube) {
            return entityMagmaCube.squishFactor > 0.6 ? 13 : 8;
         } else if (entity instanceof EntityCreeper entityCreeper && entityCreeper.getCreeperFlashIntensity(0.0F) > 0.001) {
            return 15;
         } else if (entity instanceof EntityLivingBase entity2) {
            ItemStack stack = entity2.getHeldItem();
            int value = getLightLevel(stack);
            ItemStack stack2 = entity2.getEquipmentInSlot(4);
            int value2 = getLightLevel(stack2);
            return Math.max(value, value2);
         } else if (entity instanceof EntityItem entityItem) {
            ItemStack stack3 = getItemStack(entityItem);
            return getLightLevel(stack3);
         } else {
            return 0;
         }
      }
   }

   public static void removeLights(RenderGlobal renderGlobal) {
      synchronized (mapDynamicLights) {
         for (DynamicLight dynamicLight : mapDynamicLights.valueList()) {
            dynamicLight.updateLitChunks(renderGlobal);
         }

         mapDynamicLights.clear();
      }
   }

   public static void clear() {
      synchronized (mapDynamicLights) {
         mapDynamicLights.clear();
      }
   }

   public static int getCount() {
      synchronized (mapDynamicLights) {
         return mapDynamicLights.size();
      }
   }

   public static ItemStack getItemStack(EntityItem entityItem) {
      return entityItem.getDataWatcher().getWatchableObjectItemStack(10);
   }
}
