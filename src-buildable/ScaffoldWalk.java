import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import java.util.Arrays;
import lombok.Generated;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import org.lwjgl.input.d;
import org.lwjgl.input.e;

public class ScaffoldWalk extends Module {
   private final EnumSetting<ScaffoldWalk.EdgeDetection> edgeDetection = EnumSetting.builder("edge-detection", ScaffoldWalk.EdgeDetection.class)
      .defaultValue("Edge detection", ScaffoldWalk.EdgeDetection.SIMPLE)
      .build();
   private final FloatSetting edgeBoxSize = FloatSetting.builder("edge-box-size")
      .range("Edge box size", 0.25F, 0.05F, 0.3F, 0.025F)
      .visibility(() -> this.edgeDetection.getValue() == ScaffoldWalk.EdgeDetection.BOX)
      .build();
   private final FloatSetting searchRadius = FloatSetting.builder("search-radius").range("Search radius", 3.5F, 1.0F, 6.0F, 0.5F).build();
   private final BooleanSetting switchToBlock = BooleanSetting.builder("switch-to-block").defaultValue("Switch to block", true).build();
   private final BooleanSetting switchSilently = BooleanSetting.builder("switch-silently")
      .defaultValue("Switch silently", false)
      .visibility(this.switchToBlock::getValue)
      .build();
   private final SettingGroup generalSettings = SettingGroup.builder()
      .settings("General Settings", this.edgeDetection, this.edgeBoxSize, this.searchRadius, this.switchToBlock, this.switchSilently)
      .build();
   private final BooleanSetting tower = BooleanSetting.builder("tower").defaultValue("Tower", false).build();
   private final EnumSetting<ScaffoldWalk.TowerMode> towerMode = EnumSetting.builder("tower-mode", ScaffoldWalk.TowerMode.class)
      .defaultValue("Tower Mode", ScaffoldWalk.TowerMode.HYPIXEL)
      .visibility(this.tower::getValue)
      .build();
   private final BooleanSetting allowSprinting = BooleanSetting.builder("allow-sprinting").defaultValue("Allow sprinting", false).build();
   private final EnumSetting<ScaffoldWalk.SprintMode> sprintMode = EnumSetting.builder("sprint-mode", ScaffoldWalk.SprintMode.class)
      .defaultValue("Sprint mode", ScaffoldWalk.SprintMode.NORMAL)
      .visibility(this.allowSprinting::getValue)
      .build();
   private final BooleanSetting hypixelSlowSprint = BooleanSetting.builder("hypixel-slow-sprint")
      .defaultValue("Slow Sprint", true)
      .visibility(() -> this.allowSprinting.getValue() && this.sprintMode.getValue() == ScaffoldWalk.SprintMode.HYPIXEL)
      .build();
   private final BooleanSetting unSprintOnPlace = BooleanSetting.builder("un-sprint-on-place")
      .defaultValue("Un-sprint on place", false)
      .visibility(this.allowSprinting::getValue)
      .build();
   private final BooleanSetting keepY = BooleanSetting.builder("keep-y").defaultValue("Maintain same y", false).build();
   private final BooleanSetting keepYOnPress = BooleanSetting.builder("keep-y-on-press")
      .defaultValue("Keep Y on RMB", true)
      .visibility(this.keepY::getValue)
      .build();
   private final BooleanSetting keepYAutoJump = BooleanSetting.builder("keep-y-auto-jump")
      .defaultValue("Same-Y auto jump", true)
      .tooltip("Jumps automatically while bridging so the bridge stays on one level")
      .visibility(this.keepY::getValue)
      .build();
   private final BooleanSetting disableSpeed = BooleanSetting.builder("disable-speed")
      .defaultValue("Turn off Speed", false)
      .tooltip("Turns the Speed module off while bridging and restores it when Scaffold is disabled")
      .build();
   private final BooleanSetting breezlyPattern = BooleanSetting.builder("breezly-pattern").defaultValue("Breezly pattern", false).build();
   private final IntegerSetting breezlydelay = IntegerSetting.builder("breezlyDelay")
      .range("Breezly switch delay", 2, 1, 5, 1)
      .visibility(this.breezlyPattern::getValue)
      .build();
   private final EnumSetting<ScaffoldWalk.SafeWalkMode> safeWalkMode = EnumSetting.builder("safe-walk-mode", ScaffoldWalk.SafeWalkMode.class)
      .defaultValue("Safe-walk mode", ScaffoldWalk.SafeWalkMode.NORMAL)
      .build();
   private final BooleanSetting correctMovement = BooleanSetting.builder("correct-movement").defaultValue("Correct movement", true).build();
   private final BooleanSetting limitMovementSpeed = BooleanSetting.builder("limit-movement-speed").defaultValue("Limit speed", false).build();
   private final FloatSetting speedLimit = FloatSetting.builder("speed-limit")
      .range("Speed limit", 0.2F, 0.01F, 0.5F, 0.001F)
      .visibility(this.limitMovementSpeed::getValue)
      .build();
   public final FloatSetting groundMotion = FloatSetting.builder("ground-motion")
      .range("Ground motion", 100.0F, 50.0F, 150.0F, 1.0F)
      .tooltip("Adapt motion multiplier on the ground. Ignored while the Speed module is enabled")
      .build();
   public final FloatSetting airMotion = FloatSetting.builder("air-motion")
      .range("Air motion", 100.0F, 50.0F, 150.0F, 1.0F)
      .tooltip("Adapt motion multiplier in the air. Ignored while the Speed module is enabled")
      .build();
   public final FloatSetting speedMotion = FloatSetting.builder("speed-motion")
      .range("Speed motion", 100.0F, 50.0F, 150.0F, 1.0F)
      .tooltip("Extra multiplier applied while sprinting. Ignored while the Speed module is enabled")
      .build();
   public final FloatSetting hypixelRotationSpeed = FloatSetting.builder("hypixel-rotation-speed")
      .range("Hypixel rotation speed", 60.0F, 10.0F, 180.0F, 5.0F)
      .visibility(() -> this.rotationMode.getValue() == RotationMode.HYPIXEL)
      .build();
   public final MultiSelectSetting<ScaffoldWalk.SneakFeature> sneakFeatures = MultiSelectSetting.builder("sneak-features", ScaffoldWalk.SneakFeature.class)
      .defaults("Sneak methods", ScaffoldWalk.SneakFeature.EDGE)
      .build();
   private final IntegerSetting minSneakDuration = IntegerSetting.builder("min-sneak-duration")
      .range("Min sneak duration", 1, 1, 10, 1)
      .visibility(() -> Arrays.stream(ScaffoldWalk.SneakFeature.VALUES).anyMatch(this.sneakFeatures::isSelected))
      .build();
   private final IntegerSetting maxSneakDuration = IntegerSetting.builder("max-sneak-duration")
      .range("Max sneak duration", 1, 1, 10, 1)
      .onChange((integerValue, integerValue2) -> {
         if (integerValue2 < this.minSneakDuration.getValue()) {
            this.minSneakDuration.setValueFromFloat(integerValue2 - this.minSneakDuration.getStep());
         }
      })
      .visibility(() -> Arrays.stream(ScaffoldWalk.SneakFeature.VALUES).anyMatch(this.sneakFeatures::isSelected))
      .build();
   private final IntegerSetting sneakActivationDelay = IntegerSetting.builder("sneak-activation-delay")
      .range("Sneak activation delay", 1, 1, 30, 1)
      .visibility(() -> this.sneakFeatures.isSelected(ScaffoldWalk.SneakFeature.DELAY))
      .build();
   private final FloatSetting sneakActivationDistance = FloatSetting.builder("sneak-activation-distance")
      .range("Sneak activation distance", 1.5F, 0.075F, 10.0F, 0.075F)
      .visibility(() -> this.sneakFeatures.isSelected(ScaffoldWalk.SneakFeature.DISTANCE))
      .build();
   private final BooleanSetting swingAfterPlace = BooleanSetting.builder("swing-after-place").defaultValue("Swing after place", false).build();
   private final BooleanSetting raytrace = BooleanSetting.builder("raytrace").defaultValue("Raytrace", true).build();
   private final IntegerSetting missClickChance = IntegerSetting.builder("miss-click-chance")
      .range("Miss click chance", 0, 0, 100, 1)
      .tooltip("The chance for a random click while not placing a block")
      .build();
   private final IntegerSetting doubleClickChance = IntegerSetting.builder("double-click-chance")
      .range("Double click chance", 10, 1, 100, 1)
      .visibility(() -> this.missClickChance.getValue() > 0)
      .build();
   public final BooleanSetting multiPlace = BooleanSetting.builder("multi-place")
      .defaultValue("Multi place", true)
      .tooltip("Places several blocks per tick while bridging, like Adapt")
      .build();
   public final IntegerSetting extraPlaces = IntegerSetting.builder("extra-places")
      .range("Extra places", 3, 0, 3, 1)
      .visibility(this.multiPlace::getValue)
      .build();
   public final IntegerSetting placeChance = IntegerSetting.builder("place-chance")
      .range("Place chance", 100, 30, 100, 1)
      .tooltip("Chance per tick that a placement is attempted")
      .build();
   public final IntegerSetting stopAtBlocks = IntegerSetting.builder("stop-at-blocks")
      .range("Stop at blocks", 0, 0, 63, 1)
      .tooltip("Stops placing when the current stack has this many blocks left (0 = never)")
      .build();
   public final IntegerSetting placeDelayMin = IntegerSetting.builder("place-delay-min")
      .range("Place delay min", 0, 0, 8, 1)
      .tooltip("Minimum ticks between placements (0 = every tick)")
      .build();
   public final IntegerSetting placeDelayMax = IntegerSetting.builder("place-delay-max")
      .range("Place delay max", 0, 0, 8, 1)
      .tooltip("Maximum ticks between placements (0 = every tick)")
      .build();
   public final BooleanSetting disableOnSetback = BooleanSetting.builder("disable-on-setback")
      .defaultValue("Disable on setback", false)
      .tooltip("Turns Scaffold off when the server sends a position setback")
      .build();
   private final SettingGroup placementSettings = SettingGroup.builder()
      .settings("Placement Settings", this.swingAfterPlace, this.raytrace, this.missClickChance, this.doubleClickChance)
      .build();
   private final SettingGroup movementSettings = SettingGroup.builder()
      .settings(
         "Movement Settings",
         this.tower,
         this.keepY,
         this.keepYOnPress,
         this.keepYAutoJump,
         this.disableSpeed,
         this.allowSprinting,
         this.hypixelSlowSprint,
         this.unSprintOnPlace,
         this.breezlyPattern,
         this.correctMovement,
         this.limitMovementSpeed,
         this.speedLimit,
         this.breezlydelay,
         this.towerMode,
         this.sprintMode,
         this.safeWalkMode
      )
      .build();
   private final SettingGroup sneakSettings = SettingGroup.builder()
      .settings("Sneak Settings", this.sneakFeatures, this.minSneakDuration, this.maxSneakDuration, this.sneakActivationDelay, this.sneakActivationDistance)
      .build();
   private final BooleanSetting rotate = BooleanSetting.builder("rotate").defaultValue("Rotate", true).build();
   private final BooleanSetting backOnStart = BooleanSetting.builder("back-on-start")
      .defaultValue("Back on start", true)
      .tooltip("Applies backwards rotations on enabling of the module")
      .visibility(this.rotate::getValue)
      .build();
   private final BooleanSetting keepRotation = BooleanSetting.builder("keep-rotation")
      .defaultValue("Keep rotation", true)
      .visibility(this.rotate::getValue)
      .build();
   private final BooleanSetting onlyRotateIfRequired = BooleanSetting.builder("only-rotate-if-required")
      .defaultValue("Only rotate if required", false)
      .visibility(() -> this.rotate.getValue() && this.keepRotation.getValue())
      .build();
   private final BooleanSetting middlePoint = BooleanSetting.builder("middle-point")
      .defaultValue("Middle point", false)
      .visibility(this.rotate::getValue)
      .build();
   private final BooleanSetting useSensitivity = BooleanSetting.builder("use-sensitivity")
      .defaultValue("Use sensitivity", false)
      .tooltip("More legit, can cause rotation inaccuracies")
      .visibility(this.rotate::getValue)
      .build();
   private final IntegerSetting rotationSpeed = IntegerSetting.builder("rotation-speed")
      .range("Rotation Speed", 180, 1, 180, 1)
      .visibility(this.rotate::getValue)
      .build();
   private final EnumSetting<ScaffoldWalk.RotationMode> rotationMode = EnumSetting.builder("rotation-mode", ScaffoldWalk.RotationMode.class)
      .defaultValue("Rotation Mode", ScaffoldWalk.RotationMode.BRUTEFORCE)
      .visibility(this.rotate::getValue)
      .build();
   private final SettingGroup rotationSettings = SettingGroup.builder()
      .settings(
         "Rotation Settings",
         this.rotate,
         this.backOnStart,
         this.keepRotation,
         this.onlyRotateIfRequired,
         this.middlePoint,
         this.useSensitivity,
         this.rotationMode,
         this.rotationSpeed
      )
      .build();
   private final ScaffoldRotationController rotationController = new ScaffoldRotationController(this);
   private final ScaffoldBlockSearch blockSearch = new ScaffoldBlockSearch();
   private final ScaffoldBlockInteractor blockInteractor = new ScaffoldBlockInteractor(this);
   private boolean rotationPending;
   private int placementCooldown;
   private final ScaffoldStableRotation stableRotation = new ScaffoldStableRotation();
   private final ScaffoldAdjustRotation adjustRotation = new ScaffoldAdjustRotation();
   private float adaptYaw;
   private float adaptPitch;
   private boolean adaptRotationInit;
   private Speed speedModule;
   private int previousSlot;
   private double placementY;
   private boolean breezlyLeft;
   private int breezlyTicks;
   private final ScaffoldSneakController sneakController = new ScaffoldSneakController();
   private KillAura killAuraX;
   private boolean placing;
   /** Step and Speed are disabled while Scaffold is on; each is restored only if it was on before. */
   private boolean reenableStepOnScaffoldOff;
   private boolean reenableSpeedOnScaffoldOff;

