import com.moon.events.subscription.Subscribe;
import lombok.Generated;

public class Criticals extends Module {
   private final ModeSetting<Criticals.Mode> mode = ModeSetting.builder("mode", Criticals.Mode.class, this).defaultValue("Mode", Criticals.Mode.VULCAN).build();
   private final IntegerSetting delay = IntegerSetting.builder("delay").range("Delay", 100, 0, 500, 10).build();

   public Criticals(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      this.setSuffix(this.mode.getValue().displayName());
   }

   @Generated
   public ModeSetting<Criticals.Mode> getMode() {
      return this.mode;
   }

   @Generated
   public IntegerSetting getDelay() {
      return this.delay;
   }

   public enum Mode implements ModuleMode<Criticals>, DisplayNameProvider {
      VULCAN("Vulcan", new CriticalsVulcanMode()),
      VERUS("Verus", new CriticalsVerusMode()),
      NCP("NCP", new CriticalsNcpMode());

      private final String displayName;
      private final ModuleReference<Criticals> mode;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      @Override
      public ModuleReference<Criticals> mode() {
         return this.mode;
      }

      @Generated
      Mode(String text, ModuleReference<Criticals> moduleReference) {
         this.displayName = text;
         this.mode = moduleReference;
      }
   }
}
