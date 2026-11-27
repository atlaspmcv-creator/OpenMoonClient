import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import java.util.List;
import net.minecraft.util.AxisAlignedBB;

public class StepWatchdog extends ModuleReference<Step> {
   private boolean jumped;
   private boolean shouldJump;
   private boolean stepActive;
   private double x;
   private double y;
   private double z;
   private AxisAlignedBB lastBoundingBox;
   private int ticksSinceStep;
   private double airTicks;

   public StepWatchdog() {
      super(Step.class);
   }

   @Subscribe(priority = Priority.LOWEST)
   public void onMove(MoveEvent moveEvent) {
      this.x = moveEvent.getX();
      this.y = moveEvent.getY();
      this.z = moveEvent.getZ();
      if (this.stepActive && minecraft.thePlayer.Lx()) {
         if (this.airTicks >= 3.0) {
            MoveUtils.setSpeed(0.26);
            minecraft.thePlayer.motionY -= 0.042;
            this.stepActive = false;
            this.jumped = false;
            this.shouldJump = false;
         } else {
            moveEvent.setDirection(0.0);
         }
      }
   }

   @Subscribe
   public void onJump(JumpEvent jumpEvent) {
      if (this.stepActive || this.jumped || this.shouldJump) {
         jumpEvent.setCancelled(true);
      }
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (minecraft.thePlayer != null && tickEvent.getPhase() != TickEvent.a.POST) {
         ModuleManager moduleManager = MoonClient.getInstance().getModuleManager();
         if (!moduleManager.<Module>getByClass(ScaffoldWalk.class).isEnabled()
            && !moduleManager.<Module>getByClass(Speed.class).isEnabled()
            && !moduleManager.<Module>getByClass(Flight.class).isEnabled()) {
            if (this.stepActive) {
               if (this.shouldJump) {
                  if (minecraft.thePlayer.onGround) {
                     minecraft.thePlayer.jump();
                     minecraft.thePlayer.motionY = 0.41983;
                     this.jumped = true;
                     this.shouldJump = false;
                     this.airTicks = 0.0;
                     MoveUtils.setSpeed(0.0);
                  }
               } else if (!minecraft.thePlayer.onGround) {
                  if (++this.airTicks == 3.0 && minecraft.thePlayer.Lx()) {
                     minecraft.thePlayer.motionY = 0.0;
                  }

                  this.jumped = false;
               }

               if (++this.ticksSinceStep >= 10) {
                  this.stepActive = false;
                  this.jumped = false;
                  this.shouldJump = false;
               }
            }
         }
      }
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
   }

