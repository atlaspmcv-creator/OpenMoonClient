import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C03PacketPlayer;

public class StepNCP extends ModuleReference<Step> {
   private final Stopwatch stepTimer = new Stopwatch();
   private boolean restoringTimer;

   public StepNCP() {
      super(Step.class);
   }

   @Override
   public void onEnable() {
   }

   @Override
   public void onDisable() {
      if (minecraft.thePlayer != null) {
         minecraft.thePlayer.stepHeight = 0.6F;
      }

      minecraft.timer.timerSpeed = 1.0F;
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE && this.stepTimer.hasElapsed(65L) && this.restoringTimer) {
         minecraft.timer.timerSpeed = 1.0F;
         this.restoringTimer = false;
      }
   }

   @Subscribe
   public void onStep(StepEvent stepEvent) {
      if (minecraft.thePlayer != null) {
         ModuleManager moduleManager = MoonClient.getInstance().getModuleManager();
         double doubleValue = minecraft.thePlayer.posX;
         double doubleValue2 = minecraft.thePlayer.posZ;
         double doubleValue3 = minecraft.thePlayer.posY;
         double doubleValue4 = minecraft.thePlayer.getEntityBoundingBox().minY - minecraft.thePlayer.posY;
         boolean flag = minecraft.thePlayer.isSneaking() || minecraft.thePlayer.isOnLadder() || !minecraft.thePlayer.onGround;
         boolean flag2 = minecraft.thePlayer.isInWater() || minecraft.thePlayer.isInLava();
         boolean flag3 = moduleManager.<Module>getByClass(Speed.class).isEnabled()
            || moduleManager.<Module>getByClass(Flight.class).isEnabled()
            || moduleManager.<Module>getByClass(ScaffoldWalk.class).isEnabled();
         if (this.stepTimer.hasElapsed(100L) && !flag && !flag3 && !flag2) {
            stepEvent.setHeight(this.module().ncpheight.getValue());
            if (!(doubleValue4 <= 0.6)) {
               this.restoringTimer = true;
               this.stepTimer.reset();
               boolean flag4 = this.module().ncpsmooth.getValue();
               if (doubleValue4 < 1.0) {
                  if (flag4) {
                     minecraft.timer.timerSpeed = 0.31F;
                  }

                  double[] doubleValueArray = new double[]{0.425, 0.821, 0.699, 0.599, 1.022};

                  for (double doubleValue5 : doubleValueArray) {
                     minecraft.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(doubleValue, doubleValue3 + doubleValue5, doubleValue2, true));
                  }
               } else if (doubleValue4 < 1.1) {
                  if (flag4) {
                     minecraft.timer.timerSpeed = 0.4F;
                  }

                  double[] doubleValueArray2 = new double[]{0.42F, 0.75};

                  for (double doubleValue6 : doubleValueArray2) {
                     minecraft.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(doubleValue, doubleValue3 + doubleValue6, doubleValue2, true));
                  }
               } else if (doubleValue4 < 1.6) {
                  if (flag4) {
                     minecraft.timer.timerSpeed = 0.35F;
                  }

                  double[] doubleValueArray3 = new double[]{0.425, 0.75, 1.0, 1.16, 1.23, 1.2};

                  for (double doubleValue7 : doubleValueArray3) {
                     minecraft.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(doubleValue, doubleValue3 + doubleValue7, doubleValue2, true));
                  }
               } else if (doubleValue4 < 2.1) {
                  if (flag4) {
                     minecraft.timer.timerSpeed = 0.25F;
                  }

                  double[] doubleValueArray4 = new double[]{0.425, 0.821, 0.699, 0.599, 1.022, 1.372, 1.652, 1.869};

                  for (double doubleValue8 : doubleValueArray4) {
                     minecraft.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(doubleValue, doubleValue3 + doubleValue8, doubleValue2, true));
                  }
               } else {
                  if (flag4) {
                     minecraft.timer.timerSpeed = 0.21F;
                  }

                  double[] doubleValueArray5 = new double[]{0.425, 0.821, 0.699, 0.599, 1.022, 1.372, 1.652, 1.869, 2.019, 1.907};

                  for (double doubleValue9 : doubleValueArray5) {
                     minecraft.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(doubleValue, doubleValue3 + doubleValue9, doubleValue2, true));
                  }
               }
            }
         } else {
            stepEvent.setHeight(0.6F);
         }
      }
   }
}
