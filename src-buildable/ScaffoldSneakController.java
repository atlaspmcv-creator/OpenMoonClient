import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import org.lwjgl.input.d;

public class ScaffoldSneakController {
   static final Minecraft minecraft = Minecraft.getMinecraft();
   private int duration;
   private double movementDistance;

   public void update() {
      int value = minecraft.gameSettings.keyBindSneak.getKeyCode();
      boolean flag = d.kR(minecraft.gameSettings.keyBindSneak.getKeyCode()) && minecraft.currentScreen == null || this.duration-- > 0;
      if (flag) {
         this.movementDistance = 0.0;
      } else {
         this.movementDistance = this.movementDistance + minecraft.thePlayer.previousHorizontalSpeed;
      }

      KeyBinding.setKeyBindState(value, flag);
   }

   public void requestSneak(int value) {
      this.duration = Math.max(this.duration, value);
   }

   public void clear() {
      this.duration = 0;
      this.movementDistance = 0.0;
      this.update();
   }

   @Generated
   public double getMovementDistance() {
      return this.movementDistance;
   }
}
