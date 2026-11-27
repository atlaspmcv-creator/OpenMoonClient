import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.entity.DataWatcher;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class RandomEntities {
   private static final Map<String, RandomEntityProperties> mapProperties = new HashMap<>();
   private static boolean active = false;
   private static RenderGlobal renderGlobal;
   private static final RandomEntity randomEntity = new RandomEntity();
   private static TileEntityRendererDispatcher tileEntityRendererDispatcher;
   private static final RandomTileEntity randomTileEntity = new RandomTileEntity();
   private static boolean working = false;
   public static final String SUFFIX_PNG = ".png";
   public static final String SUFFIX_PROPERTIES = ".properties";
   public static final String PREFIX_TEXTURES_ENTITY = "textures/entity/";
   public static final String PREFIX_TEXTURES_PAINTING = "textures/painting/";
   public static final String PREFIX_TEXTURES = "textures/";
   public static final String PREFIX_OPTIFINE_RANDOM = "optifine/random/";
   public static final String PREFIX_MCPATCHER_MOB = "mcpatcher/mob/";
   private static final String[] DEPENDANT_SUFFIXES = new String[]{
      "_armor", "_eyes", "_exploding", "_shooting", "_fur", "_eyes", "_invulnerable", "_angry", "_tame", "_collar"
   };
   private static final String PREFIX_DYNAMIC_TEXTURE_HORSE = "horse/";
   private static final String[] HORSE_TEXTURES = EntityHorse.auM;
   private static final String[] HORSE_TEXTURES_ABBR = EntityHorse.auN;

   public static void entityLoaded(Entity entity, World world) {
      if (world != null) {
         DataWatcher dataWatcher = entity.getDataWatcher();
         dataWatcher.spawnPosition = entity.getPosition();
         dataWatcher.spawnBiome = world.getBiomeGenForCoords(dataWatcher.spawnPosition);
         UUID uUID = entity.getUniqueID();
         if (entity instanceof EntityVillager) {
            copyVillagerProfession(uUID, (EntityVillager)entity);
         }
      }
   }

   public static void entityUnloaded(Entity entity, World world) {
   }

   private static void copyVillagerProfession(UUID uUID, EntityVillager entityVillager) {
      if (IntegratedServerUtils.getEntity(uUID) instanceof EntityVillager entityVillager2) {
         int value = entityVillager2.getProfession();
         entityVillager.setProfession(value);
         entityVillager.careerId = entityVillager2.careerId;
         entityVillager.careerLevel = entityVillager2.careerLevel;
      }
   }

   public static void onWorldChanged(World world, World world2) {
      if (world2 != null) {
         for (Object object : world2.getLoadedEntityList()) {
            Entity entity = (Entity)object;
            entityLoaded(entity, world2);
         }
      }

      randomEntity.setEntity(null);
      randomTileEntity.setTileEntity(null);
   }

   public static ResourceLocation getTextureLocation(ResourceLocation location) {
      if (!active) {
         return location;
      }

      if (working) {
         return location;
      }

      ResourceLocation location2;
      try {
         working = true;
         IRandomEntity iRandomEntity = getRandomEntityRendered();
         if (iRandomEntity != null) {
            String text = location.getResourcePath();
            if (text.startsWith("horse/")) {
               text = getHorseTexturePath(text, "horse/".length());
            }

            if (!text.startsWith("textures/entity/") && !text.startsWith("textures/painting/")) {
               return location;
            }

            RandomEntityProperties randomEntityProperties = mapProperties.get(text);
            if (randomEntityProperties == null) {
               return location;
            }

            return randomEntityProperties.getTextureLocation(location, iRandomEntity);
         }

         location2 = location;
      } finally {
         working = false;
      }

      return location2;
   }

   private static String getHorseTexturePath(String text, int value) {
      if (HORSE_TEXTURES != null && HORSE_TEXTURES_ABBR != null) {
         for (int value2 = 0; value2 < HORSE_TEXTURES_ABBR.length; value2++) {
            String text2 = HORSE_TEXTURES_ABBR[value2];
            if (text.startsWith(text2, value)) {
               return HORSE_TEXTURES[value2];
            }
         }
      }

      return text;
   }

   private static IRandomEntity getRandomEntityRendered() {
      if (renderGlobal.renderedEntity != null) {
         randomEntity.setEntity(renderGlobal.renderedEntity);
         return randomEntity;
      }

      if (tileEntityRendererDispatcher.tileEntityRendered != null) {
         TileEntity tileEntity = tileEntityRendererDispatcher.tileEntityRendered;
         if (tileEntity.getWorld() != null) {
            randomTileEntity.setTileEntity(tileEntity);
            return randomTileEntity;
         }
      }

      return null;
   }

   private static RandomEntityProperties makeProperties(ResourceLocation location, boolean flag) {
      String text = location.getResourcePath();
      ResourceLocation location2 = getLocationProperties(location, flag);
      if (location2 != null) {
         RandomEntityProperties randomEntityProperties = parseProperties(location2, location);
         if (randomEntityProperties != null) {
            return randomEntityProperties;
         }
      }

      ResourceLocation[] locationArray = getLocationsVariants(location, flag);
      return locationArray == null ? null : new RandomEntityProperties(text, locationArray);
   }

   private static RandomEntityProperties parseProperties(ResourceLocation location, ResourceLocation location2) {
      try {
         String text = location.getResourcePath();
         dbg(location2.getResourcePath() + ", properties: " + text);
         InputStream inputStream = OptiFineConfig.getResourceStream(location);
         if (inputStream == null) {
            warn("Properties not found: " + text);
            return null;
         } else {
            PropertiesOrdered propertiesOrdered = new PropertiesOrdered();
            propertiesOrdered.load(inputStream);
            inputStream.close();
            RandomEntityProperties randomEntityProperties = new RandomEntityProperties(propertiesOrdered, text, location2);
            return !randomEntityProperties.isValid(text) ? null : randomEntityProperties;
         }
      } catch (FileNotFoundException fileNotFoundException) {
         warn("File not found: " + location2.getResourcePath());
         return null;
      } catch (IOException iOException) {
         iOException.printStackTrace();
         return null;
      }
   }

   private static ResourceLocation getLocationProperties(ResourceLocation location, boolean flag) {
      ResourceLocation location2 = getLocationRandom(location, flag);
      if (location2 == null) {
         return null;
      }

      String text = location2.getResourceDomain();
      String text2 = location2.getResourcePath();
      String text3 = StrUtils.removeSuffix(text2, ".png");
      String text4 = text3 + ".properties";
      ResourceLocation location3 = new ResourceLocation(text, text4);
      if (OptiFineConfig.hasResource(location3)) {
         return location3;
      }

      String text5 = getParentTexturePath(text3);
      if (text5 == null) {
         return null;
      }

      ResourceLocation location4 = new ResourceLocation(text, text5 + ".properties");
      return OptiFineConfig.hasResource(location4) ? location4 : null;
   }

   protected static ResourceLocation getLocationRandom(ResourceLocation location, boolean flag) {
      String text = location.getResourceDomain();
      String text2 = location.getResourcePath();
      String text3 = "textures/";
      String text4 = "optifine/random/";
      if (flag) {
         text3 = "textures/entity/";
         text4 = "mcpatcher/mob/";
      }

      if (!text2.startsWith(text3)) {
         return null;
      }

      String text5 = StrUtils.replacePrefix(text2, text3, text4);
      return new ResourceLocation(text, text5);
   }

   private static String getPathBase(String text) {
      return text.startsWith("optifine/random/")
         ? StrUtils.replacePrefix(text, "optifine/random/", "textures/")
         : (text.startsWith("mcpatcher/mob/") ? StrUtils.replacePrefix(text, "mcpatcher/mob/", "textures/entity/") : null);
   }

   protected static ResourceLocation getLocationIndexed(ResourceLocation location, int value) {
      if (location == null) {
         return null;
      }

      String text = location.getResourcePath();
      int value2 = text.lastIndexOf(46);
      if (value2 < 0) {
         return null;
      }

      String text2 = text.substring(0, value2);
      String text3 = text.substring(value2);
      String text4 = text2 + value + text3;
      return new ResourceLocation(location.getResourceDomain(), text4);
   }

   private static String getParentTexturePath(String text) {
      for (String text2 : DEPENDANT_SUFFIXES) {
         if (text.endsWith(text2)) {
            return StrUtils.removeSuffix(text, text2);
         }
      }

      return null;
   }

   private static ResourceLocation[] getLocationsVariants(ResourceLocation location, boolean flag) {
      ArrayList list = new ArrayList();
      list.add(location);
      ResourceLocation location2 = getLocationRandom(location, flag);
      if (location2 == null) {
         return null;
      }

      for (int value = 1; value < list.size() + 10; value++) {
         int value2 = value + 1;
         ResourceLocation location3 = getLocationIndexed(location2, value2);
         if (OptiFineConfig.hasResource(location3)) {
            list.add(location3);
         }
      }

      if (list.size() <= 1) {
         return null;
      }

      ResourceLocation[] locationArray = (ResourceLocation[])list.toArray(new ResourceLocation[0]);
      dbg(location.getResourcePath() + ", variants: " + locationArray.length);
      return locationArray;
   }

   public static void update() {
      mapProperties.clear();
      active = false;
      if (OptiFineConfig.axe()) {
         initialize();
      }
   }

   private static void initialize() {
      renderGlobal = OptiFineConfig.getRenderGlobal();
      tileEntityRendererDispatcher = TileEntityRendererDispatcher.instance;
      String[] textArray = new String[]{"optifine/random/", "mcpatcher/mob/"};
      String[] textArray2 = new String[]{".png", ".properties"};
      String[] textArray3 = ResUtils.collectFiles(textArray, textArray2);
      HashSet set = new HashSet();

      for (String text : textArray3) {
         String text2 = text;
         text2 = StrUtils.removeSuffix(text2, textArray2);
         text2 = StrUtils.trimTrailing(text2, "0123456789");
         text2 = text2 + ".png";
         String text3 = getPathBase(text2);
         if (!set.contains(text3)) {
            set.add(text3);
            ResourceLocation location = new ResourceLocation(text3);
            if (OptiFineConfig.hasResource(location)) {
               RandomEntityProperties randomEntityProperties = mapProperties.get(text3);
               if (randomEntityProperties == null) {
                  randomEntityProperties = makeProperties(location, false);
                  if (randomEntityProperties == null) {
                     randomEntityProperties = makeProperties(location, true);
                  }

                  if (randomEntityProperties != null) {
                     mapProperties.put(text3, randomEntityProperties);
                  }
               }
            }
         }
      }

      active = !mapProperties.isEmpty();
   }

   public static void dbg(String text) {
      OptiFineConfig.dbg("RandomEntities: " + text);
   }

   public static void warn(String text) {
      OptiFineConfig.warn("RandomEntities: " + text);
   }
}
