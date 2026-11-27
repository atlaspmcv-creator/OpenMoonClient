import com.moon.events.subscription.Subscribe;
import java.util.function.Predicate;
import lombok.Generated;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemSword;

public class KillAura extends Module {
   private final FloatSetting aimReach = FloatSetting.builder("aim-reach").range("Aiming Reach", 3.0F, 3.0F, 7.0F, 0.1F).build();
   private final FloatSetting reach = FloatSetting.builder("reach")
      .range("Attack Reach", 3.0F, 3.0F, 6.0F, 0.1F)
      .onChange((floatValue, floatValue2) -> this.aimReach.setMinBound(floatValue2))
      .build();
   private final IntegerSetting cps = IntegerSetting.builder("cps").range("CPS", 8, 1, 20, 1).build();
   private final BooleanSetting velocityAttackSync = BooleanSetting.builder("velocity-attack-sync").defaultValue("Attack sync with velocity", false).build();
   private final MultiSelectSetting<KillAura.TargetType> targets = MultiSelectSetting.builder("targets", KillAura.TargetType.class)
      .defaults("Targets", KillAura.TargetType.PLAYERS)
      .build();
   private final EnumSetting<KillAura.SelectionMode> selectionMode = EnumSetting.builder("selection-mode", KillAura.SelectionMode.class)
      .defaultValue("Selection Mode", KillAura.SelectionMode.SINGLE)
      .build();
   private final IntegerSetting switchDelay = IntegerSetting.builder("switch-delay")
      .range("Switch Delay", 50, 0, 1000, 10)
      .visibility(() -> this.selectionMode.getValue() == KillAura.SelectionMode.SWITCH)
      .build();
   private final EnumSetting<KillAura.SortingType> sortingType = EnumSetting.builder("sorting-type", KillAura.SortingType.class)
      .defaultValue("Sorting Mode", KillAura.SortingType.FOV)
      .visibility(() -> this.selectionMode.getValue() == KillAura.SelectionMode.SINGLE)
      .build();
   private final SettingGroup targetSettings = SettingGroup.builder()
      .settings("Target Settings", this.targets, this.selectionMode, this.switchDelay, this.sortingType)
      .build();
   private final BooleanSetting rotate = BooleanSetting.builder("rotate").defaultValue("Rotate", true).build();
   private final BooleanSetting correctMovement = BooleanSetting.builder("correct-movement").defaultValue("Correct movement", false).build();
   private final BooleanSetting silentlyCorrect = BooleanSetting.builder("silently-correct")
      .defaultValue("Silently correct", false)
      .visibility(this.correctMovement::getValue)
      .build();
   private final FloatSetting rotationSpeed = FloatSetting.builder("rotation-speed").range("Rotation Speed", 90.0F, 1.0F, 180.0F, 1.0F).build();
   private final BooleanSetting onlyRotateWhenNeeded = BooleanSetting.builder("only-rotate-when-needed").defaultValue("Only rotate if required", false).build();
   private final BooleanSetting dontRotateInHitbox = BooleanSetting.builder("dont-rotate-in-hitbox").defaultValue("Don't rotate in hit-box", true).build();
   private final BooleanSetting preventBackSnap = BooleanSetting.builder("prevent-back-snap").defaultValue("Prevent Back-snap", false).build();
   private final MultiSelectSetting<KillAura.RandomizationType> randomizationTypes = MultiSelectSetting.builder(
         "randomization-types", KillAura.RandomizationType.class
      )
      .defaults("Randomization Types")
      .build();
   private final FloatSetting circularSpeed = FloatSetting.builder("circular-speed")
      .range("Circular speed", 0.5F, 0.05F, 2.0F, 0.05F)
      .visibility(() -> this.randomizationTypes.isSelected(KillAura.RandomizationType.CIRCULAR))
      .build();
   private final FloatSetting randomizationAmount = FloatSetting.builder("randomization-amount")
      .range("Randomization Amount", 2.5F, 0.1F, 25.0F, 0.1F)
      .visibility(() -> this.randomizationTypes.isSelected(KillAura.RandomizationType.NORMAL))
      .build();
   private final SettingGroup rotationSettings = SettingGroup.builder()
      .settings(
         "Rotation Settings",
         this.rotate,
         this.correctMovement,
         this.silentlyCorrect,
         this.rotationSpeed,
         this.preventBackSnap,
         this.onlyRotateWhenNeeded,
         this.dontRotateInHitbox,
         this.randomizationTypes,
         this.randomizationAmount,
         this.circularSpeed
      )
      .build();
   private final EnumSetting<KillAura.ClickPattern> clickPattern = EnumSetting.builder("click-pattern", KillAura.ClickPattern.class)
      .defaultValue("Click Pattern", KillAura.ClickPattern.ADVANCED)
      .build();
   public final BooleanSetting doubleValue = BooleanSetting.builder("double")
      .defaultValue("Double clicks", true)
      .visibility(() -> this.clickPattern.getValue() == KillAura.ClickPattern.ADVANCED || this.clickPattern.getValue() == KillAura.ClickPattern.HURT_TIME)
      .build();
   public final BooleanSetting forceBalancedDeviation = BooleanSetting.builder("force-balanced-deviation")
      .defaultValue("Force balanced deviation", true)
      .visibility(() -> this.clickPattern.getValue() == KillAura.ClickPattern.ADVANCED || this.clickPattern.getValue() == KillAura.ClickPattern.HURT_TIME)
      .build();
   public final BooleanSetting forceClickOnTickbase = BooleanSetting.builder("force-click-on-tickbase").defaultValue("Force click on tick-base", true).build();
   public final BooleanSetting realClick = BooleanSetting.builder("real-click").defaultValue("Real click", false).build();
   public final BooleanSetting ignoreBlocking = BooleanSetting.builder("ignore-blocking")
      .defaultValue("Ignore blocking", false)
      .visibility(this.realClick::getValue)
      .build();
   private final SettingGroup attackSettings = SettingGroup.builder()
      .settings(
         "Attack Settings",
         this.clickPattern,
         this.doubleValue,
         this.forceBalancedDeviation,
         this.forceClickOnTickbase,
         this.velocityAttackSync,
         this.realClick,
         this.ignoreBlocking
      )
      .build();
   public final BooleanSetting autoBlock = BooleanSetting.builder("auto-block").defaultValue("Auto block", false).build();
   public final BooleanSetting clickAutoBlock = BooleanSetting.builder("click-auto-block")
      .defaultValue("Click auto block", false)
      .visibility(this.autoBlock::getValue)
      .build();
   public final BooleanSetting unblockOnAttack = BooleanSetting.builder("unblock-on-attack")
      .defaultValue("Unblock on attack", true)
      .visibility(this.autoBlock::getValue)
      .build();
   public final EnumSetting<KillAura.AutoBlockMode> autoBlockMode = EnumSetting.builder("auto-block-mode", KillAura.AutoBlockMode.class)
      .defaultValue("Blocking mode", KillAura.AutoBlockMode.POST)
      .visibility(() -> !this.clickAutoBlock.getValue() && this.autoBlock.getValue())
      .build();
   public final EnumSetting<KillAura.ClickAutoBlockMode> clickAutoBlockMode = EnumSetting.builder("click-auto-block-mode", KillAura.ClickAutoBlockMode.class)
      .defaultValue("Blocking mode", KillAura.ClickAutoBlockMode.HURT_TIME)
      .visibility(() -> this.clickAutoBlock.getValue() && this.autoBlock.getValue())
      .build();
   private final BooleanSetting watchdogAlternative = BooleanSetting.builder("watchdog-alternative")
      .defaultValue("Alternative bypass", false)
      .visibility(() -> this.autoBlockMode.getValue() == KillAura.AutoBlockMode.WATCHDOG && this.autoBlock.getValue() && !this.clickAutoBlock.getValue())
      .build();
   private final SettingGroup blockSettings = SettingGroup.builder()
      .settings(
         "Block Settings", this.autoBlock, this.clickAutoBlock, this.unblockOnAttack, this.autoBlockMode, this.clickAutoBlockMode, this.watchdogAlternative
      )
      .build();
   private final BooleanSetting allowWithScaffold = BooleanSetting.builder("allow-with-scaffold")
      .defaultValue("Allow with Scaffold", false)
      .tooltip("Attacks between block placements while Scaffold is enabled")
      .build();
   private final TargetSelector targetSelector = new TargetSelector(this);
   private final RotationManager rotationManager = new RotationManager(this);
   private final ClickScheduler clickScheduler = new ClickScheduler(this);
   private ScaffoldWalk scaffoldWalk;
   private boolean scaffoldWalkActive;

