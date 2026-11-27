import com.moon.events.subscription.Subscribe;
import lombok.Generated;

public class Step extends Module {
   public final ModeSetting<Step.Mode> mode = ModeSetting.builder("mode", Step.Mode.class, this).defaultValue("Mode", Step.Mode.WATCHDOG).build();
   public final FloatSetting ncpheight = FloatSetting.builder("ncpHeight")
      .range("Height", 1.5F, 1.0F, 3.0F, 0.5F)
      .visibility(() -> this.mode.getValue() == Step.Mode.NCP)
      .build();
   public final BooleanSetting ncpsmooth = BooleanSetting.builder("ncpSmooth")
      .defaultValue("Smooth", true)
      .visibility(() -> this.mode.getValue() == Step.Mode.NCP)
      .build();

   public Step(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      this.setSuffix(this.mode.getValue().displayName());
   }

   private enum Mode implements ModuleMode<Step>, DisplayNameProvider {
      WATCHDOG("Watchdog", new StepWatchdog()),
      NCP("NCP", new StepNCP());

      private final String name;
      private final ModuleReference<Step> mode;

      @Override
      public String displayName() {
         return this.name;
      }

      @Override
      public ModuleReference<Step> mode() {
         return this.mode;
      }

      @Generated
      Mode(String text, ModuleReference<Step> moduleReference) {
         this.name = text;
         this.mode = moduleReference;
      }
   }
}
