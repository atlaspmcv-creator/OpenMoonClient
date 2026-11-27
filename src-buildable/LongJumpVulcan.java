import com.moon.events.subscription.Subscribe;
import net.minecraft.block.BlockAir;
import net.minecraft.potion.Potion;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;

public class LongJumpVulcan extends ModuleReference<LongJump> {
   private boolean boostActive;
   private boolean jumped;
   private int startTick = 0;
   private boolean phaseActive;
   private int groundTicks = 0;
   private double boostTicks = 0.0;
   private int timerTicks = 0;
   private int jumpCount = 0;

   public LongJumpVulcan() {
      super(LongJump.class);
   }

   @Override
   public void onEnable() {
      this.boostActive = false;
      this.jumped = false;
      this.phaseActive = false;
      this.groundTicks = 0;
      this.boostTicks = 0.0;
      this.timerTicks = 0;
      this.jumpCount = 0;
      if (minecraft.thePlayer != null) {
         this.startTick = minecraft.thePlayer.ticksExisted;
         NetworkUtils.sendJumpBypass();
         minecraft.timer.timerSpeed = 0.5F;
      }
   }

   @Override
   public void onDisable() {
      if (minecraft.thePlayer != null) {
         minecraft.timer.timerSpeed = 1.0F;
      }
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         this.boostTicks++;
         if (++this.timerTicks >= 5) {
            minecraft.timer.timerSpeed = 1.0F;
         }
      }
   }

   @Subscribe
   public void onCollisionBox(CollisionBoxEvent collisionBoxEvent) {
      if (minecraft.thePlayer.ticksExisted - this.startTick == 8) {
         this.phaseActive = true;
      }

      if (minecraft.thePlayer.ticksExisted - this.startTick > 8 && this.phaseActive) {
         collisionBoxEvent.getCollisionBoxes().add(new AxisAlignedBB(minecraft.thePlayer.posX, Math.floor(minecraft.thePlayer.posY), minecraft.thePlayer.posZ));
      }
   }

   @Subscribe
   public void onMove(MoveEvent moveEvent) {
      boolean flag = false;
      if (this.boostActive) {
         double doubleValue = 0.6205;
         if (minecraft.thePlayer.isPotionActive(Potion.moveSpeed)) {
            doubleValue *= 1.0 + 0.15 * minecraft.thePlayer.getActivePotionEffect(Potion.moveSpeed).getAmplifier();
         }

         moveEvent.setDirection(doubleValue);
         if (this.boostTicks >= 3.0) {
            this.boostActive = false;
         }

         flag = true;
      }

      if (this.jumped && minecraft.thePlayer.onGround && !this.phaseActive) {
         this.module().setEnabled(false);
      } else {
         if (minecraft.thePlayer.onGround && !this.phaseActive) {
            minecraft.thePlayer.motionY = 0.82;
            moveEvent.setY(9.0);
            moveEvent.setDirection(0.79);
            this.boostActive = true;
            this.jumped = true;
         }

         if (this.phaseActive && minecraft.thePlayer.onGround) {
            minecraft.thePlayer.motionY = 0.15;
            if (this.groundTicks++ > 0) {
               this.phaseActive = false;
               this.groundTicks = 0;
               this.startTick = minecraft.thePlayer.ticksExisted;
               this.jumpCount++;
            }

            if (minecraft.theWorld.getBlockState(new BlockPos(minecraft.thePlayer.posX, minecraft.thePlayer.posY - 1.0, minecraft.thePlayer.posZ)).getBlock() instanceof BlockAir) {
               double doubleValue2 = 0.605;
               if (minecraft.thePlayer.isPotionActive(Potion.moveSpeed)) {
                  doubleValue2 *= 1.0 + 0.15 * minecraft.thePlayer.getActivePotionEffect(Potion.moveSpeed).getAmplifier();
               }

               moveEvent.setDirection(doubleValue2);
            }
         }

         if (!minecraft.thePlayer.onGround || this.phaseActive) {
            if (moveEvent.getY() < 0.0 && minecraft.thePlayer.ticksExisted % 2 == 0) {
               moveEvent.setY(minecraft.thePlayer.motionY = -0.0971);
            } else if (moveEvent.getY() <= 0.07) {
               moveEvent.setY(minecraft.thePlayer.motionY = -0.148);
            }

            if (!flag) {
               if (this.phaseActive && this.jumpCount % 5 == 0 && this.jumpCount > 0) {
                  moveEvent.setDirection(MoveUtils.getMoveSpeedWithMultiplier(0.38));
               } else {
                  moveEvent.setDirection(MoveUtils.getMoveSpeedWithMultiplier(0.38) * 1.25);
               }
            }
         }
      }
   }
}