   public ScaffoldWalk(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Override
   public void onEnable() {
      this.adaptRotationInit = false;
      this.stableRotation.reset();
      MoonClient client = MoonClient.getInstance();
      if (client != null && client.getModuleManager() != null) {
         Step step = client.getModuleManager().getByClass(Step.class);
         this.reenableStepOnScaffoldOff = step != null && step.isEnabled();
         if (this.reenableStepOnScaffoldOff) {
            step.setEnabled(false);
         }

         Speed speed = client.getModuleManager().getByClass(Speed.class);
         this.reenableSpeedOnScaffoldOff = this.disableSpeed.getValue() && speed != null && speed.isEnabled();
         if (this.reenableSpeedOnScaffoldOff) {
            speed.setEnabled(false);
         }
      }

      if (minecraft.thePlayer != null) {
         this.placementY = this.groundLevelBelow();
         minecraft.thePlayer.itemSearch.onEnable();
         this.rotationController.reset();
         this.previousSlot = minecraft.thePlayer.inventory.currentItem;
         if (this.allowSprinting.getValue()) {
            this.sprintMode.getValue().sprint().setScaffold(this);
            this.sprintMode.getValue().sprint().reset();
         }

         super.onEnable();
         this.breezlyLeft = false;
         this.breezlyTicks = 0;
      }
   }

   @Override
   public void onDisable() {
      this.adaptRotationInit = false;
      this.stableRotation.reset();
      this.restoreStepAndSpeed();
      if (minecraft.thePlayer != null) {
         minecraft.thePlayer.itemSearch.selectSlot(this.previousSlot);
         minecraft.thePlayer.itemSearch.onDisable();
         if (this.allowSprinting.getValue()) {
            this.sprintMode.getValue().sprint().setScaffold(this);
            this.sprintMode.getValue().sprint().disable();
         }

         this.sneakController.clear();
         int value = minecraft.gameSettings.keyBindLeft.getKeyCode();
         int value2 = minecraft.gameSettings.keyBindRight.getKeyCode();
         KeyBinding.setKeyBindState(value2, d.kR(value2));
         KeyBinding.setKeyBindState(value, d.kR(value));
         super.onDisable();
      }
   }

   private void restoreStepAndSpeed() {
      MoonClient client = MoonClient.getInstance();
      if (client == null || client.getModuleManager() == null) return;
      if (this.reenableStepOnScaffoldOff) {
         this.reenableStepOnScaffoldOff = false;
         Step step = client.getModuleManager().getByClass(Step.class);
         if (step != null && !step.isEnabled()) {
            step.setEnabled(true);
         }
      }

      if (this.reenableSpeedOnScaffoldOff) {
         this.reenableSpeedOnScaffoldOff = false;
         Speed speed = client.getModuleManager().getByClass(Speed.class);
         if (speed != null && !speed.isEnabled()) {
            speed.setEnabled(true);
         }
      }
   }

   private int randomSneakDuration() {
      return MathUtil.randomInt(this.minSneakDuration.getValue(), Math.max(this.maxSneakDuration.getValue(), this.minSneakDuration.getValue()));
   }

   @Subscribe
   public void onCurrentItem(CurrentItemEvent currentItemEvent) {
      if (this.switchSilently.getValue()) {
         currentItemEvent.setCurrentItem(this.previousSlot);
      }
   }

   @Subscribe
   public void onCurrentSlot(CurrentSlotEvent currentSlotEvent) {
      if (this.switchSilently.getValue()) {
         currentSlotEvent.setSlot(this.previousSlot);
      }
   }

   @Subscribe
   public void onSlotChange(SlotChangeEvent slotChangeEvent) {
      if (this.switchSilently.getValue()) {
         this.previousSlot = slotChangeEvent.getSlot();
      }

      slotChangeEvent.setCancelled(true);
   }

   @Subscribe
   public void onSafeWalkX(SafeWalkEvent safeWalkEvent) {
      if (this.safeWalkMode.getValue() == ScaffoldWalk.SafeWalkMode.NORMAL && minecraft.thePlayer.onGround) {
         safeWalkEvent.setCancelled(true);
      }
   }

   @Subscribe
   public void onStrafe(StrafeEvent strafeEvent) {
      if (!this.hasAuraTarget()) {
         Vector2f vector2f = this.rotationController.getRotationState().getRotation();
         float floatValue = strafeEvent.getForward() * strafeEvent.getForward() + strafeEvent.getStrafe() * strafeEvent.getStrafe();
         if ((this.rotationPending || this.getKeepRotation().getValue()) && floatValue > 1.0E-6F & this.correctMovement.getValue() && this.rotate.getValue()) {
            float floatValue2 = vector2f.x();
            float[] floatValueArray = RotationUtils.getMovementInput(minecraft.thePlayer.rotationYaw, floatValue2);
            float floatValue3 = 0.98F * (minecraft.thePlayer.isUsingItem() ? 0.2F : 1.0F) * (minecraft.thePlayer.isSneaking() ? 0.3F : 1.0F);
            strafeEvent.setYaw(floatValue2);
            strafeEvent.setForward(floatValueArray[0] * floatValue3);
            strafeEvent.setStrafe(floatValueArray[1] * floatValue3);
         }
      }
   }

   @Subscribe
   public void onInputMove(InputMoveEvent inputMoveEvent) {
      if (this.correctMovement.getValue() && !this.hasAuraTarget() && minecraft.thePlayer.Lx()) {
         float floatValue = this.rotationController.getRotationState().getRotation().x();
         float[] floatValueArray = RotationUtils.getMovementInput(minecraft.thePlayer.rotationYaw, floatValue);
         inputMoveEvent.setForward(floatValueArray[0]);
      }
   }

   private boolean isAuraActive() {
      if (this.killAuraX == null) {
         this.killAuraX = MoonClient.getInstance().getModuleManager().getByClass(KillAura.class);
      }

      return this.killAuraX != null && this.killAuraX.isEnabled() && this.killAuraX.getAllowWithScaffold().getValue() && !this.placing;
   }

   private boolean hasAuraTarget() {
      return this.isAuraActive() && this.killAuraX.getTargetSelector().hasTarget();
   }

   private int findSwordSlot() {
      InventoryLayoutSetting inventoryLayoutSetting = Settings.getInventory().getLayout();
      int value = inventoryLayoutSetting.hotbarIndex(InventoryItemType.SWORD);
      if (value != -1 && InventoryItemType.SWORD.matches(minecraft.thePlayer.inventory.getStackInSlot(value))) {
         return value;
      }

      for (int value2 = 0; value2 < 9; value2++) {
         if (InventoryItemType.SWORD.matches(minecraft.thePlayer.inventory.getStackInSlot(value2))) {
            return value2;
         }
      }

      return -1;
   }

   private void switchToPlacementSlot() {
      if (this.hasAuraTarget()) {
         int value = this.findSwordSlot();
         if (value != -1) {
            minecraft.thePlayer.itemSearch.selectSlot(value);
         }
      } else {
         if (this.switchToBlock.getValue()) {
            ScaffoldBlockInventory scaffoldBlockInventory = minecraft.thePlayer.itemSearch;
            if (scaffoldBlockInventory.hasBlockInHotbar()) {
               ScaffoldBlockSlot scaffoldBlockSlot = scaffoldBlockInventory.findBlockSlot();
               if (scaffoldBlockSlot.hasItemStack()) {
                  minecraft.thePlayer.itemSearch.selectSlot(scaffoldBlockSlot.getPosition());
               }
            }
         }
      }
   }

   /**
    * Keep Y only freezes the placement height while RMB (use item) is held.
    * Holding space with Tower enabled disables it entirely, so the tower takes
    * priority whether the player is moving or standing still (Same-Y now auto-jumps).
    */
   private boolean keepYActive() {
      if (this.isTowerActive()) {
         return false;
      }

      return this.keepY.getValue() && (!this.keepYOnPress.getValue() || this.isUseItemKeyDown());
   }

   /** Tower is active while its setting is on and the jump key (space) is physically held. */
   private boolean isTowerActive() {
      return minecraft.gameSettings != null && this.tower.getValue() && minecraft.gameSettings.keyBindJump.isKeyDown();
   }

   /** Physical state of the use-item bind; mouse binds are read through the mouse helper, not KeyBinding.pressed. */
   private boolean isUseItemKeyDown() {
      int value = minecraft.gameSettings.keyBindUseItem.getKeyCode();
      return value < 0 ? e.kU(value + 100) : d.kR(value);
   }

   /**
    * Jumps when the block ahead at the locked Same-Y level is missing. This keeps the
    * bridge on a single level instead of walking off the edge and placing downwards.
    */
   private void autoJump() {
      if (!minecraft.thePlayer.onGround || minecraft.thePlayer.motionY > 0.0) {
         return;
      }

      double dx = minecraft.thePlayer.motionX;
      double dz = minecraft.thePlayer.motionZ;
      if (dx * dx + dz * dz < 1.0E-4) {
         float forward = minecraft.thePlayer.moveForward;
         float strafe = minecraft.thePlayer.moveStrafing;
         if (forward == 0.0F && strafe == 0.0F) {
            return;
         }

         double yaw = Math.toRadians(minecraft.thePlayer.rotationYaw);
         dx = -Math.sin(yaw) * forward + Math.cos(yaw) * strafe;
         dz = Math.cos(yaw) * forward + Math.sin(yaw) * strafe;
      }

      double length = Math.sqrt(dx * dx + dz * dz);
      if (length < 1.0E-4) {
         return;
      }

      BlockPos ahead = new BlockPos(
         minecraft.thePlayer.posX + dx / length * 0.55,
         this.placementY - 0.5,
         minecraft.thePlayer.posZ + dz / length * 0.55
      );
      if (minecraft.theWorld.getBlockState(ahead).getBlock().isReplaceable(minecraft.theWorld, ahead)) {
         minecraft.thePlayer.jump();
      }
   }

   /** Feet level of the first solid block below the player, used when Scaffold is toggled mid-air. */
   private double groundLevelBelow() {
      double doubleValue = Math.floor(minecraft.thePlayer.getEntityBoundingBox().minY);
      if (minecraft.theWorld != null) {
         for (int value = 0; value < 8; value++) {
            BlockPos pos = new BlockPos(minecraft.thePlayer.posX, doubleValue - 1.0 - value, minecraft.thePlayer.posZ);
            if (!minecraft.theWorld.getBlockState(pos).getBlock().isReplaceable(minecraft.theWorld, pos)) {
               return doubleValue - value;
            }
         }
      }

      return doubleValue;
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() == TickEvent.a.PRE && minecraft.thePlayer != null) {
         double feetY = Math.floor(minecraft.thePlayer.getEntityBoundingBox().minY);
         if (minecraft.thePlayer.onGround
            || this.tower.getValue() && minecraft.gameSettings.keyBindJump.isKeyDown() && !minecraft.thePlayer.Lx()
            || !this.keepYActive()) {
            this.placementY = feetY;
         }

         // Same Y is a flat telly: the placement level stays locked to the last ground
         // level for the whole jump, even after the player has fallen below it. Only a
         // stale level above the feet is clamped, so we never place into ourselves.
         if (!this.keepYActive() && this.placementY > feetY) {
            this.placementY = feetY;
         }

         if (this.keepYActive() && this.keepYAutoJump.getValue()) {
            this.autoJump();
         }

         this.placing = this.isPlacementRequired() || this.needsBlock();
         this.switchToPlacementSlot();
         BlockPos pos = new BlockPos(minecraft.thePlayer.posX, this.placementY - 0.5, minecraft.thePlayer.posZ);
         boolean flag = this.isPlacementRequired();
         if (flag || this.needsBlock()) {
            this.blockSearch.search(pos, this.searchRadius.getValue().floatValue());
            BlockPos pos2 = this.blockSearch.getBlockPos();
            EnumFacing facing = this.blockSearch.getFacing();
            if (flag && pos2 != null) {
               this.rotationController.updateRotation(pos2, facing);
            }
         }

         this.rotationController.getRotationState().updateRotation(this.getRotationSpeed().getValue().intValue(), this.getUseSensitivity().getValue());
         if (this.rotationMode.getValue() == RotationMode.STABLE || this.rotationMode.getValue() == RotationMode.HYPIXEL) {
            this.updateAdaptRotation();
         }
      }
   }

