import java.awt.image.BufferedImage;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;
import java.util.Random;
import java.util.Set;
import javax.imageio.ImageIO;
import net.minecraft.block.Block;
import net.minecraft.block.BlockRedstoneWire;
import net.minecraft.block.BlockStem;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockStateBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.ColorizerFoliage;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;

public class CustomColors {
   private static String paletteFormatDefault = "vanilla";
   private static CustomColormap waterColors = null;
   private static CustomColormap foliagePineColors = null;
   private static CustomColormap foliageBirchColors = null;
   private static CustomColormap swampFoliageColors = null;
   private static CustomColormap swampGrassColors = null;
   private static CustomColormap[] colorsBlockColormaps = null;
   private static CustomColormap[][] blockColormaps = null;
   private static CustomColormap skyColors = null;
   private static final CustomColorFader skyColorFader = new CustomColorFader();
   private static CustomColormap fogColors = null;
   private static final CustomColorFader fogColorFader = new CustomColorFader();
   private static CustomColormap underwaterColors = null;
   private static final CustomColorFader underwaterColorFader = new CustomColorFader();
   private static CustomColormap underlavaColors = null;
   private static final CustomColorFader underlavaColorFader = new CustomColorFader();
   private static LightMapPack[] lightMapPacks = null;
   private static int lightmapMinDimensionId = 0;
   private static CustomColormap redstoneColors = null;
   private static CustomColormap xpOrbColors = null;
   private static int xpOrbTime = -1;
   private static CustomColormap durabilityColors = null;
   private static CustomColormap stemColors = null;
   private static CustomColormap stemMelonColors = null;
   private static CustomColormap stemPumpkinColors = null;
   private static CustomColormap myceliumParticleColors = null;
   private static boolean useDefaultGrassFoliageColors = true;
   private static int particleWaterColor = -1;
   private static int particlePortalColor = -1;
   private static int lilyPadColor = -1;
   private static int expBarTextColor = -1;
   private static int bossTextColor = -1;
   private static int signTextColor = -1;
   private static Vec3 fogColorNether = null;
   private static Vec3 fogColorEnd = null;
   private static Vec3 skyColorEnd = null;
   private static int[] spawnEggPrimaryColors = null;
   private static int[] spawnEggSecondaryColors = null;
   private static float[][] wolfCollarColors = null;
   private static float[][] sheepColors = null;
   private static int[] textColors = null;
   private static int[] mapColorsOriginal = null;
   private static int[] potionColors = null;
   private static final IBlockState BLOCK_STATE_DIRT = Blocks.dirt.getDefaultState();
   private static final IBlockState BLOCK_STATE_WATER = Blocks.water.getDefaultState();
   public static Random random = new Random();
   private static final CustomColors.IColorizer COLORIZER_GRASS = new CustomColors.IColorizer() {
      @Override
      public int getColor(IBlockState state, IBlockAccess iBlockAccess, BlockPos pos) {
         BiomeGenBase biomeGenBase = CustomColors.getColorBiome(iBlockAccess, pos);
         return CustomColors.swampGrassColors != null && biomeGenBase == BiomeGenBase.swampland ? CustomColors.swampGrassColors.getColor(biomeGenBase, pos) : biomeGenBase.getGrassColorAtPos(pos);
      }

      @Override
      public boolean isFixedColor() {
         return false;
      }
   };
   private static final CustomColors.IColorizer COLORIZER_FOLIAGE = new CustomColors.IColorizer() {
      @Override
      public int getColor(IBlockState state, IBlockAccess iBlockAccess, BlockPos pos) {
         BiomeGenBase biomeGenBase = CustomColors.getColorBiome(iBlockAccess, pos);
         return CustomColors.swampFoliageColors != null && biomeGenBase == BiomeGenBase.swampland ? CustomColors.swampFoliageColors.getColor(biomeGenBase, pos) : biomeGenBase.getFoliageColorAtPos(pos);
      }

      @Override
      public boolean isFixedColor() {
         return false;
      }
   };
   private static final CustomColors.IColorizer COLORIZER_FOLIAGE_PINE = new CustomColors.IColorizer() {
      @Override
      public int getColor(IBlockState state, IBlockAccess iBlockAccess, BlockPos pos) {
         return CustomColors.foliagePineColors != null ? CustomColors.foliagePineColors.getColor(iBlockAccess, pos) : ColorizerFoliage.getFoliageColorPine();
      }

      @Override
      public boolean isFixedColor() {
         return CustomColors.foliagePineColors == null;
      }
   };
   private static final CustomColors.IColorizer COLORIZER_FOLIAGE_BIRCH = new CustomColors.IColorizer() {
      @Override
      public int getColor(IBlockState state, IBlockAccess iBlockAccess, BlockPos pos) {
         return CustomColors.foliageBirchColors != null ? CustomColors.foliageBirchColors.getColor(iBlockAccess, pos) : ColorizerFoliage.getFoliageColorBirch();
      }

      @Override
      public boolean isFixedColor() {
         return CustomColors.foliageBirchColors == null;
      }
   };
   private static final CustomColors.IColorizer COLORIZER_WATER = new CustomColors.IColorizer() {
      @Override
      public int getColor(IBlockState state, IBlockAccess iBlockAccess, BlockPos pos) {
         BiomeGenBase biomeGenBase = CustomColors.getColorBiome(iBlockAccess, pos);
         return CustomColors.waterColors != null ? CustomColors.waterColors.getColor(biomeGenBase, pos) : biomeGenBase.waterColorMultiplier;
      }

      @Override
      public boolean isFixedColor() {
         return false;
      }
   };

