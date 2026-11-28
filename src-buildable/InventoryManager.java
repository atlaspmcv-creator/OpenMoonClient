import com.google.common.collect.Multimap;
import com.moon.events.subscription.Subscribe;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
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
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.init.Items;
import net.minecraft.inventory.ContainerPlayer;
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
import net.minecraft.item.ItemSoup;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C0EPacketClickWindow;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.WorldSettings;

/**
 * Inventory manager ported from Adapt Advanced's InvManagerModule.
 *
 * <p>The sorting/cleaning/armor half follows Adapt's NCP-aware window-click model: it runs while
 * the survival inventory is open, in either LEGACY (one action per randomised tick delay) or
 * INSTANT (paced against NCP FastClick's 250 ms/1000 ms windows) mode. The soup/potion half keeps
 * Moon's gameplay behaviour and throws/drinks from the closed inventory.</p>
 */
@SuppressWarnings("unchecked")
public class InventoryManager extends Module {
   private static final long NCP_SHORT_MS = 250L;
   private static final long NCP_FULL_MS = 1000L;
   private static final int NCP_SHORT_BASE = 5;
   private static final int NCP_FULL_BASE = 15;
   private static final int MAX_CLICKS_PER_TICK = 36;
   private static final long POTION_COOLDOWN_MS = 2500L;
   private static final long SOUP_COOLDOWN_MS = 100L;
   private static final Set<Integer> BENEFICIAL_POTION_IDS = Set.of(1, 3, 5, 6, 8, 10, 11, 12, 14, 21, 22);

   public final EnumSetting<SortMode> mode = EnumSetting.builder("mode", SortMode.class)
      .defaultValue("Mode", SortMode.INSTANT)
      .tooltip("LEGACY clicks once per randomised tick delay; INSTANT paces clicks against NCP FastClick")
      .build();
   public final IntegerSetting ncpSpeed = IntegerSetting.builder("ncp-speed")
      .range("NCP speed", 80, 10, 100, 1)
      .tooltip("How close to NCP's FastClick limit INSTANT mode pushes; 100 is the limit")
      .visibility(() -> this.mode.getValue() == SortMode.INSTANT)
      .build();
   public final IntegerSetting minDelay = IntegerSetting.builder("min-delay")
      .range("Min delay", 1, 0, 20, 1)
      .visibility(() -> this.mode.getValue() == SortMode.LEGACY)
      .onChange((integerValue, integerValue2) -> {
         if (integerValue2 > this.maxDelay.getValue()) {
            this.maxDelay.setValue(integerValue2);
         }
      })
      .build();
   public final IntegerSetting maxDelay = IntegerSetting.builder("max-delay")
      .range("Max delay", 2, 0, 20, 1)
      .visibility(() -> this.mode.getValue() == SortMode.LEGACY)
      .onChange((integerValue, integerValue2) -> {
         if (integerValue2 < this.minDelay.getValue()) {
            this.minDelay.setValue(integerValue2);
         }
      })
      .build();
   public final IntegerSetting openDelay = IntegerSetting.builder("open-delay")
      .range("Open delay", 1, 0, 20, 1)
      .tooltip("Ticks to wait after opening the inventory before clicking")
      .build();

   public final BooleanSetting autoArmor = BooleanSetting.builder("auto-armor")
      .defaultValue("Auto armor", true)
      .build();
   public final BooleanSetting sortItems = BooleanSetting.builder("sort-items")
      .defaultValue("Sort items", true)
      .build();
   public final BooleanSetting dropTrash = BooleanSetting.builder("drop-trash")
      .defaultValue("Drop trash", false)
      .build();
   public final BooleanSetting backgroundManage = BooleanSetting.builder("background-manage")
      .defaultValue("Manage in background", true)
      .tooltip("Sorts and equips automatically after pickups and chest looting, without opening the inventory")
      .build();
   public final BooleanSetting autoSoup = BooleanSetting.builder("auto-soup")
      .defaultValue("Auto soup", true)
      .build();
   public final IntegerSetting soupHealth = IntegerSetting.builder("soup-health")
      .range("Soup health", 15, 1, 20, 1)
      .visibility(() -> this.autoSoup.getValue())
      .build();
   public final BooleanSetting autoPotion = BooleanSetting.builder("auto-potion")
      .defaultValue("Auto potion", true)
      .build();

   public final IntegerSetting swordSlot = IntegerSetting.builder("sword-slot")
      .range("Sword slot", 1, 0, 9, 1)
      .build();
   public final IntegerSetting pickaxeSlot = IntegerSetting.builder("pickaxe-slot")
      .range("Pickaxe slot", 3, 0, 9, 1)
      .build();
   public final IntegerSetting shovelSlot = IntegerSetting.builder("shovel-slot")
      .range("Shovel slot", 4, 0, 9, 1)
      .build();
   public final IntegerSetting axeSlot = IntegerSetting.builder("axe-slot")
      .range("Axe slot", 5, 0, 9, 1)
      .build();
   public final IntegerSetting blocksSlot = IntegerSetting.builder("blocks-slot")
      .range("Blocks slot", 2, 0, 9, 1)
      .build();
   public final IntegerSetting gappleSlot = IntegerSetting.builder("gapple-slot")
      .range("Gapple slot", 6, 0, 9, 1)
      .tooltip("0 disables keeping golden apples in the hotbar")
      .build();
   public final IntegerSetting blocks = IntegerSetting.builder("blocks")
      .range("Blocks", 128, 64, 2304, 1)
      .tooltip("Total placeable blocks kept before extra stacks are dropped")
      .visibility(() -> this.sortItems.getValue() || this.dropTrash.getValue())
      .build();

