import lombok.Generated;

public class Timer extends Module {
   private final ModeSetting<Timer.Mode> mode = ModeSetting.builder("mode", Timer.Mode.class, this).defaultValue("Mode", Timer.Mode.NORMAL).build();
   private final FloatSetting speed = FloatSetting.builder("speed").range("Speed", 1.0F, 0.1F, 10.0F, 0.05F).build();
   private final FloatSetting chargeSpeed = FloatSetting.builder("charge-speed")
      .range("Charge speed", 0.3F, 0.1F, 0.9F, 0.05F)
      .visibility(() -> this.mode.getValue() == Timer.Mode.BALANCE)
      .build();
   private final BooleanSetting tickDelay = BooleanSetting.builder("tick-delay").defaultValue("Tick delay", false).build();
   private final FloatSetting ticks = FloatSetting.builder("ticks").range("Ticks", 1.0F, 1.0F, 40.0F, 1.0F).visibility(this.tickDelay::getValue).build();
   private final BooleanSetting balanceOverlay = BooleanSetting.builder("balance-overlay")
      .defaultValue("Overlay", false)
      .visibility(() -> this.mode.getValue() == Timer.Mode.BALANCE)
      .build();
   private final BooleanSetting colorfulBackground = BooleanSetting.builder("colorful-background")
      .defaultValue("Colorful background", true)
      .visibility(() -> this.mode.getValue() == Timer.Mode.BALANCE && this.balanceOverlay.getValue())
      .build();

   public Timer(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Generated
   public ModeSetting<Timer.Mode> getMode() {
      return this.mode;
   }

   @Generated
   public FloatSetting getSpeed() {
      return this.speed;
   }

   @Generated
   public FloatSetting getChargeSpeed() {
      return this.chargeSpeed;
   }

   @Generated
   public BooleanSetting getTickDelay() {
      return this.tickDelay;
   }

   @Generated
   public FloatSetting getTicks() {
      return this.ticks;
   }

   @Generated
   public BooleanSetting getBalanceOverlay() {
      return this.balanceOverlay;
   }

   @Generated
   public BooleanSetting getColorfulBackground() {
      return this.colorfulBackground;
   }

   public enum Mode implements ModuleMode<Timer>, DisplayNameProvider {
      NORMAL("Normal", new TimerNormal()),
      BALANCE("Balance", new TimerBalance());

      private final String displayName;
      private final ModuleReference<Timer> mode;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      @Override
      public ModuleReference<Timer> mode() {
         return this.mode;
      }

      @Generated
      Mode(String text, ModuleReference<Timer> moduleReference) {
         this.displayName = text;
         this.mode = moduleReference;
      }
   }
}
