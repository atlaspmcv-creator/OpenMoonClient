import com.moon.events.subscription.Subscribe;

public class VelocityNormalMode extends ModuleReference<Velocity> {
   private boolean pendingModification;

   public VelocityNormalMode() {
      super(Velocity.class);
   }

   @Override
   public void onEnable() {
      this.pendingModification = false;
      super.onEnable();
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() == TickEvent.a.PRE) {
         String text = String.format("%d%% %d%%", this.module().horizontalMod.getValue(), this.module().verticalMod.getValue());
         this.module().setSuffix(text);
      }
   }

   @Subscribe
   public void onVelocity(VelocityEvent velocityEvent) {
      if (!velocityEvent.isExplosion() || this.module().modifyExplosions.getValue()) {
         this.pendingModification = velocityEvent.getMotion().magnitude() > 0.05;
         if (this.module().verticalDelay.getValue() == 0) {
            this.applyModifiers(velocityEvent.getMotion());
            boolean flag = this.module().allowCancel.getValue();
            if (flag && this.module().horizontalMod.getValue() == 0) {
               velocityEvent.setCancelHorizontal(true);
            }

            if (flag && this.module().verticalMod.getValue() == 0) {
               velocityEvent.setCancelVertical(true);
            }

            this.pendingModification = false;
         }
      }
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE && this.pendingModification) {
         int value = 20 - this.module().verticalDelay.getValue();
         int value2 = value - (this.module().modifierDuration.getValue() - 1);
         if (minecraft.thePlayer.hurtResistantTime >= value2 && minecraft.thePlayer.hurtResistantTime <= value) {
            MutableVector3d mutableVector3d = new MutableVector3d(minecraft.thePlayer.motionX, minecraft.thePlayer.motionY, minecraft.thePlayer.motionZ);
            this.applyModifiers(mutableVector3d);
            minecraft.thePlayer.g(mutableVector3d);
         }
      }
   }

   private void applyModifiers(MutableVector3d mutableVector3d) {
      int value = this.module().horizontalMod.getValue();
      int value2 = this.module().verticalMod.getValue();
      mutableVector3d.multiply(value / 100.0, value2 / 100.0, value / 100.0);
      if (this.module().reverseVertical.getValue() && minecraft.thePlayer.motionY > 0.0) {
         mutableVector3d.multiplyY(-1.0);
      }

      if (this.module().reverseHorizontal.getValue()) {
         mutableVector3d.multiplyXZ(-1.0, -1.0);
      }
   }
}
