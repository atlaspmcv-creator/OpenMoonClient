import com.moon.events.subscription.Subscribe;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public class TickbasePast extends ModuleReference<Tickbase> {
   private EntityLivingBase target;
   private int remainingTicks;
   private double lastOffset;
   private double pendingOffset;
   private boolean queued;
   private final Stopwatch stopwatch = new Stopwatch();

   public TickbasePast() {
      super(Tickbase.class);
   }

   @Subscribe
   public void onTimer(TimerEvent timerEvent) {
      if (minecraft.thePlayer != null && minecraft.thePlayer.ticksExisted > 1) {
         if (minecraft.timer.timerSpeed == 1.0) {
            if (this.pendingOffset > 0.0) {
               this.queued = true;
               timerEvent.setPauseTicks(this.pendingOffset);
               this.lastOffset = this.pendingOffset;
               this.remainingTicks = (int)this.pendingOffset;
               this.pendingOffset = -this.pendingOffset;
            } else if (this.queued && timerEvent.getOriginalPauseTicks() == 0.0) {
               timerEvent.setExtraTicks((int)this.lastOffset);
            }
         }
      }
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() == TickEvent.a.PRE) {
         if (minecraft.timer.timerSpeed != 1.0) {
            return;
         }

         if (--this.remainingTicks == 0 && this.queued) {
            MoonClient.getInstance().getEventBus().publish(new TickbaseEvent());
            this.queued = false;
         }
      }
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.BEFORE) {
         if (minecraft.timer.timerSpeed != 1.0) {
            return;
         }

         float floatValue = minecraft.thePlayer.rotationPitch;
         float floatValue2 = minecraft.thePlayer.rotationYaw;
         RotationEvent rotationEvent = new RotationEvent(floatValue2, floatValue);
         MoonClient.getInstance().getEventBus().publish(rotationEvent);
         floatValue2 = rotationEvent.getYaw();
         floatValue = rotationEvent.getPitch();
         Vec3 vec = minecraft.thePlayer.getPositionEyes(1.0F);
         MovingObjectPosition movingObjectPosition = RayTraceUtils.rayTraceFromEyes(floatValue2, floatValue, 10.0F, 1.0F);
         if (movingObjectPosition != null && movingObjectPosition.entityHit != null && movingObjectPosition.entityHit instanceof EntityLivingBase entity) {
            double doubleValue = movingObjectPosition.hitVec.distanceTo(vec);
            if (doubleValue > 3.0) {
               this.target = entity;
            } else {
               this.target = null;
            }
         }

         if (this.target != null && !this.queued && minecraft.thePlayer.onGround) {
            int value = this.module().getMaxTicks().getValue();

            for (int value2 = 1; value2 < value + 1; value2++) {
               MovementPredictor movementPredictor = new MovementPredictor(minecraft.thePlayer, minecraft.thePlayer.moveForward, minecraft.thePlayer.moveStrafing);
               MovementPredictor movementPredictor2 = new MovementPredictor(this.target);
               Vec3 vec2 = movementPredictor.predictPosition(value2 - 1);
               float floatValue3 = this.target.width;
               float floatValue4 = this.target.height;
               float floatValue5 = floatValue3 / 2.0F;
               Vec3 vec3 = movementPredictor2.predictPosition(value2);
               AxisAlignedBB box = new AxisAlignedBB(
                     vec3.xCoord - floatValue5, vec3.yCoord, vec3.zCoord - floatValue5, vec3.xCoord + floatValue5, vec3.yCoord + floatValue4, vec3.zCoord + floatValue5
                  )
                  .expand(0.1, 0.1, 0.1);
               Vec3 vec4 = vec2.addVector(0.0, minecraft.thePlayer.getEyeHeight(), 0.0);
               Vec3 vec5 = this.lookVector(floatValue, floatValue2);
               Vec3 vec6 = vec4.addVector(vec5.xCoord * 20.0, vec5.yCoord * 20.0, vec5.zCoord * 20.0);
               MovingObjectPosition movingObjectPosition2 = box.calculateIntercept(vec4, vec6);
               if (movingObjectPosition2 != null) {
                  double doubleValue2 = MathUtil.round(movingObjectPosition2.hitVec.distanceTo(vec4), 3);
                  if (doubleValue2 <= 3.0 && value2 > 1) {
                     this.pendingOffset = value2 - 1;
                     this.remainingTicks = -1;
                     break;
                  }
               }
            }
         }
      }
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
   }

   private Vec3 lookVector(float floatValue, float floatValue2) {
      float floatValue3 = MathHelper.cos(-floatValue2 * RayTraceUtils.DEG_TO_RAD - (float) Math.PI);
      float floatValue4 = MathHelper.eS(-floatValue2 * RayTraceUtils.DEG_TO_RAD - (float) Math.PI);
      float floatValue5 = -MathHelper.cos(-floatValue * RayTraceUtils.DEG_TO_RAD);
      float floatValue6 = MathHelper.eS(-floatValue * RayTraceUtils.DEG_TO_RAD);
      return new Vec3(floatValue4 * floatValue5, floatValue6, floatValue3 * floatValue5);
   }

   @Override
   public void onEnable() {
   }

   @Override
   public void onDisable() {
      if (minecraft.thePlayer != null) {
         minecraft.timer.timerSpeed = 1.0F;
      }
   }
}
