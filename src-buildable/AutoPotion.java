import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

/**
 * AutoPotion ported from Adapt Advanced's AutoPotionModule to Moon Client 4.1.0.
 *
 * <p>While in combat and inside a health band it throws a positive splash potion straight down so it lands
 * under the player's feet, and optionally drinks a positive drinkable potion as a last resort. A splash
 * potion that is only in the inventory is swapped into a spare hotbar slot, thrown, and swapped back in
 * the same tick. The hotbar slot spoof keeps the client's held slot in sync with {@code PlayerControllerMP}
 * so later vanilla interactions do not send a stale {@code C09PacketHeldItemChange}.
 *
 * <p>This is a behavioural port, not a line-for-line copy: Moon has no outgoing-packet buffer and no
 * public KillAura target accessor, so the combat test and the "movement module" guard are implemented
 * against Moon's module registry and player state. See notes/autopotion-port.md.
 */
public final class AutoPotion extends Module {
    /** Potions that grant one of these effects are worth using. */
    public final BooleanSetting heal = BooleanSetting.builder("heal")
       .defaultValue("Heal", true)
       .tooltip("Use Instant Health splash potions while missing health")
       .build();
    public final BooleanSetting regen = BooleanSetting.builder("regen")
       .defaultValue("Regeneration", true)
       .build();
    public final BooleanSetting speed = BooleanSetting.builder("speed")
       .defaultValue("Speed", false)
       .build();
    public final BooleanSetting strength = BooleanSetting.builder("strength")
       .defaultValue("Strength", false)
       .build();
    public final BooleanSetting resistance = BooleanSetting.builder("resistance")
       .defaultValue("Resistance", true)
       .build();

    /** Ignore the health band: use a wanted potion as soon as one is available. */
    public final BooleanSetting instant = BooleanSetting.builder("instant")
       .defaultValue("Instant", false)
       .build();
    public final IntegerSetting minHealth = IntegerSetting.builder("min-health")
       .range("Min Health", 1, 0, 20, 1)
       .visibility(() -> !this.instant.getValue())
       .build();
    public final IntegerSetting maxHealth = IntegerSetting.builder("max-health")
       .range("Max Health", 14, 0, 20, 1)
       .visibility(() -> !this.instant.getValue())
       .build();
    public final IntegerSetting delay = IntegerSetting.builder("delay")
       .range("Delay", 500, 0, 3000, 50)
       .tooltip("Milliseconds between actions")
       .build();
    public final BooleanSetting combatOnly = BooleanSetting.builder("combat-only")
       .defaultValue("Combat Only", true)
       .build();
    public final BooleanSetting inventory = BooleanSetting.builder("inventory")
       .defaultValue("Inventory", true)
       .tooltip("Swap splash potions that are only in the inventory through a spare hotbar slot")
       .build();
    public final BooleanSetting useDrinkable = BooleanSetting.builder("use-drinkable")
       .defaultValue("Use Drinkable", false)
       .tooltip("Drink a positive potion from the hotbar when no splash potion is available")
       .build();

    private static final long RETRY_MS = 3000L;
    private static final long HEAL_RETRY_MS = 1000L;
    private static final long WHY_INTERVAL_MS = 3000L;

    private final Map<Integer, Long> thrownFor = new HashMap<>();
    private long lastThrow;
    private long lastWhy;
    private int phase;              // 0 idle, 1 armed (rotation next), 2 throw after the movement packet
    private int swapInv = -1;       // inventory slot (9-35) the potion came from
    private int swapHotbar = -1;    // hotbar slot (0-8) it was swapped into
    private ItemStack swapDisplaced;
    private ItemStack swapPotion;
    private int throwSlot = -1;     // hotbar slot (0-8) the potion is thrown from
    private int restoreSlot = -1;   // held slot to put back
    private int drinkRestore = -1;  // held slot to restore after a drink
    private Object world;

    public AutoPotion(String name, String fancyName, String description, ModuleCategory category) {
       super(name, fancyName, description, category);
    }

    @Override
    public void onEnable() {
       this.phase = 0;
       this.drinkRestore = -1;
       this.world = null;
       this.clearSwap();
       super.onEnable();
    }

    @Override
    public void onDisable() {
       EntityPlayerSP player = minecraft.thePlayer;
       this.phase = 0;
       if (this.drinkRestore >= 0 && player != null) {
          player.inventory.currentItem = this.drinkRestore;
          if (minecraft.playerController != null) {
             minecraft.playerController.syncCurrentPlayItem();
          } else {
             this.send(new C09PacketHeldItemChange(this.drinkRestore));
          }
       }
       this.drinkRestore = -1;
       this.swapBack();
       this.clearSwap();
       super.onDisable();
    }

