import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.IStringSerializable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.BiomeGenBase;

public class ConnectedParser {
   private String context = null;
   public static final VillagerProfession[] PROFESSIONS_INVALID = new VillagerProfession[0];
   public static final EnumDyeColor[] DYE_COLORS_INVALID = new EnumDyeColor[0];
   private static final INameGetter<Enum> NAME_GETTER_ENUM = Enum::name;
   private static final INameGetter<EnumDyeColor> NAME_GETTER_DYE_COLOR = EnumDyeColor::getName;

   public ConnectedParser(String text) {
      this.context = text;
   }

   public String parseName(String text) {
      String text2 = text;
      int value = text.lastIndexOf(47);
      if (value >= 0) {
         text2 = text.substring(value + 1);
      }

      int value2 = text2.lastIndexOf(46);
      if (value2 >= 0) {
         text2 = text2.substring(0, value2);
      }

      return text2;
   }

   public String parseBasePath(String text) {
      int value = text.lastIndexOf(47);
      return value < 0 ? "" : text.substring(0, value);
   }

   public MatchBlock[] parseMatchBlocks(String text) {
      if (text == null) {
         return null;
      }

      ArrayList list = new ArrayList();
      String[] textArray = OptiFineConfig.z(text, " ");

      for (String text2 : textArray) {
         MatchBlock[] matchBlockArray = this.parseMatchBlock(text2);
         if (matchBlockArray != null) {
            list.addAll(Arrays.asList(matchBlockArray));
         }
      }

      return (MatchBlock[])list.toArray(new MatchBlock[0]);
   }

   public IBlockState parseBlockState(String text, IBlockState state) {
      MatchBlock[] matchBlockArray = this.parseMatchBlock(text);
      if (matchBlockArray == null) {
         return state;
      }

      if (matchBlockArray.length != 1) {
         return state;
      }

      MatchBlock matchBlock = matchBlockArray[0];
      int value = matchBlock.getBlockId();
      Block block = Block.bf(value);
      return block.getDefaultState();
   }

   public MatchBlock[] parseMatchBlock(String text) {
      if (text == null) {
         return null;
      }

      text = text.trim();
      if (text.length() == 0) {
         return null;
      }

      String[] textArray = OptiFineConfig.z(text, ":");
      String text2 = "minecraft";
      byte byteValue = 0;
      if (textArray.length > 1 && this.isFullBlockName(textArray)) {
         text2 = textArray[0];
         byteValue = 1;
      } else {
         text2 = "minecraft";
         byteValue = 0;
      }

      String text3 = textArray[byteValue];
      String[] textArray2 = Arrays.copyOfRange(textArray, byteValue + 1, textArray.length);
      Block[] blockArray = this.parseBlockPart(text2, text3);
      if (blockArray == null) {
         return null;
      }

      MatchBlock[] matchBlockArray = new MatchBlock[blockArray.length];

      for (int value = 0; value < blockArray.length; value++) {
         Block block = blockArray[value];
         int value2 = Block.getIdFromBlock(block);
         int[] valueArray = null;
         if (textArray2.length > 0) {
            valueArray = this.parseBlockMetadatas(block, textArray2);
            if (valueArray == null) {
               return null;
            }
         }

         MatchBlock matchBlock = new MatchBlock(value2, valueArray);
         matchBlockArray[value] = matchBlock;
      }

      return matchBlockArray;
   }

   public boolean isFullBlockName(String[] textArray) {
      if (textArray.length < 2) {
         return false;
      }

      String text = textArray[1];
      return text.length() >= 1 && !this.startsWithDigit(text) && !text.contains("=");
   }

   public boolean startsWithDigit(String text) {
      if (text == null) {
         return false;
      }

      if (text.length() < 1) {
         return false;
      }

      char character = text.charAt(0);
      return Character.isDigit(character);
   }

