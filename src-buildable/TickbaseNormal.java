import com.moon.events.subscription.Subscribe;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public class TickbaseNormal extends ModuleReference<Tickbase> {
   private Entity target;
   private long lagMillis;
   private long lastPacketTime;
   private double pendingTicks;
   private boolean lagActive;
   private int plannedTicks;
   private int ticksRemaining = 0;
   private final Stopwatch stopwatch = new Stopwatch();

   public TickbaseNormal() {
      super(Tickbase.class);
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() == TickEvent.a.PRE) {
         if (minecraft.timer.timerSpeed != 1.0) {
            return;
         }

         this.ticksRemaining--;
      }
   }

   @Subscribe
   public void onTimer(TimerEvent timerEvent) {
      if (minecraft.thePlayer == null || minecraft.thePlayer.ticksExisted <= 1) {
         this.lagMillis = 0L;
      } else if (this.target != null) {
         if (minecraft.timer.timerSpeed == 1.0) {
            RotationEvent rotationEvent = new RotationEvent(minecraft.thePlayer.lastReportedYaw, minecraft.thePlayer.lastReportedPitch);
            MoonClient.getInstance().getEventBus().publish(rotationEvent);
            Vector2f vector2f = new Vector2f(rotationEvent.getYaw(), rotationEvent.getPitch());
            Vec3 vec = minecraft.thePlayer.getPositionEyes(1.0F);
            MovingObjectPosition movingObjectPosition = RayTraceUtils.rayTraceFromEyes(vector2f.x(), vector2f.y(), 20.0F, 1.0F);
            if (movingObjectPosition != null && movingObjectPosition.entityHit != null && movingObjectPosition.entityHit.getEntityId() != -84 && !(movingObjectPosition.entityHit instanceof EntityArmorStand)) {
               double doubleValue = movingObjectPosition.hitVec.distanceTo(vec);
               if (!(doubleValue > 3.0)) {
                  if (!this.lagActive) {
                     this.plannedTicks = -1;
                  }
               } else if (!this.lagActive && this.stopwatch.hasElapsed(this.module().getDelayTicks().getValue().intValue())) {
                  int value = this.module().getMaxTicks().getValue();
                  this.plannedTicks = -1;

                  for (int value2 = 1; value2 < value + 1; value2++) {
                     MovementPredictor movementPredictor = new MovementPredictor(minecraft.thePlayer, minecraft.thePlayer.moveForward, minecraft.thePlayer.moveStrafing);
                     Vec3 vec2 = movementPredictor.predictPosition(value2 - 1);
                     float floatValue = this.target.width;
                     float floatValue2 = this.target.height;
                     float floatValue3 = floatValue / 2.0F;
                     Vec3 vec3 = movingObjectPosition.entityHit.getPositionVector();
                     AxisAlignedBB box = new AxisAlignedBB(
                           vec3.xCoord - floatValue3, vec3.yCoord, vec3.zCoord - floatValue3, vec3.xCoord + floatValue3, vec3.yCoord + floatValue2, vec3.zCoord + floatValue3
                        )
                        .expand(0.1, 0.1, 0.1);
                     Vec3 vec4 = vec2.addVector(0.0, minecraft.thePlayer.getEyeHeight(), 0.0);
                     Vec3 vec5 = this.getLookVector(rotationEvent.getPitch(), rotationEvent.getYaw());
                     Vec3 vec6 = vec4.addVector(vec5.xCoord * 20.0, vec5.yCoord * 20.0, vec5.zCoord * 20.0);
                     MovingObjectPosition movingObjectPosition2 = box.calculateIntercept(vec4, vec6);
                     if (movingObjectPosition2 != null) {
                        double doubleValue2 = MathUtil.round(movingObjectPosition2.hitVec.distanceTo(vec4), 3);
                        if (doubleValue2 <= 3.0 && value2 > 1) {
                           this.plannedTicks = value2;
                           break;
                        }
                     }
                  }

                  this.ticksRemaining = this.plannedTicks;
               }

               if (this.ticksRemaining > 0 && this.stopwatch.hasElapsed(this.module().getDelayTicks().getValue().intValue())) {
                  timerEvent.setExtraTicks(1);
                  this.lagActive = true;
                  if (this.ticksRemaining == 1) {
                     MoonClient.getInstance().getEventBus().publish(new TickbaseEvent());
                     this.stopwatch.reset();
                     this.lagActive = false;
                     timerEvent.setPauseTicks(this.plannedTicks);
                  }
               }

               if (this.ticksRemaining <= 0 && this.lagActive) {
                  MoonClient.getInstance().getEventBus().publish(new TickbaseEvent());
                  this.stopwatch.reset();
                  this.lagActive = false;
                  timerEvent.setPauseTicks(this.plannedTicks);
               }
            }
         }
      }
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (packetEvent.getPacket() instanceof C02PacketUseEntity c02PacketUseEntity) {
         this.updateTarget(c02PacketUseEntity);
      }

      if (!packetEvent.isOutgoing() && packetEvent.getPacket() instanceof S08PacketPlayerPosLook) {
         this.lagMillis -= 49L;
      }

      if (packetEvent.isOutgoing() && packetEvent.getPacket() instanceof C03PacketPlayer) {
         long longValue = System.currentTimeMillis();
         if (this.lastPacketTime != 0L) {
            long longValue2 = longValue - this.lastPacketTime;
            if (Math.abs(longValue2 - 50L) <= 2L) {
               longValue2 = 50L;
            }

            this.lagMillis += 50L - longValue2;
            this.lagMillis = Math.max(this.lagMillis, -this.getMaxLagMillis());
            if (this.lagMillis >= 50L && !this.lagActive && this.pendingTicks == 0.0) {
               int value = (int)this.lagMillis / 50;
               if (value > 0 && this.lagMillis - value * 50 > 0L) {
                  value++;
               }

               if (value > 0) {
                  this.pendingTicks = value;
               }
            }
         }

         this.lastPacketTime = longValue;
      }
   }

   private void updateTarget(C02PacketUseEntity c02PacketUseEntity) {
      if (this.target == null || this.target.getEntityId() != c02PacketUseEntity.fx()) {
         this.target = c02PacketUseEntity.getEntityFromWorld(minecraft.theWorld);
      }
   }

   private long getMaxLagMillis() {
      return this.module().getMaxTicks().getValue().intValue() * 50L;
   }

   @Override
   public void onEnable() {
      this.lagMillis = 0L;
      this.lastPacketTime = 0L;
   }

   private Vec3 getLookVector(float floatValue, float floatValue2) {
      float floatValue3 = MathHelper.cos(-floatValue2 * RayTraceUtils.DEG_TO_RAD - (float) Math.PI);
      float floatValue4 = MathHelper.eS(-floatValue2 * RayTraceUtils.DEG_TO_RAD - (float) Math.PI);
      float floatValue5 = -MathHelper.cos(-floatValue * RayTraceUtils.DEG_TO_RAD);
      float floatValue6 = MathHelper.eS(-floatValue * RayTraceUtils.DEG_TO_RAD);
      return new Vec3(floatValue4 * floatValue5, floatValue6, floatValue3 * floatValue5);
   }

   @Override
   public void onDisable() {
      if (minecraft.thePlayer != null) {
         minecraft.timer.timerSpeed = 1.0F;
      }
   }
}
