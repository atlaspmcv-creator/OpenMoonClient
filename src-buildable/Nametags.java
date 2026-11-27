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
   private Teams tK;
   private RenderTask qB;
   private RenderTask qA;
   private final FrameLimiter tL = new FrameLimiter();
   private boolean qz = true;
   private ThePit sb;

   public Nametags(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
      new Thread(() -> {
         while (true) {
            this.tL.C(this.oD());
            this.qz = true;
         }
      }, "Moon Nametag Ticking").start();
   }

   @Subscribe
   public void a(PostBlurRenderEvent postBlurRenderEvent) {
      if (this.qz || mc.gameSettings.enableVsync || mc.gameSettings.limitFramerate < 260) {
         this.oC();
      }

      GlStateManager.RH();
      this.qB.render();
      this.qA.render();
      this.qz = false;
   }

   @Subscribe
   public void c(EntityRenderEvent entityRenderEvent) {
      if (this.j(entityRenderEvent.getEntity())) {
         entityRenderEvent.setCancelled(true);
      }
   }

   private void oC() {
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      float floatValue = 6.0F;
      float floatValue2 = this.round.getValue() ? 2.5F : 2.0F;
      float floatValue3 = 2.0F;
      if (this.tK == null) {
         this.tK = MoonClient.getInstance().getModuleManager().getByClass(Teams.class);
      }

      if (this.qB != null) {
         this.qB.tg().rV();
      }

      if (this.qA != null) {
         this.qA.tg().rV();
      }

      this.qA = RenderTask.tf().b(ShaderType.MSDF).b(font).tl().tj().tm();
      this.qB = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tl().tj().tm();

      for (Entity entity : mc.theWorld.loadedEntityList) {
         m m = entity.acw();
         if (this.j(entity) && FrustumUtils.isEntityVisible(entity) && m != null) {
            float floatValue4 = m.x;
            float floatValue5 = m.y;
            float floatValue6 = m.z - floatValue4;
            String text = entity.getName();
            if (entity instanceof EntityPlayer player) {
               Friend friend = MoonClient.getInstance().getFriendManager().getFriend(player);
               Target target = MoonClient.getInstance().getTargetManager().getTarget(player);
               boolean flag = this.tK != null && this.tK.d(player);
               if (friend != null) {
                  text = friend.dS().isEmpty() ? "§d§l" + friend.name() : "§d§l" + friend.dS();
               }

               if (target != null) {
                  text = text + " §c§l[Target]";
               }

               if (flag && this.tK.isEnabled()) {
                  text = text + " §a§l[Team]";
               }
            }

            if (!this.separateInformation.getValue() && entity instanceof EntityLivingBase entity2) {
               String text2 = this.health.getValue() ? "§c" + Math.round(entity2.getHealth()) + "♥ §r" : "";
               String text3 = this.distance.getValue() ? " §7" + Math.round(mc.thePlayer.getDistanceToEntity(entity2)) + "m" : "";
               text = text2 + text + text3;
            }

            float floatValue7 = font.a(text, floatValue);
            float floatValue8 = font.b(text, floatValue);
            RoundedRect roundedRect = RoundedRect.a(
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

            font.c(this.qA, text, floatValue, floatValue4 + floatValue6 / 2.0F - floatValue7 / 2.0F, floatValue5 - floatValue8 - floatValue2 - 0.5F, -1);
            this.qB.a(roundedRect);
            if (this.separateInformation.getValue()) {
               if (this.health.getValue()) {
                  String text4 = "§c" + Math.round(((EntityLivingBase)entity).getHealth()) + "♥";
                  float floatValue9 = font.a(text4, floatValue);
                  RoundedRect roundedRect2 = RoundedRect.a(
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

                  font.c(this.qA, text4, floatValue, floatValue4 + floatValue6 / 2.0F - floatValue7 / 2.0F - floatValue9 - floatValue3 - floatValue2, floatValue5 - floatValue8 - floatValue2 - 0.5F, -1);
                  this.qB.a(roundedRect2);
               }

               if (this.distance.getValue()) {
                  String text5 = "§7" + Math.round(mc.thePlayer.getDistanceToEntity(entity)) + "m";
                  float floatValue10 = font.a(text5, floatValue);
                  RoundedRect roundedRect3 = RoundedRect.a(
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

                  font.c(this.qA, text5, floatValue, floatValue4 + floatValue6 / 2.0F + floatValue7 / 2.0F + floatValue3 + floatValue2, floatValue5 - floatValue8 - floatValue2 - 0.5F, -1);
                  this.qB.a(roundedRect3);
               }
            }
         }
      }
   }

   public boolean j(Entity entity) {
      this.eo();
      if (entity == mc.thePlayer) {
         return this.targets.isSelected(Nametags.TargetType.SELF) && mc.gameSettings.thirdPersonView != 0;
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
         boolean flag = this.sb.isEnabled() && this.sb.iY().getValue();
         NetworkPlayerInfo networkPlayerInfo = mc.getNetHandler().getPlayerInfo(player.getUniqueID());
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

   private void eo() {
      if (this.sb == null) {
         this.sb = MoonClient.getInstance().getModuleManager().getByClass(ThePit.class);
      }
   }

   public int oD() {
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
