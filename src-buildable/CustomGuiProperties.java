import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import net.minecraft.client.gui.GuiEnchantment;
import net.minecraft.client.gui.GuiHopper;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiBeacon;
import net.minecraft.client.gui.inventory.GuiBrewingStand;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.gui.inventory.GuiDispenser;
import net.minecraft.client.gui.inventory.GuiFurnace;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityBeacon;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.tileentity.TileEntityDropper;
import net.minecraft.tileentity.TileEntityEnderChest;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.IWorldNameable;
import net.minecraft.world.biome.BiomeGenBase;

public class CustomGuiProperties {
   private String fileName = null;
   private String basePath = null;
   private CustomGuiProperties.ContainerType container = null;
   private Map<ResourceLocation, ResourceLocation> textureLocations = null;
   private NbtTagValue nbtName = null;
   private BiomeGenBase[] biomes = null;
   private RangeListInt heights = null;
   private Boolean large = null;
   private Boolean trapped = null;
   private Boolean christmas = null;
   private Boolean ender = null;
   private RangeListInt levels = null;
   private VillagerProfession[] professions = null;
   private CustomGuiProperties.ContainerVariant[] variants = null;
   private EnumDyeColor[] colors = null;
   private static final CustomGuiProperties.ContainerVariant[] VARIANTS_HORSE = new CustomGuiProperties.ContainerVariant[]{CustomGuiProperties.ContainerVariant.HORSE, CustomGuiProperties.ContainerVariant.DONKEY, CustomGuiProperties.ContainerVariant.MULE, CustomGuiProperties.ContainerVariant.LLAMA};
   private static final CustomGuiProperties.ContainerVariant[] VARIANTS_DISPENSER = new CustomGuiProperties.ContainerVariant[]{CustomGuiProperties.ContainerVariant.DISPENSER, CustomGuiProperties.ContainerVariant.DROPPER};
   private static final CustomGuiProperties.ContainerVariant[] VARIANTS_INVALID = new CustomGuiProperties.ContainerVariant[0];
   private static final EnumDyeColor[] COLORS_INVALID = new EnumDyeColor[0];
   private static final ResourceLocation ANVIL_GUI_TEXTURE = new ResourceLocation("textures/gui/container/anvil.png");
   private static final ResourceLocation BEACON_GUI_TEXTURE = new ResourceLocation("textures/gui/container/beacon.png");
   private static final ResourceLocation BREWING_STAND_GUI_TEXTURE = new ResourceLocation("textures/gui/container/brewing_stand.png");
   private static final ResourceLocation CHEST_GUI_TEXTURE = new ResourceLocation("textures/gui/container/generic_54.png");
   private static final ResourceLocation CRAFTING_TABLE_GUI_TEXTURE = new ResourceLocation("textures/gui/container/crafting_table.png");
   private static final ResourceLocation HORSE_GUI_TEXTURE = new ResourceLocation("textures/gui/container/horse.png");
   private static final ResourceLocation DISPENSER_GUI_TEXTURE = new ResourceLocation("textures/gui/container/dispenser.png");
   private static final ResourceLocation ENCHANTMENT_TABLE_GUI_TEXTURE = new ResourceLocation("textures/gui/container/enchanting_table.png");
   private static final ResourceLocation FURNACE_GUI_TEXTURE = new ResourceLocation("textures/gui/container/furnace.png");
   private static final ResourceLocation HOPPER_GUI_TEXTURE = new ResourceLocation("textures/gui/container/hopper.png");
   private static final ResourceLocation INVENTORY_GUI_TEXTURE = new ResourceLocation("textures/gui/container/inventory.png");
   private static final ResourceLocation SHULKER_BOX_GUI_TEXTURE = new ResourceLocation("textures/gui/container/shulker_box.png");
   private static final ResourceLocation VILLAGER_GUI_TEXTURE = new ResourceLocation("textures/gui/container/villager.png");

   public CustomGuiProperties(Properties properties, String text) {
      ConnectedParser connectedParser = new ConnectedParser("CustomGuis");
      this.fileName = connectedParser.parseName(text);
      this.basePath = connectedParser.parseBasePath(text);
      this.container = (CustomGuiProperties.ContainerType)connectedParser.parseEnum(properties.getProperty("container"), CustomGuiProperties.ContainerType.values(), "container");
      this.textureLocations = parseTextureLocations(properties, "texture", this.container, "textures/gui/", this.basePath);
      this.nbtName = connectedParser.parseNbtTagValue("name", properties.getProperty("name"));
      this.biomes = connectedParser.parseBiomes(properties.getProperty("biomes"));
      this.heights = connectedParser.parseRangeListInt(properties.getProperty("heights"));
      this.large = connectedParser.parseBooleanObject(properties.getProperty("large"));
      this.trapped = connectedParser.parseBooleanObject(properties.getProperty("trapped"));
      this.christmas = connectedParser.parseBooleanObject(properties.getProperty("christmas"));
      this.ender = connectedParser.parseBooleanObject(properties.getProperty("ender"));
      this.levels = connectedParser.parseRangeListInt(properties.getProperty("levels"));
      this.professions = connectedParser.parseProfessions(properties.getProperty("professions"));
      CustomGuiProperties.ContainerVariant[] containerVariantArray = getContainerVariants(this.container);
      this.variants = (CustomGuiProperties.ContainerVariant[])connectedParser.parseEnums(properties.getProperty("variants"), containerVariantArray, "variants", VARIANTS_INVALID);
      this.colors = parseEnumDyeColors(properties.getProperty("colors"));
   }

