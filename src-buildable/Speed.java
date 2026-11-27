import com.moon.events.subscription.Subscribe;
import lombok.Generated;

public class Speed extends Module {
   private final ModeSetting<Speed.Mode> mode = ModeSetting.builder("mode", Speed.Mode.class, this).defaultValue("Mode", Speed.Mode.VANILLA).build();
   private final BooleanSetting lowerJumpMotion = BooleanSetting.builder("lower-jump-motion")
      .defaultValue("Lower Jump Motion", false)
      .visibility(() -> this.mode.getValue() == Speed.Mode.NCP)
      .build();
   public final BooleanSetting wdDamageBoost = BooleanSetting.builder("wd-damage-boost")
      .defaultValue("Damage Boost", false)
      .visibility(() -> this.mode.getValue() == Speed.Mode.WATCHDOG)
      .build();
   public final FloatSetting wdDamageBoostAmount = FloatSetting.builder("wd-damage-boost-amount")
      .range("Damage Boost Amount", 2.5F, 1.0F, 3.0F, 0.25F)
      .visibility(() -> this.mode.getValue() == Speed.Mode.WATCHDOG && this.wdDamageBoost.getValue())
      .build();
   private final EnumSetting<Speed.VerusMode> verusMode = EnumSetting.builder("verus-mode", Speed.VerusMode.class)
      .defaultValue("Verus Mode", Speed.VerusMode.HOP)
      .visibility(() -> this.mode.getValue() == Speed.Mode.VERUS)
      .build();
   private final BooleanSetting strafeFast = BooleanSetting.builder("strafe-fast")
      .defaultValue("Fast", true)
      .visibility(() -> this.mode.getValue() == Speed.Mode.STRAFE)
      .build();
   private final BooleanSetting hurtTimeBoost = BooleanSetting.builder("hurt-time-boost")
      .defaultValue("Hurt Time Boost", false)
      .visibility(() -> this.mode.getValue() == Speed.Mode.STRAFE && !this.strafeFast.getValue())
      .build();
   private final FloatSetting hurtTimeBoostAmount = FloatSetting.builder("hurt-time-boost-amount")
      .range("Hurt Time Boost Amount", 1.0F, 1.0F, 10.0F, 0.25F)
      .visibility(() -> this.mode.getValue() == Speed.Mode.STRAFE && this.hurtTimeBoost.getValue() && !this.strafeFast.getValue())
      .build();
   public final BooleanSetting universoDamageBoost = BooleanSetting.builder("universo-damage-boost")
      .defaultValue("Damage Boost", false)
      .visibility(() -> this.mode.getValue() == Speed.Mode.UNIVERSO)
      .build();
   public final FloatSetting universoDamageBoostAmount = FloatSetting.builder("universo-damage-boost-amount")
      .range("Damage Boost Amount", 2.5F, 1.0F, 3.0F, 0.25F)
      .visibility(() -> this.mode.getValue() == Speed.Mode.UNIVERSO && this.universoDamageBoost.getValue())
      .build();
   public final BooleanSetting vanillaJump = BooleanSetting.builder("vanilla-jump")
      .defaultValue("Jump", true)
      .visibility(() -> this.mode.getValue() == Speed.Mode.VANILLA)
      .build();
   public final FloatSetting vanillaSpeed = FloatSetting.builder("vanilla-speed")
      .range("Speed", 0.5F, 0.1F, 10.0F, 0.1F)
      .visibility(() -> this.mode.getValue() == Speed.Mode.VANILLA)
      .build();
   public final BooleanSetting oldNcpDamageBoost = BooleanSetting.builder("old-ncp-damage-boost")
      .defaultValue("Damage Boost", false)
      .visibility(() -> this.mode.getValue() == Speed.Mode.OLD_NCP)
      .build();
   public final FloatSetting oldNcpDamageBoostStrength = FloatSetting.builder("old-ncp-damage-boost-strength")
      .range("Damage Boost Strength", 0.6F, 0.1F, 2.0F, 0.1F)
      .visibility(() -> this.mode.getValue() == Speed.Mode.OLD_NCP && this.oldNcpDamageBoost.getValue())
      .build();

   public Speed(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      this.setSuffix(this.mode.getValue().displayName());
   }

   @Generated
   public ModeSetting<Speed.Mode> getModeSetting() {
      return this.mode;
   }

   @Generated
   public BooleanSetting getLowerJumpMotionSetting() {
      return this.lowerJumpMotion;
   }

   @Generated
   public BooleanSetting getWdDamageBoostSetting() {
      return this.wdDamageBoost;
   }

   @Generated
   public FloatSetting getWdDamageBoostAmountSetting() {
      return this.wdDamageBoostAmount;
   }

   @Generated
   public EnumSetting<Speed.VerusMode> getVerusModeSetting() {
      return this.verusMode;
   }

   @Generated
   public BooleanSetting getStrafeFastSetting() {
      return this.strafeFast;
   }

   @Generated
   public BooleanSetting getHurtTimeBoostSetting() {
      return this.hurtTimeBoost;
   }

   @Generated
   public FloatSetting getHurtTimeBoostAmountSetting() {
      return this.hurtTimeBoostAmount;
   }

   @Generated
   public BooleanSetting getUniversoDamageBoostSetting() {
      return this.universoDamageBoost;
   }

   @Generated
   public FloatSetting getUniversoDamageBoostAmountSetting() {
      return this.universoDamageBoostAmount;
   }

   @Generated
   public BooleanSetting getVanillaJumpSetting() {
      return this.vanillaJump;
   }

   @Generated
   public FloatSetting getVanillaSpeedSetting() {
      return this.vanillaSpeed;
   }

   @Generated
   public BooleanSetting getOldNcpDamageBoostSetting() {
      return this.oldNcpDamageBoost;
   }

   @Generated
   public FloatSetting getOldNcpDamageBoostStrengthSetting() {
      return this.oldNcpDamageBoostStrength;
   }

   public enum Mode implements ModuleMode<Speed>, DisplayNameProvider {
      VANILLA("Vanilla", new SpeedVanilla()),
      NCP("NCP", new SpeedNCP()),
      WATCHDOG("Watchdog", new SpeedWatchdog()),
      LEGIT("Legit", new SpeedLegit()),
      VULCAN("Vulcan", new SpeedVulcan()),
      VERUS("Verus", new SpeedVerus()),
      STRAFE("Strafe", new SpeedStrafe()),
      UNIVERSO("Universo", new SpeedUniverso()),
      OLD_NCP("Old NCP", new SpeedOldNCP());

      final String name;
      final ModuleReference<Speed> mode;

      @Override
      public ModuleReference<Speed> mode() {
         return this.mode;
      }

      @Override
      public String displayName() {
         return this.name;
      }

      @Generated
      Mode(String text, ModuleReference<Speed> moduleReference) {
         this.name = text;
         this.mode = moduleReference;
      }
   }

   public enum VerusMode implements DisplayNameProvider {
      GROUND("Ground"),
      HOP("Hop");

      private final String displayName;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      VerusMode(String text) {
         this.displayName = text;
      }
   }
}
