import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.moon.events.subscription.Subscribe;
import java.time.Duration;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.g;
import org.lwjgl.util.vector.l;

public class Pointers extends Module {
   private final MultiSelectSetting<Pointers.TargetType> targets = MultiSelectSetting.builder("targets", Pointers.TargetType.class)
      .defaults("Targets", Pointers.TargetType.PLAYER)
      .build();
   private final FloatSetting size = FloatSetting.builder("size").range("Size", 10.0F, 5.0F, 25.0F, 0.1F).build();
   private final FloatSetting radius = FloatSetting.builder("radius").range("Radius", 45.0F, 10.0F, 200.0F, 1.0F).build();
   private final BooleanSetting stretch = BooleanSetting.builder("stretch").defaultValue("Stretch", false).build();
   private final BooleanSetting distanceColored = BooleanSetting.builder("distance-colored").defaultValue("Distance colored", true).build();
   private final ColorSetting color = ColorSetting.builder("color").defaultValue("Color", -1).visibility(() -> !this.distanceColored.getValue()).build();
   private final FloatSetting opacity = FloatSetting.builder("opacity").range("Opacity", 0.5F, 0.0F, 1.0F, 0.05F).build();
   private final SettingGroup arrowSettings = SettingGroup.builder()
      .settings("Arrow Settings", this.size, this.radius, this.stretch, this.distanceColored, this.color, this.opacity)
      .build();
   private final BooleanSetting box = BooleanSetting.builder("net/minecraft/inventory/InventoryLargeChest").defaultValue("Box", false).build();
   private final BooleanSetting name = BooleanSetting.builder("name").defaultValue("Name", true).build();
   private final BooleanSetting distance = BooleanSetting.builder("distance").defaultValue("Distance", true).build();
   private final BooleanSetting health = BooleanSetting.builder("health").defaultValue("Health", true).build();
   private final SettingGroup infoSettings = SettingGroup.builder().settings("Info Settings", this.box, this.name, this.health, this.distance).build();
   private final FrameLimiter frameLimiter = new FrameLimiter();
   private boolean dirty = true;
   private RenderTask rectTask;
   private RenderTask triangleTask;
   private RenderTask textTask;
   private final Cache<EntityLivingBase, Double> healthCache = CacheBuilder.newBuilder().expireAfterWrite(Duration.ofMinutes(2L)).build();

   public Pointers(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
      new Thread(() -> {
         while (true) {
            this.dirty = true;
            this.frameLimiter.C(this.getTargetFramerate());
         }
      }, "Moon Offscreen Ticking").start();
   }