   private static CustomGuiProperties.ContainerVariant[] getContainerVariants(CustomGuiProperties.ContainerType containerType) {
      return containerType == CustomGuiProperties.ContainerType.HORSE ? VARIANTS_HORSE : (containerType == CustomGuiProperties.ContainerType.DISPENSER ? VARIANTS_DISPENSER : new CustomGuiProperties.ContainerVariant[0]);
   }

   private static EnumDyeColor[] parseEnumDyeColors(String text) {
      if (text == null) {
         return null;
      }

      text = text.toLowerCase();
      String[] textArray = OptiFineConfig.z(text, " ");
      EnumDyeColor[] enumDyeColorArray = new EnumDyeColor[textArray.length];

      for (int value = 0; value < textArray.length; value++) {
         String text2 = textArray[value];
         EnumDyeColor enumDyeColor = parseEnumDyeColor(text2);
         if (enumDyeColor == null) {
            warn("Invalid color: " + text2);
            return COLORS_INVALID;
         }

         enumDyeColorArray[value] = enumDyeColor;
      }

      return enumDyeColorArray;
   }

   private static EnumDyeColor parseEnumDyeColor(String text) {
      if (text != null) {
         EnumDyeColor[] enumDyeColorArray = EnumDyeColor.values();

         for (EnumDyeColor enumDyeColor : enumDyeColorArray) {
            if (enumDyeColor.getName().equals(text)) {
               return enumDyeColor;
            }

            if (enumDyeColor.getUnlocalizedName().equals(text)) {
               return enumDyeColor;
            }
         }
      }

      return null;
   }

   private static ResourceLocation parseTextureLocation(String text, String text2) {
      if (text == null) {
         return null;
      }

      text = text.trim();
      String text3 = TextureUtils.fixResourcePath(text, text2);
      if (!text3.endsWith(".png")) {
         text3 = text3 + ".png";
      }

      return new ResourceLocation(text2 + "/" + text3);
   }

   private static Map<ResourceLocation, ResourceLocation> parseTextureLocations(Properties properties, String text, CustomGuiProperties.ContainerType containerType, String text2, String text3) {
      HashMap map = new HashMap();
      String text4 = properties.getProperty(text);
      if (text4 != null) {
         ResourceLocation location = getGuiTextureLocation(containerType);
         ResourceLocation location2 = parseTextureLocation(text4, text3);
         if (location != null && location2 != null) {
            map.put(location, location2);
         }
      }

      String text5 = text + ".";

      for (String text6 : (Iterable<String>)(Iterable)properties.keySet()) {
         if (text6.startsWith(text5)) {
            String text7 = text6.substring(text5.length());
            text7 = text7.replace('\\', '/');
            text7 = StrUtils.removePrefixSuffix(text7, "/", ".png");
            String text8 = text2 + text7 + ".png";
            String text9 = properties.getProperty(text6);
            ResourceLocation location3 = new ResourceLocation(text8);
            ResourceLocation location4 = parseTextureLocation(text9, text3);
            map.put(location3, location4);
         }
      }

      return map;
   }

   private static ResourceLocation getGuiTextureLocation(CustomGuiProperties.ContainerType containerType) {
      if (containerType == null) {
         return null;
      }

      switch (containerType) {
         case ANVIL:
            return ANVIL_GUI_TEXTURE;
         case BEACON:
            return BEACON_GUI_TEXTURE;
         case BREWING_STAND:
            return BREWING_STAND_GUI_TEXTURE;
         case CHEST:
            return CHEST_GUI_TEXTURE;
         case CRAFTING:
            return CRAFTING_TABLE_GUI_TEXTURE;
         case DISPENSER:
            return DISPENSER_GUI_TEXTURE;
         case ENCHANTMENT:
            return ENCHANTMENT_TABLE_GUI_TEXTURE;
         case FURNACE:
            return FURNACE_GUI_TEXTURE;
         case HOPPER:
            return HOPPER_GUI_TEXTURE;
         case HORSE:
            return HORSE_GUI_TEXTURE;
         case VILLAGER:
            return VILLAGER_GUI_TEXTURE;
         case SHULKER_BOX:
            return SHULKER_BOX_GUI_TEXTURE;
         case CREATIVE:
         default:
            return null;
         case INVENTORY:
            return INVENTORY_GUI_TEXTURE;
      }
   }

