import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Properties;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.BiomeGenBase;

public class ConnectedProperties {
   public String name = null;
   public String basePath = null;
   public MatchBlock[] matchBlocks = null;
   public int[] metadatas = null;
   public String[] matchTiles = null;
   public int method = 0;
   public String[] tiles = null;
   public int connect = 0;
   public int faces = 63;
   public BiomeGenBase[] biomes = null;
   public RangeListInt heights = null;
   public int renderPass = 0;
   public boolean innerSeams = false;
   public int[] ctmTileIndexes = null;
   public int width = 0;
   public int height = 0;
   public int[] weights = null;
   public int randomLoops = 0;
   public int symmetry = 1;
   public boolean linked = false;
   public NbtTagValue nbtName = null;
   public int[] sumWeights = null;
   public int sumAllWeights = 1;
   public TextureAtlasSprite[] matchTileIcons = null;
   public TextureAtlasSprite[] tileIcons = null;
   public MatchBlock[] connectBlocks = null;
   public String[] connectTiles = null;
   public TextureAtlasSprite[] connectTileIcons = null;
   public int tintIndex = -1;
   public IBlockState tintBlockState = Blocks.air.getDefaultState();
   public EnumWorldBlockLayer layer = null;
   public static final int METHOD_NONE = 0;
   public static final int METHOD_CTM = 1;
   public static final int METHOD_HORIZONTAL = 2;
   public static final int METHOD_TOP = 3;
   public static final int METHOD_RANDOM = 4;
   public static final int METHOD_REPEAT = 5;
   public static final int METHOD_VERTICAL = 6;
   public static final int METHOD_FIXED = 7;
   public static final int METHOD_HORIZONTAL_VERTICAL = 8;
   public static final int METHOD_VERTICAL_HORIZONTAL = 9;
   public static final int METHOD_CTM_COMPACT = 10;
   public static final int METHOD_OVERLAY = 11;
   public static final int METHOD_OVERLAY_FIXED = 12;
   public static final int METHOD_OVERLAY_RANDOM = 13;
   public static final int METHOD_OVERLAY_REPEAT = 14;
   public static final int METHOD_OVERLAY_CTM = 15;
   public static final int CONNECT_NONE = 0;
   public static final int CONNECT_BLOCK = 1;
   public static final int CONNECT_TILE = 2;
   public static final int CONNECT_MATERIAL = 3;
   public static final int CONNECT_UNKNOWN = 128;
   public static final int FACE_BOTTOM = 1;
   public static final int FACE_TOP = 2;
   public static final int FACE_NORTH = 4;
   public static final int FACE_SOUTH = 8;
   public static final int FACE_WEST = 16;
   public static final int FACE_EAST = 32;
   public static final int FACE_SIDES = 60;
   public static final int FACE_ALL = 63;
   public static final int FACE_UNKNOWN = 128;
   public static final int SYMMETRY_NONE = 1;
   public static final int SYMMETRY_OPPOSITE = 2;
   public static final int SYMMETRY_ALL = 6;
   public static final int SYMMETRY_UNKNOWN = 128;
   public static final String TILE_SKIP_PNG = "<skip>.png";
   public static final String TILE_DEFAULT_PNG = "<default>.png";

