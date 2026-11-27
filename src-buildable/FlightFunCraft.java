import com.moon.events.subscription.Subscribe;

public class FlightFunCraft extends ModuleReference<Flight> {
   private int tickCounter;
   private double moveSpeed;
   private boolean wasOnGround;
   private double lastSpeed;
   private boolean boostActive;

   public FlightFunCraft() {
      super(Flight.class);
   }

   @Override
   public void onEnable() {
      this.tickCounter = 0;
      this.moveSpeed = 0.0;
      this.lastSpeed = 0.0;
      this.boostActive = false;
      this.wasOnGround = false;
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         double doubleValue = minecraft.thePlayer.posX - minecraft.thePlayer.prevPosX;
         double doubleValue2 = minecraft.thePlayer.posZ - minecraft.thePlayer.prevPosZ;
         this.lastSpeed = Math.sqrt(doubleValue * doubleValue + doubleValue2 * doubleValue2);
         if (!minecraft.thePlayer.onGround) {
            updateEvent.setY(minecraft.thePlayer.posY - 0.005);
            minecraft.thePlayer.motionY = 0.0;
         }

         updateEvent.setOnGround(true);
      }
   }

   @Subscribe
   public void onMove(MoveEvent moveEvent) {
      if (minecraft.thePlayer.onGround) {
         if (this.wasOnGround) {
            moveEvent.setY(minecraft.thePlayer.motionY = 0.42F);
            this.moveSpeed *= 2.145F;
         } else {
            this.moveSpeed = 0.287F * this.module().funcraftSpeed.getValue();
         }
      } else if (this.wasOnGround) {
         this.moveSpeed = this.lastSpeed - 0.72 * (this.lastSpeed - MoveUtils.getBaseSpeed());
      } else {
         this.moveSpeed = this.lastSpeed - this.lastSpeed / 159.0;
         if (minecraft.thePlayer.isCollidedHorizontally || minecraft.thePlayer.isCollidedVertically) {
            this.moveSpeed = MoveUtils.getBaseSpeed();
         }
      }

      this.moveSpeed = Math.max(this.moveSpeed, MoveUtils.getBaseSpeed());
      this.wasOnGround = minecraft.thePlayer.onGround;
      moveEvent.setDirection(this.moveSpeed);
   }
}