   public Block[] parseBlockPart(String text, String text2) {
      if (this.startsWithDigit(text2)) {
         int[] valueArray = this.parseIntList(text2);
         if (valueArray == null) {
            return null;
         }

         Block[] blockArray = new Block[valueArray.length];

         for (int value = 0; value < valueArray.length; value++) {
            int value2 = valueArray[value];
            Block block = Block.bf(value2);
            if (block == null) {
               this.warn("Block not found for id: " + value2);
               return null;
            }

            blockArray[value] = block;
         }

         return blockArray;
      } else {
         String text3 = text + ":" + text2;
         Block block2 = Block.getBlockFromName(text3);
         if (block2 == null) {
            this.warn("Block not found for name: " + text3);
            return null;
         } else {
            return new Block[]{block2};
         }
      }
   }

   public int[] parseBlockMetadatas(Block block, String[] textArray) {
      if (textArray.length == 0) {
         return null;
      }

      String text = textArray[0];
      if (this.startsWithDigit(text)) {
         return this.parseIntList(text);
      }

      IBlockState state = block.getDefaultState();
      Collection collection = state.getPropertyNames();
      HashMap map = new HashMap();

      for (String text2 : textArray) {
         if (text2.length() > 0) {
            String[] textArray2 = OptiFineConfig.z(text2, "=");
            if (textArray2.length != 2) {
               this.warn("Invalid block property: " + text2);
               return null;
            }

            String text3 = textArray2[0];
            String text4 = textArray2[1];
            IProperty iProperty = ConnectedProperties.getProperty(text3, collection);
            if (iProperty == null) {
               this.warn("Property not found: " + text3 + ", block: " + block);
               return null;
            }

            List list = (List)map.get(text3);
            if (list == null) {
               list = new ArrayList();
               map.put(iProperty, list);
            }

            String[] textArray3 = OptiFineConfig.z(text4, ",");

            for (String text5 : textArray3) {
               Comparable comparable = parsePropertyValue(iProperty, text5);
               if (comparable == null) {
                  this.warn("Property value not found: " + text5 + ", property: " + text3 + ", block: " + block);
                  return null;
               }

               list.add(comparable);
            }
         }
      }

      if (map.isEmpty()) {
         return null;
      }

      ArrayList list2 = new ArrayList();

      for (int value = 0; value < 16; value++) {
         try {
            IBlockState state2 = this.getStateFromMeta(block, value);
            if (this.matchState(state2, map)) {
               list2.add(value);
            }
         } catch (IllegalArgumentException illegalArgumentException) {
         }
      }

      if (list2.size() == 16) {
         return null;
      }

      int[] valueArray = new int[list2.size()];

      for (int value2 = 0; value2 < valueArray.length; value2++) {
         valueArray[value2] = (Integer)list2.get(value2);
      }

      return valueArray;
   }

   private IBlockState getStateFromMeta(Block block, int value) {
      try {
         IBlockState state = block.getStateFromMeta(value);
         if (block == Blocks.double_plant && value > 7) {
            IBlockState state2 = block.getStateFromMeta(value & 7);
            state = state.withProperty(BlockDoublePlant.VARIANT, state2.getValue(BlockDoublePlant.VARIANT));
         }

         return state;
      } catch (IllegalArgumentException illegalArgumentException) {
         return block.getDefaultState();
      }
   }

   public static Comparable parsePropertyValue(IProperty iProperty, String text) {
      Class clazz = iProperty.getValueClass();
      Comparable comparable = parseValue(text, clazz);
      if (comparable == null) {
         Collection collection = iProperty.getAllowedValues();
         comparable = getPropertyValue(text, collection);
      }

      return comparable;
   }

   public static Comparable getPropertyValue(String text, Collection<Comparable> collection) {
      for (Comparable comparable : collection) {
         if (getValueName(comparable).equals(text)) {
            return comparable;
         }
      }

      return null;
   }

   private static Object getValueName(Comparable comparable) {
      return comparable instanceof IStringSerializable iStringSerializable ? iStringSerializable.getName() : comparable.toString();
   }

