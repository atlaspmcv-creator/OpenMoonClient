import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.biome.BiomeGenBase;

public class CustomColormap implements CustomColors.IColorizer {
   public String name = null;
   public String basePath = null;
   private int format = -1;
   private MatchBlock[] matchBlocks = null;
   private String source = null;
   private int color = -1;
   private int yVariance = 0;
   private int yOffset = 0;
   private int width = 0;
   private int height = 0;
   private int[] colors = null;
   private float[][] colorsRgb = null;
   private static final int FORMAT_UNKNOWN = -1;
   private static final int FORMAT_VANILLA = 0;
   private static final int FORMAT_GRID = 1;
   private static final int FORMAT_FIXED = 2;
   public static final String FORMAT_VANILLA_STRING = "vanilla";
   public static final String FORMAT_GRID_STRING = "grid";
   public static final String FORMAT_FIXED_STRING = "fixed";
   public static final String[] FORMAT_STRINGS = new String[]{"vanilla", "grid", "fixed"};
   public static final String KEY_FORMAT = "format";
   public static final String KEY_BLOCKS = "blocks";
   public static final String KEY_SOURCE = "source";
   public static final String KEY_COLOR = "color";
   public static final String KEY_Y_VARIANCE = "yVariance";
   public static final String KEY_Y_OFFSET = "yOffset";

   public CustomColormap(Properties properties, String text, int value, int value2, String text2) {
      ConnectedParser connectedParser = new ConnectedParser("Colormap");
      this.name = connectedParser.parseName(text);
      this.basePath = connectedParser.parseBasePath(text);
      this.format = this.parseFormat(properties.getProperty("format", text2));
      this.matchBlocks = connectedParser.parseMatchBlocks(properties.getProperty("blocks"));
      this.source = parseTexture(properties.getProperty("source"), text, this.basePath);
      this.color = ConnectedParser.y(properties.getProperty("color"), -1);
      this.yVariance = connectedParser.parseInt(properties.getProperty("yVariance"), 0);
      this.yOffset = connectedParser.parseInt(properties.getProperty("yOffset"), 0);
      this.width = value;
      this.height = value2;
   }

   private int parseFormat(String text) {
      if (text == null) {
         return 0;
      }

      text = text.trim();
      if (text.equals("vanilla")) {
         return 0;
      }

      if (text.equals("grid")) {
         return 1;
      }

      if (text.equals("fixed")) {
         return 2;
      }

      warn("Unknown format: " + text);
      return -1;
   }

   public boolean isValid(String text) {
      if (this.format != 0 && this.format != 1) {
         if (this.format != 2) {
            return false;
         }

         if (this.color < 0) {
            this.color = 16777215;
         }
      } else {
         if (this.source == null) {
            warn("Source not defined: " + text);
            return false;
         }

         this.readColors();
         if (this.colors == null) {
            return false;
         }

         if (this.color < 0) {
            if (this.format == 0) {
               this.color = this.getColor(127, 127);
            }

            if (this.format == 1) {
               this.color = this.getColorGrid(BiomeGenBase.plains, new BlockPos(0, 64, 0));
            }
         }
      }

      return true;
   }

   public boolean isValidMatchBlocks(String text) {
      if (this.matchBlocks == null) {
         this.matchBlocks = this.detectMatchBlocks();
         if (this.matchBlocks == null) {
            warn("Match blocks not defined: " + text);
            return false;
         }
      }

      return true;
   }

   private MatchBlock[] detectMatchBlocks() {
      Block block = Block.getBlockFromName(this.name);
      if (block != null) {
         return new MatchBlock[]{new MatchBlock(Block.getIdFromBlock(block))};
      }

      Pattern pattern = Pattern.compile("^block([0-9]+).*$");
      Matcher matcher = pattern.matcher(this.name);
      if (matcher.matches()) {
         String text = matcher.group(1);
         int value = OptiFineConfig.parseInt(text, -1);
         if (value >= 0) {
            return new MatchBlock[]{new MatchBlock(value)};
         }
      }

      ConnectedParser connectedParser = new ConnectedParser("Colormap");
      return connectedParser.parseMatchBlock(this.name);
   }

