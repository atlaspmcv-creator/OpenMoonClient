import com.google.common.collect.Multimap;
import com.moon.events.subscription.Subscribe;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAnvil;
import net.minecraft.block.BlockBasePressurePlate;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockButton;
import net.minecraft.block.BlockCactus;
import net.minecraft.block.BlockCarpet;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockEndPortal;
import net.minecraft.block.BlockEndPortalFrame;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockJukebox;
import net.minecraft.block.BlockLadder;
import net.minecraft.block.BlockLever;
import net.minecraft.block.BlockNote;
import net.minecraft.block.BlockPane;
import net.minecraft.block.BlockPumpkin;
import net.minecraft.block.BlockRailBase;
import net.minecraft.block.BlockRedstoneDiode;
import net.minecraft.block.BlockRedstoneWire;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockSlime;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.BlockTNT;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.block.BlockTripWire;
import net.minecraft.block.BlockTripWireHook;
import net.minecraft.block.BlockVine;
import net.minecraft.block.BlockWall;
import net.minecraft.block.BlockWeb;
import net.minecraft.block.BlockWorkbench;
import net.minecraft.block.material.Material;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.resources.I18n;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemBucket;
import net.minecraft.item.ItemEgg;
import net.minecraft.item.ItemEnderPearl;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemSnowball;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.network.play.client.C0EPacketClickWindow;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.WorldSettings;

/**
 * ChestStealer ported from Adapt Advanced.
 *
 * <p>LEGACY clicks one slot every min-delay..max-delay ticks. INSTANT keeps a client-side copy of NoCheatPlus'
 * FastClick sliding window and issues as many shift-clicks per tick as that window still allows, which empties a
 * fresh chest in a burst and then throttles to NCP's sustained click rate.</p>
 */
public class ChestStealer extends Module {
   /** The sliding-window limits NCP FastClick enforces, at ncp-speed 100. ncp-speed scales these down for more margin. */
   private static final long NCP_SHORT_MS = 250L;
   private static final long NCP_FULL_MS = 1000L;
   private static final int NCP_SHORT_BASE = 5;
   private static final int NCP_FULL_BASE = 15;
   /** Hard safety cap on clicks issued in a single tick (a double chest is 54 slots). */
   private static final int MAX_CLICKS_PER_TICK = 54;
   /** Potion ids that make a potion worth keeping: speed, haste, strength, heal, jump, regen, resistance, fire res,
    *  water breathing, health boost, absorption. */
   private static final int[] BENEFICIAL_POTION_IDS = new int[]{1, 3, 5, 6, 8, 10, 11, 12, 14, 21, 22};

   private int stealDelayTicks;
   private int openDelayTicks;
   private boolean chestOpen;
   private boolean inventoryFullWarningShown;
   /** Timestamps (ms) of recent INSTANT shift-clicks, pruned to NCP_FULL_MS: our copy of FastClick's window. */
   private final ArrayDeque<Long> clickTimes = new ArrayDeque<Long>();

