import com.moon.events.subscription.Subscribe;
import lombok.Generated;

public class Tickbase extends Module {
   private final ModeSetting<Tickbase.Mode> mode = ModeSetting.builder("mode", Tickbase.Mode.class, this).defaultValue("Mode", Tickbase.Mode.NORMAL).build();
   private final IntegerSetting maxTicks = IntegerSetting.builder("max-ticks").range("Max ticks", 10, 1, 40, 1).build();
   private final IntegerSetting delayTicks = IntegerSetting.builder("delay-ticks")
      .range("Delay", 500, 0, 2000, 50)
      .visibility(() -> this.mode.getValue() == Tickbase.Mode.NORMAL)
      .build();

   public Tickbase(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      this.setSuffix(this.mode.getValue().displayName());
   }

   @Generated
   public ModeSetting<Tickbase.Mode> getMode() {
      return this.mode;
   }

   @Generated
   public IntegerSetting getMaxTicks() {
      return this.maxTicks;
   }

   @Generated
   public IntegerSetting getDelayTicks() {
      return this.delayTicks;
   }

   public enum Mode implements ModuleMode<Tickbase>, DisplayNameProvider {
      NORMAL("Normal", new TickbaseNormal()),
      REVERSE("Reversed", new TickbaseReversed()),
      BLINK("Past (Experimental)", new TickbasePast());

      private final String displayName;
      private final ModuleReference<Tickbase> mode;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      @Override
      public ModuleReference<Tickbase> mode() {
         return this.mode;
      }

      @Generated
      Mode(String text, ModuleReference<Tickbase> moduleReference) {
         this.displayName = text;
         this.mode = moduleReference;
      }
   }
}
