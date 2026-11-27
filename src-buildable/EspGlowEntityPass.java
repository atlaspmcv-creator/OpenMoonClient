import java.nio.FloatBuffer;
import java.util.function.Predicate;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityEnderChest;

public class EspGlowEntityPass extends EspElementRenderer {
   private static final Minecraft minecraft = Minecraft.getMinecraft();
   private static final float glowScale = 0.5F;
   private final MoonFramebuffer glowFramebuffer = new MoonFramebuffer(1, 1, true, 32859, true);
   private final FloatBuffer projectionMatrix = GLAllocation.createDirectFloatBuffer(16);
   private final Predicate<Entity> entityFilter;
   private final StorageEsp storageEsp;

   public EspGlowEntityPass(ESP eSP, StorageEsp storageEsp2, Predicate<Entity> predicate) {
      super(eSP);
      this.storageEsp = storageEsp2;
      this.entityFilter = predicate;
   }

   @Override
   public void render() {
   }

   @Override
   public void buildRenderTasks() {
   }

   @Override
   public void clearRenderTasks() {
      this.renderGlowScene();
   }

   @Override
   public boolean isVisible() {
      return true;
   }

   public void renderGlowScene() {
      GlStateManager.RH();
      GlStateManager.enableDepth();
      GlStateManager.depthFunc(519);
      GlStateManager.depthMask(true);
      Minecraft.getMinecraft().entityRenderer.setupCameraTransform(minecraft.timer.renderPartialTicks, 0);
      this.projectionMatrix.clear();
      GlStateManager.a(2983, this.projectionMatrix);
      OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.alC, 240.0F, 240.0F);
      boolean flag = minecraft.gameSettings.entityShadows;
      minecraft.gameSettings.entityShadows = false;
      minecraft.getRenderManager().bz(true);
      minecraft.getRenderManager().bA(false);
      minecraft.getRenderManager().bB(false);
      minecraft.getRenderManager().bC(false);
      minecraft.getRenderManager().bD(true);
      if (this.glowFramebuffer.resize(minecraft.displayWidth, minecraft.displayHeight)) {
         this.glowFramebuffer.setFramebufferFilter(9728);
      }

      this.glowFramebuffer.bindFramebuffer(false);
      this.glowFramebuffer.clear();
      java.awt.Color color = null;
      GlColorUtil.resetColor();
      if (this.storageEsp.isEnabled() && (this.storageEsp.getGlow().getValue() || this.storageEsp.getOutline().getValue())) {
         for (TileEntity tileEntity : minecraft.theWorld.loadedTileEntityList) {
            if ((tileEntity instanceof TileEntityChest || tileEntity instanceof TileEntityEnderChest) && FrustumUtils.isBoundingBoxVisible(tileEntity.getRenderBoundingBox())) {
               java.awt.Color color2 = new java.awt.Color(this.getTileEntityColor(tileEntity));
               if (!color2.equals(color)) {
                  GlColorUtil.setColor(color2);
                  color = color2;
               }

               TileEntityRendererDispatcher.instance.renderTileEntity(tileEntity, minecraft.timer.renderPartialTicks, -1);
            }
         }
      }

      if (this.getEsp().isEnabled() && (this.getEsp().getGlow().getValue() || this.getEsp().getOutline().getValue())) {
         for (Entity entity : minecraft.theWorld.loadedEntityList) {
            if (this.entityFilter.test(entity) && FrustumUtils.isEntityVisible(entity)) {
               int value = this.getEntityColor(entity) | 0xFF000000;
               if (color == null || color.getRGB() != value) {
                  java.awt.Color color3 = new java.awt.Color(value);
                  GlColorUtil.setColor(color3);
                  color = color3;
               }

               minecraft.getRenderManager().renderEntitySimple(entity, minecraft.timer.renderPartialTicks);
            }
         }
      }

      GlColorUtil.resetColor();
      GlStateManager.depthFunc(515);
      GlStateManager.enableDepth();
      RenderHelper.disableStandardItemLighting();
      minecraft.entityRenderer.disableLightmap();
      minecraft.getRenderManager().bz(false);
      minecraft.getRenderManager().bA(true);
      minecraft.getRenderManager().bB(true);
      minecraft.getRenderManager().bC(true);
      minecraft.getRenderManager().bD(false);
      minecraft.gameSettings.entityShadows = flag;
      minecraft.getFramebuffer().bindFramebuffer(false);
   }

   public int getEntityColor(Entity entity) {
      int value = this.getEntityBaseColor(entity);
      if (entity instanceof EntityLivingBase entity2 && entity2.hurtTime > 0) {
         int value2 = this.getEsp().getGlowHurttimeColor().getValue();
         if (!this.getEsp().getGlowHurttimeFade().getValue()) {
            return value2;
         }

         int value3 = entity2.maxHurtTime > 0 ? entity2.maxHurtTime : 10;
         float floatValue = (entity2.hurtTime - minecraft.timer.renderPartialTicks) / value3;
         float floatValue2 = Math.clamp(floatValue / 0.5F, 0.0F, 1.0F);
         return ColorUtils.blend(value, value2, floatValue2 * floatValue2 * (3.0F - 2.0F * floatValue2));
      } else {
         return value;
      }
   }

   private int getEntityBaseColor(Entity entity) {
      if (entity instanceof EntityMob) {
         return this.getEsp().getGlowMobsColor().getValue();
      } else if (entity instanceof EntityAnimal) {
         return this.getEsp().getGlowAnimalColor().getValue();
      } else {
         return entity instanceof EntityPlayer ? this.getEsp().getGlowPlayerColor().getValue() : -1;
      }
   }

   public int getTileEntityColor(TileEntity tileEntity) {
      if (tileEntity instanceof TileEntityChest tileEntityChest) {
         return tileEntityChest.getChestType() == 1 ? this.storageEsp.getGlowRedColor().getValue() : this.storageEsp.getGlowNormColor().getValue();
      } else {
         return tileEntity instanceof TileEntityEnderChest ? this.storageEsp.getGlowEndColor().getValue() : -1;
      }
   }

   @Generated
   public MoonFramebuffer getGlowFramebuffer() {
      return this.glowFramebuffer;
   }

   @Generated
   public FloatBuffer getProjectionMatrix() {
      return this.projectionMatrix;
   }

   @Generated
   public Predicate<Entity> getEntityFilter() {
      return this.entityFilter;
   }

   @Generated
   public StorageEsp getStorageEsp() {
      return this.storageEsp;
   }
}
