import lombok.Generated;
import net.minecraft.entity.player.EntityPlayer;
import org.jetbrains.annotations.Nullable;

public class BlinkTargetPlayer {
   @Nullable
   private EntityPlayer targetPlayer;

   public void setTarget(EntityPlayer player) {
      this.targetPlayer = player;
   }

   public void clear() {
      this.targetPlayer = null;
   }

   @Nullable
   @Generated
   public EntityPlayer getTarget() {
      return this.targetPlayer;
   }
}
