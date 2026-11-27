import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemSword;

public class ClickScheduler {
   private static final Minecraft minecraft = Minecraft.getMinecraft();
   private final KillAura killAura;
   private final ClickInterval clickInterval = new ClickInterval();
   private double previousCps = Double.MAX_VALUE;
   private double nextClickTicks = 0.0;
   private double lastClickTicks;
   private int elapsedTicks;
   private final Stopwatch stopwatch = new Stopwatch();
   private long cpsRefreshDelay = MathUtil.randomInt(5000, 25000);
   private double currentCps = 0.0;
   private double lastCpsSetting = 0.0;
   private boolean skipClick;
   private boolean skipScheduling;

   public void update() {
      BooleanSetting booleanSetting = this.killAura.getDoubleValue();
      float floatValue = this.killAura.getCps().getValue().intValue();
      if (this.stopwatch.checkAndReset(this.cpsRefreshDelay) || floatValue != this.lastCpsSetting) {
         double doubleValue = Math.max(1.0F, floatValue - 3.0F);
         double doubleValue2 = Math.min(booleanSetting.getValue() ? 23.0F : 20.0F, floatValue + 4.0F);
         this.currentCps = MathUtil.randomDouble(doubleValue, doubleValue2);
         this.lastCpsSetting = floatValue;
         this.cpsRefreshDelay = MathUtil.randomInt(5000, 25000);
      }

      boolean flag = !this.skipClick && this.elapsedTicks >= this.nextClickTicks;
      boolean flag2 = this.killAura.isAutoBlockEnabled() && flag;
      if (flag2) {
         this.killAura.getAutoBlockHandler().unblock();
      }

      if (!this.skipScheduling) {
         if (this.killAura.getVelocityAttackSync().getValue() && minecraft.thePlayer.hurtResistantTime >= 17) {
            this.nextClickTicks = 0.0;
         }

         boolean flag3 = false;
         boolean flag4 = false;
         if (this.killAura.getClickPattern().getValue() == KillAura.ClickPattern.HURT_TIME) {
            EntityLivingBase entity = this.killAura.getTargetSelector().getTarget();
            boolean flag5 = entity != null;
            boolean flag6 = entity != null && entity.hurtResistantTime != 0 || this.elapsedTicks >= this.nextClickTicks;
            if (flag5 && flag6 && entity.hurtResistantTime <= 14) {
               flag3 = true;
            }

            flag4 = flag5;
         }

         while (this.elapsedTicks >= this.nextClickTicks && !flag4 || flag3) {
            if (!flag) {
               this.skipClick = false;
               break;
            }

            this.doClick();
            this.lastClickTicks = this.nextClickTicks;
            boolean flag7 = booleanSetting.getValue() && this.lastClickTicks > 0.0 && !flag3;
            this.nextClickTicks = this.computeClickDelay(this.currentCps, flag7, this.killAura.getForceBalancedDeviation().getValue());
            this.elapsedTicks = 0;
            flag3 = false;
         }
      }

      this.skipScheduling = false;
      if (flag2) {
         this.killAura.getAutoBlockHandler().reblock();
      }

      this.elapsedTicks++;
   }

   public void doClick() {
      if (this.killAura.realClick.getValue()) {
         this.simulateVanillaClick();
      } else {
         EntityLivingBase entity = this.killAura.getTargetSelector().getTarget();
         if (entity != null) {
            double doubleValue = entity.getDistanceToEntity(minecraft.thePlayer);
            int value = MoonProtocolManager.getInstance().getProtocolVersion();
            if (doubleValue <= this.killAura.getReach().getValue().floatValue()) {
               if (value <= 47) {
                  minecraft.thePlayer.swingItem();
               }

               AttackEvent attackEvent = new AttackEvent(entity);
               MoonClient.getInstance().getEventBus().publish(attackEvent);
               if (!attackEvent.isCancelled()) {
                  minecraft.playerController.attackEntity(minecraft.thePlayer, entity);
               }

               if (value > 47) {
                  minecraft.thePlayer.swingItem();
               }
            } else {
               minecraft.thePlayer.swingItem();
            }
         }
      }
   }

   public void skipNextClick() {
      this.skipClick = true;
   }