   private boolean isPlacementRequired() {
      BlockPos pos = new BlockPos(minecraft.thePlayer.posX, this.placementY - 0.5, minecraft.thePlayer.posZ);

      return switch ((ScaffoldWalk.EdgeDetection)this.edgeDetection.getValue()) {
         case SIMPLE -> minecraft.theWorld.getBlockState(pos).getBlock().isReplaceable(minecraft.theWorld, pos);
         case BOX -> !this.hasGroundBelow();
      };
   }

   private boolean needsBlock() {
      BlockPos pos = new BlockPos(minecraft.thePlayer.posX, this.placementY - 0.5, minecraft.thePlayer.posZ);
      return minecraft.theWorld.getBlockState(pos).getBlock().isReplaceable(minecraft.theWorld, pos) || !this.hasGroundBelow();
   }

   private boolean hasGroundBelow() {
      double doubleValue = -0.1;
      AxisAlignedBB box = new AxisAlignedBB(minecraft.thePlayer.posX, minecraft.thePlayer.posY, minecraft.thePlayer.posZ)
         .expand(this.edgeBoxSize.getValue().floatValue(), 0.0, this.edgeBoxSize.getValue().floatValue());

      for (AxisAlignedBB box2 : minecraft.thePlayer.worldObj.getCollidingBoundingBoxes(minecraft.thePlayer, box.addCoord(0.0, doubleValue, 0.0))) {
         doubleValue = box2.calculateYOffset(box, doubleValue);
      }

      return doubleValue == 0.0;
   }

