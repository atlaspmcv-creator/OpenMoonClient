import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

public class SwitchTargetSelector extends TargetSelectionStrategy {
   private final Stopwatch switchStopwatch = new Stopwatch();
   private int currentIndex;

   public SwitchTargetSelector(KillAura killAura2) {
      super(killAura2);
   }

   @Override
   public EntityLivingBase selectTarget(List<EntityLivingBase> list) {
      TargetManager targetManager = MoonClient.getInstance().getTargetManager();
      boolean flag = list.stream().anyMatch(entity -> entity instanceof EntityPlayer player && targetManager.isTarget(player));
      List list2 = list;
      if (flag) {
         list2 = list2.stream().filter(object -> object instanceof EntityPlayer player2 && targetManager.isTarget(player2)).toList();
      }

      if (this.switchStopwatch.checkAndReset(this.killAura.getSwitchDelay().getValue().intValue()) && !list2.isEmpty()) {
         this.currentIndex++;
         if (this.currentIndex > list2.size() - 1) {
            this.currentIndex = 0;
         }
      }

      return list2.isEmpty() ? null : (EntityLivingBase)list2.get(Math.min(this.currentIndex, list2.size() - 1));
   }
}