   public ConnectedProperties(Properties properties, String text) {
      ConnectedParser connectedParser = new ConnectedParser("ConnectedTextures");
      this.name = connectedParser.parseName(text);
      this.basePath = connectedParser.parseBasePath(text);
      this.matchBlocks = connectedParser.parseMatchBlocks(properties.getProperty("matchBlocks"));
      this.metadatas = connectedParser.parseIntList(properties.getProperty("metadata"));
      this.matchTiles = this.parseMatchTiles(properties.getProperty("matchTiles"));
      this.method = parseMethod(properties.getProperty("method"));
      this.tiles = this.parseTileNames(properties.getProperty("tiles"));
      this.connect = parseConnect(properties.getProperty("connect"));
      this.faces = parseFaces(properties.getProperty("faces"));
      this.biomes = connectedParser.parseBiomes(properties.getProperty("biomes"));
      this.heights = connectedParser.parseRangeListInt(properties.getProperty("heights"));
      if (this.heights == null) {
         int value = connectedParser.parseInt(properties.getProperty("minHeight"), -1);
         int value2 = connectedParser.parseInt(properties.getProperty("maxHeight"), 1024);
         if (value != -1 || value2 != 1024) {
            this.heights = new RangeListInt(new RangeInt(value, value2));
         }
      }

      this.renderPass = connectedParser.parseInt(properties.getProperty("renderPass"), -1);
      this.innerSeams = connectedParser.parseBoolean(properties.getProperty("innerSeams"), false);
      this.ctmTileIndexes = this.parseCtmTileIndexes(properties);
      this.width = connectedParser.parseInt(properties.getProperty("width"), -1);
      this.height = connectedParser.parseInt(properties.getProperty("height"), -1);
      this.weights = connectedParser.parseIntList(properties.getProperty("weights"));
      this.randomLoops = connectedParser.parseInt(properties.getProperty("randomLoops"), 0);
      this.symmetry = parseSymmetry(properties.getProperty("symmetry"));
      this.linked = connectedParser.parseBoolean(properties.getProperty("linked"), false);
      this.nbtName = connectedParser.parseNbtTagValue("name", properties.getProperty("name"));
      this.connectBlocks = connectedParser.parseMatchBlocks(properties.getProperty("connectBlocks"));
      this.connectTiles = this.parseMatchTiles(properties.getProperty("connectTiles"));
      this.tintIndex = connectedParser.parseInt(properties.getProperty("tintIndex"), -1);
      this.tintBlockState = connectedParser.parseBlockState(properties.getProperty("tintBlock"), Blocks.air.getDefaultState());
      this.layer = connectedParser.parseBlockLayer(properties.getProperty("layer"), EnumWorldBlockLayer.CUTOUT_MIPPED);
   }

   private int[] parseCtmTileIndexes(Properties properties) {
      if (this.tiles == null) {
         return null;
      }

      HashMap map = new HashMap();

      for (Object object : properties.keySet()) {
         if (object instanceof String text) {
            String text2 = "ctm.";
            if (text.startsWith(text2)) {
               String text3 = text.substring(text2.length());
               String text4 = properties.getProperty(text);
               if (text4 != null) {
                  text4 = text4.trim();
                  int value = OptiFineConfig.parseInt(text3, -1);
                  if (value >= 0 && value <= 46) {
                     int value2 = OptiFineConfig.parseInt(text4, -1);
                     if (value2 >= 0 && value2 < this.tiles.length) {
                        map.put(value, value2);
                     } else {
                        OptiFineConfig.warn("Invalid CTM tile index: " + text4);
                     }
                  } else {
                     OptiFineConfig.warn("Invalid CTM index: " + text3);
                  }
               }
            }
         }
      }

      if (map.isEmpty()) {
         return null;
      }

      int[] valueArray = new int[47];

      for (int value3 = 0; value3 < valueArray.length; value3++) {
         valueArray[value3] = -1;
         if (map.containsKey(value3)) {
            valueArray[value3] = (Integer)map.get(value3);
         }
      }

      return valueArray;
   }

   private String[] parseMatchTiles(String text) {
      if (text == null) {
         return null;
      }

      String[] textArray = OptiFineConfig.z(text, " ");

      for (int value = 0; value < textArray.length; value++) {
         String text2 = textArray[value];
         if (text2.endsWith(".png")) {
            text2 = text2.substring(0, text2.length() - 4);
         }

         text2 = TextureUtils.fixResourcePath(text2, this.basePath);
         textArray[value] = text2;
      }

      return textArray;
   }