   @Subscribe
   public void onClientTick(ClientTickEvent clientTickEvent) {
      if (this.needsBlock() && this.blockSearch.getBlockPos() != null) {
         BlockPos pos = new BlockPos(minecraft.thePlayer.posX, this.placementY - 0.5, minecraft.thePlayer.posZ);

         if (this.placementCooldown > 0) {
            this.placementCooldown--;
         } else {
            int limit = this.multiPlace.getValue() ? this.extraPlaces.getValue() + 1 : 1;
            for (int value = 0; value < limit; value++) {
               ItemStack held = minecraft.thePlayer.getCurrentEquippedItem();
               if (this.stopAtBlocks.getValue() > 0 && held != null && held.stackSize <= this.stopAtBlocks.getValue()) {
                  break;
               }
               if (this.placeChance.getValue() < 100 && MathUtil.randomInt(1, 100) > this.placeChance.getValue()) {
                  break;
               }
         
               boolean flag = !this.getRaytrace().getValue() || this.rotationController.canPlace(this.blockSearch.getBlockPos(), this.blockSearch.getFacing());
               if (!flag) {
                  break;
               }
         
               this.blockInteractor.placeBlock(this.blockSearch.getBlockPos(), this.blockSearch.getFacing());
               if (this.hasGroundBelow()) {
                  break;
               }
         
               this.blockSearch.search(pos, this.searchRadius.getValue().floatValue());
               if (this.blockSearch.getBlockPos() == null) {
                  break;
               }
            }
         
            int min = this.placeDelayMin.getValue();
            int max = Math.max(min, this.placeDelayMax.getValue());
            this.placementCooldown = max > 0 ? MathUtil.randomInt(min, max) : 0;
         }

         boolean flag2 = this.hasGroundBelow();
         if (minecraft.thePlayer.onGround && !flag2 && this.safeWalkMode.getValue() == ScaffoldWalk.SafeWalkMode.JUMP) {
            minecraft.thePlayer.jump();
         }

         if (this.sneakFeatures.isSelected(ScaffoldWalk.SneakFeature.EDGE)) {
            this.sneakController.requestSneak(this.randomSneakDuration());
         }

         if (this.unSprintOnPlace.getValue()) {
            KeyBinding.setKeyBindState(minecraft.gameSettings.keyBindSprint.getKeyCode(), false);
            minecraft.thePlayer.setSprinting(false);
         }

         if (this.tower.getValue() && (!this.keepYActive() || !minecraft.thePlayer.Lx())) {
            this.towerMode.getValue().tower().tower();
         }
      } else if (minecraft.objectMouseOver != null) {
         this.switchToPlacementSlot();
         boolean flag3 = this.missClickChance.getValue() >= MathUtil.randomInt(1, 100);
         BlockPos pos2 = minecraft.objectMouseOver.getBlockPos();
         ItemStack stack = minecraft.thePlayer.getCurrentEquippedItem();
         if (flag3 && pos2 != null && minecraft.thePlayer.itemSearch.isBlockStack(stack)) {
            minecraft.playerController.sendUseItem(minecraft.thePlayer, minecraft.theWorld, stack);
            if (this.doubleClickChance.getValue() >= MathUtil.randomInt(1, 100)) {
               minecraft.playerController.sendUseItem(minecraft.thePlayer, minecraft.theWorld, stack);
            }
         }
      }

      if (this.sneakFeatures.isSelected(ScaffoldWalk.SneakFeature.DISTANCE) && this.sneakController.getMovementDistance() >= this.sneakActivationDistance.getValue().floatValue()) {
         this.sneakController.requestSneak(this.randomSneakDuration());
      }

      if (this.sneakFeatures.isSelected(ScaffoldWalk.SneakFeature.DELAY) && minecraft.thePlayer.ticksExisted % this.sneakActivationDelay.getValue() == 0) {
         this.sneakController.requestSneak(this.randomSneakDuration());
      }

      this.sneakController.update();
   }