   private double computeClickDelay(double doubleValue, boolean flag, boolean flag2) {
      switch ((KillAura.ClickPattern)this.killAura.getClickPattern().getValue()) {
         case LATEST:
            double doubleValue2 = 4.0;
            if (minecraft.thePlayer.getHeldItem() != null) {
               Item item = minecraft.thePlayer.getHeldItem().getItem();
               if (item instanceof ItemSword) {
                  doubleValue2 = 1.6;
               } else if (item instanceof ItemSpade) {
                  doubleValue2 = 1.0;
               } else if (item instanceof ItemPickaxe) {
                  doubleValue2 = 1.2;
               } else if (item instanceof ItemAxe itemAxe) {
                  switch (itemAxe.getToolMaterial()) {
                     case STONE:
                     case WOOD:
                        doubleValue2 = 0.8;
                        break;
                     case IRON:
                        doubleValue2 = 0.9;
                        break;
                     default:
                        doubleValue2 = 1.0;
                  }
               } else if (item instanceof ItemHoe itemHoe) {
                  switch (itemHoe.als()) {
                     case STONE:
                        doubleValue2 = 2.0;
                        break;
                     case WOOD:
                     case GOLD:
                        doubleValue2 = 1.0;
                        break;
                     case IRON:
                        doubleValue2 = 3.0;
                        break;
                     default:
                        doubleValue2 = 4.0;
                  }
               }
            }

            return Math.max(1.0, 1.0 / doubleValue2 * 20.0);
         case BASIC:
            return Math.max(1L, Math.round(20.0 / this.killAura.getCps().getValue().intValue()));
         case ADVANCED:
         case HURT_TIME:
            double doubleValue3 = Math.max(1.0, doubleValue - 3.0);
            double doubleValue4 = Math.min(flag ? 23.0 : 20.0, doubleValue + 4.0);
            double doubleValue5 = MathUtil.randomDouble(doubleValue3, doubleValue4);
            if (flag2) {
               double doubleValue6 = (doubleValue3 + doubleValue4) / 2.0;
               double doubleValue7 = Math.min(doubleValue - 1.0, Math.min(23.0 - doubleValue, doubleValue6)) * 0.6;
               byte byteValue = 50;
               int value = 0;

               while (Math.abs(doubleValue5 - this.previousCps) <= doubleValue7) {
                  if (++value >= byteValue) {
                     break;
                  }

                  doubleValue5 = MathUtil.randomDouble(doubleValue3, doubleValue4);
               }

               this.previousCps = doubleValue5;
            }

            double doubleValue8 = 20.0 / doubleValue5;
            doubleValue8 = this.clickInterval.distribute(doubleValue8, MathUtil.randomDouble(0.2, 0.8));
            double doubleValue9 = 10.0;
            double doubleValue10 = MathUtil.randomInt(0, 100);
            if (doubleValue10 <= doubleValue9 && this.clickInterval.getRemaining() >= 6.0) {
               double doubleValue11 = MathUtil.randomDouble(1.5, 3.4);
               doubleValue8 += this.clickInterval.consume(doubleValue11);
            }

            return doubleValue8;
         default:
            return 0.0;
      }
   }

   private void simulateVanillaClick() {
      if (minecraft.currentScreen == null) {
         int value = minecraft.gameSettings.keyBindAttack.getKeyCode();
         KeyBinding.setKeyBindState(value, true);
         KeyBinding.onTick(value);
         KeyBinding.setKeyBindState(value, false);
         KeyBinding.onTick(value);
      }
   }

   @Generated
   public KillAura getKillAura() {
      return this.killAura;
   }

   @Generated
   public ClickInterval getClickInterval() {
      return this.clickInterval;
   }

   @Generated
   public double getPreviousCps() {
      return this.previousCps;
   }

   @Generated
   public double getNextClickTicks() {
      return this.nextClickTicks;
   }

   @Generated
   public double getLastClickTicks() {
      return this.lastClickTicks;
   }

   @Generated
   public int getElapsedTicks() {
      return this.elapsedTicks;
   }

   @Generated
   public Stopwatch getStopwatch() {
      return this.stopwatch;
   }

   @Generated
   public long getCpsRefreshDelay() {
      return this.cpsRefreshDelay;
   }

   @Generated
   public double getCurrentCps() {
      return this.currentCps;
   }

   @Generated
   public double getLastCpsSetting() {
      return this.lastCpsSetting;
   }

   @Generated
   public ClickScheduler(KillAura killAura2) {
      this.killAura = killAura2;
   }

   @Generated
   public ClickScheduler setElapsedTicks(int value) {
      this.elapsedTicks = value;
      return this;
   }

   @Generated
   public boolean isSkipClick() {
      return this.skipClick;
   }

   @Generated
   public ClickScheduler setSkipScheduling(boolean flag) {
      this.skipScheduling = flag;
      return this;
   }

   @Generated
   public boolean isSkipScheduling() {
      return this.skipScheduling;
   }
}
