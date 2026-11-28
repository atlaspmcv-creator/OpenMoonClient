import com.moon.events.subscription.Subscribe;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;

/**
 * Jesus: two ways to cross liquids on NoCheatPlus 3.15.x.
 *
 * <p><b>Vanilla</b> is the source-derived bypass. NCP's waterwalk branch in
 * {@code SurvivalFly} only fires when the current and previous move both have
 * {@code yDistance == 0.0} exactly, the player is not on ground, both feet blocks
 * are liquid and the head is not obstructed. Setting a tiny upward motion each
 * tick (0.02 by default) keeps every delta non-zero while staying far below
 * {@code Magic.swimBaseSpeedV()} (0.135), so NCP treats it as ordinary liquid
 * movement. Horizontal speed is clamped to 0.1/tick, just under the 0.104/tick
 * liquid allowance ({@code 0.5203619909502263 * walkSpeed} with swimming speed
 * 100).</p>
 *
 * <p><b>NCP 3.15.3</b> places real blocks into the water instead, paced inside
 * the FastPlace envelope (22 per two seconds, 6 per 500 ms).</p>
 */
public class Jesus extends Module {
   public final EnumSetting<Mode> mode = EnumSetting.builder("mode", Mode.class)
      .defaultValue("Mode", Mode.VANILLA)
      .tooltip("Vanilla hovers on a tiny non-zero Y delta; NCP 3.15.3 places real blocks instead")
      .build();
   public final FloatSetting hoverSpeed = FloatSetting.builder("hover-speed")
      .range("Hover speed", 0.1F, 0.05F, 0.15F, 0.01F)
      .tooltip("Horizontal speed per tick while hovering. NCP 3.15.x allows ~0.104/tick with the swim friction")
      .visibility(() -> this.mode.getValue() == Mode.VANILLA)
      .build();
   public final FloatSetting hoverMotion = FloatSetting.builder("hover-motion")
      .range("Hover motion", 0.02F, 0.001F, 0.13F, 0.001F)
      .tooltip("Upward motion per tick. Must be non-zero and <= 0.135, which is NCP's liquid vertical allowance")
      .visibility(() -> this.mode.getValue() == Mode.VANILLA)
      .build();
   public final BooleanSetting includeLava = BooleanSetting.builder("include-lava")
      .defaultValue("Include lava", false)
      .visibility(() -> this.mode.getValue() == Mode.VANILLA)
      .build();
   public final IntegerSetting placeDelay = IntegerSetting.builder("place-delay")
      .range("Place delay", 4, 1, 10, 1)
      .tooltip("Ticks between placements. 4 = ~5 blocks/s, under NCP 3.15.x FastPlace (6 per 500 ms)")
      .visibility(() -> this.mode.getValue() == Mode.NCP_3_15_3)
      .build();
   public final BooleanSetting climb = BooleanSetting.builder("climb")
      .defaultValue("Climb water", true)
      .tooltip("Places into the water block at your feet so you rise like on a ladder")
      .visibility(() -> this.mode.getValue() == Mode.NCP_3_15_3)
      .build();
   public final BooleanSetting walk = BooleanSetting.builder("walk")
      .defaultValue("Walk on water", true)
      .tooltip("Places the next block ahead at the surface while you are standing on the bridge")
      .visibility(() -> this.mode.getValue() == Mode.NCP_3_15_3)
      .build();
   public final BooleanSetting autoJump = BooleanSetting.builder("auto-jump")
      .defaultValue("Auto jump", true)
      .tooltip("Hops when the next surface block is water, so forward motion never stalls")
      .visibility(() -> this.mode.getValue() == Mode.NCP_3_15_3)
      .build();
   public final BooleanSetting requireJump = BooleanSetting.builder("require-jump")
      .defaultValue("Only while jumping", false)
      .tooltip("Only place while the jump key is held")
      .visibility(() -> this.mode.getValue() == Mode.NCP_3_15_3)
      .build();

   private final ScaffoldBlockSearch search = new ScaffoldBlockSearch();
   private int delayTicks;

   public Jesus(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Override
   public void onEnable() {
      this.delayTicks = 0;
   }

   @Override
   public void onDisable() {
      this.delayTicks = 0;
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() != TickEvent.a.PRE) {
         return;
      }
      if (minecraft.thePlayer == null || minecraft.theWorld == null) {
         return;
      }

      this.setSuffix(this.mode.getValue().displayName());
      if (this.delayTicks > 0) {
         this.delayTicks--;
      }

      if (this.mode.getValue() != Mode.NCP_3_15_3) {
         return;
      }

      boolean inWater = minecraft.thePlayer.isInWater();
      if (this.requireJump.getValue() && !minecraft.gameSettings.keyBindJump.isKeyDown()) {
         return;
      }

      if (this.autoJump.getValue() && minecraft.thePlayer.onGround && this.waterAhead()) {
         minecraft.thePlayer.jump();
      }

      if (!inWater && !this.isLiquidAt(this.targetPos())) {
         return;
      }
      if (this.delayTicks > 0) {
         return;
      }
      if (this.placeAt(this.targetPos())) {
         this.delayTicks = this.placeDelay.getValue();
      }
   }

