import com.moon.events.subscription.Subscribe;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.Entity;
import org.lwjgl.input.e;

public class AutoClicker extends Module {
   public final FloatSetting cps = FloatSetting.builder("cps").range("Click per second", 14.0F, 1.0F, 20.0F, 0.1F).build();
   public final BooleanSetting autoBlock = BooleanSetting.builder("auto-block").defaultValue("Auto-block", true).build();
   public final BooleanSetting targetHurtTimeSync = BooleanSetting.builder("target-hurt-time-sync").defaultValue("Target hurt-time sync", true).build();
   public final BooleanSetting removeAirSwingDelay = BooleanSetting.builder("remove-air-swing-delay").defaultValue("Remove 1.8 swing delay", true).build();
   public final BooleanSetting doubleValue = BooleanSetting.builder("double").defaultValue("Double clicks", true).build();
   public final BooleanSetting forceBalancedDeviation = BooleanSetting.builder("force-balanced-deviation")
      .defaultValue("Force balanced deviation", true)
      .build();
   private final ClickInterval clickInterval = new ClickInterval();
   private double lastDelay = Double.MAX_VALUE;
   private double clickDelay = this.computeNextDelay(this.cps.getValue().floatValue(), this.doubleValue.getValue(), this.forceBalancedDeviation.getValue());
   private double previousDelay;
   private int elapsedTicks;
   private final Stopwatch resampleStopwatch = new Stopwatch();
   private long resampleInterval = MathUtil.randomInt(5000, 25000);
   private double baseCps = this.cps.getValue().floatValue();
   private double lastCps = this.cps.getValue().floatValue();
   private Entity targetEntity;

   public AutoClicker(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   private double computeDelay(double doubleValue2, double doubleValue3) {
      double doubleValue4 = 20.0F - this.cps.getValue();
      return Math.max(doubleValue3, doubleValue2 - doubleValue4 / 4.0);
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() == TickEvent.a.PRE && minecraft.thePlayer != null && minecraft.theWorld != null) {
         this.setSuffix(String.format(MathUtil.round(this.cps.getValue().floatValue(), 1) + "c/s"));
         if (this.resampleStopwatch.checkAndReset(this.resampleInterval) || this.cps.getValue().floatValue() != this.lastCps) {
            double doubleValue2 = this.computeDelay(4.5, 1.0);
            double doubleValue3 = Math.max(1.0, this.cps.getValue().floatValue() - doubleValue2);
            double doubleValue4 = Math.min(this.doubleValue.getValue() ? 22.0F : 20.0F, this.cps.getValue() + 2.0F);
            this.baseCps = MathUtil.randomDouble(doubleValue3, doubleValue4);
            this.lastCps = this.cps.getValue().floatValue();
            this.resampleInterval = MathUtil.randomInt(5000, 25000);
         }

         int value = minecraft.gameSettings.keyBindAttack.getKeyCode() + 100;
         int value2 = 0;

         while (this.elapsedTicks >= this.clickDelay) {
            if (e.kU(value) && minecraft.currentScreen == null && minecraft.objectMouseOver != null && minecraft.objectMouseOver.typeOfHit != null) {
               switch (minecraft.objectMouseOver.typeOfHit) {
                  case MISS:
                  case ENTITY:
                     this.doClick();
                  default:
                     if (minecraft.objectMouseOver.entityHit != null) {
                        this.targetEntity = minecraft.objectMouseOver.entityHit;
                     }

                     value2++;
               }
            }

            this.previousDelay = this.clickDelay;
            boolean flag = this.doubleValue.getValue() && this.previousDelay > 0.0;
            this.clickDelay = this.computeNextDelay(this.baseCps, flag, this.forceBalancedDeviation.getValue());
            this.elapsedTicks = 0;
         }

         if (e.kU(value) && this.autoBlock.getValue()) {
            if (this.elapsedTicks + 1 < this.clickDelay && this.elapsedTicks <= 2) {
               this.setUseKey(e.kU(1));
            } else {
               this.setUseKey(false);
            }
         }

         this.elapsedTicks++;
      }
   }

   private void doClick() {
      int value = minecraft.gameSettings.keyBindAttack.getKeyCode();
      KeyBinding.setKeyBindState(value, true);
      KeyBinding.onTick(value);
      KeyBinding.setKeyBindState(value, false);
      KeyBinding.onTick(value);
   }

   private void setUseKey(boolean flag) {
      int value = minecraft.gameSettings.keyBindUseItem.getKeyCode();
      KeyBinding.setKeyBindState(value, flag);
   }

   private double computeNextDelay(double doubleValue2, boolean flag, boolean flag2) {
      double doubleValue3 = this.computeDelay(6.0, 2.0);
      double doubleValue4 = Math.max(1.0, doubleValue2 - doubleValue3);
      double doubleValue5 = Math.min(flag ? 22.0 : 20.0, doubleValue2 + 6.0);
      double doubleValue6 = MathUtil.randomDouble(doubleValue4, doubleValue5);
      if (flag2) {
         double doubleValue7 = (doubleValue4 + doubleValue5) / 2.0;
         double doubleValue8 = Math.min(doubleValue2 - 1.0, Math.min(22.0 - doubleValue2, doubleValue7)) * 0.6;
         byte byteValue = 50;
         int value = 0;

         while (Math.abs(doubleValue6 - this.lastDelay) <= doubleValue8) {
            if (++value >= byteValue) {
               break;
            }

            doubleValue6 = MathUtil.randomDouble(doubleValue4, doubleValue5);
         }

         this.lastDelay = doubleValue6;
      }

      double doubleValue9 = 20.0 / doubleValue6;
      double doubleValue10 = MathUtil.randomDouble(0.15, 0.75);
      boolean flag3 = this.targetHurtTimeSync.getValue() && this.targetEntity != null && this.targetEntity.hurtResistantTime >= 6 && this.targetEntity.hurtResistantTime <= 12;
      if (flag3) {
         doubleValue10 = 1.0;
      }

      doubleValue9 = this.clickInterval.distribute(doubleValue9, doubleValue10);
      double doubleValue11 = this.clickInterval.getRemaining() >= 50.0 ? 40.0 : 15.0;
      double doubleValue12 = MathUtil.randomInt(0, 100);
      if (doubleValue12 <= doubleValue11 && this.clickInterval.getRemaining() >= 6.0) {
         boolean flag4 = doubleValue12 <= doubleValue11 * (0.05 + doubleValue2 * 0.01);
         double doubleValue13 = flag4 ? MathUtil.randomDouble(3.5, 11.0) : MathUtil.randomDouble(1.5, 3.4);
         double doubleValue14 = 12.0;
         if (this.targetHurtTimeSync.getValue() && this.targetEntity != null && this.targetEntity.hurtResistantTime >= doubleValue14) {
            doubleValue13 = Math.min(this.targetEntity.hurtResistantTime - doubleValue14, doubleValue13);
         }

         doubleValue9 += this.clickInterval.consume(doubleValue13);
      }

      return doubleValue9;
   }
}
