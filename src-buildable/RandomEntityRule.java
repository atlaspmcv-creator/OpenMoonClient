import java.util.Properties;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.BiomeGenBase;

public class RandomEntityRule {
   private String pathProps = null;
   private ResourceLocation baseResLoc = null;
   private final int index;
   private int[] textures = null;
   private ResourceLocation[] resourceLocations = null;
   private int[] weights = null;
   private BiomeGenBase[] biomes = null;
   private RangeListInt heights = null;
   private RangeListInt healthRange = null;
   private boolean healthPercent = false;
   private NbtTagValue nbtName = null;
   public int[] sumWeights = null;
   public int sumAllWeights = 1;
   private VillagerProfession[] professions = null;
   private EnumDyeColor[] collarColors = null;
   private Boolean baby = null;
   private RangeListInt moonPhases = null;
   private RangeListInt dayTimes = null;
   private Weather[] weatherList = null;

   public RandomEntityRule(Properties properties, String text, ResourceLocation location, int value, String text2, ConnectedParser connectedParser) {
      this.pathProps = text;
      this.baseResLoc = location;
      this.index = value;
      this.textures = connectedParser.parseIntList(text2);
      this.weights = connectedParser.parseIntList(properties.getProperty("weights." + value));
      this.biomes = connectedParser.parseBiomes(properties.getProperty("biomes." + value));
      this.heights = connectedParser.parseRangeListInt(properties.getProperty("heights." + value));
      if (this.heights == null) {
         this.heights = this.parseMinMaxHeight(properties, value);
      }

      String text3 = properties.getProperty("health." + value);
      if (text3 != null) {
         this.healthPercent = text3.contains("%");
         text3 = text3.replace("%", "");
         this.healthRange = connectedParser.parseRangeListInt(text3);
      }

      this.nbtName = connectedParser.parseNbtTagValue("name", properties.getProperty("name." + value));
      this.professions = connectedParser.parseProfessions(properties.getProperty("professions." + value));
      this.collarColors = connectedParser.parseDyeColors(properties.getProperty("collarColors." + value), "collar color", ConnectedParser.DYE_COLORS_INVALID);
      this.baby = connectedParser.parseBooleanObject(properties.getProperty("baby." + value));
      this.moonPhases = connectedParser.parseRangeListInt(properties.getProperty("moonPhase." + value));
      this.dayTimes = connectedParser.parseRangeListInt(properties.getProperty("dayTime." + value));
      this.weatherList = connectedParser.parseWeathers(properties.getProperty("weather." + value), "weather." + value, (Weather[])null);
   }

   private RangeListInt parseMinMaxHeight(Properties properties, int value) {
      String text = properties.getProperty("minHeight." + value);
      String text2 = properties.getProperty("maxHeight." + value);
      if (text == null && text2 == null) {
         return null;
      }

      int value2 = 0;
      if (text != null) {
         value2 = OptiFineConfig.parseInt(text, -1);
         if (value2 < 0) {
            OptiFineConfig.warn("Invalid minHeight: " + text);
            return null;
         }
      }

      int value3 = 256;
      if (text2 != null) {
         value3 = OptiFineConfig.parseInt(text2, -1);
         if (value3 < 0) {
            OptiFineConfig.warn("Invalid maxHeight: " + text2);
            return null;
         }
      }

      if (value3 < 0) {
         OptiFineConfig.warn("Invalid minHeight, maxHeight: " + text + ", " + text2);
         return null;
      } else {
         RangeListInt rangeListInt = new RangeListInt();
         rangeListInt.addRange(new RangeInt(value2, value3));
         return rangeListInt;
      }
   }

   public boolean isValid(String text) {
      if (this.textures == null || this.textures.length == 0) {
         OptiFineConfig.warn("Invalid skins for rule: " + this.index);
         return false;
      }

      if (this.resourceLocations != null) {
         return true;
      }

      this.resourceLocations = new ResourceLocation[this.textures.length];
      boolean flag = this.pathProps.startsWith("mcpatcher/mob/");
      ResourceLocation location = RandomEntities.getLocationRandom(this.baseResLoc, flag);
      if (location == null) {
         OptiFineConfig.warn("Invalid path: " + this.baseResLoc.getResourcePath());
         return false;
      }

      for (int value = 0; value < this.resourceLocations.length; value++) {
         int value2 = this.textures[value];
         if (value2 <= 1) {
            this.resourceLocations[value] = this.baseResLoc;
         } else {
            ResourceLocation location2 = RandomEntities.getLocationIndexed(location, value2);
            if (location2 == null) {
               OptiFineConfig.warn("Invalid path: " + this.baseResLoc.getResourcePath());
               return false;
            }

            if (!OptiFineConfig.hasResource(location2)) {
               OptiFineConfig.warn("Texture not found: " + location2.getResourcePath());
               return false;
            }

            this.resourceLocations[value] = location2;
         }
      }

      if (this.weights != null) {
         if (this.weights.length > this.resourceLocations.length) {
            OptiFineConfig.warn("More weights defined than skins, trimming weights: " + text);
            int[] valueArray = new int[this.resourceLocations.length];
            System.arraycopy(this.weights, 0, valueArray, 0, valueArray.length);
            this.weights = valueArray;
         }

         if (this.weights.length < this.resourceLocations.length) {
            OptiFineConfig.warn("Less weights defined than skins, expanding weights: " + text);
            int[] valueArray2 = new int[this.resourceLocations.length];
            System.arraycopy(this.weights, 0, valueArray2, 0, this.weights.length);
            int value3 = MathUtils.getAverage(this.weights);

            for (int value4 = this.weights.length; value4 < valueArray2.length; value4++) {
               valueArray2[value4] = value3;
            }

            this.weights = valueArray2;
         }

         this.sumWeights = new int[this.weights.length];
         int value5 = 0;

         for (int value6 = 0; value6 < this.weights.length; value6++) {
            if (this.weights[value6] < 0) {
               OptiFineConfig.warn("Invalid weight: " + this.weights[value6]);
               return false;
            }

            value5 += this.weights[value6];
            this.sumWeights[value6] = value5;
         }

         this.sumAllWeights = value5;
         if (this.sumAllWeights <= 0) {
            OptiFineConfig.warn("Invalid sum of all weights: " + value5);
            this.sumAllWeights = 1;
         }
      }

      if (this.professions == ConnectedParser.PROFESSIONS_INVALID) {
         OptiFineConfig.warn("Invalid professions or careers: " + text);
         return false;
      } else if (this.collarColors == ConnectedParser.DYE_COLORS_INVALID) {
         OptiFineConfig.warn("Invalid collar colors: " + text);
         return false;
      } else {
         return true;
      }
   }