   public static Comparable parseValue(String text, Class clazz) {
      return clazz == String.class
         ? text
         : (Comparable)(
            clazz == Boolean.class
               ? Boolean.valueOf(text)
               : clazz == Float.class
                  ? Float.parseFloat(text)
                  : (
                     clazz == Double.class
                        ? Double.parseDouble(text)
                        : (clazz == Integer.class ? Integer.parseInt(text) : clazz == Long.class ? Long.valueOf(text) : null)
                  )
         );
   }

   public boolean matchState(IBlockState state, Map<IProperty, List<Comparable>> map) {
      for (IProperty iProperty : map.keySet()) {
         List list = (List)map.get(iProperty);
         Comparable comparable = state.getValue(iProperty);
         if (comparable == null) {
            return false;
         }

         if (!list.contains(comparable)) {
            return false;
         }
      }

      return true;
   }

   public BiomeGenBase[] parseBiomes(String text) {
      if (text == null) {
         return null;
      }

      text = text.trim();
      boolean flag = false;
      if (text.startsWith("!")) {
         flag = true;
         text = text.substring(1);
      }

      String[] textArray = OptiFineConfig.z(text, " ");
      ArrayList list = new ArrayList();

      for (String text2 : textArray) {
         BiomeGenBase biomeGenBase = this.findBiome(text2);
         if (biomeGenBase == null) {
            this.warn("Biome not found: " + text2);
         } else {
            list.add(biomeGenBase);
         }
      }

      if (flag) {
         ArrayList list2 = new ArrayList<>(Arrays.asList(BiomeGenBase.getBiomeGenArray()));
         list2.removeAll(list);
         list = list2;
      }

      return (BiomeGenBase[])list.toArray(new BiomeGenBase[0]);
   }

   public BiomeGenBase findBiome(String text) {
      text = text.toLowerCase();
      if (text.equals("nether")) {
         return BiomeGenBase.hell;
      }

      BiomeGenBase[] biomeGenBaseArray = BiomeGenBase.getBiomeGenArray();

      for (BiomeGenBase biomeGenBase : biomeGenBaseArray) {
         if (biomeGenBase != null) {
            String text2 = biomeGenBase.biomeName.replace(" ", "").toLowerCase();
            if (text2.equals(text)) {
               return biomeGenBase;
            }
         }
      }

      return null;
   }

   public int parseInt(String text, int value) {
      if (text == null) {
         return value;
      } else {
         text = text.trim();
         int value2 = OptiFineConfig.parseInt(text, -1);
         if (value2 < 0) {
            this.warn("Invalid number: " + text);
            return value;
         } else {
            return value2;
         }
      }
   }

   public int[] parseIntList(String text) {
      if (text == null) {
         return null;
      }

      ArrayList list = new ArrayList();
      String[] textArray = OptiFineConfig.z(text, " ,");

      for (String text2 : textArray) {
         if (text2.contains("-")) {
            String[] textArray2 = OptiFineConfig.z(text2, "-");
            if (textArray2.length != 2) {
               this.warn("Invalid interval: " + text2 + ", when parsing: " + text);
            } else {
               int value = OptiFineConfig.parseInt(textArray2[0], -1);
               int value2 = OptiFineConfig.parseInt(textArray2[1], -1);
               if (value >= 0 && value2 >= 0 && value <= value2) {
                  for (int value3 = value; value3 <= value2; value3++) {
                     list.add(value3);
                  }
               } else {
                  this.warn("Invalid interval: " + text2 + ", when parsing: " + text);
               }
            }
         } else {
            int value4 = OptiFineConfig.parseInt(text2, -1);
            if (value4 < 0) {
               this.warn("Invalid number: " + text2 + ", when parsing: " + text);
            } else {
               list.add(value4);
            }
         }
      }

      int[] valueArray = new int[list.size()];

      for (int value5 = 0; value5 < valueArray.length; value5++) {
         valueArray[value5] = (Integer)list.get(value5);
      }

      return valueArray;
   }

