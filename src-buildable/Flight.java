import com.moon.events.subscription.Subscribe;
import lombok.Generated;

public class Flight extends Module {
   private final ModeSetting<Flight.Mode> mode = ModeSetting.builder("mode", Flight.Mode.class, this).defaultValue("Mode", Flight.Mode.VANILLA).build();
   public final FloatSetting vanillaVerticalSpeed = FloatSetting.builder("vanilla-vertical-speed")
      .range("Vertical Speed", 1.0F, 0.0F, 5.0F, 0.1F)
      .visibility(() -> this.mode.getValue() == Flight.Mode.VANILLA)
      .build();
   public final FloatSetting vanillaHorizontalSpeed = FloatSetting.builder("vanilla-horizontal-speed")
      .range("Horizontal Speed", 1.0F, 0.0F, 5.0F, 0.1F)
      .visibility(() -> this.mode.getValue() == Flight.Mode.VANILLA)
      .build();
   public final FloatSetting funcraftSpeed = FloatSetting.builder("funcraft-speed")
      .range("Speed", 2.0F, 0.0F, 10.0F, 0.1F)
      .visibility(() -> this.mode.getValue() == Flight.Mode.FUN_CRAFT)
      .build();
   public final BooleanSetting verusDelayTransactions = BooleanSetting.builder("verus-delay-transactions")
      .defaultValue("Delay transactions", true)
      .visibility(() -> this.mode.getValue() == Flight.Mode.VERUS)
      .build();
   public final IntegerSetting verusDelayTicks = IntegerSetting.builder("verus-delay-ticks")
      .range("Transaction delay", 15, 0, 50, 1)
      .visibility(() -> this.mode.getValue() == Flight.Mode.VERUS && this.verusDelayTransactions.getValue())
      .build();
   public final BooleanSetting verusWaitForDelay = BooleanSetting.builder("verus-wait-for-delay")
      .defaultValue("Wait for delay", true)
      .visibility(() -> this.mode.getValue() == Flight.Mode.VERUS && this.verusDelayTransactions.getValue())
      .build();
   public final BooleanSetting watchdogBoost = BooleanSetting.builder("watchdog-boost")
      .defaultValue("Damage boost", true)
      .visibility(() -> this.mode.getValue() == Flight.Mode.OLD_WATCHDOG)
      .build();
   public final BooleanSetting watchdogWaitForDamage = BooleanSetting.builder("watchdog-wait-for-damage")
      .defaultValue("Wait for damage", true)
      .visibility(() -> this.mode.getValue() == Flight.Mode.OLD_WATCHDOG && this.watchdogBoost.getValue())
      .build();
   public final FloatSetting watchdogSpeed = FloatSetting.builder("watchdog-speed")
      .range("Speed", 3.0F, 0.1F, 3.0F, 0.1F)
      .visibility(() -> this.mode.getValue() == Flight.Mode.OLD_WATCHDOG && this.watchdogBoost.getValue())
      .build();
   public final BooleanSetting watchdogDropFly = BooleanSetting.builder("watchdog-drop-fly")
      .defaultValue("Drop Fly", true)
      .visibility(() -> this.mode.getValue() == Flight.Mode.OLD_WATCHDOG)
      .build();
   public final FloatSetting watchdogDropFlySpeed = FloatSetting.builder("watchdog-drop-fly-speed")
      .range("Drop Fly Speed", 3.0F, 0.1F, 3.0F, 0.1F)
      .visibility(() -> this.mode.getValue() == Flight.Mode.OLD_WATCHDOG && this.watchdogDropFly.getValue())
      .build();
   public final BooleanSetting watchdogTimerBoost = BooleanSetting.builder("watchdog-timer-boost")
      .defaultValue("Timer boost", true)
      .visibility(() -> this.mode.getValue() == Flight.Mode.OLD_WATCHDOG && this.watchdogBoost.getValue())
      .build();
   public final FloatSetting watchdogTimerAmount = FloatSetting.builder("watchdog-timer-amount")
      .range("Timer amount", 2.0F, 0.1F, 5.0F, 0.1F)
      .visibility(() -> this.mode.getValue() == Flight.Mode.OLD_WATCHDOG && this.watchdogTimerBoost.getValue())
      .build();
   public final IntegerSetting watchdogTimerDuration = IntegerSetting.builder("watchdog-timer-duration")
      .range("Timer duration", 500, 100, 1500, 50)
      .visibility(() -> this.mode.getValue() == Flight.Mode.OLD_WATCHDOG && this.watchdogTimerBoost.getValue())
      .build();
   public final BooleanSetting viewBobbing = BooleanSetting.builder("view-bobbing").defaultValue("View bobbing", false).build();