   public KillAura(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Override
   public void onEnable() {
      if (this.isAutoBlockEnabled()) {
         this.getAutoBlockHandler().reset();
      }

      this.rotationManager.reset();
      this.targetSelector.reset();
      super.onEnable();
   }

   @Override
   public void onDisable() {
      if (this.isAutoBlockEnabled()) {
         this.getAutoBlockHandler().disable();
      }

      this.rotationManager.disable();
      this.targetSelector.disable();
      super.onDisable();
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      this.aimReach.setMinBound(this.reach.getValue());
      if (tickEvent.getPhase() == TickEvent.a.PRE && minecraft.thePlayer != null && minecraft.theWorld != null) {
         if (!this.isAuraCheckCancelled()) {
            this.targetSelector.updateTarget();
            this.rotationManager.updateRotation(this.targetSelector.getTarget());
         }
      }
   }

   @Subscribe
   public void onInputMove(InputMoveEvent inputMoveEvent) {
      if (!this.isAuraCheckCancelled()) {
         if (this.correctMovement.getValue() && this.silentlyCorrect.getValue() && minecraft.thePlayer.Lx()) {
            float floatValue = this.rotationManager.getTargetRotation().aBz();
            float[] floatValueArray = RotationUtils.getMovementInput(minecraft.thePlayer.rotationYaw, floatValue);
            inputMoveEvent.setForward(floatValueArray[0]);
         }
      }
   }

   @Subscribe
   public void onStrafe(StrafeEvent strafeEvent) {
      if (!this.isAuraCheckCancelled()) {
         if (this.rotationManager.hasTargetRotation() && this.correctMovement.getValue()) {
            float floatValue = strafeEvent.getForward() * strafeEvent.getForward() + strafeEvent.getStrafe() * strafeEvent.getStrafe();
            float floatValue2 = this.rotationManager.getTargetRotation().aBz();
            if (this.silentlyCorrect.getValue()) {
               if (floatValue > 1.0E-6F) {
                  float[] floatValueArray = RotationUtils.getMovementInput(minecraft.thePlayer.rotationYaw, floatValue2);
                  float floatValue3 = 0.98F;
                  if (minecraft.thePlayer.isUsingItem()) {
                     NoSlowDownEvent noSlowDownEvent = new NoSlowDownEvent(NoSlowDownEvent.Cause.ITEM);
                     MoonClient.getInstance().getEventBus().publish(noSlowDownEvent);
                     if (!noSlowDownEvent.isCancelled()) {
                        floatValue3 *= 0.2F;
                     }
                  }

                  if (minecraft.thePlayer.isSneaking()) {
                     NoSlowDownEvent noSlowDownEvent2 = new NoSlowDownEvent(NoSlowDownEvent.Cause.SNEAKING);
                     MoonClient.getInstance().getEventBus().publish(noSlowDownEvent2);
                     if (!noSlowDownEvent2.isCancelled()) {
                        floatValue3 *= 0.3F;
                     }
                  }

                  strafeEvent.setYaw(floatValue2);
                  strafeEvent.setForward(floatValueArray[0] * floatValue3);
                  strafeEvent.setStrafe(floatValueArray[1] * floatValue3);
               }
            } else {
               strafeEvent.setYaw(floatValue2);
            }
         }
      }
   }

   @Subscribe
   public void onTickbase(TickbaseEvent tickbaseEvent) {
      if (this.forceClickOnTickbase.getValue() && this.targetSelector.hasTarget()) {
         this.clickScheduler.doClick();
         this.clickScheduler.setElapsedTicks(0);
         this.clickScheduler.setSkipScheduling(true);
      }
   }

   @Subscribe
   public void onKeyState(KeyStateEvent keyStateEvent) {
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (!this.isAuraCheckCancelled()) {
         if (this.isAutoBlockEnabled()) {
            this.getAutoBlockHandler().onPacket(packetEvent);
         }
      }
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (!this.isAuraCheckCancelled()) {
         this.setSuffix(this.selectionMode.getValue().displayName);
         if (this.isAutoBlockEnabled()) {
            this.getAutoBlockHandler().onUpdate(updateEvent);
         }

         if (this.rotationManager.hasTargetRotation() && updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
            org.lwjgl.util.vector.k k = this.rotationManager.getTargetRotation();
            if (this.rotate.getValue()) {
               updateEvent.setYaw(k.aBz());
               updateEvent.setPitch(k.aBA());
            }

            if (this.targetSelector.hasTarget()) {
               this.clickScheduler.update();
            }
         }
      }
   }

   @Subscribe
   public void onRotation(RotationEvent rotationEvent) {
      if (!this.isAuraCheckCancelled()) {
         if (this.rotationManager.hasTargetRotation()) {
            org.lwjgl.util.vector.k k = this.rotationManager.getTargetRotation();
            rotationEvent.setYaw(k.aBz());
            rotationEvent.setPitch(k.aBA());
         }
      }
   }

   @Subscribe
   public void onMovementYaw(MovementYawEvent movementYawEvent) {
      if (!this.isAuraCheckCancelled()) {
         if (this.rotationManager.hasTargetRotation() && this.correctMovement.getValue()) {
            movementYawEvent.setYaw(this.rotationManager.getTargetRotation().aBz());
         }
      }
   }

   @Subscribe
   public void onItemUseRender(ItemUseRenderEvent itemUseRenderEvent) {
      if (!this.isAuraCheckCancelled()) {
         if (this.isAutoBlockEnabled() && minecraft.thePlayer.getHeldItem() != null && minecraft.thePlayer.getHeldItem().getItem() instanceof ItemSword && this.targetSelector.hasTarget()) {
            itemUseRenderEvent.setCancelled(true);
         }
      }
   }

   @Subscribe
   public void onReach(ReachEvent reachEvent) {
      if (this.realClick.getValue()) {
         reachEvent.setReach(this.reach.getValue().floatValue());
      }
   }

   @Subscribe
   public void onBlockingAttack(BlockingAttackEvent blockingAttackEvent) {
      if (this.ignoreBlocking.getValue() && this.targetSelector.hasTarget()) {
         blockingAttackEvent.setCancelled(true);
      }
   }

   public boolean isAutoBlockEnabled() {
      return this.autoBlock.getValue();
   }

   public AutoBlockHandler getAutoBlockHandler() {
      AutoBlockHandler autoBlockHandler = this.clickAutoBlock.getValue() ? this.clickAutoBlockMode.getValue().template() : this.autoBlockMode.getValue().template();
      autoBlockHandler.setKillAura(this);
      return autoBlockHandler;
   }

   private void initScaffoldWalk() {
      if (this.scaffoldWalk == null) {
         this.scaffoldWalk = MoonClient.getInstance().getModuleManager().getByClass(ScaffoldWalk.class);
      }
   }

   private boolean isAuraCheckCancelled() {
      AuraCheckEvent auraCheckEvent = new AuraCheckEvent();
      MoonClient.getInstance().getEventBus().publish(auraCheckEvent);
      return auraCheckEvent.isCancelled();
   }

   @Generated
   public FloatSetting getAimReach() {
      return this.aimReach;
   }

   @Generated
   public FloatSetting getReach() {
      return this.reach;
   }

   @Generated
   public IntegerSetting getCps() {
      return this.cps;
   }

   @Generated
   public BooleanSetting getVelocityAttackSync() {
      return this.velocityAttackSync;
   }

   @Generated
   public MultiSelectSetting<KillAura.TargetType> getTargets() {
      return this.targets;
   }

   @Generated
   public EnumSetting<KillAura.SelectionMode> getSelectionMode() {
      return this.selectionMode;
   }

   @Generated
   public IntegerSetting getSwitchDelay() {
      return this.switchDelay;
   }

   @Generated
   public EnumSetting<KillAura.SortingType> getSortingType() {
      return this.sortingType;
   }

   @Generated
   public SettingGroup getTargetSettings() {
      return this.targetSettings;
   }

   @Generated
   public BooleanSetting getRotate() {
      return this.rotate;
   }

   @Generated
   public BooleanSetting getCorrectMovement() {
      return this.correctMovement;
   }

   @Generated
   public BooleanSetting getSilentlyCorrect() {
      return this.silentlyCorrect;
   }

   @Generated
   public FloatSetting getRotationSpeed() {
      return this.rotationSpeed;
   }

   @Generated
   public BooleanSetting getOnlyRotateWhenNeeded() {
      return this.onlyRotateWhenNeeded;
   }

   @Generated
   public BooleanSetting getDontRotateInHitbox() {
      return this.dontRotateInHitbox;
   }

   @Generated
   public BooleanSetting getPreventBackSnap() {
      return this.preventBackSnap;
   }

   @Generated
   public MultiSelectSetting<KillAura.RandomizationType> getRandomizationTypes() {
      return this.randomizationTypes;
   }

   @Generated
   public FloatSetting getCircularSpeed() {
      return this.circularSpeed;
   }

   @Generated
   public FloatSetting getRandomizationAmount() {
      return this.randomizationAmount;
   }

   @Generated
   public SettingGroup getRotationSettings() {
      return this.rotationSettings;
   }

   @Generated
   public EnumSetting<KillAura.ClickPattern> getClickPattern() {
      return this.clickPattern;
   }

   @Generated
   public BooleanSetting getDoubleValue() {
      return this.doubleValue;
   }

   @Generated
   public BooleanSetting getForceBalancedDeviation() {
      return this.forceBalancedDeviation;
   }

   @Generated
   public BooleanSetting getForceClickOnTickbase() {
      return this.forceClickOnTickbase;
   }

   @Generated
   public BooleanSetting getRealClick() {
      return this.realClick;
   }

   @Generated
   public BooleanSetting getIgnoreBlocking() {
      return this.ignoreBlocking;
   }

   @Generated
   public SettingGroup getAttackSettings() {
      return this.attackSettings;
   }

   @Generated
   public BooleanSetting getAutoBlock() {
      return this.autoBlock;
   }

   @Generated
   public BooleanSetting getClickAutoBlock() {
      return this.clickAutoBlock;
   }

   @Generated
   public BooleanSetting getUnblockOnAttack() {
      return this.unblockOnAttack;
   }

   @Generated
   public EnumSetting<KillAura.AutoBlockMode> getAutoBlockMode() {
      return this.autoBlockMode;
   }

   @Generated
   public EnumSetting<KillAura.ClickAutoBlockMode> getClickAutoBlockMode() {
      return this.clickAutoBlockMode;
   }

   @Generated
   public BooleanSetting getWatchdogAlternative() {
      return this.watchdogAlternative;
   }

   @Generated
   public SettingGroup getBlockSettings() {
      return this.blockSettings;
   }

   @Generated
   public BooleanSetting getAllowWithScaffold() {
      return this.allowWithScaffold;
   }

   @Generated
   public TargetSelector getTargetSelector() {
      return this.targetSelector;
   }

   @Generated
   public RotationManager getRotationManager() {
      return this.rotationManager;
   }

   @Generated
   public ClickScheduler getClickScheduler() {
      return this.clickScheduler;
   }

   @Generated
   public ScaffoldWalk getScaffoldWalk() {
      return this.scaffoldWalk;
   }

   @Generated
   public boolean isScaffoldWalkActive() {
      return this.scaffoldWalkActive;
   }

   public enum AutoBlockMode implements DisplayNameProvider {
      PRE("Pre", new PreAutoBlock()),
      POST("Post", new PostAutoBlock()),
      WATCHDOG("Watchdog", new WatchdogAutoBlock()),
      FAKE("Fake", new FakeAutoBlock()),
      SPOOF("Spoof", new SpoofAutoBlock()),
      INVALID("Invalid", new InvalidAutoBlock());

      private final String displayName;
      private final AutoBlockHandler template;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      public AutoBlockHandler template() {
         return this.template;
      }

      @Generated
      AutoBlockMode(String text, AutoBlockHandler autoBlockHandler) {
         this.displayName = text;
         this.template = autoBlockHandler;
      }
   }

   public enum ClickAutoBlockMode implements DisplayNameProvider {
      HURT_TIME("Hurt time", new HurtTimeAutoBlock()),
      ATTACK_SYNC("Attack sync", new AttackSyncAutoBlock()),
      OPTIMIZED("Optimized", new OptimizedAutoBlock()),
      FAKE("Fake", new FakeAutoBlock()),
      HOLD("Hold", new HoldAutoBlock());

      private final String displayName;
      private final AutoBlockHandler template;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      public AutoBlockHandler template() {
         return this.template;
      }

      @Generated
      ClickAutoBlockMode(String text, AutoBlockHandler autoBlockHandler) {
         this.displayName = text;
         this.template = autoBlockHandler;
      }
   }

   public enum ClickPattern implements DisplayNameProvider {
      BASIC("Basic"),
      ADVANCED("Advanced"),
      LATEST("1.9+"),
      HURT_TIME("Hurt time");

      private final String displayName;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      ClickPattern(String text) {
         this.displayName = text;
      }
   }

   public enum RandomizationType implements DisplayNameProvider {
      NORMAL("Normal"),
      ATTACK_POINT("Attack Point"),
      CIRCULAR("Circular");

      private final String displayName;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      RandomizationType(String text) {
         this.displayName = text;
      }
   }

   public enum SelectionMode implements DisplayNameProvider {
      SINGLE("Single"),
      SWITCH("Switch"),
      DYNAMIC("Dynamic");

      private final String displayName;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      SelectionMode(String text) {
         this.displayName = text;
      }
   }

   public enum SortingType implements DisplayNameProvider {
      FOV("Field of View", new FovSorter()),
      HEALTH("Health", new HealthSorter()),
      DISTANCE("Distance", new DistanceSorter());

      private final String displayName;
      private final EntitySorter sorter;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      public EntitySorter sorter() {
         return this.sorter;
      }

      @Generated
      SortingType(String text, EntitySorter entitySorter) {
         this.displayName = text;
         this.sorter = entitySorter;
      }
   }

   public enum TargetType implements DisplayNameProvider {
      PLAYERS("Players", entity -> entity instanceof EntityPlayer),
      ANIMALS("Animals", entity -> entity instanceof EntityAnimal || entity instanceof EntitySquid || entity instanceof EntityVillager),
      MOBS("Mobs", entity -> entity instanceof EntityMob || entity instanceof EntityIronGolem),
      INVISIBLES("Invisibles", Entity::isInvisible);

      private final String displayName;
      private final Predicate<Entity> predicate;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      public Predicate<Entity> predicate() {
         return this.predicate;
      }

      @Generated
      TargetType(String text, Predicate<Entity> predicate2) {
         this.displayName = text;
         this.predicate = predicate2;
      }
   }
}