    @Subscribe
    public void onTick(TickEvent event) {
       if (event.getPhase() != TickEvent.a.PRE) {
          return;
       }

       this.setSuffix(this.phase != 0 ? "Throwing" : this.drinkRestore >= 0 ? "Drinking" : "");

       EntityPlayerSP player = minecraft.thePlayer;
       if (!this.isEnabled() || player == null || minecraft.theWorld == null || minecraft.getNetHandler() == null || player.isDead || player.getHealth() <= 0.0F) {
          this.phase = 0;
          this.drinkRestore = -1;
          return;
       }
       if (minecraft.theWorld != this.world) {
          this.world = minecraft.theWorld;
          this.phase = 0;
          this.drinkRestore = -1;
          this.clearSwap();
       }

       // A drink is in progress: wait for it to finish, then put the held slot back.
       if (this.drinkRestore >= 0) {
          if (player.isUsingItem()) {
             return;
          }
          int restore = this.drinkRestore;
          this.drinkRestore = -1;
          player.inventory.currentItem = restore;
          if (minecraft.playerController != null) {
             minecraft.playerController.syncCurrentPlayItem();
          } else {
             this.send(new C09PacketHeldItemChange(restore));
          }
          this.lastThrow = System.currentTimeMillis();
          return;
       }

       // A throw armed on a previous tick never reached its rotation: drop it and undo the swap.
       if (this.phase != 0) {
          this.phase = 0;
          this.swapBack();
       }

       if (System.currentTimeMillis() - this.lastThrow < this.delay.getValue()) {
          return;
       }
       if (!this.inCombat()) {
          return;
       }
       if (!this.inBand(player)) {
          return;
       }

       // Potions land under the feet. In the air this only works when the ground is close (a hop).
       if (!player.onGround && !this.solidBelow(player, 3)) {
          this.why("you are more than 3 blocks above the ground");
          return;
       }
       if (!this.solidBelow(player, 6)) {
          this.why("there is no ground under your feet");
          return;
       }
       if (this.movementModuleOn()) {
          this.why("a movement or packet module is active");
          return;
       }

       // 1) A splash potion in the hotbar.
       for (int slot = 0; slot <= 8; slot++) {
          if (this.isPotion(player.inventory.mainInventory[slot], true)) {
             this.throwSlot = slot;
             this.restoreSlot = player.inventory.currentItem;
             this.phase = 1;
             return;
          }
       }

       // 2) A splash potion only in the inventory: swap it into a spare hotbar slot, throw, swap back.
       if (this.inventory.getValue() && (minecraft.currentScreen == null || minecraft.currentScreen instanceof GuiInventory)) {
          for (int slot = 9; slot <= 35; slot++) {
             if (this.isPotion(player.inventory.mainInventory[slot], true)) {
                if (this.startInventoryThrow(player, slot)) {
                   return;
                }
                break;
             }
          }
       }

       // 3) Last resort: a positive drinkable potion from the hotbar.
       if (!this.useDrinkable.getValue()) {
          this.why("no suitable splash potion is available");
          return;
       }
       for (int slot = 0; slot <= 8; slot++) {
          if (this.isPotion(player.inventory.mainInventory[slot], false)) {
             this.startDrink(player, slot);
             return;
          }
       }
    }

    /**
     * The tick's own movement packet carries pitch 90. Registered at LOWEST so it runs after KillAura and
     * other rotation providers; only the pitch is replaced, their yaw is kept.
     */
    @Subscribe(priority = Priority.LOWEST)
    public void onUpdate(UpdateEvent event) {
       if (!this.isEnabled() || minecraft.thePlayer == null) {
          return;
       }
       if (event.getPhase() == UpdateEvent.Phase.PRE) {
          if (this.phase != 1) {
             return;
          }
          // A higher-priority module cancelled the movement packet in this tick: do not throw with a stale look.
          if (event.isCancelled()) {
             this.phase = 0;
             this.swapBack();
             return;
          }
          event.setPitch(90.0F);
          this.phase = 2;
       } else if (event.getPhase() == UpdateEvent.Phase.POST && this.phase == 2) {
          this.phase = 0;
          EntityPlayerSP player = minecraft.thePlayer;
          if (player != null && player.inventory.currentItem == this.restoreSlot) {
             this.throwFrom(this.throwSlot);
             this.lastThrow = System.currentTimeMillis();
          }
          this.swapBack();
       }
    }

    private boolean inCombat() {
       if (!this.combatOnly.getValue()) {
          return true;
       }
       EntityPlayerSP player = minecraft.thePlayer;
       if (player == null) {
          return false;
       }
       // Being attacked recently is combat even if KillAura is off.
       if (player.hurtTime > 0 || player.getLastAttackerTime() > 0) {
          return true;
       }
       KillAura aura = MoonClient.getInstance().getModuleManager() == null
          ? null
          : MoonClient.getInstance().getModuleManager().getByClass(KillAura.class);
       if (aura == null || !aura.isEnabled()) {
          return false;
       }
       return this.hasNearbyTarget(player);
    }