   /**
    * Vanilla jesus: NCP 3.15.3's waterwalk branch only fires when both the current
    * and previous move have yDistance exactly 0.0. A tiny non-zero hover motion
    * keeps both deltas non-zero while staying under Magic.swimBaseSpeedV() (0.135),
    * so the movement is treated as normal liquid movement instead of water walking.
    */
   @Subscribe
   public void onMove(MoveEvent moveEvent) {
      if (this.mode.getValue() != Mode.VANILLA || minecraft.thePlayer == null) {
         return;
      }
      if (!minecraft.thePlayer.isInWater() && !(this.includeLava.getValue() && minecraft.thePlayer.isInLava())) {
         return;
      }
      if (minecraft.gameSettings.keyBindJump.isKeyDown() || minecraft.thePlayer.isSneaking()) {
         return;
      }

      moveEvent.setY(minecraft.thePlayer.motionY = this.hoverMotion.getValue());
      if (minecraft.thePlayer.moveForward != 0.0F || minecraft.thePlayer.moveStrafing != 0.0F) {
         moveEvent.setDirection(this.hoverSpeed.getValue());
      }
   }

   /** Water block containing the feet while swimming, otherwise the block under the next step. */
   private BlockPos targetPos() {
      if (minecraft.thePlayer.isInWater() && this.climb.getValue()) {
         return new BlockPos(minecraft.thePlayer.posX, minecraft.thePlayer.posY + 0.1, minecraft.thePlayer.posZ);
      }

      if (this.walk.getValue()) {
         double dx = minecraft.thePlayer.motionX;
         double dz = minecraft.thePlayer.motionZ;
         double length = Math.sqrt(dx * dx + dz * dz);
         if (length > 0.01) {
            return new BlockPos(
               minecraft.thePlayer.posX + dx / length * 0.9,
               minecraft.thePlayer.posY - 0.5,
               minecraft.thePlayer.posZ + dz / length * 0.9
            );
         }
      }

      return new BlockPos(minecraft.thePlayer.posX, minecraft.thePlayer.posY - 0.5, minecraft.thePlayer.posZ);
   }

   private boolean waterAhead() {
      BlockPos ahead = this.targetPos();
      if (ahead == null) {
         return false;
      }
      return this.isLiquidAt(ahead) && !this.isLiquidAt(new BlockPos(ahead.getX(), ahead.getY() + 1, ahead.getZ()));
   }

   private boolean isLiquidAt(BlockPos pos) {
      IBlockState state = minecraft.theWorld.getBlockState(pos);
      Material material = state.getBlock().getMaterial();
      return material == Material.water || material == Material.lava;
   }

   /** Places the currently selected block into {@code target} through the nearest valid neighbour. */
   private boolean placeAt(BlockPos target) {
      if (!this.isLiquidAt(target)) {
         return false;
      }

      int slot = this.findBlockSlot();
      if (slot == -1) {
         return false;
      }
      if (minecraft.thePlayer.inventory.currentItem != slot) {
         minecraft.thePlayer.inventory.currentItem = slot;
      }

      ItemStack stack = minecraft.thePlayer.inventory.getCurrentItem();
      if (stack == null || !minecraft.thePlayer.itemSearch.isBlockStack(stack)) {
         return false;
      }

      this.search.search(target, 4.5);
      BlockPos support = this.search.getBlockPos();
      EnumFacing facing = this.search.getFacing();
      if (support == null || facing == null) {
         return false;
      }

      Vec3 hit = new Vec3(
         support.getX() + 0.5 + facing.getFrontOffsetX() * 0.5,
         support.getY() + 0.5 + facing.getFrontOffsetY() * 0.5,
         support.getZ() + 0.5 + facing.getFrontOffsetZ() * 0.5
      );
      boolean placed = minecraft.playerController.onPlayerRightClick(
         minecraft.thePlayer, minecraft.theWorld, stack, support, facing, hit
      );
      if (placed) {
         minecraft.thePlayer.swingItem();
      }
      return placed;
   }

   private int findBlockSlot() {
      for (int slot = 0; slot <= 8; slot++) {
         ItemStack stack = minecraft.thePlayer.inventory.getStackInSlot(slot);
         if (stack != null && minecraft.thePlayer.itemSearch.isBlockStack(stack)) {
            return slot;
         }
      }
      return -1;
   }

   public enum Mode implements DisplayNameProvider {
      VANILLA("Vanilla"),
      NCP_3_15_3("NCP 3.15.3");

      private final String displayName;

      Mode(String text) {
         this.displayName = text;
      }

      @Override
      public String displayName() {
         return this.displayName;
      }
   }
}
