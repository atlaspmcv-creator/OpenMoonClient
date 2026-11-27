import com.moon.events.subscription.Subscribe;
import net.minecraft.entity.Entity;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public class TickbaseReversed extends ModuleReference<Tickbase> {
   private Entity target;
   private long tickBalance;
   private long lastPacketTime;
   private double pendingTicks;
   private long lastAttackTime;
   private boolean hitRegistered;

   public TickbaseReversed() {
      super(Tickbase.class);
   }

   @Subscribe
   public void onTimer(TimerEvent timerEvent) {
      if (minecraft.thePlayer == null || minecraft.thePlayer.ticksExisted <= 1) {
         this.tickBalance = 0L;
      } else if (this.target != null) {
         if (minecraft.timer.timerSpeed == 1.0) {
            Vector2f vector2f = new Vector2f(minecraft.thePlayer.lastReportedYaw, minecraft.thePlayer.lastReportedPitch);
            Vec3 vec = minecraft.thePlayer.getPositionEyes(1.0F);
            MovingObjectPosition movingObjectPosition = RayTraceUtils.rayTraceFromEyes(vector2f.x(), vector2f.y(), 8.0F, 1.0F);
            if (movingObjectPosition != null && movingObjectPosition.entityHit != null) {
               double doubleValue = movingObjectPosition.hitVec.distanceTo(vec);
               int value = (int)(-this.tickBalance / 50.0);
               if (value < 1) {
                  this.hitRegistered = false;
               }

               boolean flag = System.currentTimeMillis() - this.lastAttackTime <= 25L;
               if (flag) {
               }

               boolean flag2 = doubleValue > 3.0 && doubleValue <= 4.8F && (minecraft.thePlayer.hurtResistantTime < 8 || minecraft.thePlayer.hurtTime == 0);
               if (flag2 && value >= 1) {
                  timerEvent.setExtraTicks(1);
                  this.hitRegistered = true;
               }
            }

            if (this.pendingTicks > 0.0) {
            }

            timerEvent.setPauseTicks(this.pendingTicks);
            this.pendingTicks = 0.0;
         }
      }
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (packetEvent.getPacket() instanceof C02PacketUseEntity c02PacketUseEntity) {
         this.updateTarget(c02PacketUseEntity);
      }

      if (!packetEvent.isOutgoing() && packetEvent.getPacket() instanceof S08PacketPlayerPosLook) {
         this.tickBalance -= 49L;
      }

      if (packetEvent.isOutgoing() && packetEvent.getPacket() instanceof C03PacketPlayer) {
         long longValue = System.currentTimeMillis();
         if (this.lastPacketTime != 0L) {
            long longValue2 = longValue - this.lastPacketTime;
            if (Math.abs(longValue2 - 50L) <= 2L) {
               longValue2 = 50L;
            }

            this.tickBalance += 50L - longValue2;
            this.tickBalance = Math.min(this.tickBalance, 0L);
            this.tickBalance = Math.max(this.tickBalance, -this.getMaxTickBalance());
            if (this.pendingTicks == 0.0) {
               int value = (int)((this.getMaxTickBalance() + this.tickBalance) / 50.0);
               int value2 = minecraft.thePlayer.hurtResistantTime - 12;
               int value3 = Math.min(value, Math.max(value2, 0));
               if (value3 > 0) {
                  this.pendingTicks = value3;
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

      if (this.hitRegistered && this.target.hurtResistantTime <= 11) {
         this.lastAttackTime = System.currentTimeMillis();
      }

      if (this.target.hurtResistantTime <= 10 && (minecraft.thePlayer.hurtResistantTime > 12 || minecraft.thePlayer.hurtResistantTime == 0) && this.pendingTicks == 0.0) {
         int value = (int)((this.getMaxTickBalance() + this.tickBalance) / 50.0);
         int value2 = Math.min(value, 8);
         if (value2 > 0) {
         }
      }
   }

   private long getMaxTickBalance() {
      return this.module().getMaxTicks().getValue().intValue() * 50L;
   }

   @Override
   public void onEnable() {
      this.tickBalance = 0L;
      this.lastPacketTime = 0L;
   }

   @Override
   public void onDisable() {
      if (minecraft.thePlayer != null) {
         minecraft.timer.timerSpeed = 1.0F;
      }
   }
}