    /** Moon's KillAura does not expose its target, so approximate "has a target" with a nearby visible living entity. */
    private boolean hasNearbyTarget(EntityPlayerSP player) {
       AxisAlignedBB box = player.getEntityBoundingBox().expand(6.0, 3.0, 6.0);
       for (EntityLivingBase entity : minecraft.theWorld.getEntitiesWithinAABB(EntityLivingBase.class, box)) {
          if (entity != player && !(entity instanceof EntityArmorStand) && entity.isEntityAlive() && entity.canEntityBeSeen(player)) {
             return true;
          }
       }
       return false;
    }

    private boolean inBand(EntityPlayerSP player) {
       if (this.instant.getValue()) {
          return true;
       }
       float health = player.getHealth();
       if (health >= player.getMaxHealth()) {
          return false;
       }
       return health >= this.minHealth.getValue() && health <= this.maxHealth.getValue();
    }

    private boolean wantEffect(int id) {
       if (this.recentlyThrown(id)) {
          return false;
       }
       EntityPlayerSP player = minecraft.thePlayer;
       if (id == Potion.heal.getId()) {
          return this.heal.getValue() && player.getHealth() < player.getMaxHealth();
       }
       if (id == Potion.regeneration.getId()) {
          return this.regen.getValue() && !player.isPotionActive(Potion.regeneration);
       }
       if (id == Potion.moveSpeed.getId()) {
          return this.speed.getValue() && !player.isPotionActive(Potion.moveSpeed);
       }
       if (id == Potion.damageBoost.getId()) {
          return this.strength.getValue() && !player.isPotionActive(Potion.damageBoost);
       }
       if (id == Potion.resistance.getId()) {
          return this.resistance.getValue() && !player.isPotionActive(Potion.resistance);
       }
       return false;
    }

    private boolean recentlyThrown(int id) {
       Long at = this.thrownFor.get(id);
       if (at == null) {
          return false;
       }
       long wait = id == Potion.heal.getId() ? HEAL_RETRY_MS : RETRY_MS;
       return System.currentTimeMillis() - at < wait;
    }

    private boolean isPotion(ItemStack stack, boolean splash) {
       if (stack == null || stack.stackSize <= 0 || !(stack.getItem() instanceof ItemPotion)) {
          return false;
       }
       if (ItemPotion.isSplash(stack.getMetadata()) != splash) {
          return false;
       }
       List<PotionEffect> effects = ((ItemPotion) stack.getItem()).getEffects(stack);
       if (effects == null || effects.isEmpty()) {
          return false;
       }
       boolean wanted = false;
       for (PotionEffect effect : effects) {
          Potion potion = potionById(effect.getPotionID());
          // Never put a harmful effect on ourselves, even if the potion also has a good one.
          if (potion != null && potion.isBadEffect()) {
             return false;
          }
          if (this.wantEffect(effect.getPotionID())) {
             wanted = true;
          }
       }
       return wanted;
    }

    private static Potion potionById(int id) {
       Potion[] types = Potion.potionTypes;
       return id >= 0 && id < types.length ? types[id] : null;
    }

    private boolean solidBelow(EntityPlayerSP player, int depth) {
       Vec3 from = new Vec3(player.posX, player.posY + 0.1, player.posZ);
       MovingObjectPosition hit = minecraft.theWorld.rayTraceBlocks(from, from.addVector(0.0, -depth, 0.0), false, true, false);
       return hit != null && hit.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK;
    }

    private boolean movementModuleOn() {
       return this.moduleEnabled(Flight.class)
          || this.moduleEnabled(LongJump.class)
          || this.moduleEnabled(Phase.class)
          || this.moduleEnabled(Blink.class);
    }

    private boolean moduleEnabled(Class<? extends Module> type) {
       if (MoonClient.getInstance().getModuleManager() == null) {
          return false;
       }
       Module module = MoonClient.getInstance().getModuleManager().getByClass(type);
       return module != null && module.isEnabled();
    }

