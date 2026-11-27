import com.moon.events.subscription.Subscribe;

public class Reach extends Module {
   private final FloatSetting minReach = FloatSetting.builder("min-reach").range("Min reach", 3.0F, 3.0F, 6.0F, 0.05F).build();
   private final FloatSetting maxReach = FloatSetting.builder("max-reach").range("Max reach", 3.0F, 3.0F, 6.0F, 0.05F).onChange((floatValue, floatValue2) -> {
      if (floatValue2 < this.minReach.getValue()) {
         this.minReach.setValue(floatValue2 - this.minReach.getStep());
      }
   }).build();
   public final BooleanSetting targetHurtTimeSync = BooleanSetting.builder("target-hurt-time-sync").defaultValue("Target hurt-time sync", false).build();

   public Reach(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      this.maxReach.setValue(Math.max(this.maxReach.getValue(), this.minReach.getValue()));
   }

   @Subscribe
   public void onReach(ReachEvent reachEvent) {
      if (!this.targetHurtTimeSync.getValue() || reachEvent.getPointedEntity() == null || reachEvent.getPointedEntity().hurtResistantTime < 12) {
         reachEvent.setReach(MathUtil.randomFloat(this.minReach.getValue(), this.maxReach.getValue()));
      }
   }
}