   public boolean[] parseFaces(String text, boolean[] flagArray) {
      if (text == null) {
         return flagArray;
      }

      EnumSet enumSet = EnumSet.allOf(EnumFacing.class);
      String[] textArray = OptiFineConfig.z(text, " ,");

      for (String text2 : textArray) {
         if (text2.equals("sides")) {
            enumSet.add(EnumFacing.NORTH);
            enumSet.add(EnumFacing.SOUTH);
            enumSet.add(EnumFacing.WEST);
            enumSet.add(EnumFacing.EAST);
         } else if (text2.equals("net/minecraft/client/audio/SoundEventAccessor")) {
            enumSet.addAll(Arrays.asList(EnumFacing.VALUES));
         } else {
            EnumFacing facing = this.parseFace(text2);
            if (facing != null) {
               enumSet.add(facing);
            }
         }
      }

      boolean[] flagArray2 = new boolean[EnumFacing.VALUES.length];

      for (int value = 0; value < flagArray2.length; value++) {
         flagArray2[value] = enumSet.contains(EnumFacing.VALUES[value]);
      }

      return flagArray2;
   }

   public EnumFacing parseFace(String text) {
      text = text.toLowerCase();
      if (text.equals("bottom") || text.equals("down")) {
         return EnumFacing.DOWN;
      }

      if (text.equals("top") || text.equals("FontManager")) {
         return EnumFacing.UP;
      }

      if (text.equals("north")) {
         return EnumFacing.NORTH;
      }

      if (text.equals("south")) {
         return EnumFacing.SOUTH;
      }

      if (text.equals("east")) {
         return EnumFacing.EAST;
      }

      if (text.equals("west")) {
         return EnumFacing.WEST;
      }

      OptiFineConfig.warn("Unknown face: " + text);
      return null;
   }

   public void dbg(String text) {
      OptiFineConfig.dbg(this.context + ": " + text);
   }

   public void warn(String text) {
      OptiFineConfig.warn(this.context + ": " + text);
   }

   public RangeListInt parseRangeListInt(String text) {
      if (text == null) {
         return null;
      }

      RangeListInt rangeListInt = new RangeListInt();
      String[] textArray = OptiFineConfig.z(text, " ,");

      for (String text2 : textArray) {
         RangeInt rangeInt = this.parseRangeInt(text2);
         if (rangeInt == null) {
            return null;
         }

         rangeListInt.addRange(rangeInt);
      }

      return rangeListInt;
   }

   private RangeInt parseRangeInt(String text) {
      if (text == null) {
         return null;
      }

      if (text.indexOf(45) >= 0) {
         String[] textArray = OptiFineConfig.z(text, "-");
         if (textArray.length != 2) {
            this.warn("Invalid range: " + text);
            return null;
         }

         int value = OptiFineConfig.parseInt(textArray[0], -1);
         int value2 = OptiFineConfig.parseInt(textArray[1], -1);
         if (value >= 0 && value2 >= 0) {
            return new RangeInt(value, value2);
         }

         this.warn("Invalid range: " + text);
         return null;
      } else {
         int value3 = OptiFineConfig.parseInt(text, -1);
         if (value3 < 0) {
            this.warn("Invalid integer: " + text);
            return null;
         } else {
            return new RangeInt(value3, value3);
         }
      }
   }

   public boolean parseBoolean(String text, boolean flag) {
      if (text == null) {
         return flag;
      }

      String text2 = text.toLowerCase().trim();
      if (text2.equals("true")) {
         return true;
      }

      if (text2.equals("false")) {
         return false;
      }

      this.warn("Invalid boolean: " + text);
      return flag;
   }

   public Boolean parseBooleanObject(String text) {
      if (text == null) {
         return null;
      }

      String text2 = text.toLowerCase().trim();
      if (text2.equals("true")) {
         return Boolean.TRUE;
      }

      if (text2.equals("false")) {
         return Boolean.FALSE;
      }

      this.warn("Invalid boolean: " + text);
      return null;
   }

