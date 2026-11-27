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
      if (ek.thePlayer.lastGroundY - ek.thePlayer.posY >= 2.5 && this.module().gV().getValue()) {
         this.verticalMode = true;
      }
   }

   @Override
   public void onDisable() {
      ek.timer.timerSpeed = 1.0F;
      ek.thePlayer.motionX = 0.0;
      ek.thePlayer.motionZ = 0.0;
      this.verticalMode = false;
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      Flight flight = this.module();
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         if (this.verticalMode) {
            double doubleValue = flight.gW().getValue().floatValue();
            ek.thePlayer.motionY = ek.gameSettings.keyBindSneak.isKeyDown() ? -doubleValue : (ek.gameSettings.keyBindJump.isKeyDown() ? doubleValue : 0.0);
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

            updateEvent.setY(ek.thePlayer.posY + this.yOffset);
         } else if (this.counter == 1) {
            ek.timer.timerSpeed = 1.0F;
         }

         ek.thePlayer.motionY = 0.0;
         if (!flag && !this.groundSpoofed) {
            this.sendGroundPackets();
            this.groundSpoofed = true;
         }

         if (ek.thePlayer.Lx() && flag && ek.thePlayer.onGround) {
            ek.thePlayer.motionY = this.getJumpMotion();
         }
      }

      if (updateEvent.getPhase() == UpdateEvent.Phase.POST) {
         double doubleValue2 = ek.thePlayer.posX - ek.thePlayer.prevPosX;
         double doubleValue3 = ek.thePlayer.posZ - ek.thePlayer.prevPosZ;
         this.lastSpeed = Math.sqrt(doubleValue2 * doubleValue2 + doubleValue3 * doubleValue3);
      }
   }

   @Subscribe
   public void onMove(MoveEvent moveEvent) {
      Flight flight = this.module();
      if (this.verticalMode) {
         moveEvent.setDirection(flight.gW().getValue().floatValue());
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
         ek.timer.timerSpeed = flight.watchdogTimerAmount.getValue();
      } else {
         ek.timer.timerSpeed = 1.0F;
      }
   }

   private void handleWatchdogMove(MoveEvent moveEvent) {
      Flight flight = this.module();
      if (this.counter == 0 && !ek.thePlayer.onGround) {
         this.module().setEnabled(false);
         MoonClient.getInstance()
            .getNotifications()
            .a(Notification.rK().ar("Flight").as("Can only be enabled while being on ground").j(4000L).a(NotificationType.ERROR).rT());
      } else {
         if (!ek.thePlayer.Lx()) {
            this.moveSpeed = 0.0;
         }

         double doubleValue = MoveUtils.getBaseSpeed();
         boolean flag = ek.thePlayer.isPotionActive(Potion.moveSpeed);
         switch (this.counter) {
            case 2:
               double doubleValue2 = this.getJumpMotion();
               ek.thePlayer.motionY = doubleValue2;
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
               List list = ek.theWorld.getCollidingBoundingBoxes(ek.thePlayer, ek.thePlayer.getEntityBoundingBox().offset(0.0, ek.thePlayer.motionY, 0.0));
               if (!list.isEmpty() || ek.thePlayer.isCollidedVertically) {
                  this.counter = 1;
               }
         }

         this.moveSpeed = Math.max(this.moveSpeed, doubleValue);
         if (ek.thePlayer.Lx()) {
            moveEvent.setDirection(this.moveSpeed);
         } else {
            moveEvent.setDirection(0.0);
         }
      }
   }

   private double getJumpMotion() {
      return ek.thePlayer.isPotionActive(Potion.jump) ? 0.8125 : 0.42F;
   }

   private void sendGroundPackets() {
      NetHandlerPlayClient netHandlerPlayClient = ek.thePlayer.sendQueue;
      double doubleValue = ek.thePlayer.posX;
      double doubleValue2 = ek.thePlayer.posY;
      double doubleValue3 = ek.thePlayer.posZ;
      int value = 67 + (ek.thePlayer.getActivePotionEffect(Potion.jump) != null ? 89 : 0);

      for (int value2 = 0; value2 < value; value2++) {
         netHandlerPlayClient.addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(doubleValue, doubleValue2 + 0.055, doubleValue3, false));
         netHandlerPlayClient.addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(doubleValue, doubleValue2, doubleValue3, false));
         netHandlerPlayClient.addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(doubleValue, doubleValue2 + 5.1E-5, doubleValue3, false));
      }

      netHandlerPlayClient.m(new C03PacketPlayer.C04PacketPlayerPosition(doubleValue, doubleValue2, doubleValue3, true));
   }
}
