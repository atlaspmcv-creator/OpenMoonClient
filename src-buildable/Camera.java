import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import lombok.Generated;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;

public class Camera extends Module {
   private static final ResourceLocation widgetsTexture = new ResourceLocation("textures/gui/widgets.png");
   private static final float textureScale = 0.00390625F;
   public final BooleanSetting limitHudFps = BooleanSetting.builder("limit-hud-fps")
      .defaultValue("Limit Hud FPS", true)
      .tooltip("Improves performance but breaks vignette")
      .build();
   public final BooleanSetting batchRenderingEntity = BooleanSetting.builder("batch-rendering-entity").defaultValue("Entity Batching", false).build();
   public final BooleanSetting entityCulling = BooleanSetting.builder("entity-culling").defaultValue("Entity Culling", false).build();
   public final BooleanSetting particleCulling = BooleanSetting.builder("particle-culling").defaultValue("Particle Culling", false).build();
   public final BooleanSetting disableArmorStands = BooleanSetting.builder("disable-armor-stands").defaultValue("Disable Armor Stands", true).build();
   public final BooleanSetting disableParticleLighting = BooleanSetting.builder("disable-particle-lighting")
      .defaultValue("Disable Particle Lighting", true)
      .build();
   public final BooleanSetting layerLod = BooleanSetting.builder("layer-lod")
      .defaultValue("Layer LOD", false)
      .tooltip("Skips held items, stuck arrows, capes and armor glint on far entities")
      .build();
   public final SettingGroup optimizations = SettingGroup.builder()
      .settings("Optimizations", this.entityCulling, this.particleCulling, this.disableArmorStands, this.disableParticleLighting, this.layerLod)
      .build();
   public final IntegerSetting maxEntityDistance = IntegerSetting.builder("max-entity-distance").range("Max entity distance", 64, 8, 1024, 1).build();
   public final IntegerSetting maxTileEntityDistance = IntegerSetting.builder("max-tile-entity-distance")
      .range("Max tile entity distance", 64, 8, 1024, 1)
      .build();
   public final IntegerSetting layerLodDistance = IntegerSetting.builder("layer-lod-distance")
      .range("Layer LOD distance", 24, 4, 256, 1)
      .tooltip("Distance beyond which Layer LOD skips entity details")
      .build();
   public final SettingGroup distanceLimiting = SettingGroup.builder()
      .settings("Distance Limiting", this.maxEntityDistance, this.maxTileEntityDistance, this.layerLodDistance)
      .build();
   private final BooleanSetting noHurtCam = BooleanSetting.builder("no-hurt-cam").defaultValue("No Hurt Camera", false).build();
   private final BooleanSetting handOnlyBobbing = BooleanSetting.builder("hand-only-bobbing").defaultValue("Hand Only Bobbing", false).build();
   private final BooleanSetting hideBossBar = BooleanSetting.builder("hide-boss-bar").defaultValue("Hide Boss Bar", false).build();
   private final BooleanSetting hideTitle = BooleanSetting.builder("hide-title").defaultValue("Hide Title", false).build();
   private final BooleanSetting hideAchievements = BooleanSetting.builder("hide-achievements").defaultValue("Hide Achievements", false).build();
   private final BooleanSetting hideScoreIndex = BooleanSetting.builder("hide-score-index").defaultValue("Hide Score Index", false).build();
   public final BooleanSetting removeSpeedEffect = BooleanSetting.builder("remove-speed-effect").defaultValue("Remove Speed FoV", false).build();
   public final BooleanSetting hideGroundItems = BooleanSetting.builder("hide-ground-items").defaultValue("Hide Ground Items", false).build();
   private final BooleanSetting hideVanillaNametags = BooleanSetting.builder("hide-vanilla-nametags").defaultValue("Hide Vanilla Nametags", false).build();
   public final SettingGroup hide = SettingGroup.builder()
      .settings(
         "Hide",
         this.noHurtCam,
         this.handOnlyBobbing,
         this.hideBossBar,
         this.hideTitle,
         this.hideAchievements,
         this.hideScoreIndex,
         this.removeSpeedEffect,
         this.hideGroundItems,
         this.hideVanillaNametags
      )
      .build();
   private final Framebuffer hudFramebuffer = new Framebuffer(1, 1, true);
   private boolean hudFramePending = true;
   private boolean hudDirty = true;
   private RenderTask hudTextureTask;
   private RenderTask hotbarTask;
   private int lastHotbarSlot;