   public boolean matches(IRandomEntity iRandomEntity) {
      if (this.biomes != null && !Matches.biome(iRandomEntity.getSpawnBiome(), this.biomes)) {
         return false;
      }

      if (this.heights != null) {
         BlockPos pos = iRandomEntity.getSpawnPosition();
         if (pos != null && !this.heights.isInRange(pos.getY())) {
            return false;
         }
      }

      if (this.healthRange != null) {
         int value = iRandomEntity.getHealth();
         if (this.healthPercent) {
            int value2 = iRandomEntity.getMaxHealth();
            if (value2 > 0) {
               value = (int)((double)(value * 100) / value2);
            }
         }

         if (!this.healthRange.isInRange(value)) {
            return false;
         }
      }

      if (this.nbtName != null) {
         String text = iRandomEntity.getName();
         if (!this.nbtName.matchesValue(text)) {
            return false;
         }
      }

      if (this.professions != null && iRandomEntity instanceof RandomEntity randomEntity && randomEntity.getEntity() instanceof EntityVillager entityVillager) {
         int value3 = entityVillager.getProfession();
         int value4 = entityVillager.careerId;
         if (value3 < 0 || value4 < 0) {
            return false;
         }

         boolean flag = false;

         for (VillagerProfession villagerProfession : this.professions) {
            if (villagerProfession.matches(value3, value4)) {
               flag = true;
               break;
            }
         }

         if (!flag) {
            return false;
         }
      }

      if (this.collarColors != null && iRandomEntity instanceof RandomEntity randomEntity2 && randomEntity2.getEntity() instanceof EntityWolf entityWolf) {
         if (!entityWolf.isTamed()) {
            return false;
         }

         EnumDyeColor enumDyeColor = entityWolf.getCollarColor();
         if (!OptiFineConfig.equalsOne(enumDyeColor, this.collarColors)) {
            return false;
         }
      }

      if (this.baby != null && iRandomEntity instanceof RandomEntity randomEntity3 && randomEntity3.getEntity() instanceof EntityLiving entityLiving && entityLiving.isChild() != this.baby) {
         return false;
      } else {
         if (this.moonPhases != null) {
            WorldClient worldClient = OptiFineConfig.getMinecraft().theWorld;
            if (worldClient != null) {
               int value5 = worldClient.getMoonPhase();
               if (!this.moonPhases.isInRange(value5)) {
                  return false;
               }
            }
         }

         if (this.dayTimes != null) {
            WorldClient worldClient2 = OptiFineConfig.getMinecraft().theWorld;
            if (worldClient2 != null) {
               int value6 = (int)worldClient2.getWorldInfo().getWorldTime();
               if (!this.dayTimes.isInRange(value6)) {
                  return false;
               }
            }
         }

         if (this.weatherList != null) {
            WorldClient worldClient3 = OptiFineConfig.getMinecraft().theWorld;
            if (worldClient3 != null) {
               Weather weather = Weather.getWeather(worldClient3, 0.0F);
               return OptiFineArrayUtils.contains(this.weatherList, weather);
            }
         }

         return true;
      }
   }

   public ResourceLocation getTextureLocation(ResourceLocation location, int value) {
      if (this.resourceLocations != null && this.resourceLocations.length != 0) {
         int value2 = 0;
         if (this.weights == null) {
            value2 = value % this.resourceLocations.length;
         } else {
            int value3 = value % this.sumAllWeights;

            for (int value4 = 0; value4 < this.sumWeights.length; value4++) {
               if (this.sumWeights[value4] > value3) {
                  value2 = value4;
                  break;
               }
            }
         }

         return this.resourceLocations[value2];
      } else {
         return location;
      }
   }
}