   private static String parseName(String text) {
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

   private static String parseBasePath(String text) {
      int value = text.lastIndexOf(47);
      return value < 0 ? "" : text.substring(0, value);
   }

   private String[] parseTileNames(String text) {
      if (text == null) {
         return null;
      }

      ArrayList list = new ArrayList();
      String[] textArray = OptiFineConfig.z(text, " ,");

      for (String text2 : textArray) {
         if (text2.contains("-")) {
            String[] textArray2 = OptiFineConfig.z(text2, "-");
            if (textArray2.length == 2) {
               int value = OptiFineConfig.parseInt(textArray2[0], -1);
               int value2 = OptiFineConfig.parseInt(textArray2[1], -1);
               if (value >= 0 && value2 >= 0) {
                  if (value > value2) {
                     OptiFineConfig.warn("Invalid interval: " + text2 + ", when parsing: " + text);
                     continue;
                  }

                  for (int value3 = value; value3 <= value2; value3++) {
                     list.add(String.valueOf(value3));
                  }
                  continue;
               }
            }
         }

         list.add(text2);
      }

      String[] textArray3 = (String[])list.toArray(new String[0]);

      for (int value4 = 0; value4 < textArray3.length; value4++) {
         String text3 = textArray3[value4];
         text3 = TextureUtils.fixResourcePath(text3, this.basePath);
         if (!text3.startsWith(this.basePath) && !text3.startsWith("textures/") && !text3.startsWith("mcpatcher/")) {
            text3 = this.basePath + "/" + text3;
         }

         if (text3.endsWith(".png")) {
            text3 = text3.substring(0, text3.length() - 4);
         }

         if (text3.startsWith("/")) {
            text3 = text3.substring(1);
         }

         textArray3[value4] = text3;
      }

      return textArray3;
   }

   private static int parseSymmetry(String text) {
      if (text == null) {
         return 1;
      }

      text = text.trim();
      if (text.equals("opposite")) {
         return 2;
      }

      if (text.equals("net/minecraft/client/audio/SoundEventAccessor")) {
         return 6;
      }

      OptiFineConfig.warn("Unknown symmetry: " + text);
      return 1;
   }

   private static int parseFaces(String text) {
      if (text == null) {
         return 63;
      }

      String[] textArray = OptiFineConfig.z(text, " ,");
      int value = 0;

      for (String text2 : textArray) {
         int value2 = parseFace(text2);
         value |= value2;
      }

      return value;
   }

   private static int parseFace(String text) {
      text = text.toLowerCase();
      if (text.equals("bottom") || text.equals("down")) {
         return 1;
      }

      if (text.equals("top") || text.equals("FontManager")) {
         return 2;
      }

      if (text.equals("north")) {
         return 4;
      }

      if (text.equals("south")) {
         return 8;
      }

      if (text.equals("east")) {
         return 32;
      }

      if (text.equals("west")) {
         return 16;
      }

      if (text.equals("sides")) {
         return 60;
      }

      if (text.equals("net/minecraft/client/audio/SoundEventAccessor")) {
         return 63;
      }

      OptiFineConfig.warn("Unknown face: " + text);
      return 128;
   }

   private static int parseConnect(String text) {
      if (text == null) {
         return 0;
      }

      text = text.trim();
      if (text.equals("block")) {
         return 1;
      }

      if (text.equals("tile")) {
         return 2;
      }

      if (text.equals("material")) {
         return 3;
      }

      OptiFineConfig.warn("Unknown connect: " + text);
      return 128;
   }

   public static IProperty getProperty(String text, Collection<IProperty> collection) {
      for (IProperty iProperty : collection) {
         if (text.equals(iProperty.getName())) {
            return iProperty;
         }
      }

      return null;
   }

   private static int parseMethod(String text) {
      if (text == null) {
         return 1;
      }

      text = text.trim();
      if (text.equals("ctm") || text.equals("glass")) {
         return 1;
      }

      if (text.equals("ctm_compact")) {
         return 10;
      }

      if (text.equals("horizontal") || text.equals("bookshelf")) {
         return 2;
      }

      if (text.equals("vertical")) {
         return 6;
      }

      if (text.equals("top")) {
         return 3;
      }

      if (text.equals("random")) {
         return 4;
      }

      if (text.equals("repeat")) {
         return 5;
      }

      if (text.equals("fixed")) {
         return 7;
      }

      if (text.equals("horizontal+vertical") || text.equals("h+v")) {
         return 8;
      }

      if (text.equals("vertical+horizontal") || text.equals("v+h")) {
         return 9;
      }

      if (text.equals("overlay")) {
         return 11;
      }

      if (text.equals("overlay_fixed")) {
         return 12;
      }

      if (text.equals("overlay_random")) {
         return 13;
      }

      if (text.equals("overlay_repeat")) {
         return 14;
      }

      if (text.equals("overlay_ctm")) {
         return 15;
      }

      OptiFineConfig.warn("Unknown method: " + text);
      return 0;
   }

   public boolean isValid(String text) {
      if (this.name == null || this.name.length() <= 0) {
         OptiFineConfig.warn("No name found: " + text);
         return false;
      }

      if (this.basePath == null) {
         OptiFineConfig.warn("No base path found: " + text);
         return false;
      }

      if (this.matchBlocks == null) {
         this.matchBlocks = this.detectMatchBlocks();
      }

      if (this.matchTiles == null && this.matchBlocks == null) {
         this.matchTiles = this.detectMatchTiles();
      }

      if (this.matchBlocks == null && this.matchTiles == null) {
         OptiFineConfig.warn("No matchBlocks or matchTiles specified: " + text);
         return false;
      }

      if (this.method == 0) {
         OptiFineConfig.warn("No method: " + text);
         return false;
      }

      if (this.tiles != null && this.tiles.length > 0) {
         if (this.connect == 0) {
            this.connect = this.detectConnect();
         }

         if (this.connect == 128) {
            OptiFineConfig.warn("Invalid connect in: " + text);
            return false;
         }

         if (this.renderPass > 0) {
            OptiFineConfig.warn("Render pass not supported: " + this.renderPass);
            return false;
         }

         if ((this.faces & 128) != 0) {
            OptiFineConfig.warn("Invalid faces in: " + text);
            return false;
         }

         if ((this.symmetry & 128) != 0) {
            OptiFineConfig.warn("Invalid symmetry in: " + text);
            return false;
         }

         switch (this.method) {
            case 1:
               return this.isValidCtm(text);
            case 2:
               return this.isValidHorizontal(text);
            case 3:
               return this.isValidTop(text);
            case 4:
               return this.isValidRandom(text);
            case 5:
               return this.isValidRepeat(text);
            case 6:
               return this.isValidVertical(text);
            case 7:
               return this.isValidFixed(text);
            case 8:
               return this.isValidHorizontalVertical(text);
            case 9:
               return this.isValidVerticalHorizontal(text);
            case 10:
               return this.isValidCtmCompact(text);
            case 11:
               return this.isValidOverlay(text);
            case 12:
               return this.isValidOverlayFixed(text);
            case 13:
               return this.isValidOverlayRandom(text);
            case 14:
               return this.isValidOverlayRepeat(text);
            case 15:
               return this.isValidOverlayCtm(text);
            default:
               OptiFineConfig.warn("Unknown method: " + text);
               return false;
         }
      } else {
         OptiFineConfig.warn("No tiles specified: " + text);
         return false;
      }
   }

   private int detectConnect() {
      return this.matchBlocks != null ? 1 : (this.matchTiles != null ? 2 : 128);
   }

   private MatchBlock[] detectMatchBlocks() {
      int[] valueArray = this.detectMatchBlockIds();
      if (valueArray == null) {
         return null;
      }

      MatchBlock[] matchBlockArray = new MatchBlock[valueArray.length];

      for (int value = 0; value < matchBlockArray.length; value++) {
         matchBlockArray[value] = new MatchBlock(valueArray[value]);
      }

      return matchBlockArray;
   }

   private int[] detectMatchBlockIds() {
      if (!this.name.startsWith("block")) {
         return null;
      }

      int value = "block".length();

      int value2;
      for (value2 = value; value2 < this.name.length(); value2++) {
         char character = this.name.charAt(value2);
         if (character < '0' || character > '9') {
            break;
         }
      }

      if (value2 == value) {
         return null;
      }

      String text = this.name.substring(value, value2);
      int value3 = OptiFineConfig.parseInt(text, -1);
      return value3 < 0 ? null : new int[]{value3};
   }

   private String[] detectMatchTiles() {
      TextureAtlasSprite textureAtlasSprite = getIcon(this.name);
      return textureAtlasSprite == null ? null : new String[]{this.name};
   }

   private static TextureAtlasSprite getIcon(String text) {
      TextureMap textureMap = Minecraft.getMinecraft().getTextureMapBlocks();
      TextureAtlasSprite textureAtlasSprite = textureMap.dw(text);
      if (textureAtlasSprite == null) {
         textureAtlasSprite = textureMap.dw("blocks/" + text);
      }

      return textureAtlasSprite;
   }

   private boolean isValidCtm(String text) {
      if (this.tiles == null) {
         this.tiles = this.parseTileNames("0-11 16-27 32-43 48-58");
      }

      if (this.tiles.length < 47) {
         OptiFineConfig.warn("Invalid tiles, must be at least 47: " + text);
         return false;
      } else {
         return true;
      }
   }

   private boolean isValidCtmCompact(String text) {
      if (this.tiles == null) {
         this.tiles = this.parseTileNames("0-4");
      }

      if (this.tiles.length < 5) {
         OptiFineConfig.warn("Invalid tiles, must be at least 5: " + text);
         return false;
      } else {
         return true;
      }
   }

   private boolean isValidOverlay(String text) {
      if (this.tiles == null) {
         this.tiles = this.parseTileNames("0-16");
      }

      if (this.tiles.length < 17) {
         OptiFineConfig.warn("Invalid tiles, must be at least 17: " + text);
         return false;
      }

      if (this.layer != null && this.layer != EnumWorldBlockLayer.SOLID) {
         return true;
      }

      OptiFineConfig.warn("Invalid overlay layer: " + this.layer);
      return false;
   }

   private boolean isValidOverlayFixed(String text) {
      if (!this.isValidFixed(text)) {
         return false;
      }

      if (this.layer != null && this.layer != EnumWorldBlockLayer.SOLID) {
         return true;
      }

      OptiFineConfig.warn("Invalid overlay layer: " + this.layer);
      return false;
   }

   private boolean isValidOverlayRandom(String text) {
      if (!this.isValidRandom(text)) {
         return false;
      }

      if (this.layer != null && this.layer != EnumWorldBlockLayer.SOLID) {
         return true;
      }

      OptiFineConfig.warn("Invalid overlay layer: " + this.layer);
      return false;
   }

   private boolean isValidOverlayRepeat(String text) {
      if (!this.isValidRepeat(text)) {
         return false;
      }

      if (this.layer != null && this.layer != EnumWorldBlockLayer.SOLID) {
         return true;
      }

      OptiFineConfig.warn("Invalid overlay layer: " + this.layer);
      return false;
   }

   private boolean isValidOverlayCtm(String text) {
      if (!this.isValidCtm(text)) {
         return false;
      }

      if (this.layer != null && this.layer != EnumWorldBlockLayer.SOLID) {
         return true;
      }

      OptiFineConfig.warn("Invalid overlay layer: " + this.layer);
      return false;
   }

   private boolean isValidHorizontal(String text) {
      if (this.tiles == null) {
         this.tiles = this.parseTileNames("12-15");
      }

      if (this.tiles.length != 4) {
         OptiFineConfig.warn("Invalid tiles, must be exactly 4: " + text);
         return false;
      } else {
         return true;
      }
   }

   private boolean isValidVertical(String text) {
      if (this.tiles == null) {
         OptiFineConfig.warn("No tiles defined for vertical: " + text);
         return false;
      } else if (this.tiles.length != 4) {
         OptiFineConfig.warn("Invalid tiles, must be exactly 4: " + text);
         return false;
      } else {
         return true;
      }
   }

   private boolean isValidHorizontalVertical(String text) {
      if (this.tiles == null) {
         OptiFineConfig.warn("No tiles defined for horizontal+vertical: " + text);
         return false;
      } else if (this.tiles.length != 7) {
         OptiFineConfig.warn("Invalid tiles, must be exactly 7: " + text);
         return false;
      } else {
         return true;
      }
   }

   private boolean isValidVerticalHorizontal(String text) {
      if (this.tiles == null) {
         OptiFineConfig.warn("No tiles defined for vertical+horizontal: " + text);
         return false;
      } else if (this.tiles.length != 7) {
         OptiFineConfig.warn("Invalid tiles, must be exactly 7: " + text);
         return false;
      } else {
         return true;
      }
   }

   private boolean isValidRandom(String text) {
      if (this.tiles != null && this.tiles.length > 0) {
         if (this.weights != null) {
            if (this.weights.length > this.tiles.length) {
               OptiFineConfig.warn("More weights defined than tiles, trimming weights: " + text);
               int[] valueArray = new int[this.tiles.length];
               System.arraycopy(this.weights, 0, valueArray, 0, valueArray.length);
               this.weights = valueArray;
            }

            if (this.weights.length < this.tiles.length) {
               OptiFineConfig.warn("Less weights defined than tiles, expanding weights: " + text);
               int[] valueArray2 = new int[this.tiles.length];
               System.arraycopy(this.weights, 0, valueArray2, 0, this.weights.length);
               int value = MathUtils.getAverage(this.weights);

               for (int value2 = this.weights.length; value2 < valueArray2.length; value2++) {
                  valueArray2[value2] = value;
               }

               this.weights = valueArray2;
            }

            this.sumWeights = new int[this.weights.length];
            int value3 = 0;

            for (int value4 = 0; value4 < this.weights.length; value4++) {
               value3 += this.weights[value4];
               this.sumWeights[value4] = value3;
            }

            this.sumAllWeights = value3;
            if (this.sumAllWeights <= 0) {
               OptiFineConfig.warn("Invalid sum of all weights: " + value3);
               this.sumAllWeights = 1;
            }
         }

         if (this.randomLoops >= 0 && this.randomLoops <= 9) {
            return true;
         }

         OptiFineConfig.warn("Invalid randomLoops: " + this.randomLoops);
         return false;
      } else {
         OptiFineConfig.warn("Tiles not defined: " + text);
         return false;
      }
   }

   private boolean isValidRepeat(String text) {
      if (this.tiles == null) {
         OptiFineConfig.warn("Tiles not defined: " + text);
         return false;
      } else if (this.width <= 0) {
         OptiFineConfig.warn("Invalid width: " + text);
         return false;
      } else if (this.height <= 0) {
         OptiFineConfig.warn("Invalid height: " + text);
         return false;
      } else if (this.tiles.length != this.width * this.height) {
         OptiFineConfig.warn("Number of tiles does not equal width x height: " + text);
         return false;
      } else {
         return true;
      }
   }

   private boolean isValidFixed(String text) {
      if (this.tiles == null) {
         OptiFineConfig.warn("Tiles not defined: " + text);
         return false;
      } else if (this.tiles.length != 1) {
         OptiFineConfig.warn("Number of tiles should be 1 for method: fixed.");
         return false;
      } else {
         return true;
      }
   }

   private boolean isValidTop(String text) {
      if (this.tiles == null) {
         this.tiles = this.parseTileNames("66");
      }

      if (this.tiles.length != 1) {
         OptiFineConfig.warn("Invalid tiles, must be exactly 1: " + text);
         return false;
      } else {
         return true;
      }
   }

   public void updateIcons(TextureMap textureMap) {
      if (this.matchTiles != null) {
         this.matchTileIcons = registerIcons(this.matchTiles, textureMap, false, false);
      }

      if (this.connectTiles != null) {
         this.connectTileIcons = registerIcons(this.connectTiles, textureMap, false, false);
      }

      if (this.tiles != null) {
         this.tileIcons = registerIcons(this.tiles, textureMap, true, !isMethodOverlay(this.method));
      }
   }

   private static boolean isMethodOverlay(int value) {
      switch (value) {
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
            return true;
         default:
            return false;
      }
   }

   private static TextureAtlasSprite[] registerIcons(String[] textArray, TextureMap textureMap, boolean flag, boolean flag2) {
      if (textArray == null) {
         return null;
      }

      ArrayList list = new ArrayList();

      for (String text : textArray) {
         ResourceLocation location = new ResourceLocation(text);
         String text2 = location.getResourceDomain();
         String text3 = location.getResourcePath();
         if (!text3.contains("/")) {
            text3 = "textures/blocks/" + text3;
         }

         String text4 = text3 + ".png";
         if (flag && text4.endsWith("<skip>.png")) {
            list.add(null);
         } else if (flag2 && text4.endsWith("<default>.png")) {
            list.add(ConnectedTextures.SPRITE_DEFAULT);
         } else {
            ResourceLocation location2 = new ResourceLocation(text2, text4);
            boolean flag3 = OptiFineConfig.hasResource(location2);
            if (!flag3) {
               OptiFineConfig.warn("File not found: " + text4);
            }

            String text5 = "textures/";
            String text6 = text3;
            if (text3.startsWith(text5)) {
               text6 = text3.substring(text5.length());
            }

            ResourceLocation location3 = new ResourceLocation(text2, text6);
            TextureAtlasSprite textureAtlasSprite = textureMap.registerSprite(location3);
            list.add(textureAtlasSprite);
         }
      }

      return (TextureAtlasSprite[])list.toArray(new TextureAtlasSprite[0]);
   }

   public boolean matchesBlockId(int value) {
      return Matches.blockId(value, this.matchBlocks);
   }

   public boolean matchesBlock(int value, int value2) {
      return Matches.block(value, value2, this.matchBlocks) && Matches.metadata(value2, this.metadatas);
   }

   public boolean matchesIcon(TextureAtlasSprite textureAtlasSprite) {
      return Matches.sprite(textureAtlasSprite, this.matchTileIcons);
   }

   @Override
   public String toString() {
      return "CTM name: " + this.name + ", basePath: " + this.basePath + ", matchBlocks: " + OptiFineConfig.arrayToString(this.matchBlocks) + ", matchTiles: " + OptiFineConfig.arrayToString(this.matchTiles);
   }

   public boolean matchesBiome(BiomeGenBase biomeGenBase) {
      return Matches.biome(biomeGenBase, this.biomes);
   }

   public int getMetadataMax() {
      int value = -1;
      value = this.getMax(this.metadatas, value);
      if (this.matchBlocks != null) {
         for (MatchBlock matchBlock : this.matchBlocks) {
            value = this.getMax(matchBlock.getMetadatas(), value);
         }
      }

      return value;
   }

   private int getMax(int[] valueArray, int value) {
      if (valueArray != null) {
         for (int value2 : valueArray) {
            if (value2 > value) {
               value = value2;
            }
         }
      }

      return value;
   }
}
