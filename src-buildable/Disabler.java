import com.moon.events.subscription.Subscribe;
import lombok.Generated;

public class Disabler extends Module {
   private final ModeSetting<Disabler.Mode> mode = ModeSetting.builder("mode", Disabler.Mode.class, this).defaultValue("Mode", Disabler.Mode.SENTINEL).build();
   private final BooleanSetting vulcanStrafeJump = BooleanSetting.builder("vulcan-strafe-jump")
      .defaultValue("Strafe + Jump Motion", false)
      .visibility(() -> this.mode.getValue() == Disabler.Mode.VULCAN)
      .build();
   private final BooleanSetting vulcanScaffold = BooleanSetting.builder("vulcan-scaffold")
      .defaultValue("Scaffold (Sprint)", false)
      .visibility(() -> this.mode.getValue() == Disabler.Mode.VULCAN)
      .build();
   private final BooleanSetting vulcanVelocity = BooleanSetting.builder("vulcan-velocity")
      .defaultValue("Velocity", false)
      .visibility(() -> this.mode.getValue() == Disabler.Mode.VULCAN)
      .build();
   private final IntegerSetting teleportDelay = IntegerSetting.builder("teleport-delay")
      .range("Latency", 40, 2, 100, 1)
      .visibility(() -> this.mode.getValue() == Disabler.Mode.TELEPORT)
      .build();

   public Disabler(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() == TickEvent.a.PRE) {
         this.setSuffix(this.mode.getValue().displayName());
      }
   }

   @Generated
   public ModeSetting<Disabler.Mode> getMode() {
      return this.mode;
   }

   @Generated
   public BooleanSetting getVulcanStrafeJump() {
      return this.vulcanStrafeJump;
   }

   @Generated
   public BooleanSetting getVulcanScaffold() {
      return this.vulcanScaffold;
   }

   @Generated
   public BooleanSetting getVulcanVelocity() {
      return this.vulcanVelocity;
   }

   @Generated
   public IntegerSetting getTeleportDelay() {
      return this.teleportDelay;
   }

   public enum Mode implements ModuleMode<Disabler>, DisplayNameProvider {
      SENTINEL("Sentinel", new DisablerSentinel()),
      TELEPORT("Teleport", new DisablerTeleport()),
      VULCAN("Vulcan", new DisablerVulcan()),
      UNIVERSO_CRAFT("Universo", new DisablerUniverso()),
      DEV("Dev", new DisablerDev());

      final String name;
      final ModuleReference<Disabler> mode;

      @Override
      public ModuleReference<Disabler> mode() {
         return this.mode;
      }

      @Override
      public String displayName() {
         return this.name;
      }

      @Generated
      Mode(String text, ModuleReference<Disabler> moduleReference) {
         this.name = text;
         this.mode = moduleReference;
      }
   }
}