   public static void update() {
      paletteFormatDefault = "vanilla";
      waterColors = null;
      foliageBirchColors = null;
      foliagePineColors = null;
      swampGrassColors = null;
      swampFoliageColors = null;
      skyColors = null;
      fogColors = null;
      underwaterColors = null;
      underlavaColors = null;
      redstoneColors = null;
      xpOrbColors = null;
      xpOrbTime = -1;
      durabilityColors = null;
      stemColors = null;
      myceliumParticleColors = null;
      lightMapPacks = null;
      particleWaterColor = -1;
      particlePortalColor = -1;
      lilyPadColor = -1;
      expBarTextColor = -1;
      bossTextColor = -1;
      signTextColor = -1;
      fogColorNether = null;
      fogColorEnd = null;
      skyColorEnd = null;
      colorsBlockColormaps = null;
      blockColormaps = null;
      useDefaultGrassFoliageColors = true;
      spawnEggPrimaryColors = null;
      spawnEggSecondaryColors = null;
      wolfCollarColors = null;
      sheepColors = null;
      textColors = null;
      setMapColors(mapColorsOriginal);
      potionColors = null;
      paletteFormatDefault = getValidProperty("mcpatcher/color.properties", "palette.format", CustomColormap.FORMAT_STRINGS, "vanilla");
      String text = "mcpatcher/colormap/";
      String[] textArray = new String[]{"water.png", "watercolorX.png"};
      waterColors = getCustomColors(text, textArray, 256, 256);
      updateUseDefaultGrassFoliageColors();
      if (OptiFineConfig.axg()) {
         String[] textArray2 = new String[]{"pine.png", "pinecolor.png"};
         foliagePineColors = getCustomColors(text, textArray2, 256, 256);
         String[] textArray3 = new String[]{"birch.png", "birchcolor.png"};
         foliageBirchColors = getCustomColors(text, textArray3, 256, 256);
         String[] textArray4 = new String[]{"swampgrass.png", "swampgrasscolor.png"};
         swampGrassColors = getCustomColors(text, textArray4, 256, 256);
         String[] textArray5 = new String[]{"swampfoliage.png", "swampfoliagecolor.png"};
         swampFoliageColors = getCustomColors(text, textArray5, 256, 256);
         String[] textArray6 = new String[]{"sky0.png", "skycolor0.png"};
         skyColors = getCustomColors(text, textArray6, 256, 256);
         String[] textArray7 = new String[]{"fog0.png", "fogcolor0.png"};
         fogColors = getCustomColors(text, textArray7, 256, 256);
         String[] textArray8 = new String[]{"underwater.png", "underwatercolor.png"};
         underwaterColors = getCustomColors(text, textArray8, 256, 256);
         String[] textArray9 = new String[]{"underlava.png", "underlavacolor.png"};
         underlavaColors = getCustomColors(text, textArray9, 256, 256);
         String[] textArray10 = new String[]{"redstone.png", "redstonecolor.png"};
         redstoneColors = getCustomColors(text, textArray10, 16, 1);
         xpOrbColors = getCustomColors(text + "xporb.png", -1, -1);
         durabilityColors = getCustomColors(text + "durability.png", -1, -1);
         String[] textArray11 = new String[]{"stem.png", "stemcolor.png"};
         stemColors = getCustomColors(text, textArray11, 8, 1);
         stemPumpkinColors = getCustomColors(text + "pumpkinstem.png", 8, 1);
         stemMelonColors = getCustomColors(text + "melonstem.png", 8, 1);
         String[] textArray12 = new String[]{"myceliumparticle.png", "myceliumparticlecolor.png"};
         myceliumParticleColors = getCustomColors(text, textArray12, -1, -1);
         Pair pair = parseLightMapPacks();
         lightMapPacks = (LightMapPack[])pair.getLeft();
         lightmapMinDimensionId = (Integer)pair.getRight();
         readColorProperties("mcpatcher/color.properties");
         blockColormaps = readBlockColormaps(new String[]{text + "custom/", text + "blocks/"}, colorsBlockColormaps, 256, 256);
         updateUseDefaultGrassFoliageColors();
      }
   }

   private static String getValidProperty(String text, String text2, String[] textArray, String text3) {
      try {
         ResourceLocation location = new ResourceLocation(text);
         InputStream inputStream = OptiFineConfig.getResourceStream(location);
         if (inputStream == null) {
            return text3;
         } else {
            PropertiesOrdered propertiesOrdered = new PropertiesOrdered();
            propertiesOrdered.load(inputStream);
            inputStream.close();
            String text4 = propertiesOrdered.getProperty(text2);
            if (text4 == null) {
               return text3;
            } else {
               List list = Arrays.asList(textArray);
               if (!list.contains(text4)) {
                  warn("Invalid value: " + text2 + "=" + text4);
                  warn("Expected values: " + OptiFineConfig.arrayToString(textArray));
                  return text3;
               } else {
                  dbg(text2 + "=" + text4);
                  return text4;
               }
            }
         }
      } catch (FileNotFoundException fileNotFoundException) {
         return text3;
      } catch (IOException iOException) {
         iOException.printStackTrace();
         return text3;
      }
   }

   private static Pair<LightMapPack[], Integer> parseLightMapPacks() {
      String text = "mcpatcher/lightmap/world";
      String text2 = ".png";
      String[] textArray = ResUtils.collectFiles(text, text2);
      HashMap map = new HashMap();

      for (String text3 : textArray) {
         String text4 = StrUtils.removePrefixSuffix(text3, text, text2);
         int value = OptiFineConfig.parseInt(text4, Integer.MIN_VALUE);
         if (value == Integer.MIN_VALUE) {
            warn("Invalid dimension ID: " + text4 + ", path: " + text3);
         } else {
            map.put(value, text3);
         }
      }

      Set set = map.keySet();
      Integer[] integerValueArray = (Integer[])set.toArray(new Integer[0]);
      Arrays.sort(integerValueArray);
      if (integerValueArray.length == 0) {
         return new ImmutablePair(null, 0);
      }

      int value2 = integerValueArray[0];
      int value3 = integerValueArray[integerValueArray.length - 1];
      int value4 = value3 - value2 + 1;
      CustomColormap[] customColormapArray = new CustomColormap[value4];

      for (Integer integerValue : integerValueArray) {
         String text5 = (String)map.get(integerValue);
         CustomColormap customColormap = getCustomColors(text5, -1, -1);
         if (customColormap != null) {
            if (customColormap.getWidth() < 16) {
               warn("Invalid lightmap width: " + customColormap.getWidth() + ", path: " + text5);
            } else {
               int value5 = integerValue - value2;
               customColormapArray[value5] = customColormap;
            }
         }
      }

      LightMapPack[] lightMapPackArray = new LightMapPack[customColormapArray.length];

      for (int value6 = 0; value6 < customColormapArray.length; value6++) {
         CustomColormap customColormap2 = customColormapArray[value6];
         if (customColormap2 != null) {
            String text6 = customColormap2.name;
            String text7 = customColormap2.basePath;
            CustomColormap customColormap3 = getCustomColors(text7 + "/" + text6 + "_rain.png", -1, -1);
            CustomColormap customColormap4 = getCustomColors(text7 + "/" + text6 + "_thunder.png", -1, -1);
            LightMap lightMap = new LightMap(customColormap2);
            LightMap lightMap2 = customColormap3 != null ? new LightMap(customColormap3) : null;
            LightMap lightMap3 = customColormap4 != null ? new LightMap(customColormap4) : null;
            LightMapPack lightMapPack = new LightMapPack(lightMap, lightMap2, lightMap3);
            lightMapPackArray[value6] = lightMapPack;
         }
      }

      return new ImmutablePair(lightMapPackArray, value2);
   }

   private static int getTextureHeight(String text, int value) {
      try {
         InputStream inputStream = OptiFineConfig.getResourceStream(new ResourceLocation(text));
         if (inputStream == null) {
            return value;
         }

         BufferedImage bufferedImage = ImageIO.read(inputStream);
         inputStream.close();
         return bufferedImage == null ? value : bufferedImage.getHeight();
      } catch (IOException iOException) {
         return value;
      }
   }

