import com.moon.events.subscription.Subscribe;
import lombok.Generated;

public class AntiVoid extends Module {
   private ModeSetting<AntiVoid.Mode> mode = ModeSetting.builder("mode", AntiVoid.Mode.class, this).defaultValue("Mode", AntiVoid.Mode.POSITION).build();
   private FloatSetting fallDistance = FloatSetting.builder("fall-distance").range("Fall distance", 5.0F, 3.0F, 20.0F, 0.5F).build();

   public AntiVoid(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      this.setSuffix(this.mode.getValue().displayName());
   }

   @Generated
   public ModeSetting<AntiVoid.Mode> getMode() {
      return this.mode;
   }

   @Generated
   public FloatSetting getFallDistance() {
      return this.fallDistance;
   }

   public enum Mode implements ModuleMode<AntiVoid>, DisplayNameProvider {
      POSITION("Position", new AntiVoidPosition()),
      PACKET("Packet", new AntiVoidPacket()),
      WATCHDOG("Watchdog", new AntiVoidWatchdog()),
      BOOST("Boost", new AntiVoidBoost());

      private final String displayName;
      private final ModuleReference<AntiVoid> mode;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      @Override
      public ModuleReference<AntiVoid> mode() {
         return this.mode;
      }

      @Generated
      Mode(String text, ModuleReference<AntiVoid> moduleReference) {
         this.displayName = text;
         this.mode = moduleReference;
      }
   }
}
