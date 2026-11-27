import lombok.Generated;

public class WTap extends Module {
   private final ModeSetting<WTap.Mode> mode = ModeSetting.builder("mode", WTap.Mode.class, this).defaultValue("Mode", WTap.Mode.BLATANT).build();
   private final BooleanSetting doublePacket = BooleanSetting.builder("double-packet")
      .defaultValue("Double Packet", false)
      .visibility(() -> this.mode.getValue() == WTap.Mode.BLATANT)
      .build();
   private final EnumSetting<WTap.TapTiming> tapTiming = EnumSetting.builder("tap-timing", WTap.TapTiming.class)
      .defaultValue("Tap timing", WTap.TapTiming.HURT_TIME)
      .visibility(() -> this.mode.getValue() == WTap.Mode.LEGIT)
      .build();
   private final IntegerSetting tickDelay = IntegerSetting.builder("tick-delay")
      .range("Tick delay", 9, 0, 10, 1)
      .visibility(() -> this.mode.getValue() == WTap.Mode.LEGIT)
      .build();
   private final BooleanSetting randomizeDelay = BooleanSetting.builder("randomize-delay")
      .defaultValue("Randomize tick delay", false)
      .visibility(() -> this.mode.getValue() == WTap.Mode.LEGIT)
      .build();
   private final IntegerSetting randomizeAmount = IntegerSetting.builder("randomize-amount")
      .range("Randomize amount", 1, 0, 5, 1)
      .visibility(() -> this.mode.getValue() == WTap.Mode.LEGIT && this.randomizeDelay.getValue())
      .build();

   public WTap(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Generated
   public ModeSetting<WTap.Mode> getMode() {
      return this.mode;
   }

   @Generated
   public BooleanSetting getDoublePacket() {
      return this.doublePacket;
   }

   @Generated
   public EnumSetting<WTap.TapTiming> getTapTiming() {
      return this.tapTiming;
   }

   @Generated
   public IntegerSetting getTickDelay() {
      return this.tickDelay;
   }

   @Generated
   public BooleanSetting getRandomizeDelay() {
      return this.randomizeDelay;
   }

   @Generated
   public IntegerSetting getRandomizeAmount() {
      return this.randomizeAmount;
   }

   public enum Mode implements ModuleMode<WTap>, DisplayNameProvider {
      BLATANT("Blatant", new WTapBlatant()),
      LEGIT("Legit", new WTapLegitMode());

      private final String displayName;
      private final ModuleReference<WTap> mode;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      @Override
      public ModuleReference<WTap> mode() {
         return this.mode;
      }

      @Generated
      Mode(String text, ModuleReference<WTap> moduleReference) {
         this.displayName = text;
         this.mode = moduleReference;
      }
   }

   public enum TapTiming implements DisplayNameProvider {
      HURT_TIME("Hurt-time"),
      PAST_ATTACK("Past attack");

      private final String displayName;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      TapTiming(String text) {
         this.displayName = text;
      }
   }
}