   private void readColors() {
      try {
         this.colors = null;
         if (this.source == null) {
            return;
         }

         String text = this.source + ".png";
         ResourceLocation location = new ResourceLocation(text);
         InputStream inputStream = OptiFineConfig.getResourceStream(location);
         if (inputStream == null) {
            return;
         }

         BufferedImage bufferedImage = TextureUtil.readBufferedImage(inputStream);
         if (bufferedImage == null) {
            return;
         }

         int value = bufferedImage.getWidth();
         int value2 = bufferedImage.getHeight();
         boolean flag = this.width < 0 || this.width == value;
         boolean flag2 = this.height < 0 || this.height == value2;
         if (!flag || !flag2) {
            dbg("Non-standard palette size: " + value + "x" + value2 + ", should be: " + this.width + "x" + this.height + ", path: " + text);
         }

         this.width = value;
         this.height = value2;
         if (this.width <= 0 || this.height <= 0) {
            warn("Invalid palette size: " + value + "x" + value2 + ", path: " + text);
            return;
         }

         this.colors = new int[value * value2];
         bufferedImage.getRGB(0, 0, value, value2, this.colors, 0, value);
      } catch (IOException iOException) {
         iOException.printStackTrace();
      }
   }

   private static void dbg(String text) {
      OptiFineConfig.dbg("CustomColors: " + text);
   }

   private static void warn(String text) {
      OptiFineConfig.warn("CustomColors: " + text);
   }

   private static String parseTexture(String text, String text2, String text3) {
      if (text != null) {
         text = text.trim();
         String text4 = ".png";
         if (text.endsWith(text4)) {
            text = text.substring(0, text.length() - text4.length());
         }

         return fixTextureName(text, text3);
      } else {
         String text5 = text2;
         int value = text2.lastIndexOf(47);
         if (value >= 0) {
            text5 = text2.substring(value + 1);
         }

         int value2 = text5.lastIndexOf(46);
         if (value2 >= 0) {
            text5 = text5.substring(0, value2);
         }

         return fixTextureName(text5, text3);
      }
   }

   private static String fixTextureName(String text, String text2) {
      text = TextureUtils.fixResourcePath(text, text2);
      if (!text.startsWith(text2) && !text.startsWith("textures/") && !text.startsWith("mcpatcher/")) {
         text = text2 + "/" + text;
      }

      if (text.endsWith(".png")) {
         text = text.substring(0, text.length() - 4);
      }

      String text3 = "textures/blocks/";
      if (text.startsWith(text3)) {
         text = text.substring(text3.length());
      }

      if (text.startsWith("/")) {
         text = text.substring(1);
      }

      return text;
   }

   public boolean matchesBlock(BlockStateBase blockStateBase) {
      return Matches.block(blockStateBase, this.matchBlocks);
   }

   public int getColorRandom() {
      if (this.format == 2) {
         return this.color;
      }

      int value = CustomColors.random.nextInt(this.colors.length);
      return this.colors[value];
   }

   public int getColor(int value) {
      value = OptiFineConfig.limit(value, 0, this.colors.length - 1);
      return this.colors[value] & 16777215;
   }

   public int getColor(int value, int value2) {
      value = OptiFineConfig.limit(value, 0, this.width - 1);
      value2 = OptiFineConfig.limit(value2, 0, this.height - 1);
      return this.colors[value2 * this.width + value] & 16777215;
   }

   public float[][] getColorsRgb() {
      if (this.colorsRgb == null) {
         this.colorsRgb = toRgb(this.colors);
      }

      return this.colorsRgb;
   }

   @Override
   public int getColor(IBlockState state, IBlockAccess iBlockAccess, BlockPos pos) {
      return this.getColor(iBlockAccess, pos);
   }

   public int getColor(IBlockAccess iBlockAccess, BlockPos pos) {
      BiomeGenBase biomeGenBase = CustomColors.getColorBiome(iBlockAccess, pos);
      return this.getColor(biomeGenBase, pos);
   }

   @Override
   public boolean isFixedColor() {
      return this.format == 2;
   }

   public int getColor(BiomeGenBase biomeGenBase, BlockPos pos) {
      return this.format == 0 ? this.getColorVanilla(biomeGenBase, pos) : (this.format == 1 ? this.getColorGrid(biomeGenBase, pos) : this.color);
   }

