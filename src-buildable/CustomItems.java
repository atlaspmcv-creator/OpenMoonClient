import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemModelGenerator;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.potion.Potion;
import net.minecraft.util.ResourceLocation;

public class CustomItems {
   private static CustomItemProperties[][] itemProperties = null;
   private static CustomItemProperties[][] enchantmentProperties = null;
   private static Map mapPotionIds = null;
   private static final ItemModelGenerator itemModelGenerator = new ItemModelGenerator();
   private static boolean useGlint = true;
   private static final boolean renderOffHand = false;
   public static final int MASK_POTION_SPLASH = 16384;
   public static final int MASK_POTION_NAME = 63;
   public static final int MASK_POTION_EXTENDED = 64;
   public static final String KEY_TEXTURE_OVERLAY = "texture.potion_overlay";
   public static final String KEY_TEXTURE_SPLASH = "texture.potion_bottle_splash";
   public static final String KEY_TEXTURE_DRINKABLE = "texture.potion_bottle_drinkable";
   public static final String DEFAULT_TEXTURE_OVERLAY = "items/potion_overlay";
   public static final String DEFAULT_TEXTURE_SPLASH = "items/potion_bottle_splash";
   public static final String DEFAULT_TEXTURE_DRINKABLE = "items/potion_bottle_drinkable";
   private static final int[][] EMPTY_INT2_ARRAY = new int[0][];
   private static final String TYPE_POTION_NORMAL = "normal";
   private static final String TYPE_POTION_SPLASH = "splash";
   private static final String TYPE_POTION_LINGER = "linger";

   public static void update() {
      itemProperties = null;
      enchantmentProperties = null;
      useGlint = true;
      if (OptiFineConfig.isCustomItems()) {
         readCitProperties("mcpatcher/cit.properties");
         IResourcePack[] iResourcePackArray = OptiFineConfig.awy();

         for (int value = iResourcePackArray.length - 1; value >= 0; value--) {
            IResourcePack iResourcePack = iResourcePackArray[value];
            update(iResourcePack);
         }

         update(OptiFineConfig.getDefaultResourcePack());
         if (itemProperties.length == 0) {
            itemProperties = null;
         }

         if (enchantmentProperties.length == 0) {
            enchantmentProperties = null;
         }
      }
   }

   private static void readCitProperties(String text) {
      try {
         ResourceLocation location = new ResourceLocation(text);
         InputStream inputStream = OptiFineConfig.getResourceStream(location);
         if (inputStream == null) {
            return;
         }

         OptiFineConfig.dbg("CustomItems: Loading " + text);
         PropertiesOrdered propertiesOrdered = new PropertiesOrdered();
         propertiesOrdered.load(inputStream);
         inputStream.close();
         useGlint = OptiFineConfig.parseBoolean(propertiesOrdered.getProperty("useGlint"), true);
      } catch (FileNotFoundException fileNotFoundException) {
      } catch (IOException iOException) {
         iOException.printStackTrace();
      }
   }

