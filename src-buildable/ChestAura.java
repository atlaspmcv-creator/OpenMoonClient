import com.moon.events.subscription.Subscribe;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.block.BlockChest;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

/**
 * ChestAura, adapted from Adapt Advanced's ChestAura.
 *
 * <p>Every tick this scans a sphere around the player and right-clicks the first chest it has not
 * opened yet. Opened chest positions are remembered until the world changes; toggling the module
 * off and on also clears them. It opens one chest at a time: while any GUI is open it waits, and after a
 * right-click it waits up to {@link #OPEN_TIMEOUT_TICKS} ticks for the chest GUI before trying the
 * next chest.
 *
 * <p>Adapt declared a "through walls" setting but never used it. Here it is wired up: with the
 * setting off (the default) the client needs a clear line from its eyes to the chest centre; with
 * it on the chest is opened through walls.
 */
public class ChestAura extends Module {
   /** ~1.5 s: how long to wait for the server's open-window packet before moving on. */
   private static final int OPEN_TIMEOUT_TICKS = 30;
   private static final EnumFacing[] HORIZONTALS = new EnumFacing[]{
      EnumFacing.NORTH, EnumFacing.SOUTH, EnumFacing.EAST, EnumFacing.WEST
   };

   private final FloatSetting radius = FloatSetting.builder("radius")
      .range("Radius", 4.0F, 3.0F, 6.0F, 0.5F)
      .tooltip("How far around the player chests are searched")
      .build();
   private final BooleanSetting throughWalls = BooleanSetting.builder("through-walls")
      .defaultValue("Through walls", false)
      .tooltip("Open chests without a clear line of sight")
      .build();
   private final BooleanSetting swing = BooleanSetting.builder("swing")
      .defaultValue("Swing", true)
      .tooltip("Play the arm swing animation when opening a chest")
      .build();

   /** Block positions already opened in this world, encoded with {@link BlockPos#toLong()}. */
   private final Set<Long> opened = new HashSet<>();
   /** The world the {@link #opened} set belongs to; used to detect world changes. */
   private Object world;
   /** Number of ticks left to wait for a chest GUI after the last right-click. */
   private int pendingOpenTicks;

   /** Convenience constructor using Moon's default module metadata. */
   public ChestAura() {
      this("ChestAura", "Chest Aura", "Automatically opens nearby chests", ModuleCategory.PLAYER);
   }

   /** Standard Moon module constructor, used by the module registry. */
   public ChestAura(String name, String fancyName, String description, ModuleCategory category) {
      super(name, fancyName, description, category);
   }

   @Override
   public void onEnable() {
      this.reset();
   }

   @Override
   public void onDisable() {
      this.reset();
   }

   @Subscribe
   public void onTick(TickEvent event) {
      if (event.getPhase() != TickEvent.a.PRE) {
         return;
      }

      EntityPlayerSP player = minecraft.thePlayer;
      if (!this.isEnabled() || player == null || minecraft.theWorld == null || minecraft.getNetHandler() == null) {
         return;
      }

      // World change: forget every chest opened in the previous world.
      if (minecraft.theWorld != this.world) {
         this.world = minecraft.theWorld;
         this.opened.clear();
         this.pendingOpenTicks = 0;
      }

      // A chest GUI is open: the open succeeded. Wait for it to close (ChestStealer/player).
      if (minecraft.currentScreen instanceof GuiChest) {
         this.pendingOpenTicks = 0;
         return;
      }
      // One at a time: wait while any other container or screen is open.
      if (minecraft.currentScreen != null) {
         return;
      }
      // A right-click was sent but the GUI has not appeared yet: do not race ahead.
      if (this.pendingOpenTicks > 0) {
         --this.pendingOpenTicks;
         return;
      }

      float searchRadius = this.radius.getValue();
      for (BlockPos chest : this.findChests(player, searchRadius)) {
         if (this.opened.contains(chest.toLong())) {
            continue;
         }
         if (!this.throughWalls.getValue() && !this.canSee(player, chest)) {
            continue;
         }

         boolean clicked = minecraft.playerController.onPlayerRightClick(
            player, minecraft.theWorld, player.getHeldItem(), chest, EnumFacing.DOWN, new Vec3(0.0, 0.0, 0.0)
         );
         if (!clicked) {
            // Out of reach or otherwise not activatable: try the next chest instead of
            // remembering a chest that was never opened.
            continue;
         }

         if (this.swing.getValue()) {
            player.swingItem();
         } else {
            minecraft.getNetHandler().addToSendQueue(new C0APacketAnimation());
         }

         this.markOpened(chest);
         this.pendingOpenTicks = OPEN_TIMEOUT_TICKS;
         return; // one chest per tick
      }
   }

   /** Collects every chest block within {@code searchRadius} of the player. */
   private List<BlockPos> findChests(EntityPlayerSP player, float searchRadius) {
      List<BlockPos> chests = new ArrayList<>();
      int r = MathHelper.ceiling_float_int(searchRadius);
      int px = MathHelper.floor_double(player.posX);
      int py = MathHelper.floor_double(player.posY);
      int pz = MathHelper.floor_double(player.posZ);
      double radiusSq = (double) searchRadius * (double) searchRadius;

      for (int x = px - r; x <= px + r; ++x) {
         for (int z = pz - r; z <= pz + r; ++z) {
            for (int y = py - r; y <= py + r; ++y) {
               BlockPos pos = new BlockPos(x, y, z);
               if (player.getDistanceSqToCenter(pos) > radiusSq) {
                  continue;
               }
               if (!(minecraft.theWorld.getBlockState(pos).getBlock() instanceof BlockChest)) {
                  continue;
               }
               chests.add(pos);
            }
         }
      }

      return chests;
   }

   /** A clear line from the player's eyes to the chest centre (no block in the way before it). */
   private boolean canSee(EntityPlayerSP player, BlockPos chest) {
      Vec3 eyes = new Vec3(player.posX, player.posY + player.getEyeHeight(), player.posZ);
      Vec3 center = new Vec3(chest.getX() + 0.5, chest.getY() + 0.5, chest.getZ() + 0.5);
      MovingObjectPosition hit = minecraft.theWorld.rayTraceBlocks(eyes, center, false, true, false);
      return hit == null || hit.getBlockPos() == null || hit.getBlockPos().equals(chest);
   }

   /**
    * Remembers a chest as opened. Both halves of a double chest are remembered, because opening
    * either half opens the one shared container and the second half would otherwise be re-opened
    * after the GUI closes.
    */
   private void markOpened(BlockPos chest) {
      this.opened.add(chest.toLong());
      for (EnumFacing facing : HORIZONTALS) {
         BlockPos neighbour = chest.offset(facing);
         if (minecraft.theWorld.getBlockState(neighbour).getBlock() instanceof BlockChest) {
            this.opened.add(neighbour.toLong());
         }
      }
   }

   private void reset() {
      this.opened.clear();
      this.pendingOpenTicks = 0;
      this.world = null;
   }
}