   private static void readColorProperties(String text) {
      try {
         ResourceLocation location = new ResourceLocation(text);
         InputStream inputStream = OptiFineConfig.getResourceStream(location);
         if (inputStream == null) {
            return;
         }

         dbg("Loading " + text);
         PropertiesOrdered propertiesOrdered = new PropertiesOrdered();
         propertiesOrdered.load(inputStream);
         inputStream.close();
         particleWaterColor = readColor(propertiesOrdered, new String[]{"particle.water", "drop.water"});
         particlePortalColor = readColor(propertiesOrdered, "particle.portal");
         lilyPadColor = readColor(propertiesOrdered, "lilypad");
         expBarTextColor = readColor(propertiesOrdered, "text.xpbar");
         bossTextColor = readColor(propertiesOrdered, "text.boss");
         signTextColor = readColor(propertiesOrdered, "text.sign");
         fogColorNether = readColorVec3(propertiesOrdered, "fog.nether");
         fogColorEnd = readColorVec3(propertiesOrdered, "fog.end");
         skyColorEnd = readColorVec3(propertiesOrdered, "sky.end");
         colorsBlockColormaps = readCustomColormaps(propertiesOrdered, text);
         spawnEggPrimaryColors = readSpawnEggColors(propertiesOrdered, text, "egg.shell.", "Spawn egg shell");
         spawnEggSecondaryColors = readSpawnEggColors(propertiesOrdered, text, "egg.spots.", "Spawn egg spot");
         wolfCollarColors = readDyeColors(propertiesOrdered, text, "collar.", "Wolf collar");
         sheepColors = readDyeColors(propertiesOrdered, text, "sheep.", "Sheep");
         textColors = readTextColors(propertiesOrdered, text, "text.code.", "Text");
         int[] valueArray = readMapColors(propertiesOrdered, text, "map.", "Map");
         if (valueArray != null) {
            if (mapColorsOriginal == null) {
               mapColorsOriginal = getMapColors();
            }

            setMapColors(valueArray);
         }

         potionColors = readPotionColors(propertiesOrdered, text, "potion.", "Potion");
         xpOrbTime = OptiFineConfig.parseInt(propertiesOrdered.getProperty("xporb.time"), -1);
      } catch (FileNotFoundException fileNotFoundException) {
      } catch (IOException iOException) {
         iOException.printStackTrace();
      }
   }

   private static CustomColormap[] readCustomColormaps(Properties properties, String text) {
      ArrayList list = new ArrayList();
      String text2 = "palette.block.";
      HashMap map = new HashMap();

      for (String text3 : (Iterable<String>)(Iterable)properties.keySet()) {
         String text4 = properties.getProperty(text3);
         if (text3.startsWith(text2)) {
            map.put(text3, text4);
         }
      }

      String[] textArray = (String[])map.keySet().toArray(new String[0]);

      for (String text5 : textArray) {
         String text6 = properties.getProperty(text5);
         dbg("Block palette: " + text5 + " = " + text6);
         String text7 = text5.substring(text2.length());
         String text8 = TextureUtils.getBasePath(text);
         text7 = TextureUtils.fixResourcePath(text7, text8);
         CustomColormap customColormap = getCustomColors(text7, 256, 256);
         if (customColormap == null) {
            warn("Colormap not found: " + text7);
         } else {
            ConnectedParser connectedParser = new ConnectedParser("CustomColors");
            MatchBlock[] matchBlockArray = connectedParser.parseMatchBlocks(text6);
            if (matchBlockArray != null && matchBlockArray.length > 0) {
               for (MatchBlock matchBlock : matchBlockArray) {
                  customColormap.addMatchBlock(matchBlock);
               }

               list.add(customColormap);
            } else {
               warn("Invalid match blocks: " + text6);
            }
         }
      }

      return list.size() == 0 ? null : (CustomColormap[])list.toArray(new CustomColormap[0]);
   }