   private static void update(IResourcePack iResourcePack) {
      String[] textArray = ResUtils.collectFiles(iResourcePack, "mcpatcher/cit/", ".properties", null);
      Map map = makeAutoImageProperties(iResourcePack);
      if (map.size() > 0) {
         Set set = map.keySet();
         String[] textArray2 = (String[])set.toArray(new String[0]);
         textArray = (String[])OptiFineConfig.addObjectsToArray(textArray, textArray2);
      }

      Arrays.sort(textArray);
      List list = makePropertyList(itemProperties);
      List list2 = makePropertyList(enchantmentProperties);

      for (String text : textArray) {
         OptiFineConfig.dbg("CustomItems: " + text);

         try {
            CustomItemProperties customItemProperties = null;
            if (map.containsKey(text)) {
               customItemProperties = (CustomItemProperties)map.get(text);
            }

            if (customItemProperties == null) {
               ResourceLocation location = new ResourceLocation(text);
               InputStream inputStream = iResourcePack.getInputStream(location);
               if (inputStream == null) {
                  OptiFineConfig.warn("CustomItems file not found: " + text);
                  continue;
               }

               PropertiesOrdered propertiesOrdered = new PropertiesOrdered();
               propertiesOrdered.load(inputStream);
               inputStream.close();
               customItemProperties = new CustomItemProperties(propertiesOrdered, text);
            }

            if (customItemProperties.isValid(text)) {
               addToItemList(customItemProperties, list);
               addToEnchantmentList(customItemProperties, list2);
            }
         } catch (FileNotFoundException fileNotFoundException) {
            OptiFineConfig.warn("CustomItems file not found: " + text);
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      itemProperties = propertyListToArray(list);
      enchantmentProperties = propertyListToArray(list2);
      Comparator comparator = getPropertiesComparator();

      for (CustomItemProperties[] customItemPropertiesArray : itemProperties) {
         if (customItemPropertiesArray != null) {
            Arrays.sort(customItemPropertiesArray, comparator);
         }
      }

      for (CustomItemProperties[] customItemPropertiesArray2 : enchantmentProperties) {
         if (customItemPropertiesArray2 != null) {
            Arrays.sort(customItemPropertiesArray2, comparator);
         }
      }
   }

   private static Comparator getPropertiesComparator() {
      return (object, object2) -> {
         CustomItemProperties customItemProperties = (CustomItemProperties)object;
         CustomItemProperties customItemProperties2 = (CustomItemProperties)object2;
         return customItemProperties.layer != customItemProperties2.layer
            ? customItemProperties.layer - customItemProperties2.layer
            : (
               customItemProperties.weight != customItemProperties2.weight
                  ? customItemProperties2.weight - customItemProperties.weight
                  : (!customItemProperties.basePath.equals(customItemProperties2.basePath) ? customItemProperties.basePath.compareTo(customItemProperties2.basePath) : customItemProperties.name.compareTo(customItemProperties2.name))
            );
      };
   }

   public static void updateIcons(TextureMap textureMap) {
      for (CustomItemProperties customItemProperties : getAllProperties()) {
         customItemProperties.updateIcons(textureMap);
      }
   }

   public static void updateItemModels(ModelBakery modelBakery) {
      for (CustomItemProperties customItemProperties : getAllProperties()) {
         customItemProperties.registerModels(modelBakery);
      }
   }

   public static void updateModels() {
      for (CustomItemProperties customItemProperties : getAllProperties()) {
         if (customItemProperties.type == 1) {
            TextureMap textureMap = Minecraft.getMinecraft().getTextureMapBlocks();
            customItemProperties.updateModelTexture(textureMap, itemModelGenerator);
            customItemProperties.updateModelsFull();
         }
      }
   }

   private static List<CustomItemProperties> getAllProperties() {
      ArrayList list = new ArrayList();
      addAll(itemProperties, list);
      addAll(enchantmentProperties, list);
      return list;
   }

   private static void addAll(CustomItemProperties[][] customItemPropertiesArray, List<CustomItemProperties> list) {
      if (customItemPropertiesArray != null) {
         for (CustomItemProperties[] customItemPropertiesArray2 : customItemPropertiesArray) {
            if (customItemPropertiesArray2 != null) {
               for (CustomItemProperties customItemProperties : customItemPropertiesArray2) {
                  if (customItemProperties != null) {
                     list.add(customItemProperties);
                  }
               }
            }
         }
      }
   }

   private static Map makeAutoImageProperties(IResourcePack iResourcePack) {
      HashMap map = new HashMap();
      map.putAll(makePotionImageProperties(iResourcePack, "normal", Item.getIdFromItem(Items.potionitem)));
      map.putAll(makePotionImageProperties(iResourcePack, "splash", Item.getIdFromItem(Items.potionitem)));
      map.putAll(makePotionImageProperties(iResourcePack, "linger", Item.getIdFromItem(Items.potionitem)));
      return map;
   }

   private static Map makePotionImageProperties(IResourcePack iResourcePack, String text, int value) {
      HashMap map = new HashMap();
      String text2 = text + "/";
      String[] textArray = new String[]{"mcpatcher/cit/potion/" + text2, "mcpatcher/cit/Potion/" + text2};
      String[] textArray2 = new String[]{".png"};
      String[] textArray3 = ResUtils.collectFiles(iResourcePack, textArray, textArray2);

      for (String text3 : textArray3) {
         String text4 = StrUtils.removePrefixSuffix(text3, textArray, textArray2);
         Properties properties = makePotionProperties(text4, text, value, text3);
         if (properties != null) {
            String text5 = StrUtils.removeSuffix(text3, textArray2) + ".properties";
            CustomItemProperties customItemProperties = new CustomItemProperties(properties, text5);
            map.put(text5, customItemProperties);
         }
      }

      return map;
   }

   private static Properties makePotionProperties(String text, String text2, int value, String text3) {
      if (StrUtils.endsWith(text, new String[]{"_n", "_s"})) {
         return null;
      }

      if (text.equals("empty") && text2.equals("normal")) {
         value = Item.getIdFromItem(Items.glass_bottle);
         PropertiesOrdered propertiesOrdered = new PropertiesOrdered();
         propertiesOrdered.put("type", "item");
         propertiesOrdered.put("items", value + "");
         return propertiesOrdered;
      }

      int[] valueArray = (int[])getMapPotionIds().get(text);
      if (valueArray == null) {
         OptiFineConfig.warn("Potion not found for image: " + text3);
         return null;
      }

      StringBuilder stringBuilder = new StringBuilder();

      for (int value2 = 0; value2 < valueArray.length; value2++) {
         int value3 = valueArray[value2];
         if (text2.equals("splash")) {
            value3 |= 16384;
         }

         if (value2 > 0) {
            stringBuilder.append(" ");
         }

         stringBuilder.append(value3);
      }

      int value4 = 16447;
      if (text.equals("water") || text.equals("mundane")) {
         value4 |= 64;
      }

      PropertiesOrdered propertiesOrdered2 = new PropertiesOrdered();
      propertiesOrdered2.put("type", "item");
      propertiesOrdered2.put("items", value + "");
      propertiesOrdered2.put("damage", stringBuilder + "");
      propertiesOrdered2.put("damageMask", value4 + "");
      if (text2.equals("splash")) {
         propertiesOrdered2.put("texture.potion_bottle_splash", text);
      } else {
         propertiesOrdered2.put("texture.potion_bottle_drinkable", text);
      }

      return propertiesOrdered2;
   }

   private static Map getMapPotionIds() {
      if (mapPotionIds == null) {
         mapPotionIds = new LinkedHashMap();
         mapPotionIds.put("water", getPotionId(0, 0));
         mapPotionIds.put("awkward", getPotionId(0, 1));
         mapPotionIds.put("thick", getPotionId(0, 2));
         mapPotionIds.put("potent", getPotionId(0, 3));
         mapPotionIds.put("regeneration", getPotionIds(1));
         mapPotionIds.put("movespeed", getPotionIds(2));
         mapPotionIds.put("fireresistance", getPotionIds(3));
         mapPotionIds.put("poison", getPotionIds(4));
         mapPotionIds.put("heal", getPotionIds(5));
         mapPotionIds.put("nightvision", getPotionIds(6));
         mapPotionIds.put("clear", getPotionId(7, 0));
         mapPotionIds.put("bungling", getPotionId(7, 1));
         mapPotionIds.put("charming", getPotionId(7, 2));
         mapPotionIds.put("rank", getPotionId(7, 3));
         mapPotionIds.put("weakness", getPotionIds(8));
         mapPotionIds.put("damageboost", getPotionIds(9));
         mapPotionIds.put("moveslowdown", getPotionIds(10));
         mapPotionIds.put("leaping", getPotionIds(11));
         mapPotionIds.put("harm", getPotionIds(12));
         mapPotionIds.put("waterbreathing", getPotionIds(13));
         mapPotionIds.put("invisibility", getPotionIds(14));
         mapPotionIds.put("thin", getPotionId(15, 0));
         mapPotionIds.put("debonair", getPotionId(15, 1));
         mapPotionIds.put("sparkling", getPotionId(15, 2));
         mapPotionIds.put("stinky", getPotionId(15, 3));
         mapPotionIds.put("mundane", getPotionId(0, 4));
         mapPotionIds.put("speed", mapPotionIds.get("movespeed"));
         mapPotionIds.put("fire_resistance", mapPotionIds.get("fireresistance"));
         mapPotionIds.put("instant_health", mapPotionIds.get("heal"));
         mapPotionIds.put("night_vision", mapPotionIds.get("nightvision"));
         mapPotionIds.put("strength", mapPotionIds.get("damageboost"));
         mapPotionIds.put("slowness", mapPotionIds.get("moveslowdown"));
         mapPotionIds.put("instant_damage", mapPotionIds.get("harm"));
         mapPotionIds.put("water_breathing", mapPotionIds.get("waterbreathing"));
      }

      return mapPotionIds;
   }

   private static int[] getPotionIds(int value) {
      return new int[]{value, value + 16, value + 32, value + 48};
   }

   private static int[] getPotionId(int value, int value2) {
      return new int[]{value + value2 * 16};
   }

   private static int getPotionNameDamage(String text) {
      String text2 = "potion." + text;
      Potion[] potionArray = Potion.potionTypes;

      for (Potion potion : potionArray) {
         if (potion != null) {
            String text3 = potion.getName();
            if (text2.equals(text3)) {
               return potion.getId();
            }
         }
      }

      return -1;
   }

   private static List makePropertyList(CustomItemProperties[][] customItemPropertiesArray) {
      ArrayList list = new ArrayList();
      if (customItemPropertiesArray != null) {
         for (CustomItemProperties[] customItemPropertiesArray2 : customItemPropertiesArray) {
            ArrayList list2 = null;
            if (customItemPropertiesArray2 != null) {
               list2 = new ArrayList<>(Arrays.asList(customItemPropertiesArray2));
            }

            list.add(list2);
         }
      }

      return list;
   }

   private static CustomItemProperties[][] propertyListToArray(List list) {
      CustomItemProperties[][] customItemPropertiesArray = new CustomItemProperties[list.size()][];

      for (int value = 0; value < list.size(); value++) {
         List list2 = (List)list.get(value);
         if (list2 != null) {
            CustomItemProperties[] customItemPropertiesArray2 = (CustomItemProperties[])list2.toArray(new CustomItemProperties[0]);
            Arrays.sort(customItemPropertiesArray2, new CustomItemsComparator());
            customItemPropertiesArray[value] = customItemPropertiesArray2;
         }
      }

      return customItemPropertiesArray;
   }

   private static void addToItemList(CustomItemProperties customItemProperties, List list) {
      if (customItemProperties.items != null) {
         for (int value = 0; value < customItemProperties.items.length; value++) {
            int value2 = customItemProperties.items[value];
            if (value2 <= 0) {
               OptiFineConfig.warn("Invalid item ID: " + value2);
            } else {
               addToList(customItemProperties, list, value2);
            }
         }
      }
   }

   private static void addToEnchantmentList(CustomItemProperties customItemProperties, List list) {
      if (customItemProperties.type == 2 && customItemProperties.enchantmentIds != null) {
         for (int value = 0; value < 256; value++) {
            if (customItemProperties.enchantmentIds.isInRange(value)) {
               addToList(customItemProperties, list, value);
            }
         }
      }
   }

   private static void addToList(CustomItemProperties customItemProperties, List list, int value) {
      while (value >= list.size()) {
         list.add(null);
      }

      List list2 = (List)list.get(value);
      if (list2 == null) {
         list2 = new ArrayList();
         list.set(value, list2);
      }

      list2.add(customItemProperties);
   }

   public static IBakedModel getCustomItemModel(ItemStack stack, IBakedModel iBakedModel, ResourceLocation location, boolean flag) {
      if (!flag && iBakedModel.isGui3d()) {
         return iBakedModel;
      }

      if (itemProperties == null) {
         return iBakedModel;
      }

      CustomItemProperties customItemProperties = getCustomItemProperties(stack, 1);
      if (customItemProperties == null) {
         return iBakedModel;
      }

      IBakedModel iBakedModel2 = customItemProperties.getBakedModel(location, flag);
      return iBakedModel2 != null ? iBakedModel2 : iBakedModel;
   }

   public static boolean bindCustomArmorTexture(ItemStack stack, int value, String text) {
      if (itemProperties == null) {
         return false;
      }

      ResourceLocation location = getCustomArmorLocation(stack, value, text);
      if (location == null) {
         return false;
      }

      OptiFineConfig.getTextureManager().f(location);
      return true;
   }

   private static ResourceLocation getCustomArmorLocation(ItemStack stack, int value, String text) {
      CustomItemProperties customItemProperties = getCustomItemProperties(stack, 3);
      if (customItemProperties == null) {
         return null;
      }

      if (customItemProperties.mapTextureLocations == null) {
         return customItemProperties.textureLocation;
      }

      if (stack.getItem() instanceof ItemArmor itemArmor) {
         String text2 = itemArmor.getArmorMaterial().getName();
         StringBuilder stringBuilder = new StringBuilder();
         stringBuilder.append("texture.");
         stringBuilder.append(text2);
         stringBuilder.append("_layer_");
         stringBuilder.append(value);
         if (text != null) {
            stringBuilder.append("_");
            stringBuilder.append(text);
         }

         String text3 = stringBuilder.toString();
         ResourceLocation location = (ResourceLocation)customItemProperties.mapTextureLocations.get(text3);
         return location == null ? customItemProperties.textureLocation : location;
      } else {
         return null;
      }
   }

   private static CustomItemProperties getCustomItemProperties(ItemStack stack, int value) {
      if (itemProperties == null || stack == null) {
         return null;
      }

      if (value >= 0 && value < 4) {
         CustomItemProperties[][] customItemPropertiesArray = itemProperties;
         long longValue = System.nanoTime();
         CustomItemsCache customItemsCache = stack.customItemsCache;
         if (customItemsCache == null) {
            customItemsCache = new CustomItemsCache();
            stack.customItemsCache = customItemsCache;
            customItemsCache.update(customItemPropertiesArray, stack, longValue);
         } else if (!customItemsCache.matches(customItemPropertiesArray, stack, longValue)) {
            customItemsCache.update(customItemPropertiesArray, stack, longValue);
         }

         if (!customItemsCache.hasProperties(value)) {
            customItemsCache.setProperties(value, findCustomItemProperties(stack, value));
         }

         return customItemsCache.getProperties(value);
      } else {
         return findCustomItemProperties(stack, value);
      }
   }

   private static CustomItemProperties findCustomItemProperties(ItemStack stack, int value) {
      if (itemProperties == null) {
         return null;
      }

      if (stack == null) {
         return null;
      }

      Item item = stack.getItem();
      int value2 = Item.getIdFromItem(item);
      if (value2 >= 0 && value2 < itemProperties.length) {
         CustomItemProperties[] customItemPropertiesArray = itemProperties[value2];
         if (customItemPropertiesArray != null) {
            for (CustomItemProperties customItemProperties : customItemPropertiesArray) {
               if (customItemProperties.type == value && matchesProperties(customItemProperties, stack, null)) {
                  return customItemProperties;
               }
            }
         }
      }

      return null;
   }

   private static boolean matchesProperties(CustomItemProperties customItemProperties, ItemStack stack, int[][] valueArray) {
      Item item = stack.getItem();
      if (customItemProperties.damage != null) {
         int value = stack.alz();
         if (customItemProperties.damageMask != 0) {
            value &= customItemProperties.damageMask;
         }

         if (customItemProperties.damagePercent) {
            int value2 = item.getMaxDamage();
            value = (int)((double)(value * 100) / value2);
         }

         if (!customItemProperties.damage.isInRange(value)) {
            return false;
         }
      }

      if (customItemProperties.stackSize != null && !customItemProperties.stackSize.isInRange(stack.stackSize)) {
         return false;
      }

      int[][] valueArray2 = valueArray;
      if (customItemProperties.enchantmentIds != null) {
         if (valueArray == null) {
            valueArray2 = getEnchantmentIdLevels(stack);
         }

         boolean flag = false;

         for (int[] valueArray3 : valueArray2) {
            int value3 = valueArray3[0];
            if (customItemProperties.enchantmentIds.isInRange(value3)) {
               flag = true;
               break;
            }
         }

         if (!flag) {
            return false;
         }
      }

      if (customItemProperties.enchantmentLevels != null) {
         if (valueArray2 == null) {
            valueArray2 = getEnchantmentIdLevels(stack);
         }

         boolean flag2 = false;

         for (int[] valueArray4 : valueArray2) {
            int value4 = valueArray4[1];
            if (customItemProperties.enchantmentLevels.isInRange(value4)) {
               flag2 = true;
               break;
            }
         }

         if (!flag2) {
            return false;
         }
      }

      if (customItemProperties.nbtTagValues != null) {
         NBTTagCompound nBTTagCompound = stack.getTagCompound();

         for (int value5 = 0; value5 < customItemProperties.nbtTagValues.length; value5++) {
            NbtTagValue nbtTagValue = customItemProperties.nbtTagValues[value5];
            if (!nbtTagValue.matches(nBTTagCompound)) {
               return false;
            }
         }
      }

      if (customItemProperties.hand != 0) {
         if (customItemProperties.hand == 1) {
         }

         return customItemProperties.hand != 2;
      } else {
         return true;
      }
   }

   private static int[][] getEnchantmentIdLevels(ItemStack stack) {
      Item item = stack.getItem();
      NBTTagList nBTTagList = item == Items.enchanted_book ? Items.enchanted_book.getEnchantments(stack) : stack.getEnchantmentTagList();
      if (nBTTagList != null && nBTTagList.tagCount() > 0) {
         int[][] valueArray = new int[nBTTagList.tagCount()][2];

         for (int value = 0; value < nBTTagList.tagCount(); value++) {
            NBTTagCompound nBTTagCompound = nBTTagList.getCompoundTagAt(value);
            short shortValue = nBTTagCompound.getShort("id");
            short shortValue2 = nBTTagCompound.getShort("lvl");
            valueArray[value][0] = shortValue;
            valueArray[value][1] = shortValue2;
         }

         return valueArray;
      } else {
         return EMPTY_INT2_ARRAY;
      }
   }

   public static boolean renderCustomEffect(RenderItem renderItem, ItemStack stack, IBakedModel iBakedModel) {
      if (enchantmentProperties == null) {
         return false;
      }

      if (stack == null) {
         return false;
      }

      int[][] valueArray = getEnchantmentIdLevels(stack);
      if (valueArray.length == 0) {
         return false;
      }

      HashSet set = null;
      boolean flag = false;
      TextureManager textureManager = OptiFineConfig.getTextureManager();

      for (int[] valueArray2 : valueArray) {
         int value = valueArray2[0];
         if (value >= 0 && value < enchantmentProperties.length) {
            CustomItemProperties[] customItemPropertiesArray = enchantmentProperties[value];
            if (customItemPropertiesArray != null) {
               for (CustomItemProperties customItemProperties : customItemPropertiesArray) {
                  if (set == null) {
                     set = new HashSet();
                  }

                  if (set.add(value) && matchesProperties(customItemProperties, stack, valueArray) && customItemProperties.textureLocation != null) {
                     textureManager.f(customItemProperties.textureLocation);
                     float floatValue = customItemProperties.getTextureWidth(textureManager);
                     if (!flag) {
                        flag = true;
                        GlStateManager.depthMask(false);
                        GlStateManager.depthFunc(514);
                        GlStateManager.disableLighting();
                        GlStateManager.matrixMode(5890);
                     }

                     Blender.setupBlend(customItemProperties.blend, 1.0F);
                     GlStateManager.pushMatrix();
                     GlStateManager.scale(floatValue / 2.0F, floatValue / 2.0F, floatValue / 2.0F);
                     float floatValue2 = customItemProperties.speed * (float)(Minecraft.getSystemTime() % 3000L) / 3000.0F / 8.0F;
                     GlStateManager.translate(floatValue2, 0.0F, 0.0F);
                     GlStateManager.rotate(customItemProperties.rotation, 0.0F, 0.0F, 1.0F);
                     renderItem.renderModel(iBakedModel, -1);
                     GlStateManager.popMatrix();
                  }
               }
            }
         }
      }

      if (flag) {
         GlStateManager.LH();
         GlStateManager.RH();
         GlStateManager.blendFunc(770, 771);
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.matrixMode(5888);
         GlStateManager.enableLighting();
         GlStateManager.depthFunc(515);
         GlStateManager.depthMask(true);
         textureManager.f(TextureMap.locationBlocksTexture);
      }

      return flag;
   }

   public static boolean renderCustomArmorEffect(
      EntityLivingBase entity, ItemStack stack, ModelBase modelBase, float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, float floatValue7
   ) {
      if (enchantmentProperties == null) {
         return false;
      }

      if (OptiFineConfig.axp() && Shaders.bhm) {
         return false;
      }

      if (stack == null) {
         return false;
      }

      int[][] valueArray = getEnchantmentIdLevels(stack);
      if (valueArray.length == 0) {
         return false;
      }

      HashSet set = null;
      boolean flag = false;
      TextureManager textureManager = OptiFineConfig.getTextureManager();

      for (int[] valueArray2 : valueArray) {
         int value = valueArray2[0];
         if (value >= 0 && value < enchantmentProperties.length) {
            CustomItemProperties[] customItemPropertiesArray = enchantmentProperties[value];
            if (customItemPropertiesArray != null) {
               for (CustomItemProperties customItemProperties : customItemPropertiesArray) {
                  if (set == null) {
                     set = new HashSet();
                  }

                  if (set.add(value) && matchesProperties(customItemProperties, stack, valueArray) && customItemProperties.textureLocation != null) {
                     textureManager.f(customItemProperties.textureLocation);
                     float floatValue8 = customItemProperties.getTextureWidth(textureManager);
                     if (!flag) {
                        flag = true;
                        if (OptiFineConfig.axp()) {
                           ShadersRender.renderEnchantedGlintBegin();
                        }

                        GlStateManager.RH();
                        GlStateManager.depthFunc(514);
                        GlStateManager.depthMask(false);
                     }

                     Blender.setupBlend(customItemProperties.blend, 1.0F);
                     GlStateManager.disableLighting();
                     GlStateManager.matrixMode(5890);
                     GlStateManager.loadIdentity();
                     GlStateManager.rotate(customItemProperties.rotation, 0.0F, 0.0F, 1.0F);
                     float floatValue9 = floatValue8 / 8.0F;
                     GlStateManager.scale(floatValue9, floatValue9 / 2.0F, floatValue9);
                     float floatValue10 = customItemProperties.speed * (float)(Minecraft.getSystemTime() % 3000L) / 3000.0F / 8.0F;
                     GlStateManager.translate(0.0F, floatValue10, 0.0F);
                     GlStateManager.matrixMode(5888);
                     modelBase.render(entity, floatValue, floatValue2, floatValue4, floatValue5, floatValue6, floatValue7);
                  }
               }
            }
         }
      }

      if (flag) {
         GlStateManager.LH();
         GlStateManager.RH();
         GlStateManager.blendFunc(770, 771);
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.matrixMode(5890);
         GlStateManager.loadIdentity();
         GlStateManager.matrixMode(5888);
         GlStateManager.enableLighting();
         GlStateManager.depthMask(true);
         GlStateManager.depthFunc(515);
         GlStateManager.RG();
         if (OptiFineConfig.axp()) {
            ShadersRender.renderEnchantedGlintEnd();
         }
      }

      return flag;
   }

   public static boolean isUseGlint() {
      return useGlint;
   }
}