   public boolean isValid(String text) {
      if (this.fileName == null || this.fileName.length() <= 0) {
         warn("No name found: " + text);
         return false;
      } else if (this.basePath == null) {
         warn("No base path found: " + text);
         return false;
      } else if (this.container == null) {
         warn("No container found: " + text);
         return false;
      } else if (this.textureLocations.isEmpty()) {
         warn("No texture found: " + text);
         return false;
      } else if (this.professions == ConnectedParser.PROFESSIONS_INVALID) {
         warn("Invalid professions or careers: " + text);
         return false;
      } else if (this.variants == VARIANTS_INVALID) {
         warn("Invalid variants: " + text);
         return false;
      } else if (this.colors == COLORS_INVALID) {
         warn("Invalid colors: " + text);
         return false;
      } else {
         return true;
      }
   }

   private static void warn(String text) {
      OptiFineConfig.warn("[CustomGuis] " + text);
   }

   private boolean matchesGeneral(CustomGuiProperties.ContainerType containerType, BlockPos pos, IBlockAccess iBlockAccess) {
      if (this.container != containerType) {
         return false;
      }

      if (this.biomes != null) {
         BiomeGenBase biomeGenBase = iBlockAccess.getBiomeGenForCoords(pos);
         if (!Matches.biome(biomeGenBase, this.biomes)) {
            return false;
         }
      }

      return this.heights == null || this.heights.isInRange(pos.getY());
   }

   public boolean matchesPos(CustomGuiProperties.ContainerType containerType, BlockPos pos, IBlockAccess iBlockAccess, GuiScreen guiScreen) {
      if (!this.matchesGeneral(containerType, pos, iBlockAccess)) {
         return false;
      }

      if (this.nbtName != null) {
         String text = getScreenName(guiScreen);
         if (!this.nbtName.matchesValue(text)) {
            return false;
         }
      }

      switch (containerType) {
         case BEACON:
            return this.matchesBeacon(pos, iBlockAccess);
         case BREWING_STAND:
         case CRAFTING:
         default:
            return true;
         case CHEST:
            return this.matchesChest(pos, iBlockAccess);
         case DISPENSER:
            return this.matchesDispenser(pos, iBlockAccess);
      }
   }

   public static String getScreenName(GuiScreen guiScreen) {
      IWorldNameable iWorldNameable = getWorldNameable(guiScreen);
      return iWorldNameable == null ? null : iWorldNameable.getDisplayName().azV();
   }

   private static IWorldNameable getWorldNameable(GuiScreen guiScreen) {
      return guiScreen instanceof GuiBeacon
         ? ((GuiBeacon)guiScreen).tileBeacon
         : (
            guiScreen instanceof GuiBrewingStand
               ? ((GuiBrewingStand)guiScreen).tileBrewingStand
               : (
                  guiScreen instanceof GuiChest
                     ? ((GuiChest)guiScreen).lowerChestInventory
                     : (
                        guiScreen instanceof GuiDispenser
                           ? ((GuiDispenser)guiScreen).dispenserInventory
                           : (
                              guiScreen instanceof GuiEnchantment
                                 ? ((GuiEnchantment)guiScreen).field_175380_I
                                 : (
                                    guiScreen instanceof GuiFurnace
                                       ? ((GuiFurnace)guiScreen).tileFurnace
                                       : (guiScreen instanceof GuiHopper ? ((GuiHopper)guiScreen).hopperInventory : null)
                                 )
                           )
                     )
               )
         );
   }