   private static CustomColormap[][] readBlockColormaps(String[] textArray, CustomColormap[] customColormapArray, int value, int value2) {
      String[] textArray2 = ResUtils.collectFiles(textArray, new String[]{".properties"});
      Arrays.sort(textArray2);
      ArrayList list = new ArrayList();

      for (String text : textArray2) {
         dbg("Block colormap: " + text);

         try {
            ResourceLocation location = new ResourceLocation("minecraft", text);
            InputStream inputStream = OptiFineConfig.getResourceStream(location);
            if (inputStream == null) {
               warn("File not found: " + text);
            } else {
               PropertiesOrdered propertiesOrdered = new PropertiesOrdered();
               propertiesOrdered.load(inputStream);
               inputStream.close();
               CustomColormap customColormap = new CustomColormap(propertiesOrdered, text, value, value2, paletteFormatDefault);
               if (customColormap.isValid(text) && customColormap.isValidMatchBlocks(text)) {
                  addToBlockList(customColormap, list);
               }
            }
         } catch (FileNotFoundException fileNotFoundException) {
            warn("File not found: " + text);
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      if (customColormapArray != null) {
         for (CustomColormap customColormap2 : customColormapArray) {
            addToBlockList(customColormap2, list);
         }
      }

      return list.size() == 0 ? null : blockListToArray(list);
   }

   private static void addToBlockList(CustomColormap customColormap, List list) {
      int[] valueArray = customColormap.getMatchBlockIds();
      if (valueArray != null && valueArray.length > 0) {
         for (int value : valueArray) {
            if (value < 0) {
               warn("Invalid block ID: " + value);
            } else {
               addToList(customColormap, list, value);
            }
         }
      } else {
         warn("No match blocks: " + OptiFineConfig.arrayToString(valueArray));
      }
   }

   private static void addToList(CustomColormap customColormap, List list, int value) {
      while (value >= list.size()) {
         list.add(null);
      }

      List list2 = (List)list.get(value);
      if (list2 == null) {
         list2 = new ArrayList();
         list.set(value, list2);
      }

      list2.add(customColormap);
   }

   private static CustomColormap[][] blockListToArray(List list) {
      CustomColormap[][] customColormapArray = new CustomColormap[list.size()][];

      for (int value = 0; value < list.size(); value++) {
         List list2 = (List)list.get(value);
         if (list2 != null) {
            CustomColormap[] customColormapArray2 = (CustomColormap[])list2.toArray(new CustomColormap[0]);
            customColormapArray[value] = customColormapArray2;
         }
      }

      return customColormapArray;
   }

   private static int readColor(Properties properties, String[] textArray) {
      for (String text : textArray) {
         int value = readColor(properties, text);
         if (value >= 0) {
            return value;
         }
      }

      return -1;
   }

   private static int readColor(Properties properties, String text) {
      String text2 = properties.getProperty(text);
      if (text2 == null) {
         return -1;
      }

      text2 = text2.trim();
      int value = parseColor(text2);
      if (value < 0) {
         warn("Invalid color: " + text + " = " + text2);
      } else {
         dbg(text + " = " + text2);
      }

      return value;
   }

   private static int parseColor(String text) {
      if (text == null) {
         return -1;
      }

      text = text.trim();

      try {
         return Integer.parseInt(text, 16) & 16777215;
      } catch (NumberFormatException numberFormatException) {
         return -1;
      }
   }

   private static Vec3 readColorVec3(Properties properties, String text) {
      int value = readColor(properties, text);
      if (value < 0) {
         return null;
      }

      int value2 = value >> 16 & 0xFF;
      int value3 = value >> 8 & 0xFF;
      int value4 = value & 0xFF;
      float floatValue = value2 / 255.0F;
      float floatValue2 = value3 / 255.0F;
      float floatValue3 = value4 / 255.0F;
      return new Vec3(floatValue, floatValue2, floatValue3);
   }

   private static CustomColormap getCustomColors(String text, String[] textArray, int value, int value2) {
      for (String text2 : textArray) {
         String text3 = text2;
         text3 = text + text3;
         CustomColormap customColormap = getCustomColors(text3, value, value2);
         if (customColormap != null) {
            return customColormap;
         }
      }

      return null;
   }

   public static CustomColormap getCustomColors(String text, int value, int value2) {
      try {
         ResourceLocation location = new ResourceLocation(text);
         if (!OptiFineConfig.hasResource(location)) {
            return null;
         }

         dbg("Colormap " + text);
         PropertiesOrdered propertiesOrdered = new PropertiesOrdered();
         String text2 = StrUtils.replaceSuffix(text, ".png", ".properties");
         ResourceLocation location2 = new ResourceLocation(text2);
         if (OptiFineConfig.hasResource(location2)) {
            InputStream inputStream = OptiFineConfig.getResourceStream(location2);
            propertiesOrdered.load(inputStream);
            inputStream.close();
            dbg("Colormap properties: " + text2);
         } else {
            propertiesOrdered.put("format", paletteFormatDefault);
            propertiesOrdered.put("source", text);
            text2 = text;
         }

         CustomColormap customColormap = new CustomColormap(propertiesOrdered, text2, value, value2, paletteFormatDefault);
         return !customColormap.isValid(text2) ? null : customColormap;
      } catch (Exception exception) {
         exception.printStackTrace();
         return null;
      }
   }

   public static void updateUseDefaultGrassFoliageColors() {
      useDefaultGrassFoliageColors = foliageBirchColors == null && foliagePineColors == null && swampGrassColors == null && swampFoliageColors == null && OptiFineConfig.axd() && OptiFineConfig.axf();
   }

   public static int getColorMultiplier(BakedQuad bakedQuad, IBlockState state, IBlockAccess iBlockAccess, BlockPos pos, RenderEnv renderEnv) {
      Block block = state.getBlock();
      IBlockState state2 = renderEnv.getBlockState();
      if (blockColormaps != null) {
         if (!bakedQuad.hasTintIndex()) {
            if (block == Blocks.grass) {
               state2 = BLOCK_STATE_DIRT;
            }

            if (block == Blocks.redstone_wire) {
               return -1;
            }
         }

         if (block == Blocks.double_plant && renderEnv.getMetadata() >= 8) {
            pos = pos.down();
            state2 = iBlockAccess.getBlockState(pos);
         }

         CustomColormap customColormap = getBlockColormap(state2);
         if (customColormap != null) {
            if (OptiFineConfig.axf() && !customColormap.isFixedColor()) {
               return getAverageColor(state, iBlockAccess, pos, customColormap, renderEnv.getColorizerBlockPosM());
            }

            return customColormap.getColor(iBlockAccess, pos);
         }
      }

      if (!bakedQuad.hasTintIndex()) {
         return -1;
      }

      if (block == Blocks.waterlily) {
         return getLilypadColorMultiplier(iBlockAccess, pos);
      }

      if (block == Blocks.redstone_wire) {
         return getRedstoneColor(renderEnv.getBlockState());
      }

      if (block instanceof BlockStem) {
         return getStemColor(block, iBlockAccess, pos, renderEnv);
      }

      if (useDefaultGrassFoliageColors) {
         return -1;
      }

      int value = renderEnv.getMetadata();
      CustomColors.IColorizer iColorizer;
      if (block == Blocks.grass || block == Blocks.tallgrass || block == Blocks.double_plant) {
         iColorizer = COLORIZER_GRASS;
      } else if (block == Blocks.double_plant) {
         iColorizer = COLORIZER_GRASS;
         if (value >= 8) {
            pos = pos.down();
         }
      } else if (block == Blocks.leaves) {
         switch (value & 3) {
            case 1:
               iColorizer = COLORIZER_FOLIAGE_PINE;
               break;
            case 2:
               iColorizer = COLORIZER_FOLIAGE_BIRCH;
               break;
            default:
               iColorizer = COLORIZER_FOLIAGE;
         }
      } else if (block == Blocks.leaves2) {
         iColorizer = COLORIZER_FOLIAGE;
      } else {
         if (block != Blocks.vine) {
            return -1;
         }

         iColorizer = COLORIZER_FOLIAGE;
      }

      return OptiFineConfig.axf() && !iColorizer.isFixedColor() ? getAverageColor(state, iBlockAccess, pos, iColorizer, renderEnv.getColorizerBlockPosM()) : iColorizer.getColor(state2, iBlockAccess, pos);
   }

   protected static BiomeGenBase getColorBiome(IBlockAccess iBlockAccess, BlockPos pos) {
      BiomeGenBase biomeGenBase = iBlockAccess.getBiomeGenForCoords(pos);
      if (biomeGenBase == BiomeGenBase.swampland && !OptiFineConfig.axd()) {
         biomeGenBase = BiomeGenBase.plains;
      }

      return biomeGenBase;
   }

   private static CustomColormap getBlockColormap(IBlockState state) {
      if (blockColormaps == null) {
         return null;
      } else if (!(state instanceof BlockStateBase blockStateBase)) {
         return null;
      } else {
         int value = blockStateBase.Id();
         if (value >= 0 && value < blockColormaps.length) {
            CustomColormap[] customColormapArray = blockColormaps[value];
            if (customColormapArray != null) {
               for (CustomColormap customColormap : customColormapArray) {
                  if (customColormap.matchesBlock(blockStateBase)) {
                     return customColormap;
                  }
               }
            }
         }

         return null;
      }
   }

   private static int getAverageColor(IBlockState state, IBlockAccess iBlockAccess, BlockPos pos, CustomColors.IColorizer iColorizer, BlockPosM blockPosM) {
      int value = 0;
      int value2 = 0;
      int value3 = 0;
      int value4 = pos.getX();
      int value5 = pos.getY();
      int value6 = pos.getZ();

      for (int value7 = value4 - 1; value7 <= value4 + 1; value7++) {
         for (int value8 = value6 - 1; value8 <= value6 + 1; value8++) {
            blockPosM.setXyz(value7, value5, value8);
            int value9 = iColorizer.getColor(state, iBlockAccess, blockPosM);
            value += value9 >> 16 & 0xFF;
            value2 += value9 >> 8 & 0xFF;
            value3 += value9 & 0xFF;
         }
      }

      int value10 = value / 9;
      int value11 = value2 / 9;
      int value12 = value3 / 9;
      return value10 << 16 | value11 << 8 | value12;
   }

   public static int getFluidColor(IBlockAccess iBlockAccess, IBlockState state, BlockPos pos, RenderEnv renderEnv) {
      Block block = state.getBlock();
      CustomColors.IColorizer iColorizer = getBlockColormap(state);
      if (iColorizer == null && state.getBlock().getMaterial() == Material.water) {
         iColorizer = COLORIZER_WATER;
      }

      return iColorizer == null ? block.colorMultiplier(iBlockAccess, pos, 0) : (OptiFineConfig.axf() && !iColorizer.isFixedColor() ? getAverageColor(state, iBlockAccess, pos, iColorizer, renderEnv.getColorizerBlockPosM()) : iColorizer.getColor(state, iBlockAccess, pos));
   }

   public static void updatePortalFX(EntityFX entityFX) {
      if (particlePortalColor >= 0) {
         int value = particlePortalColor;
         int value2 = value >> 16 & 0xFF;
         int value3 = value >> 8 & 0xFF;
         int value4 = value & 0xFF;
         float floatValue = value2 / 255.0F;
         float floatValue2 = value3 / 255.0F;
         float floatValue3 = value4 / 255.0F;
         entityFX.setRBGColorF(floatValue, floatValue2, floatValue3);
      }
   }

   public static void updateMyceliumFX(EntityFX entityFX) {
      if (myceliumParticleColors != null) {
         int value = myceliumParticleColors.getColorRandom();
         int value2 = value >> 16 & 0xFF;
         int value3 = value >> 8 & 0xFF;
         int value4 = value & 0xFF;
         float floatValue = value2 / 255.0F;
         float floatValue2 = value3 / 255.0F;
         float floatValue3 = value4 / 255.0F;
         entityFX.setRBGColorF(floatValue, floatValue2, floatValue3);
      }
   }

   private static int getRedstoneColor(IBlockState state) {
      if (redstoneColors == null) {
         return -1;
      }

      int value = getRedstoneLevel(state, 15);
      return redstoneColors.getColor(value);
   }

   public static void updateReddustFX(EntityFX entityFX, IBlockAccess iBlockAccess, double doubleValue, double doubleValue2, double doubleValue3) {
      if (redstoneColors != null) {
         IBlockState state = iBlockAccess.getBlockState(new BlockPos(doubleValue, doubleValue2, doubleValue3));
         int value = getRedstoneLevel(state, 15);
         int value2 = redstoneColors.getColor(value);
         int value3 = value2 >> 16 & 0xFF;
         int value4 = value2 >> 8 & 0xFF;
         int value5 = value2 & 0xFF;
         float floatValue = value3 / 255.0F;
         float floatValue2 = value4 / 255.0F;
         float floatValue3 = value5 / 255.0F;
         entityFX.setRBGColorF(floatValue, floatValue2, floatValue3);
      }
   }

   private static int getRedstoneLevel(IBlockState state, int value) {
      Block block = state.getBlock();
      if (!(block instanceof BlockRedstoneWire)) {
         return value;
      } else {
         return state.getValue(BlockRedstoneWire.POWER) instanceof Integer integerValue ? integerValue : value;
      }
   }

   public static float getXpOrbTimer(float floatValue) {
      if (xpOrbTime <= 0) {
         return floatValue;
      }

      float floatValue2 = 628.0F / xpOrbTime;
      return floatValue * floatValue2;
   }

   public static int getXpOrbColor(float floatValue) {
      if (xpOrbColors == null) {
         return -1;
      }

      int value = (int)Math.round((MathHelper.eS(floatValue) + 1.0F) * (xpOrbColors.getLength() - 1) / 2.0);
      return xpOrbColors.getColor(value);
   }

   public static int getDurabilityColor(int value) {
      if (durabilityColors == null) {
         return -1;
      }

      int value2 = value * durabilityColors.getLength() / 255;
      return durabilityColors.getColor(value2);
   }

   public static void updateWaterFX(EntityFX entityFX, IBlockAccess iBlockAccess, double doubleValue, double doubleValue2, double doubleValue3, RenderEnv renderEnv) {
      if (waterColors != null || blockColormaps != null || particleWaterColor >= 0) {
         BlockPos pos = new BlockPos(doubleValue, doubleValue2, doubleValue3);
         renderEnv.reset(BLOCK_STATE_WATER, pos);
         int value = getFluidColor(iBlockAccess, BLOCK_STATE_WATER, pos, renderEnv);
         int value2 = value >> 16 & 0xFF;
         int value3 = value >> 8 & 0xFF;
         int value4 = value & 0xFF;
         float floatValue = value2 / 255.0F;
         float floatValue2 = value3 / 255.0F;
         float floatValue3 = value4 / 255.0F;
         if (particleWaterColor >= 0) {
            int value5 = particleWaterColor >> 16 & 0xFF;
            int value6 = particleWaterColor >> 8 & 0xFF;
            int value7 = particleWaterColor & 0xFF;
            floatValue *= value5 / 255.0F;
            floatValue2 *= value6 / 255.0F;
            floatValue3 *= value7 / 255.0F;
         }

         entityFX.setRBGColorF(floatValue, floatValue2, floatValue3);
      }
   }

   private static int getLilypadColorMultiplier(IBlockAccess iBlockAccess, BlockPos pos) {
      return lilyPadColor < 0 ? Blocks.waterlily.colorMultiplier(iBlockAccess, pos) : lilyPadColor;
   }

   private static Vec3 getFogColorNether(Vec3 vec) {
      return fogColorNether == null ? vec : fogColorNether;
   }

   private static Vec3 getFogColorEnd(Vec3 vec) {
      return fogColorEnd == null ? vec : fogColorEnd;
   }

   private static Vec3 x(Vec3 vec) {
      return skyColorEnd == null ? vec : skyColorEnd;
   }

   public static Vec3 getSkyColor(Vec3 vec, IBlockAccess iBlockAccess, double doubleValue, double doubleValue2, double doubleValue3) {
      if (skyColors == null) {
         return vec;
      }

      int value = skyColors.getColorSmooth(iBlockAccess, doubleValue, doubleValue2, doubleValue3, 3);
      int value2 = value >> 16 & 0xFF;
      int value3 = value >> 8 & 0xFF;
      int value4 = value & 0xFF;
      float floatValue = value2 / 255.0F;
      float floatValue2 = value3 / 255.0F;
      float floatValue3 = value4 / 255.0F;
      float floatValue4 = (float)vec.xCoord / 0.5F;
      float floatValue5 = (float)vec.yCoord / 0.66275F;
      float floatValue6 = (float)vec.zCoord;
      floatValue *= floatValue4;
      floatValue2 *= floatValue5;
      floatValue3 *= floatValue6;
      return skyColorFader.getColor(floatValue, floatValue2, floatValue3);
   }

   private static Vec3 getFogColor(Vec3 vec, IBlockAccess iBlockAccess, double doubleValue, double doubleValue2, double doubleValue3) {
      if (fogColors == null) {
         return vec;
      }

      int value = fogColors.getColorSmooth(iBlockAccess, doubleValue, doubleValue2, doubleValue3, 3);
      int value2 = value >> 16 & 0xFF;
      int value3 = value >> 8 & 0xFF;
      int value4 = value & 0xFF;
      float floatValue = value2 / 255.0F;
      float floatValue2 = value3 / 255.0F;
      float floatValue3 = value4 / 255.0F;
      float floatValue4 = (float)vec.xCoord / 0.753F;
      float floatValue5 = (float)vec.yCoord / 0.8471F;
      float floatValue6 = (float)vec.zCoord;
      floatValue *= floatValue4;
      floatValue2 *= floatValue5;
      floatValue3 *= floatValue6;
      return fogColorFader.getColor(floatValue, floatValue2, floatValue3);
   }

   public static Vec3 getUnderwaterColor(IBlockAccess iBlockAccess, double doubleValue, double doubleValue2, double doubleValue3) {
      return getUnderFluidColor(iBlockAccess, doubleValue, doubleValue2, doubleValue3, underwaterColors, underwaterColorFader);
   }

   public static Vec3 getUnderlavaColor(IBlockAccess iBlockAccess, double doubleValue, double doubleValue2, double doubleValue3) {
      return getUnderFluidColor(iBlockAccess, doubleValue, doubleValue2, doubleValue3, underlavaColors, underlavaColorFader);
   }

   public static Vec3 getUnderFluidColor(IBlockAccess iBlockAccess, double doubleValue, double doubleValue2, double doubleValue3, CustomColormap customColormap, CustomColorFader customColorFader) {
      if (customColormap == null) {
         return null;
      }

      int value = customColormap.getColorSmooth(iBlockAccess, doubleValue, doubleValue2, doubleValue3, 3);
      int value2 = value >> 16 & 0xFF;
      int value3 = value >> 8 & 0xFF;
      int value4 = value & 0xFF;
      float floatValue = value2 / 255.0F;
      float floatValue2 = value3 / 255.0F;
      float floatValue3 = value4 / 255.0F;
      return customColorFader.getColor(floatValue, floatValue2, floatValue3);
   }

   private static int getStemColor(Block block, IBlockAccess iBlockAccess, BlockPos pos, RenderEnv renderEnv) {
      CustomColormap customColormap = stemColors;
      if (block == Blocks.pumpkin_stem && stemPumpkinColors != null) {
         customColormap = stemPumpkinColors;
      }

      if (block == Blocks.melon_stem && stemMelonColors != null) {
         customColormap = stemMelonColors;
      }

      if (customColormap == null) {
         return -1;
      }

      int value = renderEnv.getMetadata();
      return customColormap.getColor(value);
   }

   public static boolean updateLightmap(World world, float floatValue, int[] valueArray, boolean flag, float floatValue2) {
      if (world == null) {
         return false;
      } else if (lightMapPacks == null) {
         return false;
      } else {
         int value = world.provider.getDimensionId();
         int value2 = value - lightmapMinDimensionId;
         if (value2 >= 0 && value2 < lightMapPacks.length) {
            LightMapPack lightMapPack = lightMapPacks[value2];
            return lightMapPack != null && lightMapPack.updateLightmap(world, floatValue, valueArray, flag, floatValue2);
         } else {
            return false;
         }
      }
   }

   public static Vec3 getWorldFogColor(Vec3 vec, World world, Entity entity, float floatValue) {
      int value = world.provider.getDimensionId();
      switch (value) {
         case -1:
            vec = getFogColorNether(vec);
            break;
         case 0:
            Minecraft mc = Minecraft.getMinecraft();
            vec = getFogColor(vec, mc.theWorld, entity.posX, entity.posY + 1.0, entity.posZ);
            break;
         case 1:
            vec = getFogColorEnd(vec);
      }

      return vec;
   }

   public static Vec3 getWorldSkyColor(Vec3 vec, World world, Entity entity, float floatValue) {
      int value = world.provider.getDimensionId();
      switch (value) {
         case 0:
            Minecraft mc = Minecraft.getMinecraft();
            vec = getSkyColor(vec, mc.theWorld, entity.posX, entity.posY + 1.0, entity.posZ);
            break;
         case 1:
            vec = x(vec);
      }

      return vec;
   }

   private static int[] readSpawnEggColors(Properties properties, String text, String text2, String text3) {
      ArrayList list = new ArrayList();
      Set set = properties.keySet();
      int value = 0;

      for (String text4 : (Iterable<String>)set) {
         String text5 = properties.getProperty(text4);
         if (text4.startsWith(text2)) {
            String text6 = StrUtils.removePrefix(text4, text2);
            int value2 = EntityUtils.getEntityIdByName(text6);
            if (value2 < 0) {
               warn("Invalid spawn egg name: " + text4);
            } else {
               int value3 = parseColor(text5);
               if (value3 < 0) {
                  warn("Invalid spawn egg color: " + text4 + " = " + text5);
               } else {
                  while (list.size() <= value2) {
                     list.add(-1);
                  }

                  list.set(value2, value3);
                  value++;
               }
            }
         }
      }

      if (value <= 0) {
         return null;
      }

      dbg(text3 + " colors: " + value);
      int[] valueArray = new int[list.size()];

      for (int value4 = 0; value4 < valueArray.length; value4++) {
         valueArray[value4] = (Integer)list.get(value4);
      }

      return valueArray;
   }

   private static int getSpawnEggColor(ItemMonsterPlacer itemMonsterPlacer, ItemStack stack, int value, int value2) {
      int value3 = stack.getMetadata();
      int[] valueArray = value == 0 ? spawnEggPrimaryColors : spawnEggSecondaryColors;
      if (valueArray == null) {
         return value2;
      } else if (value3 >= 0 && value3 < valueArray.length) {
         int value4 = valueArray[value3];
         return value4 < 0 ? value2 : value4;
      } else {
         return value2;
      }
   }

   public static int getColorFromItemStack(ItemStack stack, int value, int value2) {
      if (stack == null) {
         return value2;
      }

      Item item = stack.getItem();
      return item == null ? value2 : (item instanceof ItemMonsterPlacer ? getSpawnEggColor((ItemMonsterPlacer)item, stack, value, value2) : value2);
   }

   private static float[][] readDyeColors(Properties properties, String text, String text2, String text3) {
      EnumDyeColor[] enumDyeColorArray = EnumDyeColor.values();
      HashMap map = new HashMap();

      for (EnumDyeColor enumDyeColor : enumDyeColorArray) {
         map.put(enumDyeColor.getName(), enumDyeColor);
      }

      float[][] floatValueArray = new float[enumDyeColorArray.length][];
      int value = 0;

      for (String text4 : (Iterable<String>)(Iterable)properties.keySet()) {
         String text5 = properties.getProperty(text4);
         if (text4.startsWith(text2)) {
            String text6 = StrUtils.removePrefix(text4, text2);
            if (text6.equals("lightBlue")) {
               text6 = "light_blue";
            }

            EnumDyeColor enumDyeColor2 = (EnumDyeColor)map.get(text6);
            int value2 = parseColor(text5);
            if (enumDyeColor2 != null && value2 >= 0) {
               float[] floatValueArray2 = new float[]{(value2 >> 16 & 0xFF) / 255.0F, (value2 >> 8 & 0xFF) / 255.0F, (value2 & 0xFF) / 255.0F};
               floatValueArray[enumDyeColor2.ordinal()] = floatValueArray2;
               value++;
            } else {
               warn("Invalid color: " + text4 + " = " + text5);
            }
         }
      }

      if (value <= 0) {
         return null;
      }

      dbg(text3 + " colors: " + value);
      return floatValueArray;
   }

   private static float[] getDyeColors(EnumDyeColor enumDyeColor, float[][] floatValueArray, float[] floatValueArray2) {
      if (floatValueArray == null) {
         return floatValueArray2;
      }

      if (enumDyeColor == null) {
         return floatValueArray2;
      }

      float[] floatValueArray3 = floatValueArray[enumDyeColor.ordinal()];
      return floatValueArray3 == null ? floatValueArray2 : floatValueArray3;
   }

   public static float[] getWolfCollarColors(EnumDyeColor enumDyeColor, float[] floatValueArray) {
      return getDyeColors(enumDyeColor, wolfCollarColors, floatValueArray);
   }

   public static float[] getSheepColors(EnumDyeColor enumDyeColor, float[] floatValueArray) {
      return getDyeColors(enumDyeColor, sheepColors, floatValueArray);
   }

   private static int[] readTextColors(Properties properties, String text, String text2, String text3) {
      int[] valueArray = new int[32];
      Arrays.fill(valueArray, -1);
      int value = 0;

      for (String text4 : (Iterable<String>)(Iterable)properties.keySet()) {
         String text5 = properties.getProperty(text4);
         if (text4.startsWith(text2)) {
            String text6 = StrUtils.removePrefix(text4, text2);
            int value2 = OptiFineConfig.parseInt(text6, -1);
            int value3 = parseColor(text5);
            if (value2 >= 0 && value2 < valueArray.length && value3 >= 0) {
               valueArray[value2] = value3;
               value++;
            } else {
               warn("Invalid color: " + text4 + " = " + text5);
            }
         }
      }

      if (value <= 0) {
         return null;
      }

      dbg(text3 + " colors: " + value);
      return valueArray;
   }

   public static int getTextColor(int value, int value2) {
      if (textColors == null) {
         return value2;
      } else if (value >= 0 && value < textColors.length) {
         int value3 = textColors[value];
         return value3 < 0 ? value2 : value3;
      } else {
         return value2;
      }
   }

   private static int[] readMapColors(Properties properties, String text, String text2, String text3) {
      int[] valueArray = new int[MapColor.mapColorArray.length];
      Arrays.fill(valueArray, -1);
      int value = 0;

      for (String text4 : (Iterable<String>)(Iterable)properties.keySet()) {
         String text5 = properties.getProperty(text4);
         if (text4.startsWith(text2)) {
            String text6 = StrUtils.removePrefix(text4, text2);
            int value2 = getMapColorIndex(text6);
            int value3 = parseColor(text5);
            if (value2 >= 0 && value2 < valueArray.length && value3 >= 0) {
               valueArray[value2] = value3;
               value++;
            } else {
               warn("Invalid color: " + text4 + " = " + text5);
            }
         }
      }

      if (value <= 0) {
         return null;
      }

      dbg(text3 + " colors: " + value);
      return valueArray;
   }

   private static int[] readPotionColors(Properties properties, String text, String text2, String text3) {
      int[] valueArray = new int[Potion.potionTypes.length];
      Arrays.fill(valueArray, -1);
      int value = 0;

      for (String text4 : (Iterable<String>)(Iterable)properties.keySet()) {
         String text5 = properties.getProperty(text4);
         if (text4.startsWith(text2)) {
            int value2 = getPotionId(text4);
            int value3 = parseColor(text5);
            if (value2 >= 0 && value2 < valueArray.length && value3 >= 0) {
               valueArray[value2] = value3;
               value++;
            } else {
               warn("Invalid color: " + text4 + " = " + text5);
            }
         }
      }

      if (value <= 0) {
         return null;
      }

      dbg(text3 + " colors: " + value);
      return valueArray;
   }

   private static int getPotionId(String text) {
      if (text.equals("potion.water")) {
         return 0;
      }

      Potion[] potionArray = Potion.potionTypes;

      for (Potion potion : potionArray) {
         if (potion != null && potion.getName().equals(text)) {
            return potion.getId();
         }
      }

      return -1;
   }

   public static int getPotionColor(int value, int value2) {
      if (potionColors == null) {
         return value2;
      } else if (value >= 0 && value < potionColors.length) {
         int value3 = potionColors[value];
         return value3 < 0 ? value2 : value3;
      } else {
         return value2;
      }
   }

   private static int getMapColorIndex(String text) {
      return text == null
         ? -1
         : (
            text.equals("net/minecraft/block/BlockSeaLantern")
               ? MapColor.airColor.colorIndex
               : (
                  text.equals("grass")
                     ? MapColor.grassColor.colorIndex
                     : (
                        text.equals("sand")
                           ? MapColor.sandColor.colorIndex
                           : (
                              text.equals("cloth")
                                 ? MapColor.clothColor.colorIndex
                                 : (
                                    text.equals("tnt")
                                       ? MapColor.tntColor.colorIndex
                                       : (
                                          text.equals("ice")
                                             ? MapColor.iceColor.colorIndex
                                             : (
                                                text.equals("iron")
                                                   ? MapColor.ironColor.colorIndex
                                                   : (
                                                      text.equals("foliage")
                                                         ? MapColor.foliageColor.colorIndex
                                                         : (
                                                            text.equals("clay")
                                                               ? MapColor.clayColor.colorIndex
                                                               : (
                                                                  text.equals("dirt")
                                                                     ? MapColor.dirtColor.colorIndex
                                                                     : (
                                                                        text.equals("stone")
                                                                           ? MapColor.stoneColor.colorIndex
                                                                           : (
                                                                              text.equals("water")
                                                                                 ? MapColor.waterColor.colorIndex
                                                                                 : (
                                                                                    text.equals("wood")
                                                                                       ? MapColor.woodColor.colorIndex
                                                                                       : (
                                                                                          text.equals("quartz")
                                                                                             ? MapColor.quartzColor.colorIndex
                                                                                             : (
                                                                                                text.equals("gold")
                                                                                                   ? MapColor.goldColor.colorIndex
                                                                                                   : (
                                                                                                      text.equals("diamond")
                                                                                                         ? MapColor.diamondColor.colorIndex
                                                                                                         : (
                                                                                                            text.equals("lapis")
                                                                                                               ? MapColor.lapisColor.colorIndex
                                                                                                               : (
                                                                                                                  text.equals("emerald")
                                                                                                                     ? MapColor.emeraldColor.colorIndex
                                                                                                                     : (
                                                                                                                        text.equals("podzol")
                                                                                                                           ? MapColor.obsidianColor.colorIndex
                                                                                                                           : (
                                                                                                                              text.equals("netherrack")
                                                                                                                                 ? MapColor.netherrackColor.colorIndex
                                                                                                                                 : (
                                                                                                                                    text.equals("snow")
                                                                                                                                          || text.equals(
                                                                                                                                             "white"
                                                                                                                                          )
                                                                                                                                       ? MapColor.snowColor.colorIndex
                                                                                                                                       : (
                                                                                                                                          text.equals("adobe")
                                                                                                                                                || text.equals(
                                                                                                                                                   "orange"
                                                                                                                                                )
                                                                                                                                             ? MapColor.adobeColor
                                                                                                                                                .colorIndex
                                                                                                                                             : (
                                                                                                                                                text.equals(
                                                                                                                                                      "magenta"
                                                                                                                                                   )
                                                                                                                                                   ? MapColor.magentaColor
                                                                                                                                                      .colorIndex
                                                                                                                                                   : (
                                                                                                                                                      !text.equals(
                                                                                                                                                               "light_blue"
                                                                                                                                                            )
                                                                                                                                                            && !text.equals(
                                                                                                                                                               "lightBlue"
                                                                                                                                                            )
                                                                                                                                                         ? (
                                                                                                                                                            text.equals(
                                                                                                                                                                  "yellow"
                                                                                                                                                               )
                                                                                                                                                               ? MapColor.yellowColor
                                                                                                                                                                  .colorIndex
                                                                                                                                                               : (
                                                                                                                                                                  text.equals(
                                                                                                                                                                        "lime"
                                                                                                                                                                     )
                                                                                                                                                                     ? MapColor.limeColor
                                                                                                                                                                        .colorIndex
                                                                                                                                                                     : (
                                                                                                                                                                        text.equals(
                                                                                                                                                                              "pink"
                                                                                                                                                                           )
                                                                                                                                                                           ? MapColor.pinkColor
                                                                                                                                                                              .colorIndex
                                                                                                                                                                           : (
                                                                                                                                                                              text.equals(
                                                                                                                                                                                    "gray"
                                                                                                                                                                                 )
                                                                                                                                                                                 ? MapColor.grayColor
                                                                                                                                                                                    .colorIndex
                                                                                                                                                                                 : (
                                                                                                                                                                                    text.equals(
                                                                                                                                                                                          "silver"
                                                                                                                                                                                       )
                                                                                                                                                                                       ? MapColor.silverColor
                                                                                                                                                                                          .colorIndex
                                                                                                                                                                                       : (
                                                                                                                                                                                          text.equals(
                                                                                                                                                                                                "cyan"
                                                                                                                                                                                             )
                                                                                                                                                                                             ? MapColor.cyanColor
                                                                                                                                                                                                .colorIndex
                                                                                                                                                                                             : (
                                                                                                                                                                                                text.equals(
                                                                                                                                                                                                      "purple"
                                                                                                                                                                                                   )
                                                                                                                                                                                                   ? MapColor.purpleColor
                                                                                                                                                                                                      .colorIndex
                                                                                                                                                                                                   : (
                                                                                                                                                                                                      text.equals(
                                                                                                                                                                                                            "blue"
                                                                                                                                                                                                         )
                                                                                                                                                                                                         ? MapColor.blueColor
                                                                                                                                                                                                            .colorIndex
                                                                                                                                                                                                         : (
                                                                                                                                                                                                            text.equals(
                                                                                                                                                                                                                  "brown"
                                                                                                                                                                                                               )
                                                                                                                                                                                                               ? MapColor.brownColor
                                                                                                                                                                                                                  .colorIndex
                                                                                                                                                                                                               : (
                                                                                                                                                                                                                  text.equals(
                                                                                                                                                                                                                        "green"
                                                                                                                                                                                                                     )
                                                                                                                                                                                                                     ? MapColor.greenColor
                                                                                                                                                                                                                        .colorIndex
                                                                                                                                                                                                                     : (
                                                                                                                                                                                                                        text.equals(
                                                                                                                                                                                                                              "red"
                                                                                                                                                                                                                           )
                                                                                                                                                                                                                           ? MapColor.redColor
                                                                                                                                                                                                                              .colorIndex
                                                                                                                                                                                                                           : (
                                                                                                                                                                                                                              text.equals(
                                                                                                                                                                                                                                    "black"
                                                                                                                                                                                                                                 )
                                                                                                                                                                                                                                 ? MapColor.blackColor
                                                                                                                                                                                                                                    .colorIndex
                                                                                                                                                                                                                                 : -1
                                                                                                                                                                                                                           )
                                                                                                                                                                                                                     )
                                                                                                                                                                                                               )
                                                                                                                                                                                                         )
                                                                                                                                                                                                   )
                                                                                                                                                                                             )
                                                                                                                                                                                       )
                                                                                                                                                                                 )
                                                                                                                                                                           )
                                                                                                                                                                     )
                                                                                                                                                               )
                                                                                                                                                         )
                                                                                                                                                         : MapColor.lightBlueColor
                                                                                                                                                            .colorIndex
                                                                                                                                                   )
                                                                                                                                             )
                                                                                                                                       )
                                                                                                                                 )
                                                                                                                           )
                                                                                                                     )
                                                                                                               )
                                                                                                         )
                                                                                                   )
                                                                                             )
                                                                                       )
                                                                                 )
                                                                           )
                                                                     )
                                                               )
                                                         )
                                                   )
                                             )
                                       )
                                 )
                           )
                     )
               )
         );
   }

   private static int[] getMapColors() {
      MapColor[] mapColorArray = MapColor.mapColorArray;
      int[] valueArray = new int[mapColorArray.length];
      Arrays.fill(valueArray, -1);

      for (int value = 0; value < mapColorArray.length && value < valueArray.length; value++) {
         MapColor mapColor = mapColorArray[value];
         if (mapColor != null) {
            valueArray[value] = mapColor.colorValue;
         }
      }

      return valueArray;
   }

   private static void setMapColors(int[] valueArray) {
      if (valueArray != null) {
         MapColor[] mapColorArray = MapColor.mapColorArray;
         boolean flag = false;

         for (int value = 0; value < mapColorArray.length && value < valueArray.length; value++) {
            MapColor mapColor = mapColorArray[value];
            if (mapColor != null) {
               int value2 = valueArray[value];
               if (value2 >= 0 && mapColor.colorValue != value2) {
                  mapColor.colorValue = value2;
                  flag = true;
               }
            }
         }

         if (flag) {
            Minecraft.getMinecraft().getTextureManager().Wt();
         }
      }
   }

   private static void dbg(String text) {
      OptiFineConfig.dbg("CustomColors: " + text);
   }

   private static void warn(String text) {
      OptiFineConfig.warn("CustomColors: " + text);
   }

   public static int getExpBarTextColor(int value) {
      return expBarTextColor < 0 ? value : expBarTextColor;
   }

   public static int getBossTextColor(int value) {
      return bossTextColor < 0 ? value : bossTextColor;
   }

   public static int getSignTextColor(int value) {
      return signTextColor < 0 ? value : signTextColor;
   }

   public interface IColorizer {
      int getColor(IBlockState state, IBlockAccess iBlockAccess, BlockPos pos);

      boolean isFixedColor();
   }
}
