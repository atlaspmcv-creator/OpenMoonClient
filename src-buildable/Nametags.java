import com.moon.events.subscription.Subscribe;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.IChatComponent;
import org.lwjgl.opengl.g;
import org.lwjgl.util.vector.m;

public class Nametags extends Module {
   private final MultiSelectSetting<Nametags.TargetType> targets = MultiSelectSetting.builder("targets", Nametags.TargetType.class)
      .defaults("Targets", Nametags.TargetType.PLAYER, Nametags.TargetType.SELF)
      .build();
   private final BooleanSetting health = BooleanSetting.builder("health").defaultValue("Show health", true).build();
   private final BooleanSetting distance = BooleanSetting.builder("distance").defaultValue("Show distance", true).build();
   private final SettingGroup informationSettings = SettingGroup.builder().settings("Information Settings", this.health, this.distance).build();
   private final BooleanSetting separateInformation = BooleanSetting.builder("separate-information").defaultValue("Separate information", true).build();
   private final BooleanSetting round = BooleanSetting.builder("round").defaultValue("Round background", true).build();
   private final SettingGroup appearanceSettings = SettingGroup.builder().settings("Appearance Settings", this.separateInformation, this.round).build();
   private Teams teams;
   private RenderTask backgroundTask;
   private RenderTask textTask;
   private final FrameLimiter frameLimiter = new FrameLimiter();
   private boolean dirty = true;
   private ThePit thePit;

   public Nametags(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
      new Thread(() -> {
         while (true) {
            this.frameLimiter.C(this.getTargetFramerate());
            this.dirty = true;
         }
      }, "Moon Nametag Ticking").start();
   }

   @Subscribe
   public void onPostBlurRender(PostBlurRenderEvent postBlurRenderEvent) {
      if (this.dirty || minecraft.gameSettings.enableVsync || minecraft.gameSettings.limitFramerate < 260) {
         this.updateNametags();
      }

      GlStateManager.RH();
      this.backgroundTask.render();
      this.textTask.render();
      this.dirty = false;
   }

   @Subscribe
   public void onEntityRender(EntityRenderEvent entityRenderEvent) {
      if (this.isValidTarget(entityRenderEvent.getEntity())) {
         entityRenderEvent.setCancelled(true);
      }
   }

   private void updateNametags() {
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      float floatValue = 6.0F;
      float floatValue2 = this.round.getValue() ? 2.5F : 2.0F;
      float floatValue3 = 2.0F;
      if (this.teams == null) {
         this.teams = MoonClient.getInstance().getModuleManager().getByClass(Teams.class);
      }

      if (this.backgroundTask != null) {
         this.backgroundTask.getState().release();
      }

      if (this.textTask != null) {
         this.textTask.getState().release();
      }

      this.textTask = RenderTask.builder().shader(ShaderType.MSDF).font(font).pipelineOption().vertexBuffer().build();
      this.backgroundTask = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).pipelineOption().vertexBuffer().build();