   public Flight(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() == TickEvent.a.POST) {
         if (this.viewBobbing.getValue()) {
            minecraft.thePlayer.cameraYaw = 0.081F;
         }

         this.setSuffix(this.mode.getValue().displayName());
      }
   }

   @Generated
   public ModeSetting<Flight.Mode> getMode() {
      return this.mode;
   }

   @Generated
   public FloatSetting getVanillaVerticalSpeed() {
      return this.vanillaVerticalSpeed;
   }

   @Generated
   public FloatSetting getVanillaHorizontalSpeed() {
      return this.vanillaHorizontalSpeed;
   }

   @Generated
   public FloatSetting getFuncraftSpeed() {
      return this.funcraftSpeed;
   }

   @Generated
   public BooleanSetting getVerusDelayTransactions() {
      return this.verusDelayTransactions;
   }

   @Generated
   public IntegerSetting getVerusDelayTicks() {
      return this.verusDelayTicks;
   }

   @Generated
   public BooleanSetting getVerusWaitForDelay() {
      return this.verusWaitForDelay;
   }

   @Generated
   public BooleanSetting getWatchdogBoost() {
      return this.watchdogBoost;
   }

   @Generated
   public BooleanSetting getWatchdogWaitForDamage() {
      return this.watchdogWaitForDamage;
   }

   @Generated
   public FloatSetting getWatchdogSpeed() {
      return this.watchdogSpeed;
   }

   @Generated
   public BooleanSetting getWatchdogDropFly() {
      return this.watchdogDropFly;
   }

   @Generated
   public FloatSetting getWatchdogDropFlySpeed() {
      return this.watchdogDropFlySpeed;
   }

   @Generated
   public BooleanSetting getWatchdogTimerBoost() {
      return this.watchdogTimerBoost;
   }

   @Generated
   public FloatSetting getWatchdogTimerAmount() {
      return this.watchdogTimerAmount;
   }

   @Generated
   public IntegerSetting getWatchdogTimerDuration() {
      return this.watchdogTimerDuration;
   }

   @Generated
   public BooleanSetting getViewBobbing() {
      return this.viewBobbing;
   }

   /** Speed is disabled while Flight is on; it is restored only if it was on before Flight. */
   private boolean reenableSpeedOnFlightOff;

   @Override
   public void onEnable() {
      MoonClient client = MoonClient.getInstance();
      if (client == null || client.getModuleManager() == null) return;
      Speed speed = client.getModuleManager().getByClass(Speed.class);
      this.reenableSpeedOnFlightOff = speed != null && speed.isEnabled();
      if (this.reenableSpeedOnFlightOff) {
         speed.setEnabled(false);
      }
   }

   @Override
   public void onDisable() {
      if (!this.reenableSpeedOnFlightOff) return;
      this.reenableSpeedOnFlightOff = false;
      MoonClient client = MoonClient.getInstance();
      if (client == null || client.getModuleManager() == null) return;
      Speed speed = client.getModuleManager().getByClass(Speed.class);
      if (speed != null && !speed.isEnabled()) {
         speed.setEnabled(true);
      }
   }

   public enum Mode implements ModuleMode<Flight>, DisplayNameProvider {
      VANILLA("Vanilla", new FlightVanilla()),
      VELOCITY("Velocity", new FlightVelocity()),
      FUN_CRAFT("FunCraft", new FlightFunCraft()),
      BLOCK_DROP("BlockDrop", new FlightBlockDrop()),
      NEGATIVITY("Negativity", new FlightNegativity()),
      COLLISION("Collision", new FlightCollision()),
      VERUS("Verus", new FlightVerus()),
      OLD_WATCHDOG("Old Watchdog", new FlightOldWatchdog());

      final String name;
      final ModuleReference<Flight> mode;

      @Override
      public ModuleReference<Flight> mode() {
         return this.mode;
      }

      @Override
      public String displayName() {
         return this.name;
      }

      @Generated
      Mode(String text, ModuleReference<Flight> moduleReference) {
         this.name = text;
         this.mode = moduleReference;
      }
   }
}