   @SuppressWarnings("unchecked")
   public final EnumSetting<Mode> mode = EnumSetting.builder("mode", Mode.class)
      .defaultValue("Mode", Mode.INSTANT)
      .tooltip("Legacy: one shift-click every min/max delay. Instant: NCP FastClick-paced burst stealing")
      .build();
   /** INSTANT: how close to NCP's FastClick rate limit to push. 100 = right at the limit (fastest). */
   public final IntegerSetting ncpSpeed = IntegerSetting.builder("ncp-speed")
      .range("NCP speed", 80, 1, 100, 1)
      .visibility(() -> this.mode.getValue() == Mode.INSTANT)
      .tooltip("Percentage of NCP's FastClick limits to use. Lower is safer")
      .build();
   public final IntegerSetting minDelay = IntegerSetting.builder("min-delay")
      .range("Min delay", 1, 0, 20, 1)
      .visibility(() -> this.mode.getValue() == Mode.LEGACY)
      .onChange((integerValue, integerValue2) -> {
         if (integerValue2 > this.maxDelay.getValue()) {
            this.maxDelay.setValue(integerValue2);
         }
      })
      .build();
   public final IntegerSetting maxDelay = IntegerSetting.builder("max-delay")
      .range("Max delay", 2, 0, 20, 1)
      .visibility(() -> this.mode.getValue() == Mode.LEGACY)
      .onChange((integerValue, integerValue2) -> {
         if (integerValue2 < this.minDelay.getValue()) {
            this.minDelay.setValue(integerValue2);
         }
      })
      .build();
   public final IntegerSetting openDelay = IntegerSetting.builder("open-delay")
      .range("Open delay", 1, 0, 20, 1)
      .tooltip("Ticks to wait after a chest opens before stealing")
      .build();
   public final BooleanSetting autoClose = BooleanSetting.builder("auto-close")
      .defaultValue("Auto close", false)
      .tooltip("Closes the chest once there is nothing left worth taking")
      .build();
   public final BooleanSetting nameCheck = BooleanSetting.builder("name-check")
      .defaultValue("Name check", true)
      .tooltip("Only steal from chests with the default Chest / Large Chest title")
      .build();
   public final BooleanSetting skipTrash = BooleanSetting.builder("skip-trash")
      .defaultValue("Skip trash", true)
      .tooltip("Skip junk items and take gear upgrades first")
      .build();
   public final BooleanSetting ignoreCustomNames = BooleanSetting.builder("ignore-custom-names")
      .defaultValue("Ignore custom names", true)
      .tooltip("Never treat a renamed item as trash")
      .visibility(this.skipTrash::getValue)
      .build();

   public ChestStealer(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Override
   public void onEnable() {
      this.clickTimes.clear();
      this.chestOpen = false;
      this.stealDelayTicks = 0;
      this.openDelayTicks = 0;
      this.inventoryFullWarningShown = false;
   }

   @Override
   public void onDisable() {
      this.clickTimes.clear();
      this.chestOpen = false;
   }

   private boolean isInstant() {
      return this.mode.getValue() == Mode.INSTANT;
   }

   private boolean isSupportedGameMode() {
      if (minecraft.playerController == null) {
         return false;
      }

      WorldSettings.GameType gameType = minecraft.playerController.getCurrentGameType();
      return gameType == WorldSettings.GameType.SURVIVAL || gameType == WorldSettings.GameType.ADVENTURE;
   }

   private void shiftClickSlot(int value, int value2) {
      minecraft.playerController.windowClick(value, value2, 0, 1, minecraft.thePlayer);
   }

   // --- NCP FastClick rate gate (INSTANT mode) ---------------------------------------------------------------

   private void pruneClicks(long longValue) {
      while (!this.clickTimes.isEmpty() && longValue - this.clickTimes.peekFirst() > NCP_FULL_MS) {
         this.clickTimes.pollFirst();
      }
   }

   /** True while another shift-click right now would still sit under both of NCP FastClick's windowed limits. */
   private boolean ncpAllows(long longValue) {
      this.pruneClicks(longValue);
      int value = this.ncpSpeed.getValue();
      int value2 = Math.max(2, Math.round(NCP_SHORT_BASE * value / 100.0F));
      int value3 = Math.max(3, Math.round(NCP_FULL_BASE * value / 100.0F));
      int value4 = 0;

      for (long longValue2 : this.clickTimes) {
         if (longValue - longValue2 <= NCP_SHORT_MS) {
            value4++;
         }
      }

      return this.clickTimes.size() < value3 && value4 < value2;
   }

   private void ncpRecord(long longValue) {
      this.clickTimes.addLast(longValue);
   }

   // --- Stealing ----------------------------------------------------------------------------------------------

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() != TickEvent.a.PRE || minecraft.thePlayer == null) {
         return;
      }

