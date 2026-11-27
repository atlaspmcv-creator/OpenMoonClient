import java.util.List;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;

public abstract class TargetSelectionStrategy {
   protected static final Minecraft minecraft = Minecraft.getMinecraft();
   protected final KillAura killAura;

   public void reset() {
   }

   public void disable() {
   }

   public abstract EntityLivingBase selectTarget(List<EntityLivingBase> list);

   @Generated
   public TargetSelectionStrategy(KillAura killAura2) {
      this.killAura = killAura2;
   }
}
