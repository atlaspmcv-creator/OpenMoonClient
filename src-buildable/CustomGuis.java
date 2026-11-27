import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiEnchantment;
import net.minecraft.client.gui.GuiHopper;
import net.minecraft.client.gui.GuiMerchant;
import net.minecraft.client.gui.GuiRepair;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiBeacon;
import net.minecraft.client.gui.inventory.GuiBrewingStand;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.gui.inventory.GuiCrafting;
import net.minecraft.client.gui.inventory.GuiDispenser;
import net.minecraft.client.gui.inventory.GuiFurnace;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.gui.inventory.GuiScreenHorseInventory;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;

public class CustomGuis {
   private static final Minecraft minecraft = OptiFineConfig.getMinecraft();
   private static PlayerControllerOF playerControllerOF = null;
   private static CustomGuiProperties[][] guiProperties = null;
   public static boolean isChristmas = isChristmas();

   public static ResourceLocation getTextureLocation(ResourceLocation location) {
      if (guiProperties == null) {
         return location;
      }

      GuiScreen guiScreen = minecraft.currentScreen;
      if (!(guiScreen instanceof GuiContainer)) {
         return location;
      }

      if (!location.getResourceDomain().equals("minecraft") || !location.getResourcePath().startsWith("textures/gui/")) {
         return location;
      }

      if (playerControllerOF == null) {
         return location;
      }

      WorldClient worldClient = minecraft.theWorld;
      if (worldClient == null) {
         return location;
      }

      if (guiScreen instanceof GuiContainerCreative) {
         return getTexturePos(CustomGuiProperties.ContainerType.CREATIVE, minecraft.thePlayer.getPosition(), worldClient, location, guiScreen);
      }

      if (guiScreen instanceof GuiInventory) {
         return getTexturePos(CustomGuiProperties.ContainerType.INVENTORY, minecraft.thePlayer.getPosition(), worldClient, location, guiScreen);
      }

      BlockPos pos = playerControllerOF.getLastClickBlockPos();
      if (pos != null) {
         if (guiScreen instanceof GuiRepair) {
            return getTexturePos(CustomGuiProperties.ContainerType.ANVIL, pos, worldClient, location, guiScreen);
         }

         if (guiScreen instanceof GuiBeacon) {
            return getTexturePos(CustomGuiProperties.ContainerType.BEACON, pos, worldClient, location, guiScreen);
         }

         if (guiScreen instanceof GuiBrewingStand) {
            return getTexturePos(CustomGuiProperties.ContainerType.BREWING_STAND, pos, worldClient, location, guiScreen);
         }

         if (guiScreen instanceof GuiChest) {
            return getTexturePos(CustomGuiProperties.ContainerType.CHEST, pos, worldClient, location, guiScreen);
         }

         if (guiScreen instanceof GuiCrafting) {
            return getTexturePos(CustomGuiProperties.ContainerType.CRAFTING, pos, worldClient, location, guiScreen);
         }

         if (guiScreen instanceof GuiDispenser) {
            return getTexturePos(CustomGuiProperties.ContainerType.DISPENSER, pos, worldClient, location, guiScreen);
         }

         if (guiScreen instanceof GuiEnchantment) {
            return getTexturePos(CustomGuiProperties.ContainerType.ENCHANTMENT, pos, worldClient, location, guiScreen);
         }

         if (guiScreen instanceof GuiFurnace) {
            return getTexturePos(CustomGuiProperties.ContainerType.FURNACE, pos, worldClient, location, guiScreen);
         }

         if (guiScreen instanceof GuiHopper) {
            return getTexturePos(CustomGuiProperties.ContainerType.HOPPER, pos, worldClient, location, guiScreen);
         }
      }

      Entity entity = playerControllerOF.getLastClickEntity();
      if (entity != null) {
         if (guiScreen instanceof GuiScreenHorseInventory) {
            return getTextureEntity(CustomGuiProperties.ContainerType.HORSE, entity, worldClient, location);
         }

         if (guiScreen instanceof GuiMerchant) {
            return getTextureEntity(CustomGuiProperties.ContainerType.VILLAGER, entity, worldClient, location);
         }
      }

      return location;
   }