      if (this.stealDelayTicks > 0) {
         this.stealDelayTicks--;
      }

      if (this.openDelayTicks > 0) {
         this.openDelayTicks--;
      }

      if (!(minecraft.currentScreen instanceof GuiChest)) {
         this.chestOpen = false;
         return;
      }

      GuiChest guiChest = (GuiChest)minecraft.currentScreen;
      Container container = guiChest.inventorySlots;
      if (!(container instanceof ContainerChest)) {
         this.chestOpen = false;
         return;
      }

      if (!this.chestOpen) {
         this.chestOpen = true;
         this.inventoryFullWarningShown = false;
         this.openDelayTicks = this.openDelay.getValue() + 1;
         this.clickTimes.clear();
      }

      if (this.openDelayTicks > 0 || !this.isSupportedGameMode()) {
         return;
      }

      if (!this.isInstant() && this.stealDelayTicks > 0) {
         return;
      }

      IInventory iInventory = ((ContainerChest)container).getLowerChestInventory();
      if (this.nameCheck.getValue()) {
         String text = iInventory.getDisplayName().azV();
         if (!text.isEmpty()
            && !text.equals(I18n.format("container.chest", new Object[0]))
            && !text.equals(I18n.format("container.chestDouble", new Object[0]))) {
            return;
         }
      }

      if (minecraft.thePlayer.inventory.getFirstEmptyStack() == -1) {
         if (!this.inventoryFullWarningShown) {
            if (MoonClient.getInstance().getNotifications() != null) {
               MoonClient.getInstance()
                  .getNotifications()
                  .add(
                     Notification.builder()
                        .title("Chest Stealer")
                        .message("Your inventory is full!")
                        .type(NotificationType.ERROR)
                        .duration(3000L)
                        .build()
                  );
            }
            this.inventoryFullWarningShown = true;
         }

         if (this.autoClose.getValue()) {
            minecraft.thePlayer.closeScreen();
         }
         return;
      }

      if (this.isInstant()) {
         long longValue = System.currentTimeMillis();
         boolean flag = true;
         int value = 0;

         while (value++ < MAX_CLICKS_PER_TICK && this.ncpAllows(longValue) && (flag = this.stealStep(container, iInventory))) {
            this.ncpRecord(longValue);
         }

         if (!flag && this.autoClose.getValue()) {
            minecraft.thePlayer.closeScreen();
         }
         return;
      }

