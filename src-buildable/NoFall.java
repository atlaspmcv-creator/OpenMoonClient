import com.moon.events.subscription.Subscribe;
import lombok.Generated;

public class NoFall extends Module {
   private final ModeSetting<NoFall.Mode> mode = ModeSetting.builder("mode", NoFall.Mode.class, this).defaultValue("Mode", NoFall.Mode.VANILLA).build();

   public NoFall(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      this.setSuffix(this.mode.getValue().displayName());
   }

   public enum Mode implements ModuleMode<NoFall>, DisplayNameProvider {
      VANILLA("Vanilla", new NoFallReference()),
      FLAG("Flag", new NoFallFlag()),
      VERUS("Verus", new NoFallVerus()),
      BLINK("Blink", new NoFallBlink()),
      COLLISION("Collision", new NoFallCollision()),
      WATCHDOG("Watchdog", new NoFallWatchdog());

      final String name;
      final ModuleReference<NoFall> mode;

      @Override
      public ModuleReference<NoFall> mode() {
         return this.mode;
      }

      @Override
      public String displayName() {
         return this.name;
      }

      @Generated
      Mode(String text, ModuleReference<NoFall> moduleReference) {
         this.name = text;
         this.mode = moduleReference;
      }
   }
}
