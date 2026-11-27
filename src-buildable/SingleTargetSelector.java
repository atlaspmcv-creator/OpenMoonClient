import java.util.Comparator;
import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

public class SingleTargetSelector extends TargetSelectionStrategy {
   public SingleTargetSelector(KillAura killAura2) {
      super(killAura2);
   }

   @Override
   public EntityLivingBase selectTarget(List<EntityLivingBase> list) {
      TargetManager targetManager = MoonClient.getInstance().getTargetManager();
      boolean flag = list.stream().anyMatch(entity -> entity instanceof EntityPlayer player && targetManager.isTarget(player));
      return flag
         ? (EntityLivingBase)list.stream()
            .filter(entity2 -> entity2 instanceof EntityPlayer player2 && targetManager.isTarget(player2))
            .min(this.killAura.getSortingType().getValue().sorter().getComparator())
            .orElse(null)
         : (EntityLivingBase)list.stream()
            .sorted(Comparator.comparingInt(entity3 -> entity3 instanceof EntityPlayer player3 && targetManager.isTarget(player3) ? 1 : 0))
            .min(this.killAura.getSortingType().getValue().sorter().getComparator())
            .orElse(null);
   }
}