   public final MultiSelectSetting<PotionType> allowedPotions = MultiSelectSetting.builder("allowed-potions", PotionType.class)
      .defaults(
         "Allowed Potions",
         PotionType.INSTANT_HEAL,
         PotionType.SPEED,
         PotionType.REGENERATION,
         PotionType.RESISTANCE
      )
      .build();
   public final IntegerSetting activationHealth = IntegerSetting.builder("activation-health")
      .range("Activation health", 15, 1, 20, 1)
      .visibility(() -> this.autoPotion.getValue() && this.allowedPotions.isSelected(PotionType.INSTANT_HEAL))
      .build();
   public final IntegerSetting potionThrowDelay = IntegerSetting.builder("potion-throw-delay")
      .range("Potion throw delay", 500, 50, 2500, 50)
      .visibility(() -> this.autoPotion.getValue())
      .build();

   /**
    * Compatibility setting retained because Moon's {@code ack} helper (used by ChestStealer) reads
    * it directly. It is hidden from the UI; the ported manager uses the open inventory container.
    */
   public final EnumSetting<InventoryMode> inventoryMode = EnumSetting.builder("inventory-mode", InventoryMode.class)
      .defaultValue("Required Inventory State", InventoryMode.NONE)
      .visibility(() -> false)
      .build();
   public final BooleanSetting ignoreCustomDisplayNames = BooleanSetting.builder("ignore-custom-display-names")
      .defaultValue("Ignore custom names", true)
      .tooltip("Leaves renamed items alone when cleaning and sorting")
      .visibility(() -> this.sortItems.getValue() || this.dropTrash.getValue())
      .build();

   private final SettingGroup slotOptions = SettingGroup.builder()
      .settings("Sorting Slots", this.swordSlot, this.pickaxeSlot, this.shovelSlot, this.axeSlot, this.blocksSlot, this.gappleSlot)
      .visibility(() -> this.sortItems.getValue())
      .build();
   private final SettingGroup potionOptions = SettingGroup.builder()
      .settings("Potion Options", this.allowedPotions, this.activationHealth, this.potionThrowDelay)
      .visibility(() -> this.autoPotion.getValue())
      .build();

   private final ArrayDeque<Long> clickTimes = new ArrayDeque<>();
   private final Stopwatch potionDelay = new Stopwatch();
   private final Stopwatch potionCooldown = new Stopwatch();
   private final Stopwatch soupDelay = new Stopwatch();
   private int actionDelayTicks;
   private int openDelayTicks;
   private boolean inventoryOpen;
   private int pendingPotionSlot = -1;
   private boolean throwPotion;
   private long lastLayoutSignature;
   private int backgroundDelayTicks;
   private boolean backgroundSorting;
   private int backgroundActions;

   public InventoryManager(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Override
   public void onEnable() {
      this.clickTimes.clear();
      this.inventoryOpen = false;
      this.actionDelayTicks = 0;
      this.openDelayTicks = 0;
      this.pendingPotionSlot = -1;
      this.throwPotion = false;
      this.potionDelay.reset();
      this.potionCooldown.reset();
      this.soupDelay.reset();
      this.lastLayoutSignature = 0L;
      this.backgroundDelayTicks = 0;
      this.backgroundSorting = false;
      this.backgroundActions = 0;
   }

   @Override
   public void onDisable() {
      this.pendingPotionSlot = -1;
      this.throwPotion = false;
      this.inventoryOpen = false;
      this.backgroundSorting = false;
      this.backgroundDelayTicks = 0;
   }

   /** Keeps KillAura from attacking while a potion throw is armed. */
   @Subscribe
   public void onAuraCheck(AuraCheckEvent auraCheckEvent) {
      if (this.pendingPotionSlot != -1 || this.throwPotion) {
         auraCheckEvent.setCancelled(true);
      }
   }

   /** Adapt's WindowClickEvent: a click (ours or the player's) restarts the LEGACY action delay. */
   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (packetEvent.isOutgoing()
         && packetEvent.getPacket() instanceof C0EPacketClickWindow
         && this.mode.getValue() == SortMode.LEGACY) {
         this.actionDelayTicks = this.randomActionDelay();
      }
   }