      if (!this.stealStep(container, iInventory) && this.autoClose.getValue()) {
         minecraft.thePlayer.closeScreen();
      }
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (packetEvent.isOutgoing() && packetEvent.getPacket() instanceof C0EPacketClickWindow) {
         this.stealDelayTicks = MathUtil.randomInt(this.minDelay.getValue() + 1, this.maxDelay.getValue() + 1);
      }
   }

   /**
    * One steal action: shift-clicks a single slot out of the chest (the best gear upgrade first when skip-trash is on,
    * otherwise the next non-trash slot). Returns true if it clicked, false when the chest has nothing left worth taking.
    */
   private boolean stealStep(Container container, IInventory iInventory) {
      if (this.skipTrash.getValue() && this.stealBestUpgrade(container, iInventory)) {
         return true;
      }

      for (int value = 0; value < iInventory.getSizeInventory(); value++) {
         Slot slot = container.getSlot(value);
         if (!slot.getHasStack()) {
            continue;
         }

         ItemStack stack = slot.getStack();
         if (this.skipTrash.getValue() && this.isDiscardableItem(stack)) {
            continue;
         }

         this.shiftClickSlot(container.windowId, value);
         return true;
      }

      return false;
   }

   private boolean stealBestUpgrade(Container container, IInventory iInventory) {
      int value = -1;
      double doubleValue = 0.0;
      int[] valueArray = new int[]{-1, -1, -1, -1};
      double[] doubleValueArray = new double[]{0.0, 0.0, 0.0, 0.0};
      int value2 = -1;
      float floatValue = 1.0F;
      int value3 = -1;
      float floatValue2 = 1.0F;
      int value4 = -1;
      float floatValue3 = 1.0F;

      for (int value5 = 0; value5 < iInventory.getSizeInventory(); value5++) {
         Slot slot = container.getSlot(value5);
         if (!slot.getHasStack()) {
            continue;
         }

         ItemStack stack = slot.getStack();
         Item item = stack.getItem();
         if (item instanceof ItemSword) {
            double doubleValue2 = weaponScore(stack);
            if (value != -1 && !(doubleValue2 > doubleValue)) {
               continue;
            }

            value = value5;
            doubleValue = doubleValue2;
         } else if (item instanceof ItemArmor) {
            int value6 = ((ItemArmor)item).armorType;
            double doubleValue3 = armorScore(stack);
            if (valueArray[value6] != -1 && !(doubleValue3 > doubleValueArray[value6])) {
               continue;
            }

            valueArray[value6] = value5;
            doubleValueArray[value6] = doubleValue3;
         } else if (item instanceof ItemPickaxe) {
            float floatValue4 = toolEfficiencyScore(stack);
            if (value2 != -1 && !(floatValue4 > floatValue)) {
               continue;
            }

            value2 = value5;
            floatValue = floatValue4;
         } else if (item instanceof ItemSpade) {
            float floatValue5 = toolEfficiencyScore(stack);
            if (value3 != -1 && !(floatValue5 > floatValue2)) {
               continue;
            }

            value3 = value5;
            floatValue2 = floatValue5;
         } else if (item instanceof ItemAxe) {
            float floatValue6 = toolEfficiencyScore(stack);
            if (value4 != -1 && !(floatValue6 > floatValue3)) {
               continue;
            }

            value4 = value5;
            floatValue3 = floatValue6;
         }
      }

      int value7 = findBestWeaponSlot(0, true);
      double doubleValue4 = value7 != -1 ? weaponScore(minecraft.thePlayer.inventory.getStackInSlot(value7)) : 0.0;
      if (value != -1 && doubleValue > doubleValue4) {
         this.shiftClickSlot(container.windowId, value);
         return true;
      }

      for (int value8 = 0; value8 < 4; value8++) {
         int value9 = findBestArmorSlot(value8, true);
         double doubleValue5 = value9 != -1 ? armorScore(minecraft.thePlayer.inventory.getStackInSlot(value9)) : 0.0;
         if (valueArray[value8] != -1 && doubleValueArray[value8] > doubleValue5) {
            this.shiftClickSlot(container.windowId, valueArray[value8]);
            return true;
         }
      }

      if (isBetterTool("pickaxe", value2, floatValue)) {
         this.shiftClickSlot(container.windowId, value2);
         return true;
      }

      if (isBetterTool("shovel", value3, floatValue2)) {
         this.shiftClickSlot(container.windowId, value3);
         return true;
      }

      if (isBetterTool("axe", value4, floatValue3)) {
         this.shiftClickSlot(container.windowId, value4);
         return true;
      }

      return false;
   }

   private static boolean isBetterTool(String text, int value, float floatValue) {
      if (value == -1) {
         return false;
      }

      int value2 = findBestToolSlot(text, 0, true);
      float floatValue2 = value2 != -1 ? toolEfficiencyScore(minecraft.thePlayer.inventory.getStackInSlot(value2)) : 1.0F;
      return floatValue > floatValue2;
   }

   // --- Item scoring / filters (ported from Adapt's ItemUtils) ------------------------------------------------

   public static double weaponScore(ItemStack stack) {
      if (stack == null) {
         return 0.0;
      }

      double doubleValue = 0.0;
      Multimap<String, AttributeModifier> multimap = stack.getAttributeModifiers();

      for (String text : multimap.keySet()) {
         if (!"generic.attackDamage".equals(text)) {
            continue;
         }

         Collection<AttributeModifier> collection = multimap.get(text);
         if (!collection.isEmpty()) {
            doubleValue += collection.iterator().next().getAmount();
         }
      }

      if (stack.isItemEnchanted()) {
         doubleValue += EnchantmentHelper.getEnchantmentLevel(Enchantment.sharpness.effectId, stack);
         doubleValue += EnchantmentHelper.getEnchantmentLevel(Enchantment.smite.effectId, stack) * 1.25;
      }

      return doubleValue;
   }

   public static float toolEfficiencyScore(ItemStack stack) {
      if (stack == null || !(stack.getItem() instanceof ItemTool)) {
         return 1.0F;
      }

      float floatValue = ((ItemTool)stack.getItem()).getToolMaterial().getEfficiencyOnProperMaterial();
      if (floatValue > 1.0F) {
         int value = EnchantmentHelper.getEnchantmentLevel(Enchantment.efficiency.effectId, stack);
         if (value > 0) {
            floatValue += (float)(value * value + 1);
         }
      }

      return floatValue;
   }

   public static double armorScore(ItemStack stack) {
      if (stack == null || !(stack.getItem() instanceof ItemArmor)) {
         return 0.0;
      }

      double doubleValue = ((ItemArmor)stack.getItem()).damageReduceAmount;
      if (stack.isItemEnchanted()) {
         doubleValue += EnchantmentHelper.getEnchantmentLevel(Enchantment.protection.effectId, stack) * 0.25;
      }

      return doubleValue;
   }

   public static int findBestWeaponSlot(int value, boolean flag) {
      int value2 = -1;
      double doubleValue = 0.0;

      for (int value3 = 0; value3 < 36; value3++) {
         int value4 = wrapInventorySlot(value + value3);
         ItemStack stack = minecraft.thePlayer.inventory.getStackInSlot(value4);
         if (stack == null || !(stack.getItem() instanceof ItemSword)) {
            continue;
         }

         if (flag && hasLowDurability(stack)) {
            continue;
         }

         double doubleValue2 = weaponScore(stack);
         if (doubleValue2 > doubleValue) {
            value2 = value4;
            doubleValue = doubleValue2;
         }
      }

      return value2;
   }

   public static int findBestToolSlot(String text, int value, boolean flag) {
      int value2 = -1;
      float floatValue = 1.0F;

      for (int value3 = 0; value3 < 36; value3++) {
         int value4 = wrapInventorySlot(value + value3);
         ItemStack stack = minecraft.thePlayer.inventory.getStackInSlot(value4);
         if (stack == null || !(stack.getItem() instanceof ItemTool)) {
            continue;
         }

         if (!toolMatches(text, stack.getItem())) {
            continue;
         }

         if (flag && hasLowDurability(stack)) {
            continue;
         }

         float floatValue2 = toolEfficiencyScore(stack);
         if (floatValue2 > floatValue) {
            value2 = value4;
            floatValue = floatValue2;
         }
      }

      return value2;
   }

   public static int findBestArmorSlot(int value, boolean flag) {
      int value2 = -1;
      double doubleValue = 0.0;

      for (int value3 = 0; value3 < 40; value3++) {
         ItemStack stack = minecraft.thePlayer.inventory.getStackInSlot(value3);
         if (stack == null || !(stack.getItem() instanceof ItemArmor)) {
            continue;
         }

         ItemArmor itemArmor = (ItemArmor)stack.getItem();
         if (itemArmor.armorType != value) {
            continue;
         }

         if (flag && hasLowDurability(stack)) {
            continue;
         }

         double doubleValue2 = armorScore(stack);
         if (!(doubleValue2 < doubleValue)) {
            value2 = value3;
            doubleValue = doubleValue2;
         }
      }

      return value2;
   }

   private static boolean toolMatches(String text, Item item) {
      if ("pickaxe".equals(text)) {
         return item instanceof ItemPickaxe;
      } else if ("shovel".equals(text)) {
         return item instanceof ItemSpade;
      } else if ("axe".equals(text)) {
         return item instanceof ItemAxe;
      } else {
         return false;
      }
   }

   private static int wrapInventorySlot(int value) {
      return (value % 36 + 36) % 36;
   }

   private static boolean hasLowDurability(ItemStack stack) {
      return stack.isItemStackDamageable() && stack.getMaxDamage() - stack.getMetadata() < 30;
   }

   private boolean isDiscardableItem(ItemStack stack) {
      if (stack == null) {
         return false;
      }

      if (this.ignoreCustomNames.getValue() && hasCustomName(stack)) {
         return false;
      }

      Item item = stack.getItem();
      if (item instanceof ItemBlock) {
         return !isSuitablePlacementBlock((ItemBlock)item);
      } else if (item instanceof ItemPotion) {
         List<PotionEffect> list = ((ItemPotion)item).getEffects(stack);
         if (list == null) {
            return true;
         }

         for (PotionEffect potionEffect : list) {
            int value = potionEffect.getPotionID();

            for (int value2 : BENEFICIAL_POTION_IDS) {
               if (value == value2) {
                  return false;
               }
            }
         }

         return true;
      } else if (item instanceof ItemFishingRod
         || item instanceof ItemSnowball
         || item instanceof ItemEgg
         || item instanceof ItemBucket
         || item instanceof ItemEnderPearl) {
         return false;
      } else if (item instanceof ItemFood && item != Items.spider_eye) {
         return false;
      } else {
         return item != Items.nether_star;
      }
   }

   private static boolean hasCustomName(ItemStack stack) {
      return stack.hasTagCompound()
         && stack.getTagCompound().hasKey("display", 10)
         && stack.getTagCompound().getCompoundTag("display").hasKey("Name", 8);
   }

   private static boolean isSuitablePlacementBlock(ItemBlock itemBlock) {
      Block block = itemBlock.getBlock();
      return !isInteractable(block) && isSuitableFullBlock(block);
   }

   private static boolean isInteractable(Block block) {
      if (block instanceof BlockContainer
         || block instanceof BlockWorkbench
         || block instanceof BlockAnvil
         || block instanceof BlockBed) {
         return true;
      }

      if (block instanceof BlockDoor) {
         return block.getMaterial() != Material.iron;
      }

      return block instanceof BlockTrapDoor
         || block instanceof BlockFenceGate
         || block instanceof BlockFence
         || block instanceof BlockButton
         || block instanceof BlockLever
         || block instanceof BlockJukebox
         || block instanceof BlockNote;
   }

   private static boolean isSuitableFullBlock(Block block) {
      return !(block instanceof BlockStairs
         || block instanceof BlockSlab
         || block instanceof BlockEndPortalFrame
         || block instanceof BlockEndPortal
         || block instanceof BlockVine
         || block instanceof BlockPumpkin
         || block instanceof BlockCactus
         || block instanceof BlockBush
         || block instanceof BlockFalling
         || block instanceof BlockWeb
         || block instanceof BlockPane
         || block instanceof BlockCarpet
         || block instanceof BlockSnow
         || block instanceof BlockFence
         || block instanceof BlockFenceGate
         || block instanceof BlockWall
         || block instanceof BlockLadder
         || block instanceof BlockTorch
         || block instanceof BlockRedstoneWire
         || block instanceof BlockRedstoneDiode
         || block instanceof BlockBasePressurePlate
         || block instanceof BlockTripWire
         || block instanceof BlockTripWireHook
         || block instanceof BlockRailBase
         || block instanceof BlockSlime
         || block instanceof BlockTNT);
   }

   public enum Mode implements DisplayNameProvider {
      LEGACY("Legacy"),
      INSTANT("Instant");

      private final String name;

      Mode(String text) {
         this.name = text;
      }

      @Override
      public String displayName() {
         return this.name;
      }
   }
}