      for (Entity entity : minecraft.theWorld.loadedEntityList) {
         m m = entity.acw();
         if (this.isValidTarget(entity) && FrustumUtils.isEntityVisible(entity) && m != null) {
            float floatValue4 = m.x;
            float floatValue5 = m.y;
            float floatValue6 = m.z - floatValue4;
            String text = entity.getName();
            if (entity instanceof EntityPlayer player) {
               Friend friend = MoonClient.getInstance().getFriendManager().getFriend(player);
               Target target = MoonClient.getInstance().getTargetManager().getTarget(player);
               boolean flag = this.teams != null && this.teams.isSameTeam(player);
               if (friend != null) {
                  text = friend.getAlias().isEmpty() ? "§d§l" + friend.name() : "§d§l" + friend.getAlias();
               }

               if (target != null) {
                  text = text + " §c§l[Target]";
               }

               if (flag && this.teams.isEnabled()) {
                  text = text + " §a§l[Team]";
               }
            }

            if (!this.separateInformation.getValue() && entity instanceof EntityLivingBase entity2) {
               String text2 = this.health.getValue() ? "§c" + Math.round(entity2.getHealth()) + "♥ §r" : "";
               String text3 = this.distance.getValue() ? " §7" + Math.round(minecraft.thePlayer.getDistanceToEntity(entity2)) + "m" : "";
               text = text2 + text + text3;
            }

            float floatValue7 = font.getStringWidth(text, floatValue);
            float floatValue8 = font.getStringHeight(text, floatValue);
            RoundedRect roundedRect = RoundedRect.of(
               floatValue4 + floatValue6 / 2.0F - floatValue7 / 2.0F - floatValue2,
               floatValue5 - (floatValue8 + floatValue2 * 2.0F) - 1.0F,
               floatValue7 + floatValue2 * 2.0F,
               floatValue8 + floatValue2 * 2.0F,
               this.round.getValue() ? 3.0F : 0.0F,
               Integer.MIN_VALUE
            );
            if (!this.round.getValue()) {
               roundedRect.Y(false);
            }

            font.drawText(this.textTask, text, floatValue, floatValue4 + floatValue6 / 2.0F - floatValue7 / 2.0F, floatValue5 - floatValue8 - floatValue2 - 0.5F, -1);
            this.backgroundTask.addDrawCommand(roundedRect);
            if (this.separateInformation.getValue()) {
               if (this.health.getValue()) {
                  String text4 = "§c" + Math.round(((EntityLivingBase)entity).getHealth()) + "♥";
                  float floatValue9 = font.getStringWidth(text4, floatValue);
                  RoundedRect roundedRect2 = RoundedRect.of(
                     floatValue4 + floatValue6 / 2.0F - floatValue7 / 2.0F - floatValue9 - floatValue3 - floatValue2 * 2.0F,
                     floatValue5 - (floatValue8 + floatValue2 * 2.0F) - 1.0F,
                     floatValue9 + floatValue2 * 2.0F,
                     floatValue8 + floatValue2 * 2.0F,
                     this.round.getValue() ? 3.0F : 0.0F,
                     Integer.MIN_VALUE
                  );
                  if (!this.round.getValue()) {
                     roundedRect2.Y(false);
                  }

                  font.drawText(this.textTask, text4, floatValue, floatValue4 + floatValue6 / 2.0F - floatValue7 / 2.0F - floatValue9 - floatValue3 - floatValue2, floatValue5 - floatValue8 - floatValue2 - 0.5F, -1);
                  this.backgroundTask.addDrawCommand(roundedRect2);
               }

               if (this.distance.getValue()) {
                  String text5 = "§7" + Math.round(minecraft.thePlayer.getDistanceToEntity(entity)) + "m";
                  float floatValue10 = font.getStringWidth(text5, floatValue);
                  RoundedRect roundedRect3 = RoundedRect.of(
                     floatValue4 + floatValue6 / 2.0F + floatValue7 / 2.0F + floatValue3,
                     floatValue5 - (floatValue8 + floatValue2 * 2.0F) - 1.0F,
                     floatValue10 + floatValue2 * 2.0F,
                     floatValue8 + floatValue2 * 2.0F,
                     this.round.getValue() ? 3.0F : 0.0F,
                     Integer.MIN_VALUE
                  );
                  if (!this.round.getValue()) {
                     roundedRect3.Y(false);
                  }

                  font.drawText(this.textTask, text5, floatValue, floatValue4 + floatValue6 / 2.0F + floatValue7 / 2.0F + floatValue3 + floatValue2, floatValue5 - floatValue8 - floatValue2 - 0.5F, -1);
                  this.backgroundTask.addDrawCommand(roundedRect3);
               }
            }
         }
      }
   }

   public boolean isValidTarget(Entity entity) {
      this.ensureThePit();
      if (entity == minecraft.thePlayer) {
         return this.targets.isSelected(Nametags.TargetType.SELF) && minecraft.gameSettings.thirdPersonView != 0;
      }

      if (entity.getEntityId() == -84 || entity.getEntityId() == -42) {
         return false;
      }

      if (entity.isInvisible() && !this.targets.isSelected(Nametags.TargetType.INVISIBLE)) {
         return false;
      }

      if (entity instanceof EntityMob && this.targets.isSelected(Nametags.TargetType.MOB)) {
         return true;
      }

      if ((entity instanceof EntityAnimal || entity instanceof EntityVillager || entity instanceof EntitySquid)
         && this.targets.isSelected(Nametags.TargetType.ANIMAL)) {
         return true;
      }

      if (entity instanceof EntityPlayer player && this.targets.isSelected(Nametags.TargetType.PLAYER)) {
         boolean flag = this.thePit.isEnabled() && this.thePit.getHideRewoundBots().getValue();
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

   private void ensureThePit() {
      if (this.thePit == null) {
         this.thePit = MoonClient.getInstance().getModuleManager().getByClass(ThePit.class);
      }
   }

   public int getTargetFramerate() {
      return Math.max(Minecraft.IC() / 5, g.awX().aTa());
   }

   public enum TargetType implements DisplayNameProvider {
      PLAYER("Players"),
      SELF("Self"),
      ANIMAL("Animals"),
      MOB("Mobs"),
      INVISIBLE("Invisibles");

      private final String displayName;

      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      TargetType(String text) {
         this.displayName = text;
      }
   }
}
