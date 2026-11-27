import com.moon.events.subscription.Subscribe;

public class SpeedVerus extends ModuleReference<Speed> {
   private double airTicks;
   private double sprintTicks;
   private double hopTicks;
   private double speed;
   private double lastGroundY;

   public SpeedVerus() {
      super(Speed.class);
   }

   @Override
   public void onEnable() {
      this.lastGroundY = ek.thePlayer.posY;
   }

   @Override
   public void onDisable() {
      this.airTicks = 0.0;
      this.sprintTicks = 0.0;
      this.speed = 0.0;
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
   }

   @Subscribe
   public void onCameraPosition(CameraPositionEvent cameraPositionEvent) {
      if (this.module().hk().getValue() == Speed.VerusMode.GROUND) {
         cameraPositionEvent.setY(this.lastGroundY);
      }
   }

   @Subscribe
   public void onMove(MoveEvent moveEvent) {
      switch ((Speed.VerusMode)this.module().hk().getValue()) {
         case GROUND:
            if (this.sprintTicks > 10.0) {
               if (this.airTicks <= 8.0 && this.airTicks > 0.0) {
                  this.speed = MoveUtils.getBaseSpeed() * 0.9 + this.airTicks * 0.15;
               } else {
                  this.speed = MoveUtils.getBaseSpeed() * 1.3F;
               }

               boolean flag = ek.thePlayer.isSprinting();
               if (!flag) {
                  this.speed *= 0.8;
               }

               moveEvent.setDirection(this.speed);
            }
            break;
         case HOP:
            if (ek.thePlayer.Lx() && ++this.sprintTicks >= 2.0) {
               double doubleValue = ek.thePlayer.onGround ? MoveUtils.getBaseSpeed() * 2.38F : MoveUtils.getBaseSpeed() * 1.4F;
               moveEvent.setDirection(doubleValue);
            } else if (!ek.thePlayer.Lx()) {
               this.sprintTicks = 0.0;
            }
      }
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      switch ((Speed.VerusMode)this.module().hk().getValue()) {
         case GROUND:
            if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
               if (ek.thePlayer.posY % 0.015625 == 0.0) {
                  this.lastGroundY = ek.thePlayer.posY;
               }

               if (ek.thePlayer.Lx()) {
                  this.sprintTicks++;
                  if (ek.thePlayer.onGround) {
                     ek.thePlayer.motionY = 0.42F;
                     this.airTicks = 1.0;
                  } else if (++this.airTicks <= 10.0) {
                     ek.thePlayer.motionY = 0.0;
                     updateEvent.setOnGround(true);
                  }
               } else {
                  this.sprintTicks = 0.0;
               }
            }
            break;
         case HOP:
            if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
               if (ek.thePlayer.onGround && ek.thePlayer.Lx()) {
                  ek.thePlayer.motionY = 0.42F;
                  this.hopTicks = 0.0;
               }

               if (!ek.thePlayer.onGround && this.hopTicks == 0.0) {
                  ek.thePlayer.motionY = -0.0784000015258789;
                  this.hopTicks++;
               }
            }
      }
   }
}