   /** Adapt's movement percentages, applied to sprinting diagonals after normalising them. */
   @Subscribe
   public void onMovementInput(MovementInputEvent movementInputEvent) {
      if (this.isSpeedEnabled()) {
         return;
      }

      float forward = movementInputEvent.getForward();
      float strafe = movementInputEvent.getStrafe();
      if (forward == 0.0F && strafe == 0.0F) {
         return;
      }
      if (forward != 0.0F && strafe != 0.0F) {
         float inverseRoot = 0.70710677F;
         forward *= inverseRoot;
         strafe *= inverseRoot;
      }

      float multiplier = minecraft.thePlayer.onGround ? this.groundMotion.getValue() / 100.0F : this.airMotion.getValue() / 100.0F;
      if (minecraft.thePlayer.isSprinting()) {
         multiplier *= this.speedMotion.getValue() / 100.0F;
      }
      movementInputEvent.setForward(forward * multiplier);
      movementInputEvent.setStrafe(strafe * multiplier);
   }

   /**
    * True when Moon's Speed module is active and scaffold should leave speed control
    * to it. Tower is the exception: while space is held scaffold keeps its own motion,
    * but Speed itself stays enabled and resumes normally as soon as the tower stops.
    */
   private boolean isSpeedEnabled() {
      if (this.isTowerActive()) {
         return false;
      }
      if (this.speedModule == null && MoonClient.getInstance() != null && MoonClient.getInstance().getModuleManager() != null) {
         this.speedModule = MoonClient.getInstance().getModuleManager().getByClass(Speed.class);
      }
      return this.speedModule != null && this.speedModule.isEnabled();
   }

