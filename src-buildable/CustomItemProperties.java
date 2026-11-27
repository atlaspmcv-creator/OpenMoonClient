import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.TreeSet;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BlockPart;
import net.minecraft.client.renderer.block.model.BlockPartFace;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraft.client.renderer.block.model.ItemModelGenerator;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.client.resources.model.ModelRotation;
import net.minecraft.client.resources.model.SimpleBakedModel;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class CustomItemProperties {
   public String name = null;
   public String basePath = null;
   public int type = 1;
   public int[] items = null;
   public String texture = null;
   public Map<String, String> mapTextures = null;
   public String model = null;
   public Map<String, String> mapModels = null;
   public RangeListInt damage = null;
   public boolean damagePercent = false;
   public int damageMask = 0;
   public RangeListInt stackSize = null;
   public RangeListInt enchantmentIds = null;
   public RangeListInt enchantmentLevels = null;
   public NbtTagValue[] nbtTagValues = null;
   public int hand = 0;
   public int blend = 1;
   public float speed = 0.0F;
   public float rotation = 0.0F;
   public int layer = 0;
   public float duration = 1.0F;
   public int weight = 0;
   public ResourceLocation textureLocation = null;
   public Map mapTextureLocations = null;
   public TextureAtlasSprite sprite = null;
   public Map mapSprites = null;
   public IBakedModel bakedModelTexture = null;
   public Map<String, IBakedModel> mapBakedModelsTexture = null;
   public IBakedModel bakedModelFull = null;
   public Map<String, IBakedModel> mapBakedModelsFull = null;
   private int textureWidth = 0;
   private int textureHeight = 0;
   public static final int TYPE_UNKNOWN = 0;
   public static final int TYPE_ITEM = 1;
   public static final int TYPE_ENCHANTMENT = 2;
   public static final int TYPE_ARMOR = 3;
   public static final int HAND_ANY = 0;
   public static final int HAND_MAIN = 1;
   public static final int HAND_OFF = 2;
   public static final String INVENTORY = "inventory";

   public CustomItemProperties(Properties properties, String text) {
      this.name = parseName(text);
      this.basePath = parseBasePath(text);
      this.type = this.parseType(properties.getProperty("type"));
      this.items = this.parseItems(properties.getProperty("items"), properties.getProperty("matchItems"));
      this.mapModels = parseModels(properties, this.basePath);
      this.model = parseModel(properties.getProperty("model"), text, this.basePath, this.type, this.mapModels);
      this.mapTextures = parseTextures(properties, this.basePath);
      boolean flag = this.mapModels == null && this.model == null;
      this.texture = parseTexture(properties.getProperty("texture"), properties.getProperty("tile"), properties.getProperty("source"), text, this.basePath, this.type, this.mapTextures, flag);
      String text2 = properties.getProperty("damage");
      if (text2 != null) {
         this.damagePercent = text2.contains("%");
         text2 = text2.replace("%", "");
         this.damage = this.parseRangeListInt(text2);
         this.damageMask = this.parseInt(properties.getProperty("damageMask"), 0);
      }

      this.stackSize = this.parseRangeListInt(properties.getProperty("stackSize"));
      this.enchantmentIds = this.parseRangeListInt(properties.getProperty("enchantmentIDs"), new ParserEnchantmentId());
      this.enchantmentLevels = this.parseRangeListInt(properties.getProperty("enchantmentLevels"));
      this.nbtTagValues = this.parseNbtTagValues(properties);
      this.hand = this.parseHand(properties.getProperty("hand"));
      this.blend = Blender.parseBlend(properties.getProperty("blend"));
      this.speed = this.parseFloat(properties.getProperty("speed"), 0.0F);
      this.rotation = this.parseFloat(properties.getProperty("rotation"), 0.0F);
      this.layer = this.parseInt(properties.getProperty("layer"), 0);
      this.weight = this.parseInt(properties.getProperty("weight"), 0);
      this.duration = this.parseFloat(properties.getProperty("duration"), 1.0F);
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

   private int parseType(String text) {
      if (text == null) {
         return 1;
      }

      if (text.equals("item")) {
         return 1;
      }

      if (text.equals("enchantment")) {
         return 2;
      }

      if (text.equals("armor")) {
         return 3;
      }

      OptiFineConfig.warn("Unknown method: " + text);
      return 0;
   }

   private int[] parseItems(String text, String text2) {
      if (text == null) {
         text = text2;
      }

      if (text == null) {
         return null;
      }

      text = text.trim();
      TreeSet treeSet = new TreeSet();
      String[] textArray = OptiFineConfig.z(text, " ");

      for (String text3 : textArray) {
         int value = OptiFineConfig.parseInt(text3, -1);
         if (value >= 0) {
            treeSet.add(value);
         } else {
            if (text3.contains("-")) {
               String[] textArray2 = OptiFineConfig.z(text3, "-");
               if (textArray2.length == 2) {
                  int value2 = OptiFineConfig.parseInt(textArray2[0], -1);
                  int value3 = OptiFineConfig.parseInt(textArray2[1], -1);
                  if (value2 >= 0 && value3 >= 0) {
                     int value4 = Math.min(value2, value3);
                     int value5 = Math.max(value2, value3);

                     for (int value6 = value4; value6 <= value5; value6++) {
                        treeSet.add(value6);
                     }
                     continue;
                  }
               }
            }

            Item item = Item.getByNameOrId(text3);
            if (item == null) {
               OptiFineConfig.warn("Item not found: " + text3);
            } else {
               int value7 = Item.getIdFromItem(item);
               if (value7 <= 0) {
                  OptiFineConfig.warn("Item not found: " + text3);
               } else {
                  treeSet.add(value7);
               }
            }
         }
      }

      Integer[] integerValueArray = (Integer[])treeSet.toArray(new Integer[0]);
      int[] valueArray = new int[integerValueArray.length];

      for (int value8 = 0; value8 < valueArray.length; value8++) {
         valueArray[value8] = integerValueArray[value8];
      }

      return valueArray;
   }

   private static String parseTexture(String text, String text2, String text3, String text4, String text5, int value, Map<String, String> map, boolean flag) {
      if (text == null) {
         text = text2;
      }

      if (text == null) {
         text = text3;
      }

      if (text != null) {
         String text6 = ".png";
         if (text.endsWith(text6)) {
            text = text.substring(0, text.length() - text6.length());
         }

         return fixTextureName(text, text5);
      } else {
         if (value == 3) {
            return null;
         }

         if (map != null) {
            String text7 = (String)map.get("texture.bow_standby");
            if (text7 != null) {
               return text7;
            }
         }

         if (!flag) {
            return null;
         }

         String text8 = text4;
         int value2 = text4.lastIndexOf(47);
         if (value2 >= 0) {
            text8 = text4.substring(value2 + 1);
         }

         int value3 = text8.lastIndexOf(46);
         if (value3 >= 0) {
            text8 = text8.substring(0, value3);
         }

         return fixTextureName(text8, text5);
      }
   }

   private static Map parseTextures(Properties properties, String text) {
      String text2 = "texture.";
      Map map = getMatchingProperties(properties, text2);
      if (map.size() == 0) {
         return null;
      }

      Set set = map.keySet();
      LinkedHashMap linkedHashMap = new LinkedHashMap();

      for (String text3 : (Iterable<String>)set) {
         String text4 = (String)map.get(text3);
         text4 = fixTextureName(text4, text);
         linkedHashMap.put(text3, text4);
      }

      return linkedHashMap;
   }

   private static String fixTextureName(String text, String text2) {
      text = TextureUtils.fixResourcePath(text, text2);
      if (!text.startsWith(text2) && !text.startsWith("textures/") && !text.startsWith("mcpatcher/")) {
         text = text2 + "/" + text;
      }

      if (text.endsWith(".png")) {
         text = text.substring(0, text.length() - 4);
      }

      if (text.startsWith("/")) {
         text = text.substring(1);
      }

      return text;
   }

   private static String parseModel(String text, String text2, String text3, int value, Map<String, String> map) {
      if (text != null) {
         String text4 = ".json";
         if (text.endsWith(text4)) {
            text = text.substring(0, text.length() - text4.length());
         }

         return fixModelName(text, text3);
      } else {
         if (value == 3) {
            return null;
         }

         if (map != null) {
            String text5 = (String)map.get("model.bow_standby");
            if (text5 != null) {
               return text5;
            }
         }

         return text;
      }
   }

   private static Map parseModels(Properties properties, String text) {
      String text2 = "model.";
      Map map = getMatchingProperties(properties, text2);
      if (map.size() == 0) {
         return null;
      }

      Set set = map.keySet();
      LinkedHashMap linkedHashMap = new LinkedHashMap();

      for (String text3 : (Iterable<String>)set) {
         String text4 = (String)map.get(text3);
         text4 = fixModelName(text4, text);
         linkedHashMap.put(text3, text4);
      }

      return linkedHashMap;
   }

   private static String fixModelName(String text, String text2) {
      text = TextureUtils.fixResourcePath(text, text2);
      boolean flag = text.startsWith("block/") || text.startsWith("item/");
      if (!text.startsWith(text2) && !flag && !text.startsWith("mcpatcher/")) {
         text = text2 + "/" + text;
      }

      String text3 = ".json";
      if (text.endsWith(text3)) {
         text = text.substring(0, text.length() - text3.length());
      }

      if (text.startsWith("/")) {
         text = text.substring(1);
      }

      return text;
   }

   private int parseInt(String text, int value) {
      if (text == null) {
         return value;
      } else {
         text = text.trim();
         int value2 = OptiFineConfig.parseInt(text, Integer.MIN_VALUE);
         if (value2 == Integer.MIN_VALUE) {
            OptiFineConfig.warn("Invalid integer: " + text);
            return value;
         } else {
            return value2;
         }
      }
   }

   private float parseFloat(String text, float floatValue) {
      if (text == null) {
         return floatValue;
      } else {
         text = text.trim();
         float floatValue2 = OptiFineConfig.parseFloat(text, Float.MIN_VALUE);
         if (floatValue2 == Float.MIN_VALUE) {
            OptiFineConfig.warn("Invalid float: " + text);
            return floatValue;
         } else {
            return floatValue2;
         }
      }
   }

   private RangeListInt parseRangeListInt(String text) {
      return this.parseRangeListInt(text, null);
   }

   private RangeListInt parseRangeListInt(String text, IParserInt iParserInt) {
      if (text == null) {
         return null;
      }

      String[] textArray = OptiFineConfig.z(text, " ");
      RangeListInt rangeListInt = new RangeListInt();

      for (String text2 : textArray) {
         if (iParserInt != null) {
            int value = iParserInt.parse(text2, Integer.MIN_VALUE);
            if (value != Integer.MIN_VALUE) {
               rangeListInt.addRange(new RangeInt(value, value));
               continue;
            }
         }

         RangeInt rangeInt = this.parseRangeInt(text2);
         if (rangeInt == null) {
            OptiFineConfig.warn("Invalid range list: " + text);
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

      text = text.trim();
      int value = text.length() - text.replace("-", "").length();
      if (value > 1) {
         OptiFineConfig.warn("Invalid range: " + text);
         return null;
      }

      String[] textArray = OptiFineConfig.z(text, "- ");
      int[] valueArray = new int[textArray.length];

      for (int value2 = 0; value2 < textArray.length; value2++) {
         String text2 = textArray[value2];
         int value3 = OptiFineConfig.parseInt(text2, -1);
         if (value3 < 0) {
            OptiFineConfig.warn("Invalid range: " + text);
            return null;
         }

         valueArray[value2] = value3;
      }

      if (valueArray.length == 1) {
         int value4 = valueArray[0];
         if (text.startsWith("-")) {
            return new RangeInt(0, value4);
         } else {
            return text.endsWith("-") ? new RangeInt(value4, 65535) : new RangeInt(value4, value4);
         }
      } else if (valueArray.length == 2) {
         int value5 = Math.min(valueArray[0], valueArray[1]);
         int value6 = Math.max(valueArray[0], valueArray[1]);
         return new RangeInt(value5, value6);
      } else {
         OptiFineConfig.warn("Invalid range: " + text);
         return null;
      }
   }

   private NbtTagValue[] parseNbtTagValues(Properties properties) {
      String text = "nbt.";
      Map map = getMatchingProperties(properties, text);
      if (map.size() == 0) {
         return null;
      }

      ArrayList list = new ArrayList();

      for (String text2 : (Iterable<String>)(Iterable)map.keySet()) {
         String text3 = (String)map.get(text2);
         String text4 = text2.substring(text.length());
         NbtTagValue nbtTagValue = new NbtTagValue(text4, text3);
         list.add(nbtTagValue);
      }

      return (NbtTagValue[])list.toArray(new NbtTagValue[0]);
   }

   private static Map getMatchingProperties(Properties properties, String text) {
      LinkedHashMap linkedHashMap = new LinkedHashMap();

      for (String text2 : (Iterable<String>)(Iterable)properties.keySet()) {
         String text3 = properties.getProperty(text2);
         if (text2.startsWith(text)) {
            linkedHashMap.put(text2, text3);
         }
      }

      return linkedHashMap;
   }

   private int parseHand(String text) {
      if (text == null) {
         return 0;
      }

      text = text.toLowerCase();
      if (text.equals("net/minecraft/client/gui/GuiSelectWorld")) {
         return 0;
      }

      if (text.equals("main")) {
         return 1;
      }

      if (text.equals("off")) {
         return 2;
      }

      OptiFineConfig.warn("Invalid hand: " + text);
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

      if (this.type == 0) {
         OptiFineConfig.warn("No type defined: " + text);
         return false;
      }

      if (this.type == 1 || this.type == 3) {
         if (this.items == null) {
            this.items = this.detectItems();
         }

         if (this.items == null) {
            OptiFineConfig.warn("No items defined: " + text);
            return false;
         }
      }

      if (this.texture == null && this.mapTextures == null && this.model == null && this.mapModels == null) {
         OptiFineConfig.warn("No texture or model specified: " + text);
         return false;
      } else if (this.type == 2 && this.enchantmentIds == null) {
         OptiFineConfig.warn("No enchantmentIDs specified: " + text);
         return false;
      } else {
         return true;
      }
   }

   private int[] detectItems() {
      Item item = Item.getByNameOrId(this.name);
      if (item == null) {
         return null;
      }

      int value = Item.getIdFromItem(item);
      return value <= 0 ? null : new int[]{value};
   }

   public void updateIcons(TextureMap textureMap) {
      if (this.texture != null) {
         this.textureLocation = this.getTextureLocation(this.texture);
         if (this.type == 1) {
            ResourceLocation location = this.getSpriteLocation(this.textureLocation);
            this.sprite = textureMap.registerSprite(location);
         }
      }

      if (this.mapTextures != null) {
         this.mapTextureLocations = new HashMap();
         this.mapSprites = new HashMap();

         for (String text : this.mapTextures.keySet()) {
            String text2 = this.mapTextures.get(text);
            ResourceLocation location2 = this.getTextureLocation(text2);
            this.mapTextureLocations.put(text, location2);
            if (this.type == 1) {
               ResourceLocation location3 = this.getSpriteLocation(location2);
               TextureAtlasSprite textureAtlasSprite = textureMap.registerSprite(location3);
               this.mapSprites.put(text, textureAtlasSprite);
            }
         }
      }
   }

   private ResourceLocation getTextureLocation(String text) {
      if (text == null) {
         return null;
      }

      ResourceLocation location = new ResourceLocation(text);
      String text2 = location.getResourceDomain();
      String text3 = location.getResourcePath();
      if (!text3.contains("/")) {
         text3 = "textures/items/" + text3;
      }

      String text4 = text3 + ".png";
      ResourceLocation location2 = new ResourceLocation(text2, text4);
      boolean flag = OptiFineConfig.hasResource(location2);
      if (!flag) {
         OptiFineConfig.warn("File not found: " + text4);
      }

      return location2;
   }

   private ResourceLocation getSpriteLocation(ResourceLocation location) {
      String text = location.getResourcePath();
      text = StrUtils.removePrefix(text, "textures/");
      text = StrUtils.removeSuffix(text, ".png");
      return new ResourceLocation(location.getResourceDomain(), text);
   }

   public void updateModelTexture(TextureMap textureMap, ItemModelGenerator itemModelGenerator) {
      if (this.texture != null || this.mapTextures != null) {
         String[] textArray = this.getModelTextures();
         boolean flag = this.isUseTint();
         this.bakedModelTexture = makeBakedModel(textureMap, itemModelGenerator, textArray, flag);
         if (this.type == 1 && this.mapTextures != null) {
            for (String text : this.mapTextures.keySet()) {
               String text2 = this.mapTextures.get(text);
               String text3 = StrUtils.removePrefix(text, "texture.");
               if (text3.startsWith("net/minecraft/inventory/InventoryHelper") || text3.startsWith("fishing_rod") || text3.startsWith("shield")) {
                  String[] textArray2 = new String[]{text2};
                  IBakedModel iBakedModel = makeBakedModel(textureMap, itemModelGenerator, textArray2, flag);
                  if (this.mapBakedModelsTexture == null) {
                     this.mapBakedModelsTexture = new HashMap<>();
                  }

                  this.mapBakedModelsTexture.put(text3, iBakedModel);
               }
            }
         }
      }
   }

   private boolean isUseTint() {
      return true;
   }

   private static IBakedModel makeBakedModel(TextureMap textureMap, ItemModelGenerator itemModelGenerator, String[] textArray, boolean flag) {
      String[] textArray2 = new String[textArray.length];

      for (int value = 0; value < textArray2.length; value++) {
         String text = textArray[value];
         textArray2[value] = StrUtils.removePrefix(text, "textures/");
      }

      ModelBlock modelBlock = makeModelBlock(textArray2);
      ModelBlock modelBlock2 = itemModelGenerator.makeItemModel(textureMap, modelBlock);
      return bakeModel(textureMap, modelBlock2, flag);
   }

   private String[] getModelTextures() {
      if (this.type == 1 && this.items.length == 1) {
         Item item = Item.getItemById(this.items[0]);
         if (item == Items.potionitem && this.damage != null && this.damage.getCountRanges() > 0) {
            RangeInt rangeInt = this.damage.getRange(0);
            int value = rangeInt.getMin();
            boolean flag = (value & 16384) != 0;
            String text = this.getMapTexture(this.mapTextures, "texture.potion_overlay", "items/potion_overlay");
            String text2 = null;
            if (flag) {
               text2 = this.getMapTexture(this.mapTextures, "texture.potion_bottle_splash", "items/potion_bottle_splash");
            } else {
               text2 = this.getMapTexture(this.mapTextures, "texture.potion_bottle_drinkable", "items/potion_bottle_drinkable");
            }

            return new String[]{text, text2};
         }

         if (item instanceof ItemArmor itemArmor && itemArmor.getArmorMaterial() == ItemArmor.ArmorMaterial.LEATHER) {
            String text3 = "leather";
            String text4 = "helmet";
            if (itemArmor.armorType == 0) {
               text4 = "helmet";
            }

            if (itemArmor.armorType == 1) {
               text4 = "chestplate";
            }

            if (itemArmor.armorType == 2) {
               text4 = "leggings";
            }

            if (itemArmor.armorType == 3) {
               text4 = "boots";
            }

            String text5 = text3 + "_" + text4;
            String text6 = this.getMapTexture(this.mapTextures, "texture." + text5, "items/" + text5);
            String text7 = this.getMapTexture(this.mapTextures, "texture." + text5 + "_overlay", "items/" + text5 + "_overlay");
            return new String[]{text6, text7};
         }
      }

      return new String[]{this.texture};
   }

   private String getMapTexture(Map<String, String> map, String text, String text2) {
      if (map == null) {
         return text2;
      }

      String text3 = (String)map.get(text);
      return text3 == null ? text2 : text3;
   }

   private static ModelBlock makeModelBlock(String[] textArray) {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("{\"parent\": \"builtin/generated\",\"textures\": {");

      for (int value = 0; value < textArray.length; value++) {
         String text = textArray[value];
         if (value > 0) {
            stringBuilder.append(", ");
         }

         stringBuilder.append("\"layer").append(value).append("\": \"").append(text).append("\"");
      }

      stringBuilder.append("}}");
      String text2 = stringBuilder.toString();
      return ModelBlock.deserialize(text2);
   }

   private static IBakedModel bakeModel(TextureMap textureMap, ModelBlock modelBlock, boolean flag) {
      ModelRotation modelRotation = ModelRotation.X0_Y0;
      boolean flag2 = false;
      String text = modelBlock.resolveTextureName("particle");
      TextureAtlasSprite textureAtlasSprite = textureMap.getAtlasSprite(new ResourceLocation(text).toString());
      SimpleBakedModel.Builder builder = new SimpleBakedModel.Builder(modelBlock).setTexture(textureAtlasSprite);

      for (BlockPart blockPart : modelBlock.getElements()) {
         for (EnumFacing facing : blockPart.mapFaces.keySet()) {
            BlockPartFace blockPartFace = blockPart.mapFaces.get(facing);
            if (!flag) {
               blockPartFace = new BlockPartFace(blockPartFace.cullFace, -1, blockPartFace.texture, blockPartFace.blockFaceUV);
            }

            String text2 = modelBlock.resolveTextureName(blockPartFace.texture);
            TextureAtlasSprite textureAtlasSprite2 = textureMap.getAtlasSprite(new ResourceLocation(text2).toString());
            BakedQuad bakedQuad = makeBakedQuad(blockPart, blockPartFace, textureAtlasSprite2, facing, modelRotation, flag2);
            if (blockPartFace.cullFace == null) {
               builder.addGeneralQuad(bakedQuad);
            } else {
               builder.addFaceQuad(modelRotation.rotateFace(blockPartFace.cullFace), bakedQuad);
            }
         }
      }

      return builder.makeBakedModel();
   }

   private static BakedQuad makeBakedQuad(BlockPart blockPart, BlockPartFace blockPartFace, TextureAtlasSprite textureAtlasSprite, EnumFacing facing, ModelRotation modelRotation, boolean flag) {
      FaceBakery faceBakery = new FaceBakery();
      return faceBakery.a(blockPart.positionFrom, blockPart.positionTo, blockPartFace, textureAtlasSprite, facing, modelRotation, blockPart.partRotation, flag, blockPart.shade);
   }

   @Override
   public String toString() {
      return this.basePath + "/" + this.name + ", type: " + this.type + ", items: [" + OptiFineConfig.arrayToString(this.items) + "], textture: " + this.texture;
   }

   public float getTextureWidth(TextureManager textureManager) {
      if (this.textureWidth <= 0) {
         if (this.textureLocation != null) {
            ITextureObject iTextureObject = textureManager.getTexture(this.textureLocation);
            int value = iTextureObject.getGlTextureId();
            int value2 = GlStateManager.Se();
            GlStateManager.bindTexture(value);
            this.textureWidth = GL11.glGetTexLevelParameteri(3553, 0, 4096);
            GlStateManager.bindTexture(value2);
         }

         if (this.textureWidth <= 0) {
            this.textureWidth = 16;
         }
      }

      return this.textureWidth;
   }

   public float getTextureHeight(TextureManager textureManager) {
      if (this.textureHeight <= 0) {
         if (this.textureLocation != null) {
            ITextureObject iTextureObject = textureManager.getTexture(this.textureLocation);
            int value = iTextureObject.getGlTextureId();
            int value2 = GlStateManager.Se();
            GlStateManager.bindTexture(value);
            this.textureHeight = GL11.glGetTexLevelParameteri(3553, 0, 4097);
            GlStateManager.bindTexture(value2);
         }

         if (this.textureHeight <= 0) {
            this.textureHeight = 16;
         }
      }

      return this.textureHeight;
   }

   public IBakedModel getBakedModel(ResourceLocation location, boolean flag) {
      IBakedModel iBakedModel;
      Map map;
      if (flag) {
         iBakedModel = this.bakedModelFull;
         map = this.mapBakedModelsFull;
      } else {
         iBakedModel = this.bakedModelTexture;
         map = this.mapBakedModelsTexture;
      }

      if (location != null && map != null) {
         String text = location.getResourcePath();
         IBakedModel iBakedModel2 = (IBakedModel)map.get(text);
         if (iBakedModel2 != null) {
            return iBakedModel2;
         }
      }

      return iBakedModel;
   }

   public void registerModels(ModelBakery modelBakery) {
      if (this.model != null) {
         registerModel(modelBakery, this.model);
      }

      if (this.type == 1 && this.mapModels != null) {
         for (String text : this.mapModels.keySet()) {
            String text2 = this.mapModels.get(text);
            String text3 = StrUtils.removePrefix(text, "model.");
            if (text3.startsWith("net/minecraft/inventory/InventoryHelper") || text3.startsWith("fishing_rod") || text3.startsWith("shield")) {
               registerModel(modelBakery, text2);
            }
         }
      }
   }

   public void updateModelsFull() {
      ModelManager modelManager = OptiFineConfig.getModelManager();
      IBakedModel iBakedModel = modelManager.getMissingModel();
      if (this.model != null) {
         ResourceLocation location = getModelLocation(this.model);
         ModelResourceLocation modelResourceLocation = new ModelResourceLocation(location, "inventory");
         this.bakedModelFull = modelManager.getModel(modelResourceLocation);
         if (this.bakedModelFull == iBakedModel) {
            OptiFineConfig.warn("Custom Items: Model not found " + modelResourceLocation.getResourcePath());
            this.bakedModelFull = null;
         }
      }

      if (this.type == 1 && this.mapModels != null) {
         for (String text : this.mapModels.keySet()) {
            String text2 = this.mapModels.get(text);
            String text3 = StrUtils.removePrefix(text, "model.");
            if (text3.startsWith("net/minecraft/inventory/InventoryHelper") || text3.startsWith("fishing_rod") || text3.startsWith("shield")) {
               ResourceLocation location2 = getModelLocation(text2);
               ModelResourceLocation modelResourceLocation2 = new ModelResourceLocation(location2, "inventory");
               IBakedModel iBakedModel2 = modelManager.getModel(modelResourceLocation2);
               if (iBakedModel2 == iBakedModel) {
                  OptiFineConfig.warn("Custom Items: Model not found " + modelResourceLocation2.getResourcePath());
               } else {
                  if (this.mapBakedModelsFull == null) {
                     this.mapBakedModelsFull = new HashMap<>();
                  }

                  this.mapBakedModelsFull.put(text3, iBakedModel2);
               }
            }
         }
      }
   }

   private static void registerModel(ModelBakery modelBakery, String text) {
      ResourceLocation location = getModelLocation(text);
      ModelResourceLocation modelResourceLocation = new ModelResourceLocation(location, "inventory");
      modelBakery.a(location.toString(), modelResourceLocation, location);
   }

   private static void checkNull(Object object, String text) throws NullPointerException {
      if (object == null) {
         throw new NullPointerException(text);
      }
   }

   private static ResourceLocation getModelLocation(String text) {
      return new ResourceLocation(text);
   }
}
