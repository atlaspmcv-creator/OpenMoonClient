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
      this.lastGroundY = minecraft.thePlayer.posY;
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
      if (this.module().getVerusModeSetting().getValue() == Speed.VerusMode.GROUND) {
         cameraPositionEvent.setY(this.lastGroundY);
      }
   }

   @Subscribe
   public void onMove(MoveEvent moveEvent) {
      switch ((Speed.VerusMode)this.module().getVerusModeSetting().getValue()) {
         case GROUND:
            if (this.sprintTicks > 10.0) {
               if (this.airTicks <= 8.0 && this.airTicks > 0.0) {
                  this.speed = MoveUtils.getBaseSpeed() * 0.9 + this.airTicks * 0.15;
               } else {
                  this.speed = MoveUtils.getBaseSpeed() * 1.3F;
               }

               boolean flag = minecraft.thePlayer.isSprinting();
               if (!flag) {
                  this.speed *= 0.8;
               }

               moveEvent.setDirection(this.speed);
            }
            break;
         case HOP:
            if (minecraft.thePlayer.Lx() && ++this.sprintTicks >= 2.0) {
               double doubleValue = minecraft.thePlayer.onGround ? MoveUtils.getBaseSpeed() * 2.38F : MoveUtils.getBaseSpeed() * 1.4F;
               moveEvent.setDirection(doubleValue);
            } else if (!minecraft.thePlayer.Lx()) {
               this.sprintTicks = 0.0;
            }
      }
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      switch ((Speed.VerusMode)this.module().getVerusModeSetting().getValue()) {
         case GROUND:
            if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
               if (minecraft.thePlayer.posY % 0.015625 == 0.0) {
                  this.lastGroundY = minecraft.thePlayer.posY;
               }

               if (minecraft.thePlayer.Lx()) {
                  this.sprintTicks++;
                  if (minecraft.thePlayer.onGround) {
                     minecraft.thePlayer.motionY = 0.42F;
                     this.airTicks = 1.0;
                  } else if (++this.airTicks <= 10.0) {
                     minecraft.thePlayer.motionY = 0.0;
                     updateEvent.setOnGround(true);
                  }
               } else {
                  this.sprintTicks = 0.0;
               }
            }
            break;
         case HOP:
            if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
               if (minecraft.thePlayer.onGround && minecraft.thePlayer.Lx()) {
                  minecraft.thePlayer.motionY = 0.42F;
                  this.hopTicks = 0.0;
               }

               if (!minecraft.thePlayer.onGround && this.hopTicks == 0.0) {
                  minecraft.thePlayer.motionY = -0.0784000015258789;
                  this.hopTicks++;
               }
            }
      }
   }
}