   public static int y(String text, int value) {
      if (text == null) {
         return value;
      }

      text = text.trim();

      try {
         return Integer.parseInt(text, 16) & 16777215;
      } catch (NumberFormatException numberFormatException) {
         return value;
      }
   }

   public static int z(String text, int value) {
      if (text == null) {
         return value;
      }

      text = text.trim();

      try {
         return (int)Long.parseLong(text, 16);
      } catch (NumberFormatException numberFormatException) {
         return value;
      }
   }

   public EnumWorldBlockLayer parseBlockLayer(String text, EnumWorldBlockLayer enumWorldBlockLayer) {
      if (text != null) {
         text = text.toLowerCase().trim();
         EnumWorldBlockLayer[] enumWorldBlockLayerArray = EnumWorldBlockLayer.values();

         for (EnumWorldBlockLayer enumWorldBlockLayer2 : enumWorldBlockLayerArray) {
            if (text.equals(enumWorldBlockLayer2.name().toLowerCase())) {
               return enumWorldBlockLayer2;
            }
         }
      }

      return enumWorldBlockLayer;
   }

   public <T> T parseObject(String text, T[] objectArray, INameGetter iNameGetter, String text2) {
      if (text != null) {
         String text3 = text.toLowerCase().trim();

         for (Object object : objectArray) {
            String text4 = iNameGetter.getName(object);
            if (text4 != null && text4.toLowerCase().equals(text3)) {
               return (T)object;
            }
         }

         this.warn("Invalid " + text2 + ": " + text);
      }

      return null;
   }

   public <T> T[] parseObjects(String text, T[] objectArray, INameGetter iNameGetter, String text2, T[] objectArray2) {
      if (text == null) {
         return null;
      }

      text = text.toLowerCase().trim();
      String[] textArray = OptiFineConfig.z(text, " ");
      Object[] objectArray3 = (Object[])Array.newInstance(objectArray.getClass().getComponentType(), textArray.length);

      for (int value = 0; value < textArray.length; value++) {
         String text3 = textArray[value];
         Object object = this.parseObject(text3, objectArray, iNameGetter, text2);
         if (object == null) {
            return (T[])objectArray2;
         }

         objectArray3[value] = object;
      }

      return (T[])objectArray3;
   }

   public Enum parseEnum(String text, Enum[] enumArray, String text2) {
      return this.parseObject(text, enumArray, NAME_GETTER_ENUM, text2);
   }

   public Enum[] parseEnums(String text, Enum[] enumArray, String text2, Enum[] enumArray2) {
      return this.parseObjects(text, enumArray, NAME_GETTER_ENUM, text2, enumArray2);
   }

   public EnumDyeColor[] parseDyeColors(String text, String text2, EnumDyeColor[] enumDyeColorArray) {
      return this.parseObjects(text, EnumDyeColor.values(), NAME_GETTER_DYE_COLOR, text2, enumDyeColorArray);
   }

   public Weather[] parseWeathers(String text, String text2, Weather[] weatherArray) {
      return this.parseObjects(text, Weather.values(), NAME_GETTER_ENUM, text2, weatherArray);
   }

   public NbtTagValue parseNbtTagValue(String text, String text2) {
      return text != null && text2 != null ? new NbtTagValue(text, text2) : null;
   }

   public VillagerProfession[] parseProfessions(String text) {
      if (text == null) {
         return null;
      }

      ArrayList list = new ArrayList();
      String[] textArray = OptiFineConfig.z(text, " ");

      for (String text2 : textArray) {
         VillagerProfession villagerProfession = this.parseProfession(text2);
         if (villagerProfession == null) {
            this.warn("Invalid profession: " + text2);
            return PROFESSIONS_INVALID;
         }

         list.add(villagerProfession);
      }

      return list.isEmpty() ? null : (VillagerProfession[])list.toArray(new VillagerProfession[0]);
   }

