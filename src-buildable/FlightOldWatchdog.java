import com.moon.events.subscription.Subscribe;
import java.util.List;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.potion.Potion;

public class FlightOldWatchdog extends ModuleReference<Flight> {
   private final Stopwatch stopwatch = new Stopwatch();
   private boolean timerBoostActive;
   private boolean groundSpoofed;
   private boolean verticalMode;
   private int counter;
   private double moveSpeed;
   private double lastSpeed;
   private double yOffset;

   public FlightOldWatchdog() {
      super(Flight.class);
   }

   @Override
   public void onEnable() {
      this.counter = 0;
      this.lastSpeed = 0.0;
      this.timerBoostActive = false;
      this.groundSpoofed = false;
      this.stopwatch.reset();
      if (minecraft.thePlayer.lastGroundY - minecraft.thePlayer.posY >= 2.5 && this.module().getWatchdogDropFly().getValue()) {
         this.verticalMode = true;
      }
   }

   @Override
   public void onDisable() {
      minecraft.timer.timerSpeed = 1.0F;
      minecraft.thePlayer.motionX = 0.0;
      minecraft.thePlayer.motionZ = 0.0;
      this.verticalMode = false;
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      Flight flight = this.module();
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         if (this.verticalMode) {
            double doubleValue = flight.getWatchdogDropFlySpeed().getValue().floatValue();
            minecraft.thePlayer.motionY = minecraft.gameSettings.keyBindSneak.isKeyDown() ? -doubleValue : (minecraft.gameSettings.keyBindJump.isKeyDown() ? doubleValue : 0.0);
            return;
         }

         boolean flag = !flight.watchdogBoost.getValue();
         if (flag) {
            this.counter++;
         }

         if (flight.watchdogTimerBoost.getValue()) {
            this.updateTimer();
         }

         if (this.counter > 1) {
            if (this.counter % 5 != 0) {
               this.yOffset = this.yOffset + MathUtil.randomDouble(1.0E-13, 1.0E-12);
            }

            updateEvent.setY(minecraft.thePlayer.posY + this.yOffset);
         } else if (this.counter == 1) {
            minecraft.timer.timerSpeed = 1.0F;
         }

         minecraft.thePlayer.motionY = 0.0;
         if (!flag && !this.groundSpoofed) {
            this.sendGroundPackets();
            this.groundSpoofed = true;
         }

         if (minecraft.thePlayer.Lx() && flag && minecraft.thePlayer.onGround) {
            minecraft.thePlayer.motionY = this.getJumpMotion();
         }
      }

      if (updateEvent.getPhase() == UpdateEvent.Phase.POST) {
         double doubleValue2 = minecraft.thePlayer.posX - minecraft.thePlayer.prevPosX;
         double doubleValue3 = minecraft.thePlayer.posZ - minecraft.thePlayer.prevPosZ;
         this.lastSpeed = Math.sqrt(doubleValue2 * doubleValue2 + doubleValue3 * doubleValue3);
      }
   }

   @Subscribe
   public void onMove(MoveEvent moveEvent) {
      Flight flight = this.module();
      if (this.verticalMode) {
         moveEvent.setDirection(flight.getWatchdogDropFlySpeed().getValue().floatValue());
      } else {
         if (flight.watchdogBoost.getValue()) {
            this.handleWatchdogMove(moveEvent);
         } else {
            moveEvent.setDirection(MoveUtils.getBaseSpeed());
         }
      }
   }

   private void updateTimer() {
      Flight flight = this.module();
      if (this.timerBoostActive && !this.stopwatch.hasElapsed(flight.watchdogTimerDuration.getValue().intValue())) {
         minecraft.timer.timerSpeed = flight.watchdogTimerAmount.getValue();
      } else {
         minecraft.timer.timerSpeed = 1.0F;
      }
   }

   private void handleWatchdogMove(MoveEvent moveEvent) {
      Flight flight = this.module();
      if (this.counter == 0 && !minecraft.thePlayer.onGround) {
         this.module().setEnabled(false);
         MoonClient.getInstance()
            .getNotifications()
            .add(Notification.builder().title("Flight").message("Can only be enabled while being on ground").duration(4000L).type(NotificationType.ERROR).build());
      } else {
         if (!minecraft.thePlayer.Lx()) {
            this.moveSpeed = 0.0;
         }

         double doubleValue = MoveUtils.getBaseSpeed();
         boolean flag = minecraft.thePlayer.isPotionActive(Potion.moveSpeed);
         switch (this.counter) {
            case 2:
               double doubleValue2 = this.getJumpMotion();
               minecraft.thePlayer.motionY = doubleValue2;
               moveEvent.setY(doubleValue2);
               double doubleValue3 = 1.7 - (flag ? 0.21 : 0.0);
               this.moveSpeed = doubleValue3 * doubleValue;
               this.counter++;
               this.timerBoostActive = true;
               break;
            case 3:
               this.moveSpeed = this.moveSpeed * (flight.watchdogSpeed.getValue().floatValue() - (flag ? 0.3 : 0.0));
               this.counter++;
               break;
            case 4:
               double doubleValue4 = 0.06 * (this.lastSpeed - doubleValue);
               this.moveSpeed = this.lastSpeed - doubleValue4;
               this.counter++;
               break;
            default:
               this.counter++;
               this.moveSpeed = this.lastSpeed - this.lastSpeed / 158.0;
               List list = minecraft.theWorld.getCollidingBoundingBoxes(minecraft.thePlayer, minecraft.thePlayer.getEntityBoundingBox().offset(0.0, minecraft.thePlayer.motionY, 0.0));
               if (!list.isEmpty() || minecraft.thePlayer.isCollidedVertically) {
                  this.counter = 1;
               }
         }

         this.moveSpeed = Math.max(this.moveSpeed, doubleValue);
         if (minecraft.thePlayer.Lx()) {
            moveEvent.setDirection(this.moveSpeed);
         } else {
            moveEvent.setDirection(0.0);
         }
      }
   }

   private double getJumpMotion() {
      return minecraft.thePlayer.isPotionActive(Potion.jump) ? 0.8125 : 0.42F;
   }

   private void sendGroundPackets() {
      NetHandlerPlayClient netHandlerPlayClient = minecraft.thePlayer.sendQueue;
      double doubleValue = minecraft.thePlayer.posX;
      double doubleValue2 = minecraft.thePlayer.posY;
      double doubleValue3 = minecraft.thePlayer.posZ;
      int value = 67 + (minecraft.thePlayer.getActivePotionEffect(Potion.jump) != null ? 89 : 0);

      for (int value2 = 0; value2 < value; value2++) {
         netHandlerPlayClient.addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(doubleValue, doubleValue2 + 0.055, doubleValue3, false));
         netHandlerPlayClient.addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(doubleValue, doubleValue2, doubleValue3, false));
         netHandlerPlayClient.addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(doubleValue, doubleValue2 + 5.1E-5, doubleValue3, false));
      }

      netHandlerPlayClient.m(new C03PacketPlayer.C04PacketPlayerPosition(doubleValue, doubleValue2, doubleValue3, true));
   }
}
