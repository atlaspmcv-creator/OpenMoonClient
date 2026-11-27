import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

public class TargetSelector {
   private static final Minecraft minecraft = Minecraft.getMinecraft();
   private final Map<KillAura.SelectionMode, TargetSelectionStrategy> strategies = new HashMap<>();
   private final KillAura killAura;
   private AntiBot antiBot;
   private Teams teams;
   private EntityLivingBase target;

   public void reset() {
      this.target = null;
      this.ensureStrategy();
      this.strategies.get(this.killAura.getSelectionMode().getValue()).reset();
   }

   public void disable() {
      this.target = null;
      this.ensureStrategy();
      this.strategies.get(this.killAura.getSelectionMode().getValue()).disable();
   }

   public void updateTarget() {
      this.resolveModules();
      FriendManager friendManager = MoonClient.getInstance().getFriendManager();
      this.ensureStrategy();
      List list = minecraft.theWorld
         .loadedEntityList
         .stream()
         .filter(
            entity -> entity.getDistanceToEntity(minecraft.thePlayer) <= this.killAura.getAimReach().getValue()
               && entity != minecraft.thePlayer
               && entity.getEntityId() != -84
               && entity.getEntityId() != -42
         )
         .filter(entity2 -> {
            if (!(entity2 instanceof EntityPlayer player && friendManager.isFriend(player)) && !this.antiBot.isBot(entity2.getEntityId())) {
               boolean flag = false;
               boolean flag2 = false;
               Map map = this.killAura.getTargets().getValue();

               for (KillAura.TargetType targetType : (Iterable<KillAura.TargetType>)map.keySet()) {
                  boolean flag3 = (Boolean)map.get(targetType);
                  if (flag3) {
                     if (targetType == KillAura.TargetType.INVISIBLES) {
                        flag = true;
                     } else if (targetType.predicate().test(entity2)) {
                        flag2 = true;
                     }
                  }
               }

               if (this.teams.isEnabled() && entity2 instanceof EntityPlayer player2 && this.teams.isSameTeam(player2)) {
                  return false;
               } else if (!flag && entity2.isInvisible()) {
                  return false;
               } else {
                  return !(entity2 instanceof EntityLivingBase) ? false : flag2;
               }
            } else {
               return false;
            }
         })
         .map(entity3 -> (EntityLivingBase)entity3)
         .toList();
      this.target = this.strategies.get(this.killAura.getSelectionMode().getValue()).selectTarget(list);
   }

   public boolean hasTarget() {
      return this.target != null;
   }

   private void resolveModules() {
      if (this.antiBot == null || this.teams == null) {
         this.antiBot = MoonClient.getInstance().getModuleManager().getByClass(AntiBot.class);
         this.teams = MoonClient.getInstance().getModuleManager().getByClass(Teams.class);
      }
   }

   private void ensureStrategy() {
      this.strategies.computeIfAbsent(this.killAura.getSelectionMode().getValue(), selectionMode -> {
         return switch (selectionMode) {
            case SINGLE -> new SingleTargetSelector(this.killAura);
            case SWITCH -> new SwitchTargetSelector(this.killAura);
            case DYNAMIC -> new DynamicTargetSelector(this.killAura);
         };
      });
   }

   @Generated
   public Map<KillAura.SelectionMode, TargetSelectionStrategy> getStrategies() {
      return this.strategies;
   }

   @Generated
   public KillAura getKillAura() {
      return this.killAura;
   }

   @Generated
   public AntiBot getAntiBot() {
      return this.antiBot;
   }

   @Generated
   public Teams getTeams() {
      return this.teams;
   }

   @Generated
   public EntityLivingBase getTarget() {
      return this.target;
   }

   @Generated
   public TargetSelector(KillAura killAura2) {
      this.killAura = killAura2;
   }
}