   private float movementYaw() {
      float yaw = minecraft.thePlayer.rotationYaw;
      float forward = minecraft.thePlayer.moveForward;
      float strafe = minecraft.thePlayer.moveStrafing;
      if (forward == 0.0F && strafe == 0.0F) {
         return yaw;
      }
      float result = yaw;
      if (forward < 0.0F) {
         result += 180.0F;
      }
      float offset = forward < 0.0F ? -45.0F : (forward > 0.0F ? 45.0F : 90.0F);
      if (strafe > 0.0F) {
         result -= offset;
      }
      if (strafe < 0.0F) {
         result += offset;
      }
      return result;
   }

   /** Adapt rotation modes: Stable walks a bounded ray search, Hypixel steps toward the aim point. */
   private void updateAdaptRotation() {
      BlockPos pos = this.blockSearch.getBlockPos();
      EnumFacing facing = this.blockSearch.getFacing();
      if (pos == null || facing == null) {
         return;
      }

      float previousYaw = minecraft.thePlayer.rotationYaw;
      float previousPitch = minecraft.thePlayer.rotationPitch;
      if (this.rotationMode.getValue() == RotationMode.STABLE) {
         this.stableRotation.initialize(previousYaw, this.movementYaw());
         ScaffoldPlacement.Aim aim = this.stableRotation.find(new ScaffoldPlacement.Target(pos, facing), previousYaw, previousPitch);
         float[] turn = this.stableRotation.turn(previousYaw, previousPitch, this.rotationSpeed.getValue().floatValue() / 10.0F);
         this.rotationController.getRotationState().setRotation(turn[0], turn[1]);
      } else {
         ScaffoldPlacement.Aim aim = ScaffoldPlacement.aim(pos, facing, previousYaw, previousPitch, previousYaw, previousPitch);
         if (aim == null) {
            return;
         }
         if (!this.adaptRotationInit) {
            this.adaptYaw = previousYaw;
            this.adaptPitch = previousPitch;
            this.adaptRotationInit = true;
         }
         float[] step = ScaffoldAdjustRotation.step(this.adaptYaw, this.adaptPitch, aim.yaw, aim.pitch, this.hypixelRotationSpeed.getValue());
         this.adaptYaw = step[0];
         this.adaptPitch = step[1];
         this.rotationController.getRotationState().setRotation(this.adaptYaw, this.adaptPitch);
      }
   }