    /**
     * Throw from a hotbar slot after the tick's movement packet. The held slot is spoofed through
     * PlayerControllerMP so its tracked slot stays in sync with the server.
     */
    private void throwFrom(int slot) {
       EntityPlayerSP player = minecraft.thePlayer;
       if (player == null || slot < 0 || slot > 8) {
          return;
       }
       ItemStack held = player.inventory.mainInventory[slot];
       if (held == null || !this.isPotion(held, true)) {
          return;
       }

       List<PotionEffect> effects = ((ItemPotion) held.getItem()).getEffects(held);
       if (effects != null) {
          long now = System.currentTimeMillis();
          for (PotionEffect effect : effects) {
             this.thrownFor.put(effect.getPotionID(), now);
          }
       }

       int heldSlot = player.inventory.currentItem;
       boolean changed = slot != heldSlot;
       if (changed) {
          player.inventory.currentItem = slot;
          if (minecraft.playerController != null) {
             minecraft.playerController.syncCurrentPlayItem();
          } else {
             this.send(new C09PacketHeldItemChange(slot));
          }
       }

       this.send(new C08PacketPlayerBlockPlacement(held));

       if (changed) {
          player.inventory.currentItem = heldSlot;
          if (minecraft.playerController != null) {
             minecraft.playerController.syncCurrentPlayItem();
          } else {
             this.send(new C09PacketHeldItemChange(heldSlot));
          }
       }
    }

    /**
     * Swaps an inventory splash potion into a hotbar slot. Empty slots are preferred; a non-sword slot is
     * the fallback. A sword is never used, so a failed swap-back cannot move the player's weapon.
     */
    private boolean startInventoryThrow(EntityPlayerSP player, int inventorySlot) {
       if (minecraft.playerController == null) {
          return false;
       }
       int target = this.swapTarget(player);
       if (target < 0) {
          return false;
       }

       ItemStack potion = player.inventory.mainInventory[inventorySlot];
       ItemStack displaced = player.inventory.mainInventory[target];
       int window = player.inventoryContainer.windowId;
       minecraft.playerController.windowClick(window, inventorySlot, target, 2, player);

       ItemStack now = player.inventory.mainInventory[target];
       if (now == null || !sameItem(now, potion)) {
          // The server did not perform the swap as expected; do not arm a throw from this slot.
          return false;
       }

       this.swapInv = inventorySlot;
       this.swapHotbar = target;
       this.swapDisplaced = displaced;
       this.swapPotion = potion;
       this.throwSlot = target;
       this.restoreSlot = player.inventory.currentItem;
       this.phase = 1;
       return true;
    }

    private int swapTarget(EntityPlayerSP player) {
       int held = player.inventory.currentItem;
       int fallback = -1;
       for (int slot = 0; slot <= 8; slot++) {
          if (slot == held) {
             continue;
          }
          ItemStack stack = player.inventory.mainInventory[slot];
          if (stack == null) {
             return slot;
          }
          if (fallback < 0 && !(stack.getItem() instanceof ItemSword)) {
             fallback = slot;
          }
       }
       return fallback;
    }

    private void startDrink(EntityPlayerSP player, int slot) {
       if (minecraft.playerController == null) {
          return;
       }
       ItemStack stack = player.inventory.mainInventory[slot];
       if (stack == null || !this.isPotion(stack, false)) {
          return;
       }
       this.drinkRestore = player.inventory.currentItem;
       player.inventory.currentItem = slot;
       // Vanilla path: syncs C09 if needed, sends C08 and starts the client-side use animation.
       minecraft.playerController.sendUseItem(player, minecraft.theWorld, stack);
    }

    /** Puts the inventory potion's slot back the way it was. */
    private void swapBack() {
       EntityPlayerSP player = minecraft.thePlayer;
       if (this.swapInv < 0 || player == null || minecraft.playerController == null) {
          this.clearSwap();
          return;
       }

       int window = player.inventoryContainer.windowId;
       ItemStack here = player.inventory.mainInventory[this.swapInv];
       // An item that arrived during the switch (a pickup) must not be carried back into the hotbar.
       if (here != null && !sameItem(here, this.swapDisplaced) && !sameItem(here, this.swapPotion)) {
          ChatUtils.sendMessage("<gray>[AutoPotion] Dropped an item that arrived during the inventory switch.");
          minecraft.playerController.windowClick(window, this.swapInv, 1, 4, player);
          this.clearSwap();
          return;
       }

       minecraft.playerController.windowClick(window, this.swapInv, this.swapHotbar, 2, player);
       this.clearSwap();
    }

    private void clearSwap() {
       this.swapInv = -1;
       this.swapHotbar = -1;
       this.swapDisplaced = null;
       this.swapPotion = null;
    }

    private static boolean sameItem(ItemStack first, ItemStack second) {
       return first != null && second != null && first.getItem() == second.getItem() && first.getMetadata() == second.getMetadata();
    }

    private void why(String reason) {
       long now = System.currentTimeMillis();
       if (now - this.lastWhy < WHY_INTERVAL_MS) {
          return;
       }
       this.lastWhy = now;
       ChatUtils.sendMessage("<gray>[AutoPotion] Not throwing: " + reason + ".");
    }

    private void send(Packet<?> packet) {
       if (minecraft.getNetHandler() != null) {
          minecraft.getNetHandler().addToSendQueue(packet);
       }
    }
}