   private VillagerProfession parseProfession(String text) {
      text = text.toLowerCase();
      String[] textArray = OptiFineConfig.z(text, ":");
      if (textArray.length > 2) {
         return null;
      }

      String text2 = textArray[0];
      String text3 = null;
      if (textArray.length > 1) {
         text3 = textArray[1];
      }

      int value = parseProfessionId(text2);
      if (value < 0) {
         return null;
      }

      int[] valueArray = null;
      if (text3 != null) {
         valueArray = parseCareerIds(value, text3);
         if (valueArray == null) {
            return null;
         }
      }

      return new VillagerProfession(value, valueArray);
   }

   private static int parseProfessionId(String text) {
      int value = OptiFineConfig.parseInt(text, -1);
      return value >= 0
         ? value
         : (
            text.equals("farmer")
               ? 0
               : (
                  text.equals("librarian")
                     ? 1
                     : (text.equals("priest") ? 2 : (text.equals("blacksmith") ? 3 : (text.equals("butcher") ? 4 : (text.equals("nitwit") ? 5 : -1))))
               )
         );
   }

   private static int[] parseCareerIds(int value, String text) {
      HashSet set = new HashSet();
      String[] textArray = OptiFineConfig.z(text, ",");

      for (String text2 : textArray) {
         int value2 = parseCareerId(value, text2);
         if (value2 < 0) {
            return null;
         }

         set.add(value2);
      }

      Integer[] integerValueArray = (Integer[])set.toArray(new Integer[0]);
      int[] valueArray = new int[integerValueArray.length];

      for (int value3 = 0; value3 < valueArray.length; value3++) {
         valueArray[value3] = integerValueArray[value3];
      }

      return valueArray;
   }

   private static int parseCareerId(int value, String text) {
      int value2 = OptiFineConfig.parseInt(text, -1);
      if (value2 >= 0) {
         return value2;
      }

      if (value == 0) {
         if (text.equals("farmer")) {
            return 1;
         }

         if (text.equals("fisherman")) {
            return 2;
         }

         if (text.equals("shepherd")) {
            return 3;
         }

         if (text.equals("fletcher")) {
            return 4;
         }
      }

      if (value == 1) {
         if (text.equals("librarian")) {
            return 1;
         }

         if (text.equals("cartographer")) {
            return 2;
         }
      }

      if (value == 2 && text.equals("cleric")) {
         return 1;
      }

      if (value == 3) {
         if (text.equals("armor")) {
            return 1;
         }

         if (text.equals("weapon")) {
            return 2;
         }

         if (text.equals("tool")) {
            return 3;
         }
      }

      if (value == 4) {
         if (text.equals("butcher")) {
            return 1;
         }

         if (text.equals("leather")) {
            return 2;
         }
      }

      return value == 5 && text.equals("nitwit") ? 1 : -1;
   }

   public int[] parseItems(String text) {
      text = text.trim();
      TreeSet treeSet = new TreeSet();
      String[] textArray = OptiFineConfig.z(text, " ");

      for (String text2 : textArray) {
         ResourceLocation location = new ResourceLocation(text2);
         Item item = Item.itemRegistry.getObject(location);
         if (item == null) {
            this.warn("Item not found: " + text2);
         } else {
            int value = Item.getIdFromItem(item);
            if (value < 0) {
               this.warn("Item has no ID: " + item + ", name: " + text2);
            } else {
               treeSet.add(value);
            }
         }
      }

      Integer[] integerValueArray = (Integer[])treeSet.toArray(new Integer[0]);
      return OptiFineConfig.toPrimitive(integerValueArray);
   }

   public int[] parseEntities(String text) {
      text = text.trim();
      TreeSet treeSet = new TreeSet();
      String[] textArray = OptiFineConfig.z(text, " ");

      for (String text2 : textArray) {
         int value = EntityUtils.getEntityIdByName(text2);
         if (value < 0) {
            this.warn("Entity not found: " + text2);
         } else {
            treeSet.add(value);
         }
      }

      Integer[] integerValueArray = (Integer[])treeSet.toArray(new Integer[0]);
      return OptiFineConfig.toPrimitive(integerValueArray);
   }
}