   @Subscribe
   public void onRotation(RotationEvent rotationEvent) {
      Vector2f vector2f = this.rotationController.getRotationState().getRotation();
      if (vector2f != null && !this.hasAuraTarget()) {
         rotationEvent.setYaw(vector2f.x());
         rotationEvent.setPitch(vector2f.y());
      }
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (!this.allowSprinting.getValue()) {
         KeyBinding.setKeyBindState(minecraft.gameSettings.keyBindSprint.getKeyCode(), false);
         minecraft.thePlayer.setSprinting(false);
      }

      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         int value = minecraft.gameSettings.keyBindLeft.getKeyCode();
         int value2 = minecraft.gameSettings.keyBindRight.getKeyCode();
         KeyBinding.setKeyBindState(value2, d.kR(value2) && minecraft.currentScreen == null);
         KeyBinding.setKeyBindState(value, d.kR(value) && minecraft.currentScreen == null);
         boolean flag = minecraft.thePlayer.onGround && minecraft.thePlayer.moveForward > 0.0F && minecraft.currentScreen == null;
         if (flag && this.breezlyPattern.getValue()) {
            if (this.breezlyTicks++ >= this.breezlydelay.getValue()) {
               this.breezlyLeft = !this.breezlyLeft;
               this.breezlyTicks = 0;
            }

            if (this.breezlyLeft) {
               KeyBinding.setKeyBindState(value, true);
            } else {
               KeyBinding.setKeyBindState(value2, true);
            }
         }
      }

      if (this.limitMovementSpeed.getValue()
         && !this.isSpeedEnabled()
         && updateEvent.getPhase() == UpdateEvent.Phase.PRE
         && MoveUtils.getBaseSpeed() > this.speedLimit.getValue().floatValue()
         && minecraft.thePlayer.Lx()
         && minecraft.thePlayer.onGround) {
         MoveUtils.setSpeed(this.speedLimit.getValue().floatValue());
      }

