import com.moon.events.subscription.Subscribe;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MovingObjectPosition;

public class WTapLegitMode extends ModuleReference<WTap> {
   private KillAura killAura;
   private boolean hitTarget;
   private int tickCounter;
   private int delayTicks;

   public WTapLegitMode() {
      super(WTap.class);
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() == TickEvent.a.PRE) {
         this.module().setSuffix("Legit");
         if (minecraft.thePlayer == null) {
            return;
         }

         WTap.TapTiming tapTiming = this.module().getTapTiming().getValue();
         int value = this.module().getTickDelay().getValue();
         boolean flag = this.module().getRandomizeDelay().getValue();
         int value2 = flag ? 0 : this.module().getRandomizeAmount().getValue();
         EntityLivingBase entity = this.getTarget();
         if (entity == null) {
            return;
         }

         if (entity.hurtTime == 10) {
            this.hitTarget = true;
         }

         if (this.hitTarget) {
            switch (tapTiming) {
               case PAST_ATTACK:
                  this.tickCounter++;
                  if (entity.hurtTime == 10) {
                     this.tickCounter = 0;
                  }

                  if (this.tickCounter != this.delayTicks) {
                     return;
                  }

                  minecraft.thePlayer.stopEntityOnAttack = true;
                  this.delayTicks = MathUtil.randomInt(Math.max(value - value2, 0), Math.min(value + value2, 10));
                  break;
               case HURT_TIME:
                  if (entity.hurtTime != 10 - this.delayTicks) {
                     return;
                  }

                  minecraft.thePlayer.stopEntityOnAttack = true;
                  this.delayTicks = MathUtil.randomInt(Math.max(value - value2, 0), Math.min(value + value2, 10));
            }
         }
      }
   }

   private EntityLivingBase getTarget() {
      if (this.killAura == null) {
         this.killAura = MoonClient.getInstance().getModuleManager().getByClass(KillAura.class);
      }

      EntityLivingBase entity = this.killAura.getTargetSelector().getTarget();
      if (entity == null) {
         MovingObjectPosition movingObjectPosition = minecraft.objectMouseOver;
         if (movingObjectPosition != null && movingObjectPosition.entityHit instanceof EntityLivingBase entity2) {
            entity = entity2;
         }
      }

      return entity;
   }
}
