import lombok.Generated;

public class Velocity extends Module {
   private final ModeSetting<Velocity.Mode> mode = ModeSetting.builder("mode", Velocity.Mode.class, this).defaultValue("Mode", Velocity.Mode.NORMAL).build();
   public final IntegerSetting horizontalMod = IntegerSetting.builder("horizontal-mod")
      .range("Horizontal modifier", 50, 0, 100, 1)
      .visibility(() -> this.mode.getValue() == Velocity.Mode.NORMAL)
      .build();
   public final IntegerSetting verticalMod = IntegerSetting.builder("vertical-mod")
      .range("Vertical modifier", 50, 0, 100, 1)
      .visibility(() -> this.mode.getValue() == Velocity.Mode.NORMAL)
      .build();
   public final IntegerSetting verticalDelay = IntegerSetting.builder("vertical-delay")
      .range("Delay", 0, 0, 10, 1)
      .visibility(() -> this.mode.getValue() == Velocity.Mode.NORMAL)
      .build();
   public final IntegerSetting modifierDuration = IntegerSetting.builder("modifier-duration")
      .range("Modifier duration", 0, 1, 10, 1)
      .visibility(() -> this.mode.getValue() == Velocity.Mode.NORMAL)
      .build();
   public final BooleanSetting reverseHorizontal = BooleanSetting.builder("reverse-horizontal")
      .defaultValue("Reverse horizontal", false)
      .visibility(() -> this.mode.getValue() == Velocity.Mode.NORMAL)
      .build();
   public final BooleanSetting reverseVertical = BooleanSetting.builder("reverse-vertical")
      .defaultValue("Reverse vertical", false)
      .visibility(() -> this.mode.getValue() == Velocity.Mode.NORMAL)
      .build();
   public final BooleanSetting allowCancel = BooleanSetting.builder("allow-cancel")
      .defaultValue("Allow cancel", false)
      .visibility(() -> this.mode.getValue() == Velocity.Mode.NORMAL)
      .build();
   public final BooleanSetting delayedStackVelocities = BooleanSetting.builder("delayed-stack-velocities")
      .defaultValue("Stack velocities", true)
      .visibility(() -> this.mode.getValue() == Velocity.Mode.DELAYED)
      .build();
   public final IntegerSetting delayedTimeoutTicks = IntegerSetting.builder("delayed-timeout-ticks")
      .range("Time-out", 12, 1, 60, 1)
      .visibility(() -> this.mode.getValue() == Velocity.Mode.DELAYED)
      .build();
   public final BooleanSetting modifyExplosions = BooleanSetting.builder("modify-explosions").defaultValue("Modify explosions", true).build();

   public Velocity(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   public enum Mode implements ModuleMode<Velocity>, DisplayNameProvider {
      NORMAL("Normal", new VelocityNormalMode()),
      DELAYED("Delayed", new VelocityDelayedMode()),
      JUMP("Jump", new VelocityJumpMode()),
      GRIM("Grim (2.0)", new VelocityGrimMode()),
      WATCHDOG("Watchdog", new VelocityWatchdogMode());

      final String name;
      final ModuleReference<Velocity> mode;

      @Override
      public ModuleReference<Velocity> mode() {
         return this.mode;
      }

      @Override
      public String displayName() {
         return this.name;
      }

      @Generated
      Mode(String text, ModuleReference<Velocity> moduleReference) {
         this.name = text;
         this.mode = moduleReference;
      }
   }
}