   /** Adapt's RotationUpdateEvent, folded into Moon's PRE tick. */
   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() != TickEvent.a.PRE) {
         return;
      }
      if (minecraft.thePlayer == null || minecraft.theWorld == null) {
         this.inventoryOpen = false;
         return;
      }

      this.setSuffix(this.mode.getValue().displayName());
      if (this.actionDelayTicks > 0) {
         this.actionDelayTicks--;
      }
      if (this.openDelayTicks > 0) {
         this.openDelayTicks--;
      }

      if (!this.isInventoryGuiOpen()) {
         this.inventoryOpen = false;
         this.runBackgroundManage();
         return;
      }
      this.backgroundSorting = false;
      this.backgroundDelayTicks = 0;
      if (!this.inventoryOpen) {
         this.inventoryOpen = true;
         this.openDelayTicks = this.openDelay.getValue() + 1;
         this.clickTimes.clear();
      }
      if (this.openDelayTicks > 0 || !this.isSupportedGameMode()) {
         return;
      }

      if (this.mode.getValue() == SortMode.INSTANT) {
         long now = System.currentTimeMillis();
         int guard = 0;
         while (guard++ < MAX_CLICKS_PER_TICK && this.ncpAllows(now) && this.doOneAction()) {
            this.ncpRecord(now);
         }
      } else if (this.actionDelayTicks <= 0) {
         this.doOneAction();
      }
   }

   /**
    * Silent management: when the player inventory changes (pickup, chest loot, crafting)
    * the manager waits a few ticks and then sorts/equips through window id 0, without
    * opening the inventory screen. It never clicks while another container is open, so
    * chest slots and chest-stealer clicks are left alone.
    */
   private void runBackgroundManage() {
      if (!this.backgroundManage.getValue() || !this.isSupportedGameMode()) {
         this.backgroundSorting = false;
         this.backgroundDelayTicks = 0;
         return;
      }

      boolean containerOpen = minecraft.thePlayer.openContainer != minecraft.thePlayer.inventoryContainer;
      if (minecraft.currentScreen != null) {
         this.backgroundSorting = false;
         this.backgroundDelayTicks = 0;
         if (containerOpen) {
            // Re-arm when the chest/container closes so loot is managed right away.
            this.lastLayoutSignature = 0L;
         }
         return;
      }
      if (containerOpen || minecraft.thePlayer.inventory.getItemStack() != null) {
         return;
      }

      long signature = this.layoutSignature();
      if (!this.backgroundSorting) {
         if (signature != this.lastLayoutSignature) {
            this.lastLayoutSignature = signature;
            this.backgroundDelayTicks = 4;
         }
         if (this.backgroundDelayTicks > 0) {
            this.backgroundDelayTicks--;
            return;
         }
         this.backgroundSorting = true;
         this.backgroundActions = 0;
      }

      if (this.actionDelayTicks > 0) {
         return;
      }

      boolean didWork = false;
      boolean pacing = false;
      if (this.mode.getValue() == SortMode.INSTANT) {
         long now = System.currentTimeMillis();
         int guard = 0;
         while (guard++ < MAX_CLICKS_PER_TICK) {
            if (!this.ncpAllows(now)) {
               pacing = true;
               break;
            }
            if (!this.doOneAction()) {
               break;
            }
            this.ncpRecord(now);
            didWork = true;
            if (++this.backgroundActions >= 200) {
               break;
            }
         }
      } else {
         didWork = this.doOneAction();
         if (didWork) {
            this.backgroundActions++;
         }
      }

      if ((!didWork && !pacing) || this.backgroundActions >= 200) {
         this.backgroundSorting = false;
         this.backgroundDelayTicks = 0;
         this.backgroundActions = 0;
         this.lastLayoutSignature = this.layoutSignature();
      }
   }

   /** Order-sensitive item-type signature, used to detect new items without reacting to stack counts. */
   private long layoutSignature() {
      long hash = 1125899906842597L;
      for (int slot = 0; slot < 40; slot++) {
         ItemStack stack = minecraft.thePlayer.inventory.getStackInSlot(slot);
         long id = stack == null ? 0L : Item.getIdFromItem(stack.getItem()) + 1L;
         hash = hash * 31L + id * 17L + slot;
      }
      return hash;
   }

   /** Soup/potion automation. Kept on Moon's player-update event because it sets the throw pitch. */
   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() != UpdateEvent.Phase.PRE || minecraft.thePlayer == null || minecraft.theWorld == null || minecraft.currentScreen != null) {
         return;
      }
      if (!this.isSupportedGameMode()) {
         return;
      }

      if (this.throwPotion) {
         this.finishPotionThrow(updateEvent);
         return;
      }
      if (this.pendingPotionSlot != -1) {
         updateEvent.setPitch(90.0F);
         if (this.potionDelay.checkAndReset(this.potionThrowDelay.getValue())) {
            this.throwPotion = true;
         }
         return;
      }

      if (this.autoPotion.getValue()
         && this.potionCooldown.hasElapsed(POTION_COOLDOWN_MS)
         && minecraft.thePlayer.onGround
         && this.canConsume()
         && this.armPotion()) {
         return;
      }
      if (this.autoSoup.getValue() && this.soupDelay.hasElapsed(SOUP_COOLDOWN_MS)) {
         this.doSoup();
      }
   }

   // ---------------------------------------------------------------------
   // Adapt InvManager core
   // ---------------------------------------------------------------------

   private boolean doOneAction() {
      int[] bestArmor = new int[4];
      int[] bestArmorIncludingDamaged = new int[4];
      for (int armorType = 0; armorType < 4; armorType++) {
         bestArmor[armorType] = this.findBestArmorSlot(armorType, true);
         bestArmorIncludingDamaged[armorType] = this.findBestArmorSlot(armorType, false);
      }

      int desiredSwordSlot = this.swordSlot.getValue() - 1;
      int bestSword = this.findBestWeaponSlot(desiredSwordSlot, true);
      int bestSwordIncludingDamaged = this.findBestWeaponSlot(desiredSwordSlot, false);
      int desiredPickaxeSlot = this.pickaxeSlot.getValue() - 1;
      int bestPickaxe = this.findBestToolSlot("pickaxe", desiredPickaxeSlot, true);
      int bestPickaxeIncludingDamaged = this.findBestToolSlot("pickaxe", desiredPickaxeSlot, false);
      int desiredShovelSlot = this.shovelSlot.getValue() - 1;
      int bestShovel = this.findBestToolSlot("shovel", desiredShovelSlot, true);
      int bestShovelIncludingDamaged = this.findBestToolSlot("shovel", desiredShovelSlot, false);
      int desiredAxeSlot = this.axeSlot.getValue() - 1;
      int bestAxe = this.findBestToolSlot("axe", desiredAxeSlot, true);
      int bestAxeIncludingDamaged = this.findBestToolSlot("axe", desiredAxeSlot, false);
      int desiredBlocksSlot = this.blocksSlot.getValue() - 1;
      int bestBlocks = this.findLargestBlockStackSlot(desiredBlocksSlot);
      int desiredGappleSlot = this.gappleSlot.getValue() - 1;
      int bestGapple = this.findGappleSlot(desiredGappleSlot);

      if (this.autoArmor.getValue() && this.equipBestArmor(bestArmor, bestArmorIncludingDamaged)) {
         return true;
      }

      if (this.sortItems.getValue()) {
         HashSet<Integer> reservedHotbarSlots = new HashSet<>();
         if (this.moveBestItemToHotbar(desiredSwordSlot, bestSword, bestSwordIncludingDamaged, reservedHotbarSlots)) {
            return true;
         }
         if (this.moveBestItemToHotbar(desiredPickaxeSlot, bestPickaxe, bestPickaxeIncludingDamaged, reservedHotbarSlots)) {
            return true;
         }
         if (this.moveBestItemToHotbar(desiredShovelSlot, bestShovel, bestShovelIncludingDamaged, reservedHotbarSlots)) {
            return true;
         }
         if (this.moveBestItemToHotbar(desiredAxeSlot, bestAxe, bestAxeIncludingDamaged, reservedHotbarSlots)) {
            return true;
         }
         if (this.moveBestItemToHotbar(desiredBlocksSlot, bestBlocks, -1, reservedHotbarSlots)) {
            return true;
         }
         if (this.moveBestItemToHotbar(desiredGappleSlot, bestGapple, -1, reservedHotbarSlots)) {
            return true;
         }
      }

      if (!this.dropTrash.getValue()) {
         return false;
      }

      HashSet<Integer> protectedSlots = new HashSet<>();
      this.addSlots(protectedSlots, bestArmor);
      this.addSlots(protectedSlots, bestArmorIncludingDamaged);
      this.addSlot(protectedSlots, bestSword);
      this.addSlot(protectedSlots, bestSwordIncludingDamaged);
      this.addSlot(protectedSlots, bestPickaxe);
      this.addSlot(protectedSlots, bestPickaxeIncludingDamaged);
      this.addSlot(protectedSlots, bestShovel);
      this.addSlot(protectedSlots, bestShovelIncludingDamaged);
      this.addSlot(protectedSlots, bestAxe);
      this.addSlot(protectedSlots, bestAxeIncludingDamaged);
      this.addSlot(protectedSlots, bestBlocks);
      for (int i = 0; i < 36; i++) {
         if (this.isGapple(minecraft.thePlayer.inventory.getStackInSlot(i))) {
            protectedSlots.add(i);
         }
      }

      int retainedBlockCount = this.stackSize(bestBlocks);
      for (int inventorySlot = 0; inventorySlot < 36; inventorySlot++) {
         ItemStack stack = minecraft.thePlayer.inventory.getStackInSlot(inventorySlot);
         if (protectedSlots.contains(inventorySlot) || stack == null || this.isIgnoredCustomName(stack)) {
            continue;
         }
         boolean placeableBlocks = this.isPlaceableBlockStack(stack);
         if (this.isDiscardableItem(stack) || placeableBlocks && retainedBlockCount >= this.blocks.getValue()) {
            this.clickInventorySlot(InventoryManager.inventoryIndexToContainerSlot(inventorySlot), 1, 4);
            return true;
         }
         if (placeableBlocks) {
            retainedBlockCount += stack.stackSize;
         }
      }
      return false;
   }

   private boolean equipBestArmor(int[] bestArmor, int[] bestArmorIncludingDamaged) {
      for (int armorType = 0; armorType < 4; armorType++) {
         int preferred = bestArmor[armorType];
         int fallback = bestArmorIncludingDamaged[armorType];
         int equippedInventorySlot = 39 - armorType;
         ItemStack equipped = minecraft.thePlayer.inventory.getStackInSlot(equippedInventorySlot);
         if (preferred == -1 && fallback == -1 || preferred == equippedInventorySlot || fallback == equippedInventorySlot) {
            continue;
         }
         if (this.isIgnoredCustomName(equipped)) {
            continue;
         }

         if (equipped != null) {
            if (minecraft.thePlayer.inventory.getFirstEmptyStack() != -1) {
               this.clickInventorySlot(InventoryManager.inventoryIndexToContainerSlot(equippedInventorySlot), 0, 1);
            } else {
               this.clickInventorySlot(InventoryManager.inventoryIndexToContainerSlot(equippedInventorySlot), 1, 4);
            }
         } else {
            int source = preferred != -1 ? preferred : fallback;
            this.clickInventorySlot(InventoryManager.inventoryIndexToContainerSlot(source), 0, 1);
         }
         return true;
      }
      return false;
   }

   private boolean moveBestItemToHotbar(int desiredHotbarSlot, int preferredSource, int fallbackSource, Set<Integer> reservedHotbarSlots) {
      if (desiredHotbarSlot < 0
         || desiredHotbarSlot > 8
         || reservedHotbarSlots.contains(desiredHotbarSlot)
         || preferredSource == -1 && fallbackSource == -1) {
         return false;
      }
      reservedHotbarSlots.add(desiredHotbarSlot);
      if (preferredSource == desiredHotbarSlot
         || fallbackSource == desiredHotbarSlot
         || this.isIgnoredCustomName(minecraft.thePlayer.inventory.getStackInSlot(desiredHotbarSlot))) {
         return false;
      }
      int source = preferredSource != -1 ? preferredSource : fallbackSource;
      this.clickInventorySlot(InventoryManager.inventoryIndexToContainerSlot(source), desiredHotbarSlot, 2);
      return true;
   }

   private void addSlots(Set<Integer> slots, int[] values) {
      for (int slot : values) {
         this.addSlot(slots, slot);
      }
   }

   private void addSlot(Set<Integer> slots, int slot) {
      if (slot >= 0) {
         slots.add(slot);
      }
   }

   private static int inventoryIndexToContainerSlot(int inventoryIndex) {
      if (inventoryIndex >= 36) {
         return 44 - inventoryIndex;
      }
      return inventoryIndex > 8 ? inventoryIndex : 36 + inventoryIndex;
   }

   private void clickInventorySlot(int slot, int button, int mode) {
      if (minecraft.playerController == null || minecraft.thePlayer == null) {
         return;
      }
      int windowId = minecraft.thePlayer.openContainer != null
         ? minecraft.thePlayer.openContainer.windowId
         : minecraft.thePlayer.inventoryContainer.windowId;
      minecraft.playerController.windowClick(windowId, slot, button, mode, minecraft.thePlayer);
      this.actionDelayTicks = this.randomActionDelay();
   }

   private void clickPlayerInventorySlot(int slot, int button, int mode) {
      if (minecraft.playerController == null || minecraft.thePlayer == null) {
         return;
      }
      boolean spoof = this.inventoryMode.getValue() == InventoryMode.SPOOF;
      if (spoof) {
         minecraft.thePlayer.sendQueue.addToSendQueue(
            new C16PacketClientStatus(C16PacketClientStatus.EnumState.OPEN_INVENTORY_ACHIEVEMENT)
         );
      }
      minecraft.playerController.windowClick(minecraft.thePlayer.inventoryContainer.windowId, slot, button, mode, minecraft.thePlayer);
      if (spoof) {
         minecraft.thePlayer.sendQueue.addToSendQueue(new C0DPacketCloseWindow(minecraft.thePlayer.inventoryContainer.windowId));
      }
   }

   // ---------------------------------------------------------------------
   // NCP pacing
   // ---------------------------------------------------------------------

   private boolean ncpAllows(long now) {
      this.pruneClicks(now);
      int speed = this.ncpSpeed.getValue();
      int shortMax = Math.max(2, Math.round(NCP_SHORT_BASE * speed / 100.0F));
      int fullMax = Math.max(3, Math.round(NCP_FULL_BASE * speed / 100.0F));
      int shortCount = 0;
      for (long time : this.clickTimes) {
         if (now - time <= NCP_SHORT_MS) {
            shortCount++;
         }
      }
      return this.clickTimes.size() < fullMax && shortCount < shortMax;
   }

   private void ncpRecord(long now) {
      this.clickTimes.addLast(now);
   }

   private void pruneClicks(long now) {
      while (!this.clickTimes.isEmpty() && now - this.clickTimes.peekFirst() > NCP_FULL_MS) {
         this.clickTimes.pollFirst();
      }
   }

   private int randomActionDelay() {
      int min = Math.min(this.minDelay.getValue(), this.maxDelay.getValue());
      int max = Math.max(this.minDelay.getValue(), this.maxDelay.getValue());
      return MathUtil.randomInt(min + 1, max + 1);
   }

   // ---------------------------------------------------------------------
   // Item scoring / search
   // ---------------------------------------------------------------------

   private double weaponScore(ItemStack stack) {
      if (stack == null) {
         return 0.0;
      }
      double score = 0.0;
      Multimap<String, AttributeModifier> modifiers = stack.getAttributeModifiers();
      for (String key : modifiers.keySet()) {
         if (!"generic.attackDamage".equals(key)) {
            continue;
         }
         Collection<AttributeModifier> values = modifiers.get(key);
         if (!values.isEmpty()) {
            score += values.iterator().next().getAmount();
         }
      }
      if (stack.isItemEnchanted()) {
         score += EnchantmentHelper.getEnchantmentLevel(Enchantment.sharpness.effectId, stack);
         score += EnchantmentHelper.getEnchantmentLevel(Enchantment.smite.effectId, stack) * 1.25;
      }
      return score;
   }

   private float toolEfficiencyScore(ItemStack stack) {
      if (stack == null || !(stack.getItem() instanceof ItemTool)) {
         return 1.0F;
      }
      float efficiency = ((ItemTool)stack.getItem()).getToolMaterial().getEfficiencyOnProperMaterial();
      if (efficiency > 1.0F) {
         int level = EnchantmentHelper.getEnchantmentLevel(Enchantment.efficiency.effectId, stack);
         if (level > 0) {
            efficiency += level * level + 1;
         }
      }
      return efficiency;
   }

   private double armorScore(ItemStack stack) {
      if (stack == null || !(stack.getItem() instanceof ItemArmor)) {
         return 0.0;
      }
      double score = ((ItemArmor)stack.getItem()).damageReduceAmount;
      if (stack.isItemEnchanted()) {
         score += EnchantmentHelper.getEnchantmentLevel(Enchantment.protection.effectId, stack) * 0.25;
      }
      return score;
   }

   private int findBestWeaponSlot(int desiredSlot, boolean ignoreDamaged) {
      int best = -1;
      double bestScore = 0.0;
      for (int i = 0; i < 36; i++) {
         int slot = wrapInventorySlot(desiredSlot + i);
         ItemStack stack = minecraft.thePlayer.inventory.getStackInSlot(slot);
         if (stack == null || !(stack.getItem() instanceof ItemSword) || this.isIgnoredCustomName(stack)) {
            continue;
         }
         if (ignoreDamaged && this.hasLowDurability(stack)) {
            continue;
         }
         double score = this.weaponScore(stack);
         if (score > bestScore) {
            best = slot;
            bestScore = score;
         }
      }
      return best;
   }

   private int findBestToolSlot(String tool, int desiredSlot, boolean ignoreDamaged) {
      int best = -1;
      float bestScore = 1.0F;
      for (int i = 0; i < 36; i++) {
         int slot = wrapInventorySlot(desiredSlot + i);
         ItemStack stack = minecraft.thePlayer.inventory.getStackInSlot(slot);
         if (stack == null || !InventoryManager.isToolOfType(stack.getItem(), tool) || this.isIgnoredCustomName(stack)) {
            continue;
         }
         if (ignoreDamaged && this.hasLowDurability(stack)) {
            continue;
         }
         float score = this.toolEfficiencyScore(stack);
         if (score > bestScore) {
            best = slot;
            bestScore = score;
         }
      }
      return best;
   }

   private static boolean isToolOfType(Item item, String tool) {
      if ("pickaxe".equals(tool)) {
         return item instanceof ItemPickaxe;
      }
      if ("shovel".equals(tool)) {
         return item instanceof ItemSpade;
      }
      if ("axe".equals(tool)) {
         return item instanceof ItemAxe;
      }
      return false;
   }

   private int findBestArmorSlot(int armorType, boolean ignoreDamaged) {
      int best = -1;
      double bestScore = 0.0;
      for (int slot = 0; slot < 40; slot++) {
         ItemStack stack = minecraft.thePlayer.inventory.getStackInSlot(slot);
         if (stack == null || !(stack.getItem() instanceof ItemArmor) || this.isIgnoredCustomName(stack)) {
            continue;
         }
         ItemArmor armor = (ItemArmor)stack.getItem();
         if (armor.armorType != armorType) {
            continue;
         }
         if (ignoreDamaged && this.hasLowDurability(stack)) {
            continue;
         }
         double score = this.armorScore(stack);
         if (score >= bestScore) {
            best = slot;
            bestScore = score;
         }
      }
      return best;
   }

   private int findLargestBlockStackSlot(int desiredSlot) {
      int best = -1;
      int bestSize = 0;
      for (int i = 0; i < 36; i++) {
         int slot = wrapInventorySlot(desiredSlot + i);
         ItemStack stack = minecraft.thePlayer.inventory.getStackInSlot(slot);
         if (!this.isPlaceableBlockStack(stack) || this.isIgnoredCustomName(stack)) {
            continue;
         }
         if (stack.stackSize > bestSize) {
            best = slot;
            bestSize = stack.stackSize;
         }
      }
      return best;
   }

   private int findGappleSlot(int desiredSlot) {
      if (desiredSlot >= 0 && desiredSlot <= 8 && this.isGapple(minecraft.thePlayer.inventory.getStackInSlot(desiredSlot))) {
         return desiredSlot;
      }
      int best = -1;
      int count = 0;
      for (int i = 0; i < 36; i++) {
         ItemStack stack = minecraft.thePlayer.inventory.getStackInSlot(i);
         if (this.isGapple(stack) && stack.stackSize > count && !this.isIgnoredCustomName(stack)) {
            best = i;
            count = stack.stackSize;
         }
      }
      return best;
   }

   private static int wrapInventorySlot(int slot) {
      return ((slot % 36) + 36) % 36;
   }

   private boolean hasLowDurability(ItemStack stack) {
      return stack.isItemStackDamageable() && stack.getMaxDamage() - stack.getMetadata() < 30;
   }

   private boolean isGapple(ItemStack stack) {
      return stack != null && stack.getItem() == Items.golden_apple;
   }

   private boolean isIgnoredCustomName(ItemStack stack) {
      return this.ignoreCustomDisplayNames.getValue()
         && stack != null
         && stack.alH()
         && !(stack.getItem() instanceof ItemPotion);
   }

   private int stackSize(int inventorySlot) {
      if (inventorySlot == -1) {
         return 0;
      }
      ItemStack stack = minecraft.thePlayer.inventory.getStackInSlot(inventorySlot);
      return stack == null ? 0 : stack.stackSize;
   }

   // ---------------------------------------------------------------------
   // Cleaning rules (Adapt ItemUtils, inlined)
   // ---------------------------------------------------------------------

   private boolean isDiscardableItem(ItemStack stack) {
      if (stack == null || stack.getItem() == null) {
         return false;
      }
      Item item = stack.getItem();
      if (item instanceof ItemBlock) {
         return !this.isSuitablePlacementBlock((ItemBlock)item);
      }
      if (item instanceof ItemPotion) {
         List<PotionEffect> effects = ((ItemPotion)item).getEffects(stack);
         if (effects == null || effects.isEmpty()) {
            return true;
         }
         for (PotionEffect effect : effects) {
            if (BENEFICIAL_POTION_IDS.contains(effect.getPotionID())) {
               return false;
            }
         }
         return true;
      }
      if (item instanceof ItemFishingRod
         || item instanceof ItemSnowball
         || item instanceof ItemEgg
         || item instanceof ItemBucket
         || item instanceof ItemEnderPearl) {
         return false;
      }
      if (item instanceof ItemFood && item != Items.spider_eye) {
         return false;
      }
      return item != Items.nether_star;
   }

   private boolean isPlaceableBlockStack(ItemStack stack) {
      return stack != null
         && stack.stackSize >= 1
         && stack.getItem() instanceof ItemBlock
         && this.isSuitablePlacementBlock((ItemBlock)stack.getItem());
   }

   private boolean isSuitablePlacementBlock(ItemBlock item) {
      Block block = item.getBlock();
      return !isInteractable(block) && isSuitableFullBlock(block);
   }

   private static boolean isInteractable(Block block) {
      return block instanceof BlockContainer
         || block instanceof BlockWorkbench
         || block instanceof BlockAnvil
         || block instanceof BlockBed
         || block instanceof BlockDoor && block.getMaterial() == Material.iron
         || block instanceof BlockTrapDoor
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

   // ---------------------------------------------------------------------
   // Soup / potion
   // ---------------------------------------------------------------------

   private boolean canConsume() {
      KillAura aura = MoonClient.getInstance().getModuleManager().getByClass(KillAura.class);
      return aura == null || aura.getTargetSelector() == null || aura.getTargetSelector().getTarget() == null;
   }

   private boolean armPotion() {
      int slot = -1;
      boolean allowed = this.allowedPotions.isSelected(PotionType.INSTANT_HEAL);
      float health = minecraft.thePlayer.getHealth();
      int activation = this.activationHealth.getValue();

      if (allowed && health <= activation) {
         slot = this.findPotionSlot(Potion.heal.getId());
      }
      if (slot == -1
         && this.allowedPotions.isSelected(PotionType.REGENERATION)
         && !minecraft.thePlayer.isPotionActive(Potion.regeneration)
         && health <= activation) {
         slot = this.findPotionSlot(Potion.regeneration.getId());
      }
      if (slot == -1
         && this.allowedPotions.isSelected(PotionType.SPEED)
         && !minecraft.thePlayer.isPotionActive(Potion.moveSpeed)) {
         slot = this.findPotionSlot(Potion.moveSpeed.getId());
      }
      if (slot == -1
         && this.allowedPotions.isSelected(PotionType.RESISTANCE)
         && !minecraft.thePlayer.isPotionActive(Potion.resistance)) {
         slot = this.findPotionSlot(Potion.resistance.getId());
      }
      if (slot == -1) {
         return false;
      }

      if (slot > 8) {
         int hotbar = this.findHotbarSlot(InventoryItemType.POTION);
         if (hotbar < 0) {
            return false;
         }
         this.clickPlayerInventorySlot(InventoryManager.inventoryIndexToContainerSlot(slot), hotbar, 2);
         slot = hotbar;
      }
      this.pendingPotionSlot = slot;
      this.potionDelay.reset();
      return true;
   }

   private void finishPotionThrow(UpdateEvent event) {
      if (!minecraft.thePlayer.onGround) {
         event.setPitch(90.0F);
         return;
      }
      if (minecraft.thePlayer.lastReportedPitch != 90.0F) {
         event.setPitch(90.0F);
         return;
      }

      int potionSlot = this.pendingPotionSlot;
      if (potionSlot < 0 || potionSlot > 8) {
         this.resetPotion();
         return;
      }
      ItemStack potion = minecraft.thePlayer.inventory.getStackInSlot(potionSlot);
      if (potion == null || !(potion.getItem() instanceof ItemPotion)) {
         this.resetPotion();
         return;
      }

      int restore = minecraft.thePlayer.inventory.currentItem;
      this.setHeldItem(potionSlot);
      minecraft.thePlayer.sendQueue.addToSendQueue(new C08PacketPlayerBlockPlacement(minecraft.thePlayer.getHeldItem()));
      this.setHeldItem(restore);

      this.pendingPotionSlot = -1;
      this.throwPotion = false;
      this.potionDelay.reset();
      this.potionCooldown.reset();
   }

   private void resetPotion() {
      this.pendingPotionSlot = -1;
      this.throwPotion = false;
   }

   private void doSoup() {
      int soup = this.findSoupSlot();
      if (soup == -1 || !(minecraft.thePlayer.getHealth() + 1.0F <= this.soupHealth.getValue())) {
         return;
      }

      if (soup > 8) {
         int hotbar = this.findHotbarSlot(InventoryItemType.SOUP);
         if (hotbar < 0) {
            return;
         }
         this.clickPlayerInventorySlot(InventoryManager.inventoryIndexToContainerSlot(soup), hotbar, 2);
         soup = hotbar;
      }

      int restore = minecraft.thePlayer.inventory.currentItem;
      this.setHeldItem(soup);
      ItemStack held = minecraft.thePlayer.getHeldItem();
      if (held == null || !(held.getItem() instanceof ItemSoup)) {
         this.setHeldItem(restore);
         return;
      }
      minecraft.thePlayer.sendQueue.addToSendQueue(new C08PacketPlayerBlockPlacement(held));
      this.setHeldItem(restore);
      minecraft.thePlayer.sendQueue.addToSendQueue(
         new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.DROP_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN)
      );
      this.soupDelay.reset();
      this.potionCooldown.reset();
   }

   private int findPotionSlot(int potionId) {
      for (int slot = 0; slot < 36; slot++) {
         ItemStack stack = minecraft.thePlayer.inventory.getStackInSlot(slot);
         if (stack == null || !(stack.getItem() instanceof ItemPotion)) {
            continue;
         }
         if (!ItemPotion.isSplash(stack.getMetadata())) {
            continue;
         }
         List<PotionEffect> effects = ((ItemPotion)stack.getItem()).getEffects(stack);
         if (effects == null) {
            continue;
         }
         for (PotionEffect effect : effects) {
            if (effect.getPotionID() == potionId) {
               return slot;
            }
         }
      }
      return -1;
   }

   private int findSoupSlot() {
      for (int slot = 0; slot < 36; slot++) {
         ItemStack stack = minecraft.thePlayer.inventory.getStackInSlot(slot);
         if (stack != null && stack.getItem() instanceof ItemSoup) {
            return slot;
         }
      }
      return -1;
   }

   private int findHotbarSlot(InventoryItemType type) {
      for (int slot = 0; slot < 9; slot++) {
         if (type.matches(minecraft.thePlayer.inventory.getStackInSlot(slot))) {
            return slot;
         }
      }
      Set<Integer> reserved = this.reservedHotbarSlots();
      for (int slot = 0; slot < 9; slot++) {
         if (minecraft.thePlayer.inventory.getStackInSlot(slot) == null && !reserved.contains(slot)) {
            return slot;
         }
      }
      return 8;
   }

   private Set<Integer> reservedHotbarSlots() {
      HashSet<Integer> out = new HashSet<>();
      for (IntegerSetting setting : new IntegerSetting[]{
         this.swordSlot, this.pickaxeSlot, this.shovelSlot, this.axeSlot, this.blocksSlot, this.gappleSlot
      }) {
         int value = setting.getValue() - 1;
         if (value >= 0 && value <= 8) {
            out.add(value);
         }
      }
      return out;
   }

   private void setHeldItem(int slot) {
      minecraft.thePlayer.inventory.currentItem = slot;
      minecraft.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(slot));
   }

   // ---------------------------------------------------------------------
   // Environment
   // ---------------------------------------------------------------------

   private boolean isInventoryGuiOpen() {
      return minecraft.currentScreen instanceof GuiInventory
         && ((GuiInventory)minecraft.currentScreen).inventorySlots instanceof ContainerPlayer;
   }

   private boolean isSupportedGameMode() {
      if (minecraft.playerController == null) {
         return false;
      }
      WorldSettings.GameType gameType = minecraft.playerController.getCurrentGameType();
      return gameType == WorldSettings.GameType.SURVIVAL || gameType == WorldSettings.GameType.ADVENTURE;
   }

   public enum SortMode implements DisplayNameProvider {
      LEGACY("Legacy"),
      INSTANT("Instant");

      private final String name;

      SortMode(String name) {
         this.name = name;
      }

      @Override
      public String displayName() {
         return this.name;
      }
   }

   /** Kept for compatibility with Moon's ack helper and old configs. */
   public enum InventoryMode implements DisplayNameProvider {
      NONE("None"),
      OPEN("Open Only"),
      SPOOF("Spoof");

      private final String name;

      InventoryMode(String name) {
         this.name = name;
      }

      @Override
      public String displayName() {
         return this.name;
      }
   }

   public enum PotionType implements DisplayNameProvider {
      INSTANT_HEAL("Instant Heal"),
      RESISTANCE("Resistance"),
      REGENERATION("Regeneration"),
      SPEED("Speed");

      private final String name;

      PotionType(String name) {
         this.name = name;
      }

      @Override
      public String displayName() {
         return this.name;
      }
   }
}