   private boolean matchesBeacon(BlockPos pos, IBlockAccess iBlockAccess) {
      if (iBlockAccess.getTileEntity(pos) instanceof TileEntityBeacon tileEntityBeacon) {
         if (this.levels != null) {
            NBTTagCompound nBTTagCompound = new NBTTagCompound();
            tileEntityBeacon.b(nBTTagCompound);
            int value = nBTTagCompound.getInteger("Levels");
            return this.levels.isInRange(value);
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   private boolean matchesChest(BlockPos pos, IBlockAccess iBlockAccess) {
      TileEntity tileEntity = iBlockAccess.getTileEntity(pos);
      if (tileEntity instanceof TileEntityChest tileEntityChest) {
         return this.matchesChestTileEntity(tileEntityChest, pos, iBlockAccess);
      } else {
         return tileEntity instanceof TileEntityEnderChest tileEntityEnderChest ? this.matchesEnderChest(tileEntityEnderChest, pos, iBlockAccess) : false;
      }
   }

   private boolean matchesChestTileEntity(TileEntityChest tileEntityChest, BlockPos pos, IBlockAccess iBlockAccess) {
      boolean flag = tileEntityChest.adjacentChestXNeg != null || tileEntityChest.adjacentChestXPos != null || tileEntityChest.adjacentChestZNeg != null || tileEntityChest.adjacentChestZPos != null;
      boolean flag2 = tileEntityChest.getChestType() == 1;
      boolean flag3 = CustomGuis.isChristmas;
      boolean flag4 = false;
      return this.matchesChest(flag, flag2, flag3, flag4);
   }

   private boolean matchesEnderChest(TileEntityEnderChest tileEntityEnderChest, BlockPos pos, IBlockAccess iBlockAccess) {
      return this.matchesChest(false, false, false, true);
   }

   private boolean matchesChest(boolean flag, boolean flag2, boolean flag3, boolean flag4) {
      return (this.large == null || this.large == flag)
         && (this.trapped == null || this.trapped == flag2)
         && (this.christmas == null || this.christmas == flag3)
         && (this.ender == null || this.ender == flag4);
   }

   private boolean matchesDispenser(BlockPos pos, IBlockAccess iBlockAccess) {
      if (iBlockAccess.getTileEntity(pos) instanceof TileEntityDispenser tileEntityDispenser) {
         if (this.variants != null) {
            CustomGuiProperties.ContainerVariant containerVariant = this.getDispenserVariant(tileEntityDispenser);
            return OptiFineConfig.equalsOne(containerVariant, this.variants);
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   private CustomGuiProperties.ContainerVariant getDispenserVariant(TileEntityDispenser tileEntityDispenser) {
      return tileEntityDispenser instanceof TileEntityDropper ? CustomGuiProperties.ContainerVariant.DROPPER : CustomGuiProperties.ContainerVariant.DISPENSER;
   }

   public boolean matchesEntity(CustomGuiProperties.ContainerType containerType, Entity entity, IBlockAccess iBlockAccess) {
      if (!this.matchesGeneral(containerType, entity.getPosition(), iBlockAccess)) {
         return false;
      }

      if (this.nbtName != null) {
         String text = entity.getName();
         if (!this.nbtName.matchesValue(text)) {
            return false;
         }
      }

      switch (containerType) {
         case HORSE:
            return this.matchesHorse(entity, iBlockAccess);
         case VILLAGER:
            return this.matchesVillager(entity, iBlockAccess);
         default:
            return true;
      }
   }

   private boolean matchesVillager(Entity entity, IBlockAccess iBlockAccess) {
      if (!(entity instanceof EntityVillager entityVillager)) {
         return false;
      } else {
         if (this.professions == null) {
            return true;
         }

         int value = entityVillager.getProfession();
         int value2 = ((EntityVillager)entity).careerId;
         if (value2 < 0) {
            return false;
         }

         boolean flag = false;

         for (VillagerProfession villagerProfession : this.professions) {
            if (villagerProfession.matches(value, value2)) {
               flag = true;
               break;
            }
         }

         return flag;
      }
   }

   private boolean matchesHorse(Entity entity, IBlockAccess iBlockAccess) {
      if (entity instanceof EntityHorse entityHorse) {
         if (this.variants != null) {
            CustomGuiProperties.ContainerVariant containerVariant = this.getHorseVariant(entityHorse);
            return OptiFineConfig.equalsOne(containerVariant, this.variants);
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   private CustomGuiProperties.ContainerVariant getHorseVariant(EntityHorse entityHorse) {
      int value = entityHorse.getHorseType();
      switch (value) {
         case 0:
            return CustomGuiProperties.ContainerVariant.HORSE;
         case 1:
            return CustomGuiProperties.ContainerVariant.DONKEY;
         case 2:
            return CustomGuiProperties.ContainerVariant.MULE;
         default:
            return null;
      }
   }

   public CustomGuiProperties.ContainerType getContainer() {
      return this.container;
   }

   public ResourceLocation getTextureLocation(ResourceLocation location) {
      ResourceLocation location2 = this.textureLocations.get(location);
      return location2 == null ? location : location2;
   }

   @Override
   public String toString() {
      return "name: " + this.fileName + ", container: " + this.container + ", textures: " + this.textureLocations;
   }

   public enum ContainerType {
      ANVIL,
      BEACON,
      BREWING_STAND,
      CHEST,
      CRAFTING,
      DISPENSER,
      ENCHANTMENT,
      FURNACE,
      HOPPER,
      HORSE,
      VILLAGER,
      SHULKER_BOX,
      CREATIVE,
      INVENTORY;

      public static final CustomGuiProperties.ContainerType[] VALUES = values();
   }

   private enum ContainerVariant {
      HORSE,
      DONKEY,
      MULE,
      LLAMA,
      DISPENSER,
      DROPPER;
   }
}