   private static ResourceLocation getTexturePos(CustomGuiProperties.ContainerType containerType, BlockPos pos, IBlockAccess iBlockAccess, ResourceLocation location, GuiScreen guiScreen) {
      CustomGuiProperties[] customGuiPropertiesArray = guiProperties[containerType.ordinal()];
      if (customGuiPropertiesArray != null) {
         for (CustomGuiProperties customGuiProperties : customGuiPropertiesArray) {
            if (customGuiProperties.matchesPos(containerType, pos, iBlockAccess, guiScreen)) {
               return customGuiProperties.getTextureLocation(location);
            }
         }
      }

      return location;
   }

   private static ResourceLocation getTextureEntity(CustomGuiProperties.ContainerType containerType, Entity entity, IBlockAccess iBlockAccess, ResourceLocation location) {
      CustomGuiProperties[] customGuiPropertiesArray = guiProperties[containerType.ordinal()];
      if (customGuiPropertiesArray != null) {
         for (CustomGuiProperties customGuiProperties : customGuiPropertiesArray) {
            if (customGuiProperties.matchesEntity(containerType, entity, iBlockAccess)) {
               return customGuiProperties.getTextureLocation(location);
            }
         }
      }

      return location;
   }

   public static void update() {
      guiProperties = null;
      if (OptiFineConfig.isCustomGuis()) {
         ArrayList list = new ArrayList();
         IResourcePack[] iResourcePackArray = OptiFineConfig.awy();

         for (int value = iResourcePackArray.length - 1; value >= 0; value--) {
            IResourcePack iResourcePack = iResourcePackArray[value];
            update(iResourcePack, list);
         }

         guiProperties = propertyListToArray(list);
      }
   }

   private static CustomGuiProperties[][] propertyListToArray(List<List<CustomGuiProperties>> list) {
      if (list.isEmpty()) {
         return null;
      }

      CustomGuiProperties[][] customGuiPropertiesArray = new CustomGuiProperties[CustomGuiProperties.ContainerType.VALUES.length][];

      for (int value = 0; value < customGuiPropertiesArray.length; value++) {
         if (list.size() > value) {
            List list2 = (List)list.get(value);
            if (list2 != null) {
               CustomGuiProperties[] customGuiPropertiesArray2 = (CustomGuiProperties[])list2.toArray(new CustomGuiProperties[0]);
               customGuiPropertiesArray[value] = customGuiPropertiesArray2;
            }
         }
      }

      return customGuiPropertiesArray;
   }

   private static void update(IResourcePack iResourcePack, List<List<CustomGuiProperties>> list) {
      String[] textArray = ResUtils.collectFiles(iResourcePack, "optifine/gui/container/", ".properties", null);
      Arrays.sort(textArray);

      for (String text : textArray) {
         OptiFineConfig.dbg("CustomGuis: " + text);

         try {
            ResourceLocation location = new ResourceLocation(text);
            InputStream inputStream = iResourcePack.getInputStream(location);
            if (inputStream == null) {
               OptiFineConfig.warn("CustomGuis file not found: " + text);
            } else {
               PropertiesOrdered propertiesOrdered = new PropertiesOrdered();
               propertiesOrdered.load(inputStream);
               inputStream.close();
               CustomGuiProperties customGuiProperties = new CustomGuiProperties(propertiesOrdered, text);
               if (customGuiProperties.isValid(text)) {
                  addGuiProperties(customGuiProperties, list);
               }
            }
         } catch (FileNotFoundException fileNotFoundException) {
            OptiFineConfig.warn("CustomGuis file not found: " + text);
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }
   }

   private static void addGuiProperties(CustomGuiProperties customGuiProperties, List<List<CustomGuiProperties>> list) {
      if (customGuiProperties.getContainer() == null) {
         warn("Invalid container: " + customGuiProperties.getContainer());
      } else {
         int value = customGuiProperties.getContainer().ordinal();

         while (list.size() <= value) {
            list.add(null);
         }

         List list2 = (List)list.get(value);
         if (list2 == null) {
            list2 = new ArrayList();
            list.set(value, list2);
         }

         list2.add(customGuiProperties);
      }
   }

   public static PlayerControllerOF getPlayerControllerOF() {
      return playerControllerOF;
   }

   public static void setPlayerControllerOF(PlayerControllerOF playerControllerOF2) {
      playerControllerOF = playerControllerOF2;
   }

   private static boolean isChristmas() {
      Calendar calendar = Calendar.getInstance();
      return calendar.get(2) + 1 == 12 && calendar.get(5) >= 24 && calendar.get(5) <= 26;
   }

   private static void warn(String text) {
      OptiFineConfig.warn("[CustomGuis] " + text);
   }
}
