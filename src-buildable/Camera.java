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
   private static final ResourceLocation pJ = new ResourceLocation("textures/gui/widgets.png");
   private static final float pK = 0.00390625F;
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
   private final Framebuffer qh = new Framebuffer(1, 1, true);
   private boolean qi = true;
   private boolean qj = true;
   private RenderTask qk;
   private RenderTask ql;
   private int qm;

   public Camera(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void a(GuiScaleEvent guiScaleEvent) {
      this.qj = true;
   }

   @Subscribe
   public void a(ResolutionEvent resolutionEvent) {
      this.qj = true;
   }

   @Subscribe(priority = Priority.HIGHEST)
   public void a(LivingEntityRenderEvent livingEntityRenderEvent) {
      if (!mc.getRenderManager().VB()) {
         if (livingEntityRenderEvent.getEntity().occluded && this.entityCulling.getValue()) {
            livingEntityRenderEvent.setCancelled(true);
         } else {
            Entity entity = livingEntityRenderEvent.getEntity();
            if (entity.getDistanceSqToEntity(mc.thePlayer) > this.maxEntityDistance.getValue() * this.maxEntityDistance.getValue()) {
               livingEntityRenderEvent.setCancelled(true);
            }

            if (entity instanceof EntityArmorStand && this.disableArmorStands.getValue()) {
               livingEntityRenderEvent.setCancelled(true);
            }
         }
      }
   }

   @Subscribe(priority = Priority.HIGHEST)
   public void a(TileEntityRenderEvent tileEntityRenderEvent) {
      if (!mc.getRenderManager().VB()) {
         if (tileEntityRenderEvent.getTileEntity().occluded && this.entityCulling.getValue()) {
            tileEntityRenderEvent.setCancelled(true);
         } else {
            TileEntity tileEntity = tileEntityRenderEvent.getTileEntity();
            EntityPlayerSP entityPlayerSP = mc.thePlayer;
            BlockPos pos = tileEntity.getPos();
            boolean flag = pos.getX() != 0 && pos.getY() != 0 && pos.getZ() != 0;
            if (tileEntity.getDistanceSq(entityPlayerSP.posX, entityPlayerSP.posY, entityPlayerSP.posZ) > this.maxTileEntityDistance.getValue() * this.maxTileEntityDistance.getValue() && flag) {
               tileEntityRenderEvent.setCancelled(true);
            }
         }
      }
   }

   @Subscribe
   public void a(TitleRenderEvent titleRenderEvent) {
      if (this.hideTitle.getValue()) {
         titleRenderEvent.setCancelled(true);
      }
   }

   @Subscribe(priority = Priority.HIGHEST)
   public void b(EntityRenderEvent entityRenderEvent) {
      if (this.hideVanillaNametags.getValue()) {
         entityRenderEvent.setCancelled(true);
      }
   }

   @Subscribe
   public void a(BossBarRenderEvent bossBarRenderEvent) {
      if (this.hideBossBar.getValue()) {
         bossBarRenderEvent.setCancelled(true);
      }
   }

   @Subscribe(priority = Priority.LOW)
   public void a(CrosshairRenderEvent crosshairRenderEvent) {
      if (this.limitHudFps.getValue()) {
         crosshairRenderEvent.setCancelled(true);
      }
   }

   @Subscribe
   public void a(HurtCamEvent hurtCamEvent) {
      if (this.noHurtCam.getValue()) {
         hurtCamEvent.setCancelled(true);
      }
   }

   @Subscribe
   public void a(AchievementRenderEvent achievementRenderEvent) {
      if (this.hideAchievements.getValue()) {
         achievementRenderEvent.setCancelled(true);
      }
   }

   @Subscribe
   public void a(HotbarRenderEvent hotbarRenderEvent) {
      if (this.limitHudFps.getValue()) {
         hotbarRenderEvent.setCancelled(true);
      }
   }

   @Subscribe(priority = Priority.HIGHEST)
   public void onOverlayRender(OverlayRenderEvent overlayRenderEvent) {
      if (overlayRenderEvent.dE() == OverlayRenderEvent.Phase.POST) {
         this.kh();
      }
   }

   @Subscribe(priority = Priority.HIGHEST)
   public void a(HudFrameEvent hudFrameEvent) {
      this.b(hudFrameEvent);
   }

   @Subscribe(priority = Priority.HIGHEST)
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() == TickEvent.a.POST) {
         this.qi = true;
      }
   }

   @Subscribe
   public void a(ScreenOverlayEvent screenOverlayEvent) {
      if (this.limitHudFps.getValue()) {
         screenOverlayEvent.setCancelled(true);
      }
   }

   private static void a(int value, int value2, int value3, int value4, int value5, int value6) {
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

   private void b(HudFrameEvent hudFrameEvent) {
      if (this.limitHudFps.getValue()) {
         int value = mc.displayWidth;
         int value2 = mc.displayHeight;
         if (this.qi) {
            this.qh.useDepth = true;
            if (this.qh.aH(value, value2)) {
               this.qh.setFramebufferColor(0.0F, 0.0F, 0.0F, 0.0F);
               this.qh.setFramebufferFilter(9728);
            }

            this.qh.framebufferClear();
            this.qh.bindFramebuffer(true);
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

   private void kh() {
      if (this.limitHudFps.getValue()) {
         ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
         if (this.qi) {
            mc.getFramebuffer().bindFramebuffer(false);
            this.qi = false;
         }

         GlStateManager.RH();
         GlStateManager.LH();
         GlStateManager.alphaFunc(516, 0.1F);
         GlStateManager.blendFunc(770, 771);
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         if (this.qj || mc.thePlayer.inventory.currentItem != this.qm) {
            if (this.qk != null) {
               this.qk.tg().rV();
            }

            if (this.ql != null) {
               this.ql.tg().rV();
            }

            this.qk = RenderTask.tf().b(ShaderType.TEXTURE_COL).tj().tl().tm();
            this.ql = RenderTask.tf().b(ShaderType.TEXTURE_COL).tj().tl().tm();
            this.qk.a(TintedTextureRect.create(0.0F, 0.0F, (float)scaledResolution.getScaledWidth_double(), (float)scaledResolution.getScaledHeight_double(), 0.0F, 1.0F, 1.0F, 0.0F, -1));
            int value = scaledResolution.getScaledWidth() / 2;
            this.ql.a(TintedTextureRect.create(value - 91, scaledResolution.getScaledHeight() - 22, value + 91, scaledResolution.getScaledHeight(), 0.0F, 0.0F, 0.7109375F, 0.0859375F, -1));
            int value2 = value - 91 - 1 + mc.thePlayer.inventory.currentItem * 20;
            this.ql.a(TintedTextureRect.create(value2, scaledResolution.getScaledHeight() - 22 - 1, value2 + 24, scaledResolution.getScaledHeight() - 1, 0.0F, 0.0859375F, 0.09375F, 0.171875F, -1));
            this.qj = false;
            this.qm = mc.thePlayer.inventory.currentItem;
         }

         mc.getTextureManager().f(pJ);
         GlStateManager.enableDepth();
         this.ql.render();
         GlStateManager.disableDepth();
         this.qh.bindFramebufferTexture();
         this.qk.render();
         GlStateManager.RH();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         ScaledResolution scaledResolution2 = ScaledResolutionManager.getScaledResolution();
         if (mc.ingameGUI.showCrosshair()) {
            int value3 = scaledResolution2.getScaledWidth();
            int value4 = scaledResolution2.getScaledHeight();
            mc.getTextureManager().f(Gui.icons);
            GlStateManager.tryBlendFuncSeparate(775, 769, 1, 0);
            a(value3 / 2 - 7, value4 / 2 - 7, 0, 0, 16, 16);
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         }

         mc.ingameGUI.renderVignette(mc.thePlayer.getBrightness(mc.timer.renderPartialTicks), ScaledResolutionManager.getScaledResolution());
      }
   }

   @Generated
   public BooleanSetting ki() {
      return this.limitHudFps;
   }

   @Generated
   public BooleanSetting kj() {
      return this.batchRenderingEntity;
   }

   @Generated
   public BooleanSetting kk() {
      return this.entityCulling;
   }

   @Generated
   public BooleanSetting kl() {
      return this.particleCulling;
   }

   @Generated
   public BooleanSetting km() {
      return this.disableArmorStands;
   }

   @Generated
   public BooleanSetting kn() {
      return this.disableParticleLighting;
   }

   @Generated
   public BooleanSetting ko() {
      return this.layerLod;
   }

   @Generated
   public SettingGroup kp() {
      return this.optimizations;
   }

   @Generated
   public IntegerSetting kq() {
      return this.maxEntityDistance;
   }

   @Generated
   public IntegerSetting kr() {
      return this.maxTileEntityDistance;
   }

   @Generated
   public IntegerSetting ks() {
      return this.layerLodDistance;
   }

   @Generated
   public SettingGroup kt() {
      return this.distanceLimiting;
   }

   @Generated
   public BooleanSetting ku() {
      return this.noHurtCam;
   }

   @Generated
   public BooleanSetting kv() {
      return this.handOnlyBobbing;
   }

   @Generated
   public BooleanSetting kw() {
      return this.hideBossBar;
   }

   @Generated
   public BooleanSetting kx() {
      return this.hideTitle;
   }

   @Generated
   public BooleanSetting ky() {
      return this.hideAchievements;
   }

   @Generated
   public BooleanSetting kz() {
      return this.hideScoreIndex;
   }

   @Generated
   public BooleanSetting kA() {
      return this.removeSpeedEffect;
   }

   @Generated
   public BooleanSetting kB() {
      return this.hideGroundItems;
   }

   @Generated
   public BooleanSetting kC() {
      return this.hideVanillaNametags;
   }

   @Generated
   public SettingGroup kD() {
      return this.hide;
   }

   @Generated
   public Framebuffer kE() {
      return this.qh;
   }

   @Generated
   public boolean kF() {
      return this.qi;
   }

   @Generated
   public boolean kG() {
      return this.qj;
   }

   @Generated
   public RenderTask kH() {
      return this.qk;
   }

   @Generated
   public RenderTask kI() {
      return this.ql;
   }

   @Generated
   public int kJ() {
      return this.qm;
   }
}
