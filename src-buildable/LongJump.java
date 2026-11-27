import com.moon.events.subscription.Subscribe;
import lombok.Generated;

public class LongJump extends Module {
   private final ModeSetting<LongJump.Mode> mode = ModeSetting.builder("mode", LongJump.Mode.class, this).defaultValue("Mode", LongJump.Mode.VULCAN).build();
   private final FloatSetting vanillaHeight = FloatSetting.builder("vanilla-height")
      .range("Height", 0.42F, 0.1F, 5.0F, 0.01F)
      .visibility(() -> this.mode.getValue() == LongJump.Mode.VANILLA)
      .build();
   private final FloatSetting vanillaSpeed = FloatSetting.builder("vanilla-speed")
      .range("Speed", 1.0F, 0.1F, 10.0F, 0.1F)
      .visibility(() -> this.mode.getValue() == LongJump.Mode.VANILLA)
      .build();

   public LongJump(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      this.setSuffix(this.mode.getValue().displayName());
   }

   @Generated
   public ModeSetting<LongJump.Mode> getModeSetting() {
      return this.mode;
   }

   @Generated
   public FloatSetting getVanillaHeightSetting() {
      return this.vanillaHeight;
   }

   @Generated
   public FloatSetting getVanillaSpeedSetting() {
      return this.vanillaSpeed;
   }

   public enum Mode implements ModuleMode<LongJump>, DisplayNameProvider {
      VANILLA("Vanilla", new LongJumpVanilla()),
      VULCAN("Vulcan", new LongJumpVulcan());

      private final String displayName;
      private final ModuleReference<LongJump> mode;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      @Override
      public ModuleReference<LongJump> mode() {
         return this.mode;
      }

      @Generated
      Mode(String text, ModuleReference<LongJump> moduleReference) {
         this.displayName = text;
         this.mode = moduleReference;
      }
   }
}