   @Subscribe
   public void onStep(StepEvent stepEvent) {
      ModuleManager moduleManager = MoonClient.getInstance().getModuleManager();
      if (!moduleManager.<Module>getByClass(ScaffoldWalk.class).isEnabled()
         && !moduleManager.<Module>getByClass(Speed.class).isEnabled()
         && !moduleManager.<Module>getByClass(Flight.class).isEnabled()) {
         if (this.stepActive) {
            stepEvent.setHeight(0.6F);
         } else if (stepEvent.isOnGround() && !minecraft.thePlayer.onGround) {
            stepEvent.setHeight(0.6F);
         } else {
            if (stepEvent.isOnGround() && minecraft.thePlayer.isCollidedVertically && !minecraft.thePlayer.isOnLadder() && minecraft.thePlayer.onGround && minecraft.thePlayer.jumpTicks != 10) {
               this.lastBoundingBox = minecraft.thePlayer.getEntityBoundingBox();
               stepEvent.setHeight(1.0F);
            }

            double doubleValue = minecraft.thePlayer.getEntityBoundingBox().minY - minecraft.thePlayer.posY;
            boolean flag = doubleValue > 0.6;
            if (flag) {
               double doubleValue2 = this.x;
               double doubleValue3 = this.y;
               double doubleValue4 = this.z;
               double doubleValue5 = 0.6;
               minecraft.thePlayer.setEntityBoundingBox(this.lastBoundingBox);
               List list = minecraft.theWorld.getCollidingBoundingBoxes(minecraft.thePlayer, minecraft.thePlayer.getEntityBoundingBox().addCoord(this.x, this.y, this.z));
               AxisAlignedBB box = minecraft.thePlayer.getEntityBoundingBox();

               for (AxisAlignedBB box2 : (Iterable<AxisAlignedBB>)list) {
                  this.y = box2.calculateYOffset(minecraft.thePlayer.getEntityBoundingBox(), this.y);
               }

               minecraft.thePlayer.setEntityBoundingBox(minecraft.thePlayer.getEntityBoundingBox().offset(0.0, this.y, 0.0));
               boolean flag2 = minecraft.thePlayer.onGround || doubleValue3 != this.y && doubleValue3 < 0.0;

               for (AxisAlignedBB box3 : (Iterable<AxisAlignedBB>)list) {
                  this.x = box3.calculateXOffset(minecraft.thePlayer.getEntityBoundingBox(), this.x);
               }

               minecraft.thePlayer.setEntityBoundingBox(minecraft.thePlayer.getEntityBoundingBox().offset(this.x, 0.0, 0.0));

               for (AxisAlignedBB box4 : (Iterable<AxisAlignedBB>)list) {
                  this.z = box4.calculateZOffset(minecraft.thePlayer.getEntityBoundingBox(), this.z);
               }

               minecraft.thePlayer.setEntityBoundingBox(minecraft.thePlayer.getEntityBoundingBox().offset(0.0, 0.0, this.z));
               if (flag2 && (doubleValue2 != this.x || doubleValue4 != this.z)) {
                  double doubleValue6 = this.x;
                  double doubleValue7 = this.y;
                  double doubleValue8 = this.z;
                  AxisAlignedBB box5 = minecraft.thePlayer.getEntityBoundingBox();
                  minecraft.thePlayer.setEntityBoundingBox(box);
                  this.y = doubleValue5;
                  List list2 = minecraft.thePlayer.worldObj.getCollidingBoundingBoxes(minecraft.thePlayer, minecraft.thePlayer.getEntityBoundingBox().addCoord(doubleValue2, this.y, doubleValue4));
                  AxisAlignedBB box6 = minecraft.thePlayer.getEntityBoundingBox();
                  AxisAlignedBB box7 = box6.addCoord(doubleValue2, 0.0, doubleValue4);
                  double doubleValue9 = this.y;

                  for (AxisAlignedBB box8 : (Iterable<AxisAlignedBB>)list2) {
                     doubleValue9 = box8.calculateYOffset(box7, doubleValue9);
                  }

                  box6 = box6.offset(0.0, doubleValue9, 0.0);
                  double doubleValue10 = doubleValue2;

                  for (AxisAlignedBB box9 : (Iterable<AxisAlignedBB>)list2) {
                     doubleValue10 = box9.calculateXOffset(box6, doubleValue10);
                  }

                  box6 = box6.offset(doubleValue10, 0.0, 0.0);
                  double doubleValue11 = doubleValue4;

                  for (AxisAlignedBB box10 : (Iterable<AxisAlignedBB>)list2) {
                     doubleValue11 = box10.calculateZOffset(box6, doubleValue11);
                  }

                  box6 = box6.offset(0.0, 0.0, doubleValue11);
                  AxisAlignedBB box11 = minecraft.thePlayer.getEntityBoundingBox();
                  double doubleValue12 = this.y;

                  for (AxisAlignedBB box12 : (Iterable<AxisAlignedBB>)list2) {
                     doubleValue12 = box12.calculateYOffset(box11, doubleValue12);
                  }

                  box11 = box11.offset(0.0, doubleValue12, 0.0);
                  double doubleValue13 = doubleValue2;

                  for (AxisAlignedBB box13 : (Iterable<AxisAlignedBB>)list2) {
                     doubleValue13 = box13.calculateXOffset(box11, doubleValue13);
                  }

                  box11 = box11.offset(doubleValue13, 0.0, 0.0);
                  double doubleValue14 = doubleValue4;

                  for (AxisAlignedBB box14 : (Iterable<AxisAlignedBB>)list2) {
                     doubleValue14 = box14.calculateZOffset(box11, doubleValue14);
                  }

                  box11 = box11.offset(0.0, 0.0, doubleValue14);
                  double doubleValue15 = doubleValue10 * doubleValue10 + doubleValue11 * doubleValue11;
                  double doubleValue16 = doubleValue13 * doubleValue13 + doubleValue14 * doubleValue14;
                  if (doubleValue15 > doubleValue16) {
                     this.x = doubleValue10;
                     this.z = doubleValue11;
                     this.y = -doubleValue9;
                     minecraft.thePlayer.setEntityBoundingBox(box6);
                  } else {
                     this.x = doubleValue13;
                     this.z = doubleValue14;
                     this.y = -doubleValue12;
                     minecraft.thePlayer.setEntityBoundingBox(box11);
                  }

                  for (AxisAlignedBB box15 : (Iterable<AxisAlignedBB>)list2) {
                     this.y = box15.calculateYOffset(minecraft.thePlayer.getEntityBoundingBox(), this.y);
                  }

                  minecraft.thePlayer.setEntityBoundingBox(minecraft.thePlayer.getEntityBoundingBox().offset(0.0, this.y, 0.0));
                  if (doubleValue6 * doubleValue6 + doubleValue8 * doubleValue8 >= this.x * this.x + this.z * this.z) {
                     this.x = doubleValue6;
                     this.y = doubleValue7;
                     this.z = doubleValue8;
                     minecraft.thePlayer.setEntityBoundingBox(box5);
                  }
               }

               this.shouldJump = true;
               this.stepActive = true;
               this.ticksSinceStep = 0;
            }
         }
      }
   }
}