   public Camera(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onGuiScale(GuiScaleEvent guiScaleEvent) {
      this.hudDirty = true;
   }

   @Subscribe
   public void onResolution(ResolutionEvent resolutionEvent) {
      this.hudDirty = true;
   }

   @Subscribe(priority = Priority.HIGHEST)
   public void onLivingEntityRender(LivingEntityRenderEvent livingEntityRenderEvent) {
      if (!minecraft.getRenderManager().VB()) {
         if (livingEntityRenderEvent.getEntity().occluded && this.entityCulling.getValue()) {
            livingEntityRenderEvent.setCancelled(true);
         } else {
            Entity entity = livingEntityRenderEvent.getEntity();
            if (entity.getDistanceSqToEntity(minecraft.thePlayer) > this.maxEntityDistance.getValue() * this.maxEntityDistance.getValue()) {
               livingEntityRenderEvent.setCancelled(true);
            }

            if (entity instanceof EntityArmorStand && this.disableArmorStands.getValue()) {
               livingEntityRenderEvent.setCancelled(true);
            }
         }
      }
   }

   @Subscribe(priority = Priority.HIGHEST)
   public void onTileEntityRender(TileEntityRenderEvent tileEntityRenderEvent) {
      if (!minecraft.getRenderManager().VB()) {
         if (tileEntityRenderEvent.getTileEntity().occluded && this.entityCulling.getValue()) {
            tileEntityRenderEvent.setCancelled(true);
         } else {
            TileEntity tileEntity = tileEntityRenderEvent.getTileEntity();
            EntityPlayerSP entityPlayerSP = minecraft.thePlayer;
            BlockPos pos = tileEntity.getPos();
            boolean flag = pos.getX() != 0 && pos.getY() != 0 && pos.getZ() != 0;
            if (tileEntity.getDistanceSq(entityPlayerSP.posX, entityPlayerSP.posY, entityPlayerSP.posZ) > this.maxTileEntityDistance.getValue() * this.maxTileEntityDistance.getValue() && flag) {
               tileEntityRenderEvent.setCancelled(true);
            }
         }
      }
   }

   @Subscribe
   public void onTitleRender(TitleRenderEvent titleRenderEvent) {
      if (this.hideTitle.getValue()) {
         titleRenderEvent.setCancelled(true);
      }
   }

   @Subscribe(priority = Priority.HIGHEST)
   public void onEntityRender(EntityRenderEvent entityRenderEvent) {
      if (this.hideVanillaNametags.getValue()) {
         entityRenderEvent.setCancelled(true);
      }
   }

   @Subscribe
   public void onBossBarRender(BossBarRenderEvent bossBarRenderEvent) {
      if (this.hideBossBar.getValue()) {
         bossBarRenderEvent.setCancelled(true);
      }
   }

   @Subscribe(priority = Priority.LOW)
   public void onCrosshairRender(CrosshairRenderEvent crosshairRenderEvent) {
      if (this.limitHudFps.getValue()) {
         crosshairRenderEvent.setCancelled(true);
      }
   }

   @Subscribe
   public void onHurtCam(HurtCamEvent hurtCamEvent) {
      if (this.noHurtCam.getValue()) {
         hurtCamEvent.setCancelled(true);
      }
   }

   @Subscribe
   public void onAchievementRender(AchievementRenderEvent achievementRenderEvent) {
      if (this.hideAchievements.getValue()) {
         achievementRenderEvent.setCancelled(true);
      }
   }

   @Subscribe
   public void onHotbarRender(HotbarRenderEvent hotbarRenderEvent) {
      if (this.limitHudFps.getValue()) {
         hotbarRenderEvent.setCancelled(true);
      }
   }

   @Subscribe(priority = Priority.HIGHEST)
   public void onOverlayRender(OverlayRenderEvent overlayRenderEvent) {
      if (overlayRenderEvent.getPhase() == OverlayRenderEvent.Phase.POST) {
         this.endHudFrame();
      }
   }

   @Subscribe(priority = Priority.HIGHEST)
   public void onHudFrame(HudFrameEvent hudFrameEvent) {
      this.beginHudFrame(hudFrameEvent);
   }

   @Subscribe(priority = Priority.HIGHEST)
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() == TickEvent.a.POST) {
         this.hudFramePending = true;
      }
   }

   @Subscribe
   public void onScreenOverlay(ScreenOverlayEvent screenOverlayEvent) {
      if (this.limitHudFps.getValue()) {
         screenOverlayEvent.setCancelled(true);
      }
   }

   private static void drawTextureRegion(int value, int value2, int value3, int value4, int value5, int value6) {
      float floatValue = 0.00390625F;
      float floatValue2 = 0.00390625F;
      Tessellator tessellator = Tessellator.getInstance();
      WorldRenderer worldRenderer = tessellator.getWorldRenderer();
      worldRenderer.begin(7, DefaultVertexFormats.aqF);
      worldRenderer.pos(value, value2 + value6, 100.0).tex(value3 * floatValue, (value4 + value6) * floatValue2).endVertex();
      worldRenderer.pos(value + value5, value2 + value6, 100.0).tex((value3 + value5) * floatValue, (value4 + value6) * floatValue2).endVertex();
      worldRenderer.pos(value + value5, value2, 100.0).tex((value3 + value5) * floatValue, value4 * floatValue2).endVertex();
      worldRenderer.pos(value, value2, 100.0).tex(value3 * floatValue, value4 * floatValue2).endVertex();
      tessellator.draw();
   }

   private void beginHudFrame(HudFrameEvent hudFrameEvent) {
      if (this.limitHudFps.getValue()) {
         int value = minecraft.displayWidth;
         int value2 = minecraft.displayHeight;
         if (this.hudFramePending) {
            this.hudFramebuffer.useDepth = true;
            if (this.hudFramebuffer.aH(value, value2)) {
               this.hudFramebuffer.setFramebufferColor(0.0F, 0.0F, 0.0F, 0.0F);
               this.hudFramebuffer.setFramebufferFilter(9728);
            }

            this.hudFramebuffer.framebufferClear();
            this.hudFramebuffer.bindFramebuffer(true);
            GlStateManager.enableDepth();
            GlStateManager.LH();
         } else {
            hudFrameEvent.setCancelled(true);
            GlStateManager.blendFunc(770, 771);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.disableLighting();
            GlStateManager.LH();
         }
      }
   }

   private void endHudFrame() {
      if (this.limitHudFps.getValue()) {
         ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
         if (this.hudFramePending) {
            minecraft.getFramebuffer().bindFramebuffer(false);
            this.hudFramePending = false;
         }

         GlStateManager.RH();
         GlStateManager.LH();
         GlStateManager.alphaFunc(516, 0.1F);
         GlStateManager.blendFunc(770, 771);
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         if (this.hudDirty || minecraft.thePlayer.inventory.currentItem != this.lastHotbarSlot) {
            if (this.hudTextureTask != null) {
               this.hudTextureTask.getState().release();
            }

            if (this.hotbarTask != null) {
               this.hotbarTask.getState().release();
            }

            this.hudTextureTask = RenderTask.builder().shader(ShaderType.TEXTURE_COL).vertexBuffer().pipelineOption().build();
            this.hotbarTask = RenderTask.builder().shader(ShaderType.TEXTURE_COL).vertexBuffer().pipelineOption().build();
            this.hudTextureTask.addDrawCommand(TintedTextureRect.create(0.0F, 0.0F, (float)scaledResolution.getScaledWidth_double(), (float)scaledResolution.getScaledHeight_double(), 0.0F, 1.0F, 1.0F, 0.0F, -1));
            int value = scaledResolution.getScaledWidth() / 2;
            this.hotbarTask.addDrawCommand(TintedTextureRect.create(value - 91, scaledResolution.getScaledHeight() - 22, value + 91, scaledResolution.getScaledHeight(), 0.0F, 0.0F, 0.7109375F, 0.0859375F, -1));
            int value2 = value - 91 - 1 + minecraft.thePlayer.inventory.currentItem * 20;
            this.hotbarTask.addDrawCommand(TintedTextureRect.create(value2, scaledResolution.getScaledHeight() - 22 - 1, value2 + 24, scaledResolution.getScaledHeight() - 1, 0.0F, 0.0859375F, 0.09375F, 0.171875F, -1));
            this.hudDirty = false;
            this.lastHotbarSlot = minecraft.thePlayer.inventory.currentItem;
         }

         minecraft.getTextureManager().f(widgetsTexture);
         GlStateManager.enableDepth();
         this.hotbarTask.render();
         GlStateManager.disableDepth();
         this.hudFramebuffer.bindFramebufferTexture();
         this.hudTextureTask.render();
         GlStateManager.RH();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         ScaledResolution scaledResolution2 = ScaledResolutionManager.getScaledResolution();
         if (minecraft.ingameGUI.showCrosshair()) {
            int value3 = scaledResolution2.getScaledWidth();
            int value4 = scaledResolution2.getScaledHeight();
            minecraft.getTextureManager().f(Gui.icons);
            GlStateManager.tryBlendFuncSeparate(775, 769, 1, 0);
            drawTextureRegion(value3 / 2 - 7, value4 / 2 - 7, 0, 0, 16, 16);
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         }

         minecraft.ingameGUI.renderVignette(minecraft.thePlayer.getBrightness(minecraft.timer.renderPartialTicks), ScaledResolutionManager.getScaledResolution());
      }
   }

   @Generated
   public BooleanSetting getLimitHudFps() {
      return this.limitHudFps;
   }

   @Generated
   public BooleanSetting getBatchRenderingEntity() {
      return this.batchRenderingEntity;
   }

   @Generated
   public BooleanSetting getEntityCulling() {
      return this.entityCulling;
   }

   @Generated
   public BooleanSetting getParticleCulling() {
      return this.particleCulling;
   }

   @Generated
   public BooleanSetting getDisableArmorStands() {
      return this.disableArmorStands;
   }

   @Generated
   public BooleanSetting getDisableParticleLighting() {
      return this.disableParticleLighting;
   }

   @Generated
   public BooleanSetting getLayerLod() {
      return this.layerLod;
   }

   @Generated
   public SettingGroup getOptimizations() {
      return this.optimizations;
   }

   @Generated
   public IntegerSetting getMaxEntityDistance() {
      return this.maxEntityDistance;
   }

   @Generated
   public IntegerSetting getMaxTileEntityDistance() {
      return this.maxTileEntityDistance;
   }

   @Generated
   public IntegerSetting getLayerLodDistance() {
      return this.layerLodDistance;
   }

   @Generated
   public SettingGroup getDistanceLimiting() {
      return this.distanceLimiting;
   }

   @Generated
   public BooleanSetting getNoHurtCam() {
      return this.noHurtCam;
   }

   @Generated
   public BooleanSetting getHandOnlyBobbing() {
      return this.handOnlyBobbing;
   }

   @Generated
   public BooleanSetting getHideBossBar() {
      return this.hideBossBar;
   }

   @Generated
   public BooleanSetting getHideTitle() {
      return this.hideTitle;
   }

   @Generated
   public BooleanSetting getHideAchievements() {
      return this.hideAchievements;
   }

   @Generated
   public BooleanSetting getHideScoreIndex() {
      return this.hideScoreIndex;
   }

   @Generated
   public BooleanSetting getRemoveSpeedEffect() {
      return this.removeSpeedEffect;
   }

   @Generated
   public BooleanSetting getHideGroundItems() {
      return this.hideGroundItems;
   }

   @Generated
   public BooleanSetting getHideVanillaNametags() {
      return this.hideVanillaNametags;
   }

   @Generated
   public SettingGroup getHide() {
      return this.hide;
   }

   @Generated
   public Framebuffer getHudFramebuffer() {
      return this.hudFramebuffer;
   }

   @Generated
   public boolean isHudFramePending() {
      return this.hudFramePending;
   }

   @Generated
   public boolean isHudDirty() {
      return this.hudDirty;
   }

   @Generated
   public RenderTask getHudTextureTask() {
      return this.hudTextureTask;
   }

   @Generated
   public RenderTask getHotbarTask() {
      return this.hotbarTask;
   }

   @Generated
   public int getLastHotbarSlot() {
      return this.lastHotbarSlot;
   }
}
