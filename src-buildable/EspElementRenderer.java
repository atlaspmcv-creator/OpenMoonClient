import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.IChatComponent;

public abstract class EspElementRenderer {
   protected static final Minecraft minecraft = Minecraft.getMinecraft();
   private final ESP esp;

   public abstract void render();

   public abstract void buildRenderTasks();

   public abstract void clearRenderTasks();

   public abstract boolean isVisible();

   public boolean isTarget(Entity entity) {
      MultiSelectSetting multiSelectSetting = this.getEsp().getTargets();
      this.esp.ensureThePit();
      if (entity == minecraft.thePlayer) {
         return multiSelectSetting.isSelected(ESP.TargetType.SELF) && minecraft.gameSettings.thirdPersonView != 0;
      }

      if (entity.acw() == null) {
         return false;
      }

      if (entity.getEntityId() == -84 || entity.getEntityId() == -42) {
         return false;
      }

      if (entity.isInvisible() && !multiSelectSetting.isSelected(ESP.TargetType.INVISIBLE)) {
         return false;
      }

      if (entity instanceof EntityMob && multiSelectSetting.isSelected(ESP.TargetType.MOB)) {
         return true;
      }

      if ((entity instanceof EntityAnimal || entity instanceof EntityVillager || entity instanceof EntitySquid) && multiSelectSetting.isSelected(ESP.TargetType.ANIMAL)) {
         return true;
      }

      if (entity instanceof EntityPlayer player && multiSelectSetting.isSelected(ESP.TargetType.PLAYER)) {
         boolean flag = this.esp.getThePit().isEnabled() && this.esp.getThePit().getHideRewoundBots().getValue();
         NetworkPlayerInfo networkPlayerInfo = minecraft.getNetHandler().getPlayerInfo(player.getUniqueID());
         if (networkPlayerInfo == null) {
            return true;
         }

         IChatComponent iChatComponent = networkPlayerInfo.getDisplayName();
         if (iChatComponent == null) {
            return true;
         }

         boolean flag2 = !networkPlayerInfo.Ql().startsWith("*");
         return !flag || !flag2;
      } else {
         return false;
      }
   }

   @Generated
   public ESP getEsp() {
      return this.esp;
   }

   @Generated
   public EspElementRenderer(ESP eSP) {
      this.esp = eSP;
   }
}