      Vector2f vector2f = this.rotationController.getRotationState().getRotation();
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE && this.rotate.getValue() && vector2f != null && !this.hasAuraTarget() && (this.rotationPending || this.getKeepRotation().getValue())) {
         updateEvent.setYaw(vector2f.x());
         updateEvent.setPitch(vector2f.y());
         this.rotationPending = false;
      }

      if (this.tower.getValue() && (!this.keepYActive() || !minecraft.thePlayer.Lx())) {
         this.towerMode.getValue().tower().onUpdate(updateEvent);
      }

      if (this.allowSprinting.getValue()) {
         this.sprintMode.getValue().sprint().setScaffold(this);
         this.sprintMode.getValue().sprint().onUpdate(updateEvent);
      }
   }

   @Subscribe(priority = Priority.LOWEST)
   public void onMove(MoveEvent moveEvent) {
      if (this.isTowerActive()) {
         // Runs after Speed's move handler: the tower owns vertical motion while
         // its setting is on and space is held, even though Speed stays enabled.
         this.towerMode.getValue().tower().onMove(moveEvent);
      } else if (this.tower.getValue() && (!this.keepYActive() || !minecraft.thePlayer.Lx())) {
         this.towerMode.getValue().tower().onMove(moveEvent);
      }

      if (this.allowSprinting.getValue()) {
         this.sprintMode.getValue().sprint().setScaffold(this);
         this.sprintMode.getValue().sprint().onMove(moveEvent);
      }
   }

   @Subscribe
   public void onSetback(PacketEvent packetEvent) {
      if (this.disableOnSetback.getValue() && !packetEvent.isOutgoing() && packetEvent.getPacket() instanceof S08PacketPlayerPosLook) {
         this.setEnabled(false);
      }
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (this.allowSprinting.getValue()) {
         this.sprintMode.getValue().sprint().setScaffold(this);
         this.sprintMode.getValue().sprint().onPacket(packetEvent);
      }
   }

   @Subscribe
   public void onAuraCheck(AuraCheckEvent auraCheckEvent) {
      if (!this.isAuraActive()) {
         auraCheckEvent.setCancelled(true);
      }
   }

   @Generated
   public EnumSetting<ScaffoldWalk.EdgeDetection> getEdgeDetection() {
      return this.edgeDetection;
   }

   @Generated
   public FloatSetting getEdgeBoxSize() {
      return this.edgeBoxSize;
   }

   @Generated
   public FloatSetting getSearchRadius() {
      return this.searchRadius;
   }

   @Generated
   public BooleanSetting getSwitchToBlock() {
      return this.switchToBlock;
   }

   @Generated
   public BooleanSetting getSwitchSilently() {
      return this.switchSilently;
   }

   @Generated
   public SettingGroup getGeneralSettings() {
      return this.generalSettings;
   }

   @Generated
   public BooleanSetting getTower() {
      return this.tower;
   }

   @Generated
   public EnumSetting<ScaffoldWalk.TowerMode> getTowerMode() {
      return this.towerMode;
   }

   @Generated
   public BooleanSetting getAllowSprinting() {
      return this.allowSprinting;
   }

   @Generated
   public EnumSetting<ScaffoldWalk.SprintMode> getSprintMode() {
      return this.sprintMode;
   }

   @Generated
   public BooleanSetting getHypixelSlowSprint() {
      return this.hypixelSlowSprint;
   }

   @Generated
   public BooleanSetting id() {
      return this.unSprintOnPlace;
   }

   @Generated
   public BooleanSetting getKeepY() {
      return this.keepY;
   }

   @Generated
   public BooleanSetting getBreezlyPattern() {
      return this.breezlyPattern;
   }

   @Generated
   public IntegerSetting getBreezlyDelay() {
      return this.breezlydelay;
   }

   @Generated
   public EnumSetting<ScaffoldWalk.SafeWalkMode> getSafeWalkMode() {
      return this.safeWalkMode;
   }

   @Generated
   public BooleanSetting getCorrectMovement() {
      return this.correctMovement;
   }

   @Generated
   public BooleanSetting getLimitMovementSpeed() {
      return this.limitMovementSpeed;
   }

   @Generated
   public FloatSetting getSpeedLimit() {
      return this.speedLimit;
   }

   @Generated
   public MultiSelectSetting<ScaffoldWalk.SneakFeature> getSneakFeatures() {
      return this.sneakFeatures;
   }

   @Generated
   public IntegerSetting getMinSneakDuration() {
      return this.minSneakDuration;
   }

   @Generated
   public IntegerSetting getMaxSneakDuration() {
      return this.maxSneakDuration;
   }

   @Generated
   public IntegerSetting in() {
      return this.sneakActivationDelay;
   }

   @Generated
   public FloatSetting getSneakActivationDistance() {
      return this.sneakActivationDistance;
   }

   @Generated
   public BooleanSetting getSwingAfterPlace() {
      return this.swingAfterPlace;
   }

   @Generated
   public BooleanSetting getRaytrace() {
      return this.raytrace;
   }

   @Generated
   public IntegerSetting getMissClickChance() {
      return this.missClickChance;
   }

   @Generated
   public IntegerSetting is() {
      return this.doubleClickChance;
   }

   @Generated
   public SettingGroup getPlacementSettings() {
      return this.placementSettings;
   }

   @Generated
   public SettingGroup getMovementSettings() {
      return this.movementSettings;
   }

   @Generated
   public SettingGroup getSneakSettings() {
      return this.sneakSettings;
   }

   @Generated
   public BooleanSetting getRotate() {
      return this.rotate;
   }

   @Generated
   public BooleanSetting getBackOnStart() {
      return this.backOnStart;
   }

   @Generated
   public BooleanSetting getKeepRotation() {
      return this.keepRotation;
   }

   @Generated
   public BooleanSetting getOnlyRotateIfRequired() {
      return this.onlyRotateIfRequired;
   }

   @Generated
   public BooleanSetting getMiddlePoint() {
      return this.middlePoint;
   }

   @Generated
   public BooleanSetting getUseSensitivity() {
      return this.useSensitivity;
   }

   @Generated
   public IntegerSetting getRotationSpeed() {
      return this.rotationSpeed;
   }

   @Generated
   public EnumSetting<ScaffoldWalk.RotationMode> getRotationMode() {
      return this.rotationMode;
   }

   @Generated
   public SettingGroup getRotationSettings() {
      return this.rotationSettings;
   }

   @Generated
   public ScaffoldRotationController getRotationController() {
      return this.rotationController;
   }

   @Generated
   public ScaffoldBlockSearch getBlockSearch() {
      return this.blockSearch;
   }

   @Generated
   public ScaffoldBlockInteractor getBlockInteractor() {
      return this.blockInteractor;
   }

   @Generated
   public boolean isRotationPending() {
      return this.rotationPending;
   }

   @Generated
   public int getPreviousSlot() {
      return this.previousSlot;
   }

   @Generated
   public double getPlacementY() {
      return this.placementY;
   }

   @Generated
   public boolean isBreezlyLeft() {
      return this.breezlyLeft;
   }

   @Generated
   public int getBreezlyTicks() {
      return this.breezlyTicks;
   }

   @Generated
   public ScaffoldSneakController getSneakController() {
      return this.sneakController;
   }

   @Generated
   public KillAura getKillAura() {
      return this.killAuraX;
   }

   @Generated
   public boolean isPlacing() {
      return this.placing;
   }

   @Generated
   public ScaffoldWalk setRotationPending(boolean flag) {
      this.rotationPending = flag;
      return this;
   }

   public enum EdgeDetection implements DisplayNameProvider {
      SIMPLE("Simple"),
      BOX("Box");

      private final String displayName;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      EdgeDetection(String text) {
         this.displayName = text;
      }
   }

   public enum RotationMode implements DisplayNameProvider {
      CALCULATED("Calculated"),
      BRUTEFORCE("Bruteforce"),
      BACKWARDS("Backwards (180°)"),
      STATIC("Static"),
      ECONOMIC("Economic"),
      STABLE("Stable (Adapt)"),
      HYPIXEL("Hypixel (Adapt)");

      private final String displayName;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      RotationMode(String text) {
         this.displayName = text;
      }
   }

   public enum SafeWalkMode implements DisplayNameProvider {
      NONE("None"),
      NORMAL("Normal"),
      JUMP("Jump");

      private final String displayName;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      SafeWalkMode(String text) {
         this.displayName = text;
      }
   }

   public enum SneakFeature implements DisplayNameProvider {
      EDGE("Edge"),
      DISTANCE("Traveled distance"),
      DELAY("Delay");

      private final String name;
      private static final ScaffoldWalk.SneakFeature[] VALUES = values();

      @Override
      public String displayName() {
         return this.name;
      }

      @Generated
      SneakFeature(String text) {
         this.name = text;
      }
   }

   public enum SprintMode implements DisplayNameProvider {
      NORMAL("Normal", new ScaffoldSprintNormal()),
      HYPIXEL("Hypixel", new ScaffoldSprintHypixel());

      private final String displayName;
      private final ScaffoldSprintHandler sprint;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      public ScaffoldSprintHandler sprint() {
         return this.sprint;
      }

      @Generated
      SprintMode(String text, ScaffoldSprintHandler scaffoldSprintHandler) {
         this.displayName = text;
         this.sprint = scaffoldSprintHandler;
      }
   }

   public enum TowerMode implements DisplayNameProvider {
      HYPIXEL("Hypixel", new ScaffoldTowerHypixel()),
      VANILLA("Vanilla", new AdaptVanillaTower()),
      NCP("NCP", new ScaffoldTowerNCP());

      private final String displayName;
      private final ScaffoldTowerHandler tower;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      public ScaffoldTowerHandler tower() {
         return this.tower;
      }

      @Generated
      TowerMode(String text, ScaffoldTowerHandler scaffoldTowerHandler) {
         this.displayName = text;
         this.tower = scaffoldTowerHandler;
      }
   }
}
