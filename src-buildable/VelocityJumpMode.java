import com.moon.events.subscription.Subscribe;
import net.minecraft.client.settings.KeyBinding;
import org.lwjgl.input.d;

public class VelocityJumpMode extends ModuleReference<Velocity> {
   private boolean jumpPending = false;

   public VelocityJumpMode() {
      super(Velocity.class);
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      int value = minecraft.gameSettings.keyBindJump.getKeyCode();
      if (updateEvent.getPhase() == UpdateEvent.Phase.BEFORE) {
         if (minecraft.thePlayer.ticksExisted <= 2) {
            this.jumpPending = false;
         }

         if (minecraft.thePlayer.isSprinting() && minecraft.thePlayer.onGround && this.jumpPending) {
            KeyBinding.setKeyBindState(value, true);
         }

         this.jumpPending = false;
      }

      if (updateEvent.getPhase() == UpdateEvent.Phase.POST && minecraft.currentScreen == null) {
         KeyBinding.setKeyBindState(value, d.kR(value));
      }

      this.module().setSuffix("Jump");
   }

   @Subscribe
   public void onVelocity(VelocityEvent velocityEvent) {
      if (this.jumpPending) {
         this.jumpPending = false;
      } else {
         MutableVector3d mutableVector3d = velocityEvent.getMotion();
         double doubleValue = mutableVector3d.getX();
         double doubleValue2 = mutableVector3d.getZ();
         double doubleValue3 = Math.hypot(doubleValue, doubleValue2);
         if (doubleValue3 > 0.15 && !velocityEvent.isExplosion() && minecraft.thePlayer.onGround) {
            int value = minecraft.gameSettings.keyBindJump.getKeyCode();
            this.jumpPending = true;
         }
      }
   }
}