   public int getColorSmooth(IBlockAccess iBlockAccess, double doubleValue, double doubleValue2, double doubleValue3, int value) {
      if (this.format == 2) {
         return this.color;
      }

      int value2 = MathHelper.floor_double(doubleValue);
      int value3 = MathHelper.floor_double(doubleValue2);
      int value4 = MathHelper.floor_double(doubleValue3);
      int value5 = 0;
      int value6 = 0;
      int value7 = 0;
      int value8 = 0;
      BlockPosM blockPosM = new BlockPosM(0, 0, 0);

      for (int value9 = value2 - value; value9 <= value2 + value; value9++) {
         for (int value10 = value4 - value; value10 <= value4 + value; value10++) {
            blockPosM.setXyz(value9, value3, value10);
            int value11 = this.getColor(iBlockAccess, blockPosM);
            value5 += value11 >> 16 & 0xFF;
            value6 += value11 >> 8 & 0xFF;
            value7 += value11 & 0xFF;
            value8++;
         }
      }

      int value12 = value5 / value8;
      int value13 = value6 / value8;
      int value14 = value7 / value8;
      return value12 << 16 | value13 << 8 | value14;
   }

   private int getColorVanilla(BiomeGenBase biomeGenBase, BlockPos pos) {
      double doubleValue = MathHelper.clamp_float(biomeGenBase.getFloatTemperature(pos), 0.0F, 1.0F);
      double doubleValue2 = MathHelper.clamp_float(biomeGenBase.getFloatRainfall(), 0.0F, 1.0F);
      doubleValue2 *= doubleValue;
      int value = (int)((1.0 - doubleValue) * (this.width - 1));
      int value2 = (int)((1.0 - doubleValue2) * (this.height - 1));
      return this.getColor(value, value2);
   }

   private int getColorGrid(BiomeGenBase biomeGenBase, BlockPos pos) {
      int value = biomeGenBase.biomeID;
      int value2 = pos.getY() - this.yOffset;
      if (this.yVariance > 0) {
         int value3 = pos.getX() << 16 + pos.getZ();
         int value4 = OptiFineConfig.intHash(value3);
         int value5 = this.yVariance * 2 + 1;
         int value6 = (value4 & 0xFF) % value5 - this.yVariance;
         value2 += value6;
      }

      return this.getColor(value, value2);
   }

   public int getLength() {
      return this.format == 2 ? 1 : this.colors.length;
   }

   public int getWidth() {
      return this.width;
   }

   public int getHeight() {
      return this.height;
   }

   private static float[][] toRgb(int[] valueArray) {
      float[][] floatValueArray = new float[valueArray.length][3];

      for (int value = 0; value < valueArray.length; value++) {
         int value2 = valueArray[value];
         float floatValue = (value2 >> 16 & 0xFF) / 255.0F;
         float floatValue2 = (value2 >> 8 & 0xFF) / 255.0F;
         float floatValue3 = (value2 & 0xFF) / 255.0F;
         float[] floatValueArray2 = floatValueArray[value];
         floatValueArray2[0] = floatValue;
         floatValueArray2[1] = floatValue2;
         floatValueArray2[2] = floatValue3;
      }

      return floatValueArray;
   }

   public void addMatchBlock(MatchBlock matchBlock) {
      if (this.matchBlocks == null) {
         this.matchBlocks = new MatchBlock[0];
      }

      this.matchBlocks = (MatchBlock[])OptiFineConfig.addObjectToArray(this.matchBlocks, matchBlock);
   }

   public void addMatchBlock(int value, int value2) {
      MatchBlock matchBlock = this.getMatchBlock(value);
      if (matchBlock != null) {
         if (value2 >= 0) {
            matchBlock.addMetadata(value2);
         }
      } else {
         this.addMatchBlock(new MatchBlock(value, value2));
      }
   }

   private MatchBlock getMatchBlock(int value) {
      if (this.matchBlocks != null) {
         for (MatchBlock matchBlock : this.matchBlocks) {
            if (matchBlock.getBlockId() == value) {
               return matchBlock;
            }
         }
      }

      return null;
   }

   public int[] getMatchBlockIds() {
      if (this.matchBlocks == null) {
         return null;
      }

      HashSet set = new HashSet();

      for (MatchBlock matchBlock : this.matchBlocks) {
         if (matchBlock.getBlockId() >= 0) {
            set.add(matchBlock.getBlockId());
         }
      }

      Integer[] integerValueArray = (Integer[])set.toArray(new Integer[0]);
      int[] valueArray = new int[integerValueArray.length];

      for (int value = 0; value < integerValueArray.length; value++) {
         valueArray[value] = integerValueArray[value];
      }

      return valueArray;
   }

   @Override
   public String toString() {
      return this.basePath + "/" + this.name + ", blocks: " + OptiFineConfig.arrayToString(this.matchBlocks) + ", source: " + this.source;
   }
}