   @Subscribe
   public void onOverlayRender(OverlayRenderEvent overlayRenderEvent) {
      if (overlayRenderEvent.getPhase() == OverlayRenderEvent.Phase.PRE) {
         Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.VERDANA);
         GlStateManager.RH();
         if (this.dirty || minecraft.gameSettings.limitFramerate != 260.0F || minecraft.gameSettings.enableVsync || Minecraft.IC() < this.getTargetFramerate()) {
            if (this.rectTask != null) {
               this.rectTask.getState().release();
            }

            if (this.triangleTask != null) {
               this.triangleTask.getState().release();
            }

            if (this.textTask != null) {
               this.textTask.getState().release();
            }

            float floatValue = this.size.getValue();
            this.triangleTask = RenderTask.builder().shader(ShaderType.TRIANGLE).vertexBuffer().pipelineOption().build();
            this.rectTask = RenderTask.builder().shader(ShaderType.RECTANGLE).vertexBuffer().pipelineOption().build();
            this.textTask = RenderTask.builder().shader(ShaderType.MSDF).vertexBuffer().font(font).pipelineOption().build();

            for (Entity entity : minecraft.theWorld.loadedEntityList) {
               if (entity instanceof EntityLivingBase entity2 && this.isValidTarget(entity) && !FrustumUtils.isEntityVisible(entity)) {
                  int value = new Color(this.distanceColored.getValue() ? this.distanceColor(entity2) : this.color.getValue()).withAlphaFloat(this.opacity.getValue()).getRGB();
                  double doubleValue = Render2DUtils.lerp(entity2.posX, entity2.lastTickPosX, minecraft.timer.renderPartialTicks);
                  double doubleValue2 = Render2DUtils.lerp(entity2.posY, entity2.lastTickPosY, minecraft.timer.renderPartialTicks);
                  double doubleValue3 = Render2DUtils.lerp(entity2.posZ, entity2.lastTickPosZ, minecraft.timer.renderPartialTicks);
                  double doubleValue4 = Render2DUtils.lerp(minecraft.thePlayer.posX, minecraft.thePlayer.lastTickPosX, minecraft.timer.renderPartialTicks);
                  double doubleValue5 = Render2DUtils.lerp(minecraft.thePlayer.posY, minecraft.thePlayer.lastTickPosY, minecraft.timer.renderPartialTicks);
                  double doubleValue6 = Render2DUtils.lerp(minecraft.thePlayer.posZ, minecraft.thePlayer.lastTickPosZ, minecraft.timer.renderPartialTicks);
                  l l = new l((float)(doubleValue3 - doubleValue6), (float)(doubleValue - doubleValue4), (float)(doubleValue2 - doubleValue5));
                  l = this.normalize(l);
                  l l2 = this.projectToScreen(l);
                  org.lwjgl.util.vector.k k = new org.lwjgl.util.vector.k(l2.x, l2.y);
                  org.lwjgl.util.vector.k k2 = new org.lwjgl.util.vector.k(l2.x + floatValue / 2.0F, l2.y + floatValue / 2.0F);
                  org.lwjgl.util.vector.k k3 = new org.lwjgl.util.vector.k(l2.x - floatValue / 2.0F, l2.y + floatValue / 2.0F);
                  org.lwjgl.util.vector.k k4 = new org.lwjgl.util.vector.k(l2.x, l2.y - floatValue / 2.0F);
                  org.lwjgl.util.vector.k k5 = new org.lwjgl.util.vector.k(k4.x - k3.x, k4.y - k3.y);
                  float floatValue2 = (float)Math.sqrt(k5.x * k5.x + k5.y * k5.y);
                  double doubleValue7 = Math.asin(floatValue / floatValue2);
                  float floatValue3 = (float)(floatValue2 / (2.0 * Math.sin(doubleValue7)));
                  float floatValue4 = l2.z;
                  org.lwjgl.util.vector.k k6 = this.rotateAround(k, k4, floatValue4);
                  org.lwjgl.util.vector.k k7 = this.rotateAround(k, k3, floatValue4);
                  org.lwjgl.util.vector.k k8 = this.rotateAround(k, k2, floatValue4);
                  this.triangleTask.addDrawCommand(Triangle.create(k6.x, k6.y, k7.x, k7.y, k8.x, k8.y, value));
                  float floatValue5 = k7.x;
                  float floatValue6 = k7.y;
                  float floatValue7 = k8.x;
                  float floatValue8 = k8.y;
                  float floatValue9 = k6.x;
                  float floatValue10 = k6.y;
                  double doubleValue8 = (floatValue5 + floatValue7) / 2.0F;
                  double doubleValue9 = (floatValue6 + floatValue8) / 2.0F;
                  double doubleValue10 = (floatValue7 + floatValue9) / 2.0F;
                  double doubleValue11 = (floatValue8 + floatValue10) / 2.0F;
                  double doubleValue12 = -(floatValue7 - floatValue5) / (floatValue8 - floatValue6);
                  double doubleValue13 = -(floatValue9 - floatValue7) / (floatValue10 - floatValue8);
                  float floatValue11 = (float)((doubleValue11 - doubleValue9 - doubleValue13 * doubleValue10 + doubleValue12 * doubleValue8) / (doubleValue12 - doubleValue13));
                  float floatValue12 = (float)(doubleValue9 + doubleValue12 * (floatValue11 - doubleValue8));
                  float floatValue13 = floatValue3 * 2.0F + 4.0F;
                  float floatValue14 = floatValue11 - floatValue3 - 2.0F;
                  float floatValue15 = floatValue12 - floatValue3 - 2.0F;
                  float floatValue16 = floatValue14 + floatValue13;
                  float floatValue17 = floatValue15 + floatValue13;
                  if (this.box.getValue()) {
                     int value2 = java.awt.Color.BLACK.getRGB();
                     int value3 = java.awt.Color.WHITE.getRGB();
                     this.rectTask.addDrawCommand(Rect.create(floatValue14, floatValue15, floatValue13, 1.5F, value2));
                     this.rectTask.addDrawCommand(Rect.create(floatValue14, floatValue15, 1.5F, floatValue13, value2));
                     this.rectTask.addDrawCommand(Rect.create(floatValue16 - floatValue13, floatValue15, floatValue13, 1.5F, value2));
                     this.rectTask.addDrawCommand(Rect.create(floatValue16 - 1.5F, floatValue15, 1.5F, floatValue13, value2));
                     this.rectTask.addDrawCommand(Rect.create(floatValue14, floatValue17 - 1.5F, floatValue13, 1.5F, value2));
                     this.rectTask.addDrawCommand(Rect.create(floatValue14, floatValue17 - floatValue13, 1.5F, floatValue13, value2));
                     this.rectTask.addDrawCommand(Rect.create(floatValue16 - floatValue13, floatValue17 - 1.5F, floatValue13, 1.5F, value2));
                     this.rectTask.addDrawCommand(Rect.create(floatValue16 - 1.5F, floatValue17 - floatValue13, 1.5F, floatValue13, value2));
                     this.rectTask.addDrawCommand(Rect.create(floatValue14 + 0.5F, floatValue15 + 0.5F, floatValue13 - 1.0F, 0.5F, value3));
                     this.rectTask.addDrawCommand(Rect.create(floatValue14 + 0.5F, floatValue15 + 0.5F, 0.5F, floatValue13 - 1.0F, value3));
                     this.rectTask.addDrawCommand(Rect.create(floatValue16 - floatValue13 + 0.5F, floatValue15 + 0.5F, floatValue13 - 1.0F, 0.5F, value3));
                     this.rectTask.addDrawCommand(Rect.create(floatValue16 - 1.0F, floatValue15 + 0.5F, 0.5F, floatValue13 - 1.0F, value3));
                     this.rectTask.addDrawCommand(Rect.create(floatValue14 + 0.5F, floatValue17 - 1.0F, floatValue13 - 1.0F, 0.5F, value3));
                     this.rectTask.addDrawCommand(Rect.create(floatValue14 + 0.5F, floatValue17 - floatValue13 + 0.5F, 0.5F, floatValue13 - 1.0F, value3));
                     this.rectTask.addDrawCommand(Rect.create(floatValue16 - floatValue13 + 0.5F, floatValue17 - 1.0F, floatValue13 - 1.0F, 0.5F, value3));
                     this.rectTask.addDrawCommand(Rect.create(floatValue16 - 1.0F, floatValue17 - floatValue13 + 0.5F, 0.5F, floatValue13 - 1.0F, value3));
                  }

                  if (this.health.getValue()) {
                     float floatValue18 = 0.5F;
                     float floatValue19 = this.smoothedHealth(entity2);
                     int value4 = this.healthColor(entity2);
                     float floatValue20 = 2.0F;
                     float floatValue21 = floatValue14 - floatValue20 - floatValue18;
                     float floatValue22 = floatValue19 * floatValue13;
                     this.rectTask.addDrawCommand(Rect.create(floatValue21, floatValue15, 0.5F, floatValue13, Integer.MIN_VALUE));
                     this.rectTask.addDrawCommand(Rect.create(floatValue21, floatValue15, floatValue20, 0.5F, Integer.MIN_VALUE));
                     this.rectTask.addDrawCommand(Rect.create(floatValue21 + floatValue20 - floatValue18, floatValue15, 0.5F, floatValue13, Integer.MIN_VALUE));
                     this.rectTask.addDrawCommand(Rect.create(floatValue21, floatValue15 + floatValue13 - floatValue18, floatValue20, 0.5F, Integer.MIN_VALUE));
                     this.rectTask.addDrawCommand(Rect.create(floatValue21, floatValue15, floatValue20, floatValue13, Integer.MIN_VALUE));
                     this.rectTask.addDrawCommand(Rect.create(floatValue21 + floatValue18, floatValue15 + floatValue18 + (floatValue13 - floatValue22), floatValue20 - floatValue18 * 2.0F, floatValue22 - floatValue18 * 2.0F, value4));
                  }

                  if (this.name.getValue()) {
                     font.drawTextShadowed(this.textTask, entity.getName(), 6.0F, floatValue14 + floatValue13 / 2.0F - font.getStringWidth(entity.getName(), 6.0F) / 2.0F, floatValue15 - font.M(6.0F), -1);
                  }

                  if (this.distance.getValue()) {
                     String text = Math.round(minecraft.thePlayer.getDistanceToEntity(entity)) + "m";
                     font.drawTextShadowed(this.textTask, text, 6.0F, floatValue14 + floatValue13 / 2.0F - font.getStringWidth(text, 6.0F) / 2.0F, floatValue15 + floatValue13, -1);
                  }
               }
            }
         }

         if (this.triangleTask != null) {
            GL11.glEnable(2881);
            this.triangleTask.render();
            GL11.glDisable(2881);
         }

         if (this.rectTask != null) {
            this.rectTask.render();
         }

         if (this.textTask != null) {
            this.textTask.render();
         }

         this.dirty = false;
      }
   }

   private l projectToScreen(l l) {
      ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
      float floatValue = scaledResolution.getScaledWidth();
      float floatValue2 = scaledResolution.getScaledHeight();
      float floatValue3 = this.radius.getValue() * (floatValue2 / 480.0F);
      l l2 = new l(0.0F, 360.0F - MathHelper.wrapAngleTo180_float(minecraft.thePlayer.rotationYaw), 0.0F);
      l l3 = new l(0.0F, 0.0F, 1.0F);
      l l4 = this.rotationToVector(l2);
      l4.fH(0.0F);
      l4 = this.normalize(l4);
      l l5 = this.cross(l3, l4);
      float floatValue4 = this.dot(l, l4);
      float floatValue5 = this.dot(l, l5);
      org.lwjgl.util.vector.k k = new org.lwjgl.util.vector.k(floatValue3 * -floatValue5, floatValue3 * -floatValue4);
      float floatValue6 = (float)Math.toDegrees(Math.atan2(k.x, k.y) + Math.PI);
      float floatValue7 = (float)(-Math.toRadians(floatValue6));
      float floatValue8 = (float)Math.sin(floatValue7) * (this.stretch.getValue() ? 2 : 1);
      float floatValue9 = (float)Math.cos(floatValue7);
      k.fF(floatValue / 2.0F + floatValue3 * floatValue8);
      k.fG(floatValue2 / 2.0F - floatValue3 * floatValue9);
      return new l(k.x, k.y, -floatValue6);
   }

   private float dot(l l, l l2) {
      return l.x * l2.x + l.y * l2.y + l.z * l2.z;
   }

   private l cross(l l, l l2) {
      return new l(l.y * l2.z - l.z * l2.y, l.z * l2.x - l.x * l2.z, l.x * l2.y - l.y * l2.x);
   }

   private l rotationToVector(l l) {
      float floatValue = (float)Math.toRadians(l.aBz());
      float floatValue2 = (float)Math.toRadians(l.aBA());
      float floatValue3 = (float)Math.cos(floatValue);
      float floatValue4 = (float)Math.sin(floatValue);
      float floatValue5 = (float)Math.cos(floatValue2);
      float floatValue6 = (float)Math.sin(floatValue2);
      return new l(floatValue3 * floatValue5, floatValue3 * floatValue6, -floatValue4);
   }

   private l normalize(l l) {
      float floatValue = this.length(l);
      return new l(l.x / floatValue, l.y / floatValue, l.z / floatValue);
   }

   private float length(l l) {
      return (float)Math.sqrt(l.x * l.x + l.y * l.y + l.z * l.z);
   }

   private int healthColor(EntityLivingBase entity) {
      return java.awt.Color.HSBtoRGB(Math.max(0.0F, Math.min(entity.getHealth(), entity.getMaxHealth()) / entity.getMaxHealth()) / 3.0F, 1.0F, 1.0F) | 0xFF000000;
   }

   private float smoothedHealth(EntityLivingBase entity) {
      Double doubleValue = (Double)this.healthCache.getIfPresent(entity);
      double doubleValue2 = Math.min(entity.getHealth() / entity.getMaxHealth(), 1.0F);
      if (doubleValue == null) {
         doubleValue = doubleValue2;
      }

      double doubleValue3 = Render2DUtils.lerp(doubleValue2, doubleValue, 0.1F);
      this.healthCache.put(entity, doubleValue3);
      return (float)doubleValue3;
   }

   private int distanceColor(EntityLivingBase entity) {
      float floatValue = minecraft.thePlayer.getDistanceToEntity(entity);
      float floatValue2 = 40.0F;
      float floatValue3 = Math.max(0.0F, Math.min(floatValue, floatValue2) / floatValue2);
      java.awt.Color color2 = new java.awt.Color(java.awt.Color.HSBtoRGB(floatValue3 / 3.0F, 1.0F, 1.0F) | 0xFF000000);
      return color2.getRGB();
   }

   private float angleTo(EntityLivingBase entity) {
      double doubleValue = Render2DUtils.lerp(entity.posX, entity.lastTickPosX, minecraft.timer.renderPartialTicks)
         - Render2DUtils.lerp(minecraft.thePlayer.posX, minecraft.thePlayer.lastTickPosX, minecraft.timer.renderPartialTicks);
      double doubleValue2 = Render2DUtils.lerp(entity.posZ, entity.lastTickPosZ, minecraft.timer.renderPartialTicks)
         - Render2DUtils.lerp(minecraft.thePlayer.posZ, minecraft.thePlayer.lastTickPosZ, minecraft.timer.renderPartialTicks);
      return (float)(-(Math.atan2(doubleValue, doubleValue2) * 180.0 / Math.PI));
   }

   public boolean isValidTarget(Entity entity) {
      if (entity == minecraft.thePlayer) {
         return false;
      } else if (entity.getEntityId() == -84 || entity.getEntityId() == -42) {
         return false;
      } else if (entity.isInvisible() && !this.targets.isSelected(Pointers.TargetType.INVISIBLE)) {
         return false;
      } else if (entity instanceof EntityMob && this.targets.isSelected(Pointers.TargetType.MOB)) {
         return true;
      } else {
         return (entity instanceof EntityAnimal || entity instanceof EntityVillager || entity instanceof EntitySquid)
               && this.targets.isSelected(Pointers.TargetType.ANIMAL)
            ? true
            : entity instanceof EntityPlayer && this.targets.isSelected(Pointers.TargetType.PLAYER);
      }
   }

   private int getTargetFramerate() {
      return Math.min(Math.max(Minecraft.IC() / 3, g.awX().aTa()), 240);
   }

   private org.lwjgl.util.vector.k rotateAround(org.lwjgl.util.vector.k k, org.lwjgl.util.vector.k k2, float floatValue) {
      double doubleValue = Math.toRadians(floatValue);
      float floatValue2 = (float)Math.cos(doubleValue);
      float floatValue3 = (float)Math.sin(doubleValue);
      return new org.lwjgl.util.vector.k(
         k.x + (k2.x - k.x) * floatValue2 - (k2.y - k.y) * floatValue3, k.y + (k2.x - k.x) * floatValue3 + (k2.y - k.y) * floatValue2
      );
   }

   public enum TargetType implements DisplayNameProvider {
      PLAYER("Players"),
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
