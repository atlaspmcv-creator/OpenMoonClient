import com.moon.events.subscription.Subscribe;
import lombok.Generated;

public class Spider extends Module {
   private final ModeSetting<Spider.Mode> mode = ModeSetting.builder("mode", Spider.Mode.class, this).defaultValue("Mode", Spider.Mode.VULCAN).build();

   public Spider(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      this.setSuffix(this.mode.getValue().displayName());
   }

   public enum Mode implements ModuleMode<Spider>, DisplayNameProvider {
      VULCAN("Vulcan", new SpiderVulcan());

      private final String displayName;
      private final ModuleReference<Spider> mode;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      @Override
      public ModuleReference<Spider> mode() {
         return this.mode;
      }

      @Generated
      Mode(String text, ModuleReference<Spider> moduleReference) {
         this.displayName = text;
         this.mode = moduleReference;
      }
   }
}
